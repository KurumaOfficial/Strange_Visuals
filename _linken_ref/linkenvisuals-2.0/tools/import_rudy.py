"""Bake the supplied rigid glTF scene into Minecraft model-space meshes.

Usage: python tools/import_rudy.py path/to/model.glb
Requires numpy. No runtime glTF library or per-frame parsing is needed.
"""
import hashlib
import json
from pathlib import Path
import struct
import sys
import numpy as np


def convert(source, destination):
    raw = Path(source).read_bytes()
    assert raw[:4] == b'glTF' and struct.unpack_from('<I', raw, 4)[0] == 2
    length = struct.unpack_from('<I', raw, 12)[0]
    doc = json.loads(raw[20:20 + length])
    binary = raw[28 + length:]
    assert not doc.get('skins') and not doc.get('animations'), 'Expected rigid Rudy scene'

    def accessor(index):
        a = doc['accessors'][index]
        v = doc['bufferViews'][a['bufferView']]
        dtype = np.dtype({5126: '<f4', 5125: '<u4', 5123: '<u2'}[a['componentType']])
        width = {'SCALAR': 1, 'VEC2': 2, 'VEC3': 3}[a['type']]
        return np.ndarray((a['count'], width), dtype=dtype, buffer=binary,
                          offset=v.get('byteOffset', 0) + a.get('byteOffset', 0),
                          strides=(v.get('byteStride', width * dtype.itemsize), dtype.itemsize)).copy()

    meshes = []
    seen = set()

    def visit(index, parent, group=0):
        node = doc['nodes'][index]
        assert not any(k in node for k in ('translation', 'rotation', 'scale'))
        matrix = parent @ np.array(node.get('matrix', np.eye(4).flatten())).reshape(4, 4).T
        group = {31: 1, 36: 2, 38: 3, 41: 4, 51: 5}.get(index, group)
        if 'mesh' in node:
            for primitive in doc['meshes'][node['mesh']]['primitives']:
                assert primitive.get('mode', 4) == 4
                attrs = primitive['attributes']
                xyz = accessor(attrs['POSITION'])
                xyz = (matrix @ np.c_[xyz, np.ones(len(xyz))].T).T[:, :3]
                if node['mesh'] in (13, 17):
                    # The exported mannequin's shins stop below the floating torso.
                    # Extend only the upper leg pieces; keep toes and sole height unchanged.
                    xyz[:, 1] += .0020 * np.clip((xyz[:, 1] - .00047) / .00190, 0, 1)
                normals = accessor(attrs['NORMAL']) @ np.linalg.inv(matrix[:3, :3])
                if node['mesh'] in (13, 17):
                    normals[:, 1] /= 1 + .0020 / .00190
                normals /= np.linalg.norm(normals, axis=1)[:, None]
                uv = accessor(attrs['TEXCOORD_0'])
                indices = accessor(primitive['indices']).flatten()
                # The export contains an identical RudyDefault body on top of RudyHead.
                signature = (primitive['material'], np.round(xyz, 7).tobytes(), uv.tobytes(), indices.tobytes())
                if signature not in seen:
                    meshes.append((group, primitive['material'], xyz, normals, uv, indices))
                    seen.add(signature)
        for child in node.get('children', []):
            visit(child, matrix, group)

    visit(doc['scenes'][doc.get('scene', 0)]['nodes'][0], np.eye(4))
    all_xyz = np.concatenate([m[2] for m in meshes])
    low, high = all_xyz.min(axis=0), all_xyz.max(axis=0)
    scale = 1.8 / (high[1] - low[1])
    # glTF scene faces -Z with right wing at +X. MC model: down +Y, right -X.
    basis = np.array([-1., -1., 1.])
    pivots = np.array([[0, .20, 0], [0, .65, 0], [-.59, .52, -.03],
                       [.59, .52, -.03], [-.23, 1.30, -.027], [.16, 1.30, -.027]])
    destination = Path(destination)
    destination.mkdir(parents=True, exist_ok=True)
    with (destination / 'rudy.mesh').open('wb') as out:
        out.write(struct.pack('>II', 0x52554459, len(meshes)))
        for group, material, xyz, normals, uv, indices in meshes:
            xyz = xyz * scale * basis
            xyz[:, 1] += 1.5 + low[1] * scale
            xyz -= pivots[group]
            normals *= basis
            out.write(struct.pack('>III', group, material, len(indices)))
            for i in indices:
                out.write(struct.pack('>8f', *xyz[i], *normals[i], *uv[i]))
    for i, img in enumerate(doc['images']):
        assert img['mimeType'] == 'image/png'
        view = doc['bufferViews'][img['bufferView']]
        start = view.get('byteOffset', 0)
        (destination / f'rudy_{i}.png').write_bytes(binary[start:start + view['byteLength']])
    metadata = {'source_sha256': hashlib.sha256(raw).hexdigest(), 'source': doc['asset'],
                'height': 1.8, 'pivots': pivots.tolist(), 'meshes': len(meshes),
                'triangles': sum(len(m[5]) // 3 for m in meshes)}
    (destination / 'rudy.json').write_text(json.dumps(metadata, indent=2), encoding='utf8')
    print(json.dumps(metadata, indent=2))


if __name__ == '__main__':
    convert(sys.argv[1], Path(__file__).resolve().parents[1] /
            'src/main/resources/assets/linkenvisuals/characters')
