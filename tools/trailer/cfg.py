import json, sys
# Test config for the intro and wardrobe runs: the intro's sound off (the owner is playing), a worn fox.
# PowerShell drops an empty argument: a missing companion shifts the extras into its place.
cpath, ppath = sys.argv[1], sys.argv[2]
rest = sys.argv[3:]
worn = rest.pop(0) if rest and '=' not in rest[0] else ''
extra = rest[0] if rest else ''
for path in (cpath, ppath):
    d = json.load(open(path, encoding='utf-8'))
    f = d['features']
    f.setdefault('startintro', {}).update({'enabled': True})
    f['startintro'].setdefault('settings', {}).update({'sound': False})
    f.setdefault('companions', {}).setdefault('settings', {})['worn'] = worn
    for item in filter(None, extra.split(';')):
        key, value = item.split('=', 1)
        feature, name = key.split('.', 1)
        value = {'true': True, 'false': False}.get(value, value)
        try:
            if isinstance(value, str) and value.lstrip('-').replace('.', '', 1).isdigit():
                value = float(value) if '.' in value else int(value)
        except ValueError:
            pass
        if feature == 'styles':
            if name == 'start' and 'startScreens' in d:
                d['startScreens']['selected'] = value
            elif 'styles' in d:
                d['styles'][name] = value
        elif name == 'enabled':
            f.setdefault(feature, {})['enabled'] = value
        else:
            f.setdefault(feature, {}).setdefault('settings', {})[name] = value
    json.dump(d, open(path, 'w', encoding='utf-8'), ensure_ascii=False, indent=2)
print('cfg', worn)
