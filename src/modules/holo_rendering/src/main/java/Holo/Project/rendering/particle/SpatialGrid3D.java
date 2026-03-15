/**
 * SpatialGrid3D — потокобезопасная 3D пространственная хэш-сетка.
 *
 * <p>Порт {@code padej.holo.base.util.particle.SpatialGrid3D} из оригинала.
 * Используется в Network-режиме HitParticles для эффективного поиска ближайших
 * частиц с O(1) вставкой и O(radius³/cellSize³) поиском.</p>
 *
 * <h2>Принцип работы:</h2>
 * <pre>
 *   Мировое пространство разбивается на ячейки размером cellSize.
 *   Каждая частица хранится по ключу (cx,cy,cz) — ячейке её центра.
 *   Запрос queryRadius(x,y,z,r) сканирует все ячейки в кубе [-r..+r] / cellSize.
 * </pre>
 *
 * @param <T> тип элементов сетки (WorldParticle)
 * @author Kuruma (порт из оригинала)
 * @since 4.0.0
 */
package Holo.Project.rendering.particle;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public final class SpatialGrid3D<T> {

    // ═══════════════════════════════════════════════════════════════════════════════
    // INTERNAL TYPES
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Ключ ячейки сетки (целочисленные координаты ячейки).
     * record — чтобы автоматически получить hashCode + equals.
     */
    private record GridKey(int cx, int cy, int cz) {}

    /**
     * Пара (элемент, позиция) — хранится в карте entry по UUID-like ключу.
     */
    public record GridEntry<V>(V value, float x, float y, float z) {}

    // ═══════════════════════════════════════════════════════════════════════════════
    // FIELDS
    // ═══════════════════════════════════════════════════════════════════════════════

    private final float cellSize;
    private final float cellSizeInv;

    /** Отображение ключа ячейки → набор entry-идентификаторов. */
    private final ConcurrentHashMap<GridKey, Set<Long>> grid = new ConcurrentHashMap<>();

    /** Отображение ID записи → сама запись. */
    private final ConcurrentHashMap<Long, GridEntry<T>> entries = new ConcurrentHashMap<>();

    /** Генератор ID записей. */
    private long nextId = 0L;

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Создаёт сетку с заданным размером ячейки.
     *
     * @param cellSize размер одной ячейки в мировых единицах (рекомендуется &gt;= minLinkDistance/2)
     */
    public SpatialGrid3D(float cellSize) {
        this.cellSize = cellSize;
        this.cellSizeInv = 1.0F / cellSize;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // OPERATIONS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Вставляет элемент в сетку по позиции.
     *
     * @return идентификатор записи (использовать в {@link #remove} и {@link #update})
     */
    public long insert(@NotNull T value, float x, float y, float z) {
        long id;
        synchronized (this) { id = nextId++; }

        entries.put(id, new GridEntry<>(value, x, y, z));
        getOrCreateCell(x, y, z).add(id);
        return id;
    }

    /**
     * Обновляет позицию существующей записи.
     */
    public void update(long id, float newX, float newY, float newZ) {
        GridEntry<T> old = entries.get(id);
        if (old == null) return;

        GridKey oldKey = gridKeyFor(old.x(), old.y(), old.z());
        GridKey newKey = gridKeyFor(newX, newY, newZ);

        if (!oldKey.equals(newKey)) {
            Set<Long> oldCell = grid.get(oldKey);
            if (oldCell != null) oldCell.remove(id);
            getOrCreateCell(newX, newY, newZ).add(id);
        }
        entries.put(id, new GridEntry<>(old.value(), newX, newY, newZ));
    }

    /**
     * Удаляет запись из сетки.
     */
    public void remove(long id) {
        GridEntry<T> entry = entries.remove(id);
        if (entry == null) return;
        Set<Long> cell = grid.get(gridKeyFor(entry.x(), entry.y(), entry.z()));
        if (cell != null) cell.remove(id);
    }

    /**
     * Возвращает все элементы в радиусе {@code radius} от точки (x,y,z).
     */
    @NotNull
    public List<T> queryRadius(float x, float y, float z, float radius) {
        List<T> result = new ArrayList<>();
        float r2 = radius * radius;
        int cellRadius = (int) Math.ceil(radius * cellSizeInv);

        int cx0 = cellCoord(x - radius);
        int cy0 = cellCoord(y - radius);
        int cz0 = cellCoord(z - radius);
        int cx1 = cx0 + cellRadius * 2 + 1;
        int cy1 = cy0 + cellRadius * 2 + 1;
        int cz1 = cz0 + cellRadius * 2 + 1;

        for (int cx = cx0; cx <= cx1; cx++) {
            for (int cy = cy0; cy <= cy1; cy++) {
                for (int cz = cz0; cz <= cz1; cz++) {
                    Set<Long> cell = grid.get(new GridKey(cx, cy, cz));
                    if (cell == null) continue;
                    for (Long id : cell) {
                        GridEntry<T> e = entries.get(id);
                        if (e == null) continue;
                        float dx = e.x() - x;
                        float dy = e.y() - y;
                        float dz = e.z() - z;
                        if (dx*dx + dy*dy + dz*dz <= r2) {
                            result.add(e.value());
                        }
                    }
                }
            }
        }
        return result;
    }

    /**
     * Возвращает все пары (элемент, позиция) в радиусе {@code radius} от точки (x,y,z).
     */
    @NotNull
    public List<GridEntry<T>> queryRadiusWithPositions(float x, float y, float z, float radius) {
        List<GridEntry<T>> result = new ArrayList<>();
        float r2 = radius * radius;
        int cellRadius = (int) Math.ceil(radius * cellSizeInv);

        int cx0 = cellCoord(x - radius);
        int cy0 = cellCoord(y - radius);
        int cz0 = cellCoord(z - radius);
        int cx1 = cx0 + cellRadius * 2 + 1;
        int cy1 = cy0 + cellRadius * 2 + 1;
        int cz1 = cz0 + cellRadius * 2 + 1;

        for (int cx = cx0; cx <= cx1; cx++) {
            for (int cy = cy0; cy <= cy1; cy++) {
                for (int cz = cz0; cz <= cz1; cz++) {
                    Set<Long> cell = grid.get(new GridKey(cx, cy, cz));
                    if (cell == null) continue;
                    for (Long id : cell) {
                        GridEntry<T> e = entries.get(id);
                        if (e == null) continue;
                        float dx = e.x() - x;
                        float dy = e.y() - y;
                        float dz = e.z() - z;
                        if (dx*dx + dy*dy + dz*dz <= r2) {
                            result.add(e);
                        }
                    }
                }
            }
        }
        return result;
    }

    /**
     * Итерирует все элементы сетки.
     */
    public void forEach(@NotNull Consumer<T> action) {
        for (GridEntry<T> e : entries.values()) {
            action.accept(e.value());
        }
    }

    /** Очищает сетку. */
    public void clear() {
        grid.clear();
        entries.clear();
    }

    /** Возвращает количество элементов. */
    public int size() {
        return entries.size();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    private int cellCoord(float v) {
        return (int) Math.floor(v * cellSizeInv);
    }

    private GridKey gridKeyFor(float x, float y, float z) {
        return new GridKey(cellCoord(x), cellCoord(y), cellCoord(z));
    }

    private Set<Long> getOrCreateCell(float x, float y, float z) {
        return grid.computeIfAbsent(gridKeyFor(x, y, z), k -> ConcurrentHashMap.newKeySet());
    }
}
