package Holo.Project.rendering.util;

import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import net.minecraft.client.util.InputUtil;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Текстовые утилиты.
 *
 * <p>Портировано из оригинального Holo_Visuals (StringUtil.wrap).</p>
 */
public final class StringUtil {

    private StringUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * Переносит текст по словам так, чтобы ширина строки не превышала {@code width}.
     *
     * <p>1:1 с оригинальным {@code StringUtil.wrap}.</p>
     *
     * @param input исходный текст
     * @param width максимальная ширина строки
     * @param size  размер шрифта (используется {@link Fonts#getSize(int)})
     * @return текст с переносами строк (\n)
     */
    @NotNull
    public static String wrap(String input, int width, int size) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        String[] words = input.split(" ");
        StringBuilder output = new StringBuilder();
        float lineWidth = 0.0F;

        for (String word : words) {
            float wordWidth = Fonts.getSize(size).getStringWidth(word);
            if (lineWidth + wordWidth > width) {
                output.append('\n');
                lineWidth = 0.0F;
            } else if (lineWidth > 0.0F) {
                output.append(' ');
                lineWidth += Fonts.getSize(size).getStringWidth(" ");
            }

            output.append(word);
            lineWidth += wordWidth;
        }

        return output.toString();
    }

    /**
     * Переносит текст по словам с использованием переданного {@link FontRenderer}.
     *
     * <p>Возвращает список строк — аналог {@code StringUtil.wrap}, но принимает
     * конкретный {@code FontRenderer} вместо int-размера и возвращает
     * {@code List<String>} вместо строки с {@code \n}.</p>
     *
     * <p>1:1 семантически с оригинальным TextWrap и wrapText-методами компонентов.</p>
     *
     * @param font     рендерер шрифта, используемый для измерения ширины
     * @param input    исходный текст (null или пустой → пустой список)
     * @param maxWidth максимальная ширина строки в пикселях; {@code ≤0} → весь текст в одну строку
     * @return неизменяемый список строк; никогда не {@code null}
     */
    @NotNull
    public static List<String> wrapLines(@NotNull FontRenderer font, String input, int maxWidth) {
        if (input == null || input.isEmpty()) {
            return List.of();
        }

        if (maxWidth <= 0) {
            return List.of(input);
        }

        String[] words = input.split(" ");
        List<String> lines = new ArrayList<>(4);
        StringBuilder current = new StringBuilder();
        float lineWidth = 0.0f;
        float spaceWidth = font.getStringWidth(" ");

        for (String word : words) {
            float wordWidth = font.getStringWidth(word);
            if (lineWidth + wordWidth > maxWidth && lineWidth > 0.0f) {
                lines.add(current.toString());
                current.setLength(0);
                lineWidth = 0.0f;
            }

            if (lineWidth > 0.0f) {
                current.append(' ');
                lineWidth += spaceWidth;
            }

            current.append(word);
            lineWidth += wordWidth;
        }

        if (!current.isEmpty()) {
            lines.add(current.toString());
        }

        return lines.isEmpty() ? List.of("") : List.copyOf(lines);
    }

    /**
     * Возвращает читаемое имя клавиши по её коду.
     *
     * <p>1:1 с оригинальным {@code StringUtil.getBindName}:</p>
     * <ul>
     *   <li>{@code key < 0} → "N/A"</li>
     *   <li>Использует {@link InputUtil.Type} и translationKey</li>
     *   <li>Нормализует: "key.keyboard." → "", "key.mouse." → "mouse ", "." → " "</li>
     *   <li>UPPERCASE</li>
     * </ul>
     *
     * @param key код клавиши (GLFW)
     * @return имя клавиши (например, "A", "MOUSE 1")
     */
    @NotNull
    public static String getBindName(int key) {
        if (key < 0) {
            return "N/A";
        }

        InputUtil.Type type = key < 8 ? InputUtil.Type.MOUSE : InputUtil.Type.KEYSYM;
        return type
            .createFromCode(key)
            .getTranslationKey()
            .replace("key.keyboard.", "")
            .replace("key.mouse.", "mouse ")
            .replace(".", " ")
            .toUpperCase();
    }
}
