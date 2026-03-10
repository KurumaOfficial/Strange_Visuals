/**
 * 1:1 РїРѕСЂС‚ РѕСЂРёРіРёРЅР°Р»СЊРЅРѕРіРѕ {@code ActivityCalendarComponent}.
 *
 * <h2>РћРїРёСЃР°РЅРёРµ</h2>
 * <p>GitHub-style activity grid: 52 РЅРµРґРµР»Рё Г— 7 РґРЅРµР№.
 * РљРѕР»РѕРЅРєРё = РЅРµРґРµР»Рё (СЃР»РµРІР° вЂ” 51 РЅРµРґРµР»СЋ РЅР°Р·Р°Рґ, СЃРїСЂР°РІР° вЂ” С‚РµРєСѓС‰Р°СЏ).
 * РЎС‚СЂРѕРєРё = РґРµРЅСЊ РЅРµРґРµР»Рё (0 = РІРѕСЃРєСЂРµСЃРµРЅСЊРµ, 6 = СЃСѓР±Р±РѕС‚Р°).
 * РРЅС‚РµРЅСЃРёРІРЅРѕСЃС‚СЊ СЏС‡РµР№РєРё = РѕС‚РЅРѕСЃРёС‚РµР»СЊРЅС‹Р№ score Р·Р° РґРµРЅСЊ ({@code totalPlayTime/60000 + sessionsCount*5})
 * РЅРѕСЂРјРёСЂРѕРІР°РЅ РїРѕ РјР°РєСЃРёРјСѓРјСѓ Р·Р° РіРѕРґ.</p>
 *
 * <h3>Layout РѕСЂРёРіРёРЅР°Р»Р°:</h3>
 * <ul>
 *   <li>Day labels (Mon/Wed/Fri) СЃР»РµРІР°: {@code calendarX-12, calendarY + day*5.15}</li>
 *   <li>Month labels СЃРІРµСЂС…Сѓ: {@code calendarY-10}</li>
 *   <li>Legend СЃРїСЂР°РІР° РІРЅРёР·Сѓ: {@code calendarX+103.5, calendarY+36.05+5}</li>
 *   <li>Total playtime: {@code x+4, y+55}</li>
 *   <li>CELL_SIZE = 4.0, CELL_SPACING = 1.15 (cellSpacingTotal = 5.15)</li>
 * </ul>
 *
 * <h3>FALLBACK-РґР°РЅРЅС‹Рµ:</h3>
 * <p>РџСЂРё РёСЃРїРѕР»СЊР·РѕРІР°РЅРёРё {@code ActivityServiceFileImpl}: {@code totalPlayTime=0}, {@code sessionsCount=N}.
 * РРЅС‚РµРЅСЃРёРІРЅРѕСЃС‚СЊ СЏС‡РµР№РєРё РІС‹С‡РёСЃР»СЏРµС‚СЃСЏ РёР· {@code sessionsCount*5} вЂ” РІРёР·СѓР°Р» РєРѕСЂСЂРµРєС‚РµРЅ.</p>
 *
 * <h3>Р’С‹Р·РѕРІ renderTooltip:</h3>
 * <p>Р РѕРґРёС‚РµР»СЊ ({@code PersonalInfoPageComponent}) РѕР±СЏР·Р°РЅ РІС‹Р·РІР°С‚СЊ {@link #renderTooltip}
 * РџРћРЎР›Р• {@code scissorManager.pop()}, РµСЃР»Рё {@link #hoveredDate} != null.</p>
 *
 * @author Kuruma (1:1 РїРѕСЂС‚ РѕСЂРёРіРёРЅР°Р»Р°)
 * @since 4.0.0
 * @see Holo.Project.api.activity.ActivityService
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.activity.ActivityData;
import Holo.Project.api.activity.ActivityService;
import Holo.Project.api.system.font.Fonts;
import Holo.Project.api.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiLocalization;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.Nullable;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public final class ActivityCalendarComponent extends BaseComponent {

    // в”Ђв”Ђ Р“РµРѕРјРµС‚СЂРёСЏ (1:1 РѕСЂРёРіРёРЅР°Р») в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ
    /** Р Р°Р·РјРµСЂ РѕРґРЅРѕР№ СЏС‡РµР№РєРё РІ РїРёРєСЃРµР»СЏС…. */
    private static final float CELL_SIZE = 4.0f;
    /** РџСЂРѕРјРµР¶СѓС‚РѕРє РјРµР¶РґСѓ СЏС‡РµР№РєР°РјРё. */
    private static final float CELL_SPACING = 1.15f;
    /** РЁР°Рі СЃРµС‚РєРё (CELL_SIZE + CELL_SPACING). */
    private static final float CELL_SPACING_TOTAL = CELL_SIZE + CELL_SPACING;

    /** Р¤РѕСЂРјР°С‚С‚РµСЂ РґР»СЏ РєР»СЋС‡РµР№ РєСЌС€Р° (ISO 8601: yyyy-MM-dd). */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    /** Р¤РѕСЂРјР°С‚С‚РµСЂ РґР»СЏ tooltip-Р·Р°РіРѕР»РѕРІРєР°. */
    private static final DateTimeFormatter TOOLTIP_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /**
     * РЈСЂРѕРІРЅРё РёРЅС‚РµРЅСЃРёРІРЅРѕСЃС‚Рё (0.0 = РЅРµС‚, 0.25/0.4/0.6/0.85 = 1/2/3/4 СѓСЂРѕРІРµРЅСЊ).
     * 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code INTENSITY_LEVELS}.
     */
    private static final float[] INTENSITY_LEVELS = { 0.0f, 0.25f, 0.4f, 0.6f, 0.85f };

    // в”Ђв”Ђ РЎРѕСЃС‚РѕСЏРЅРёРµ РєСЌС€Р° в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ
    /** РњР°РєСЃРёРјР°Р»СЊРЅС‹Р№ score Р·Р° РіРѕРґ (РґР»СЏ РЅРѕСЂРјР°Р»РёР·Р°С†РёРё РёРЅС‚РµРЅСЃРёРІРЅРѕСЃС‚Рё). */
    private long cachedMaxActivity = -1L;
    private LocalDate cachedStatsDate = null;
    private Map<String, ActivityData> cachedCalendarData = null;
    private LocalDate cachedCalendarDate = null;
    private LocalDate cachedStartDate = null;
    /** РЎС‚СЂРѕРєРѕРІС‹Рµ РєР»СЋС‡Рё РґР»СЏ РІСЃРµС… cachedDates (ISO 8601). */
    private String[] cachedDateStrings = null;
    /** РњР°СЃСЃРёРІ РґР°С‚ РґР»СЏ РІСЃРµРіРѕ РїРµСЂРёРѕРґР° (52 РЅРµРґ Г— 7 = 364 СЏС‡РµР№РєРё). */
    private LocalDate[] cachedDates = null;

    // в”Ђв”Ђ Hover-СЃРѕСЃС‚РѕСЏРЅРёРµ (public, С‡РёС‚Р°РµС‚СЃСЏ СЂРѕРґРёС‚РµР»РµРј РґР»СЏ renderTooltip) в”Ђв”Ђв”Ђв”Ђв”Ђ
    /** Р”Р°С‚Р° РїРѕРґ РєСѓСЂСЃРѕСЂРѕРј (СЃС‚СЂРѕРєР° ISO 8601) РёР»Рё null. */
    @Nullable public String hoveredDate = null;
    /** Р”Р°РЅРЅС‹Рµ Р°РєС‚РёРІРЅРѕСЃС‚Рё РїРѕРґ РєСѓСЂСЃРѕСЂРѕРј РёР»Рё null. */
    @Nullable public ActivityData hoveredActivity = null;

    // в”Ђв”Ђ РЎРµСЂРІРёСЃ (РёРЅР¶РµРєС‚РёСЂСѓРµС‚СЃСЏ С‡РµСЂРµР· setter) в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ
    @Nullable private ActivityService activityService;

    // в”Ђв”Ђ weeksToShow (1:1 РѕСЂРёРіРёРЅР°Р») в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ
    private int weeksToShow;

    // в”Ђв”Ђ Constructor в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ
    public ActivityCalendarComponent() {}

    /**
     * РЈСЃС‚Р°РЅР°РІР»РёРІР°РµС‚ СЃРµСЂРІРёСЃ Р°РєС‚РёРІРЅРѕСЃС‚Рё Рё СЃР±СЂР°СЃС‹РІР°РµС‚ РєСЌС€.
     *
     * @param service СЃРµСЂРІРёСЃ Р°РєС‚РёРІРЅРѕСЃС‚Рё; {@code null} вЂ” РѕС‚РѕР±СЂР°Р¶Р°РµС‚СЃСЏ РїСѓСЃС‚Р°СЏ СЃРµС‚РєР°
     */
    public void setActivityService(@Nullable ActivityService service) {
        this.activityService = service;
        // РЎР±СЂРѕСЃ РєСЌС€Р° вЂ” РґР°РЅРЅС‹Рµ РјРѕРіСѓС‚ РёР·РјРµРЅРёС‚СЊСЃСЏ
        this.cachedStatsDate = null;
        this.cachedCalendarDate = null;
    }

    // в”Ђв”Ђ Render в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        MatrixStack matrix = context.getMatrices();
        renderCalendarGrid(context, mouseX, mouseY);
        // Total playtime СЃС‚СЂРѕРєР° вЂ” 1:1 РѕСЂРёРіРёРЅР°Р»: y+55, Fonts.getSize(12), DESCRIPTION_COLOR
        if (activityService != null) {
            String totalTime = activityService.getFormattedTotalPlayTime();
            String label = GuiLocalization.get("ui.total_playtime").replace("%s", totalTime);
            Fonts.getSize(12).drawString(matrix, label, x + 4.0f, y + 55.0f, GuiColors.DESCRIPTION_COLOR);
        }
    }

    // в”Ђв”Ђ Calendar grid в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /**
     * РћСЃРЅРѕРІРЅР°СЏ РѕС‚СЂРёСЃРѕРІРєР° СЃРµС‚РєРё Р°РєС‚РёРІРЅРѕСЃС‚Рё.
     * 1:1 СЃ {@code ActivityCalendarComponent.renderCalendarGrid()} РёР· РѕСЂРёРіРёРЅР°Р»Р°.
     */
    private void renderCalendarGrid(DrawContext context, int mouseX, int mouseY) {
        MatrixStack matrix = context.getMatrices();
        LocalDate today = LocalDate.now();
        this.weeksToShow = 52;

        // РЎС‚Р°СЂС‚РѕРІР°СЏ РґР°С‚Р°: (52-1) РЅРµРґРµР»Рё РЅР°Р·Р°Рґ, РІС‹СЂРѕРІРЅРµРЅРЅР°СЏ РЅР° SUNDAY
        LocalDate startDate = today.minusWeeks(this.weeksToShow - 1);
        while (startDate.getDayOfWeek() != DayOfWeek.SUNDAY) {
            startDate = startDate.minusDays(1);
        }

        // РћР±РЅРѕРІР»СЏРµРј РєСЌС€ РµСЃР»Рё РЅСѓР¶РЅРѕ (1:1 СѓСЃР»РѕРІРёРµ РѕСЂРёРіРёРЅР°Р»Р°)
        if (cachedStatsDate == null || !cachedStatsDate.equals(today)
                || cachedCalendarDate == null || !cachedCalendarDate.equals(today)
                || cachedStartDate == null || !cachedStartDate.equals(startDate)) {

            cachedMaxActivity = calculateYearlyMaxActivity(today);
            cachedStatsDate = today;
            cachedCalendarData = new HashMap<>();
            cachedCalendarDate = today;
            cachedStartDate = startDate;

            int totalDays = this.weeksToShow * 7;
            cachedDates = new LocalDate[totalDays];
            cachedDateStrings = new String[totalDays];
            LocalDate date = startDate;
            for (int index = 0; !date.isAfter(today) && index < totalDays; index++) {
                cachedDates[index] = date;
                cachedDateStrings[index] = date.format(DATE_FORMATTER);
                ActivityData activity = fetchActivity(cachedDateStrings[index], date);
                cachedCalendarData.put(cachedDateStrings[index], activity);
                date = date.plusDays(1);
            }
        }

        float calendarX = x + 15.0f;
        float calendarY = y + 15.0f;

        // Day labels: С‚РѕР»СЊРєРѕ Mon/Wed/Fri (1:1 РѕСЂРёРіРёРЅР°Р», РёРЅРґРµРєСЃ = РґРµРЅСЊ РЅРµРґРµР»Рё 0=Sun)
        String[] dayLabelKeys = { "", "calendar.day.mon", "", "calendar.day.wed", "", "calendar.day.fri", "" };
        for (int day = 0; day < 7; day++) {
            if (!dayLabelKeys[day].isEmpty()) {
                String dayLabel = GuiLocalization.get(dayLabelKeys[day]);
                Fonts.getSize(8).drawString(matrix, dayLabel,
                        calendarX - 12.0f, calendarY + day * CELL_SPACING_TOTAL + 2.0f,
                        GuiColors.DESCRIPTION_COLOR);
            }
        }

        // Month labels
        renderMonthLabels(matrix, startDate, calendarX, calendarY - 10.0f);

        // РЎР±СЂРѕСЃ hover РїРµСЂРµРґ render-РѕРј СЏС‡РµРµРє
        hoveredDate = null;
        hoveredActivity = null;

        boolean hasActiveSession = activityService != null && activityService.getSessionStartTime() > 0L;
        int baseRectColor = GuiColors.RECT_DARKER_COLOR;
        int accentColor = GuiColors.CLIENT_COLOR;
        int validDays = cachedDates != null ? cachedDates.length : 0;

        for (int i = 0; i < validDays; i++) {
            LocalDate currentDate = cachedDates[i];
            if (currentDate == null || currentDate.isAfter(today)) break;

            int week = i / 7;
            int dayx = i % 7;
            float cellX = calendarX + week * CELL_SPACING_TOTAL;
            float cellY = calendarY + dayx * CELL_SPACING_TOTAL;

            String dateString = cachedDateStrings[i];
            ActivityData activity = cachedCalendarData.getOrDefault(dateString, makeEmpty(dateString, currentDate));

            // "Р–РёРІР°СЏ" Р°РєС‚РёРІРЅРѕСЃС‚СЊ С‚РµРєСѓС‰РµРіРѕ РґРЅСЏ вЂ” РґРѕР±Р°РІР»СЏРµРј С‚РµРєСѓС‰СѓСЋ СЃРµСЃСЃРёСЋ (1:1 РѕСЂРёРіРёРЅР°Р»)
            if (currentDate.equals(today) && hasActiveSession) {
                activity = getCurrentDayActivityWithSession(dateString, currentDate, activity);
            }

            boolean isHovered = isOver(mouseX, mouseY, cellX, cellY);
            if (isHovered) {
                hoveredDate = dateString;
                hoveredActivity = activity;
            }

            int color = getIntensityColorOptimized(activity, isHovered, baseRectColor, accentColor);
            ShapeRenderer.drawRoundedRect(matrix, cellX, cellY, CELL_SIZE, CELL_SIZE, 1.0f, color);
        }

        // Legend (1:1 РѕСЂРёРіРёРЅР°Р»)
        renderLegend(context, calendarX + 103.5f, calendarY + 36.05f + 5.0f);
    }

    // в”Ђв”Ђ Legend в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /** 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code renderLegend()}. */
    private void renderLegend(DrawContext context, float legendX, float legendY) {
        MatrixStack matrix = context.getMatrices();
        String lessText = GuiLocalization.get("ui.less");
        String moreText = GuiLocalization.get("ui.more");
        float lessTextWidth = Fonts.getSize(8).getStringWidth(lessText);
        float moreTextWidth = Fonts.getSize(8).getStringWidth(moreText);
        float squaresWidth = 24.0f;
        float totalWidth = lessTextWidth + 5.0f + squaresWidth + 5.0f + moreTextWidth;
        float startX = legendX + (this.weeksToShow * CELL_SPACING_TOTAL - totalWidth) / 2.0f;
        Fonts.getSize(8).drawString(matrix, lessText, startX, legendY, GuiColors.DESCRIPTION_COLOR);
        float squareStartX = startX + lessTextWidth + 5.0f;

        int baseRectColor = GuiColors.RECT_DARKER_COLOR;
        int accentColor = GuiColors.CLIENT_COLOR;
        for (int i = 0; i <= 4; i++) {
            float cellX = squareStartX + i * 5.0f;
            int color;
            if (i == 0) {
                color = baseRectColor;
            } else {
                float intensity = INTENSITY_LEVELS[i];
                color = GuiColors.lerp(baseRectColor, accentColor, intensity);
            }
            ShapeRenderer.drawRoundedRect(matrix, cellX, legendY - 2.0f, CELL_SIZE, CELL_SIZE, 1.0f, color);
        }

        float moreX = squareStartX + squaresWidth + 5.0f;
        Fonts.getSize(8).drawString(matrix, moreText, moreX, legendY, GuiColors.DESCRIPTION_COLOR);
    }

    // в”Ђв”Ђ Tooltip (РІС‹Р·С‹РІР°РµС‚СЃСЏ СЂРѕРґРёС‚РµР»РµРј РџРћРЎР›Р• scissor.pop()) в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /**
     * Р РµРЅРґРµСЂРёС‚ floating tooltip РїРѕРґ РєСѓСЂСЃРѕСЂРѕРј.
     * 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code renderTooltip(DrawContext, int, int)}.
     *
     * <p><b>Р’С‹Р·С‹РІР°С‚СЊ РџРћРЎР›Р• {@code scissorStack.pop()}</b> вЂ” tooltip РјРѕР¶РµС‚ РІС‹С…РѕРґРёС‚СЊ Р·Р° РѕР±Р»Р°СЃС‚СЊ.</p>
     *
     * @param context  РєРѕРЅС‚РµРєСЃС‚ СЂРёСЃРѕРІР°РЅРёСЏ
     * @param mouseX   X РєСѓСЂСЃРѕСЂР°
     * @param mouseY   Y РєСѓСЂСЃРѕСЂР°
     */
    public void renderTooltip(DrawContext context, int mouseX, int mouseY) {
        if (hoveredDate == null || hoveredActivity == null) return;
        MatrixStack matrix = context.getMatrices();
        String dateText = formatDateForTooltip(hoveredDate);
        String timeText = formatPlayTimeForTooltip(hoveredActivity);
        int textWidth = (int) Math.max(
                Fonts.getSize(12, Fonts.Type.INTER_BOLD).getStringWidth(dateText),
                Fonts.getSize(11).getStringWidth(timeText));
        int tooltipWidth = textWidth + 12;
        int tooltipHeight = 26;
        int tooltipX = mouseX + 10;
        int tooltipY = mouseY - tooltipHeight - 10;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && tooltipX + tooltipWidth > mc.getWindow().getScaledWidth()) {
            tooltipX = mouseX - tooltipWidth - 10;
        }
        if (tooltipY < 0) {
            tooltipY = mouseY + 20;
        }
        ShapeRenderer.drawRoundedRectOutline(matrix,
                tooltipX, tooltipY, tooltipWidth, tooltipHeight,
                4.0f, 2.0f, 1.0f,
                GuiColors.getGuiRectColor(0.9f),
                GuiColors.OUTLINE_COLOR);
        int dateCenterX = tooltipX + (tooltipWidth - (int) Fonts.getSize(12, Fonts.Type.INTER_BOLD).getStringWidth(dateText)) / 2;
        int timeCenterX = tooltipX + (tooltipWidth - (int) Fonts.getSize(11).getStringWidth(timeText)) / 2;
        Fonts.getSize(12, Fonts.Type.INTER_BOLD).drawString(matrix, dateText, dateCenterX, tooltipY + 6, GuiColors.DESCRIPTION_COLOR);
        Fonts.getSize(11).drawString(matrix, timeText, timeCenterX, tooltipY + 18, GuiColors.TEXT_COLOR);
    }

    // в”Ђв”Ђ РРЅС‚РµРЅСЃРёРІРЅРѕСЃС‚СЊ в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /**
     * 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code getIntensityColorOptimized()}.
     * Hover РґРѕР±Р°РІР»СЏРµС‚ РЅРµР±РѕР»СЊС€РѕРµ РѕСЃРІРµС‚Р»РµРЅРёРµ СЏС‡РµР№РєРё.
     */
    private int getIntensityColorOptimized(
            ActivityData activity, boolean hovered,
            int baseRectColor, int accentColor) {
        int level = getRelativeIntensityLevel(activity);
        int baseColor;
        if (level == 0) {
            baseColor = baseRectColor;
        } else {
            float intensity = INTENSITY_LEVELS[Math.max(0, Math.min(4, level))];
            baseColor = GuiColors.lerp(baseRectColor, accentColor, intensity);
        }
        if (hovered) {
            // 1:1: ColorUtil.lighter(baseColor, 2) в‰€ +30% СЏСЂРєРѕСЃС‚Рё
            baseColor = GuiColors.brighter(baseColor, 1.3f);
        }
        return baseColor;
    }

    /**
     * 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code getRelativeIntensityLevel()}.
     * Score = totalPlayTime/60000 + sessionsCount*5. РќРѕСЂРјРёСЂСѓРµС‚СЃСЏ РїРѕ cachedMaxActivity.
     */
    private int getRelativeIntensityLevel(ActivityData activity) {
        if (activity.totalPlayTime() == 0L && activity.sessionsCount() == 0) {
            return 0;
        }
        if (cachedMaxActivity == 0L) {
            return 0;
        }
        long currentScore = activity.totalPlayTime() / 60000L + activity.sessionsCount() * 5L;
        double intensity = (double) currentScore / cachedMaxActivity;
        if (intensity <= 0.0) return 0;
        if (intensity <= 0.25) return 1;
        if (intensity <= 0.5)  return 2;
        if (intensity <= 0.75) return 3;
        return 4;
    }

    /**
     * Р’С‹С‡РёСЃР»СЏРµС‚ РјР°РєСЃРёРјР°Р»СЊРЅС‹Р№ score Р·Р° РіРѕРґ РґР»СЏ РЅРѕСЂРјР°Р»РёР·Р°С†РёРё РёРЅС‚РµРЅСЃРёРІРЅРѕСЃС‚Рё.
     * 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code calculateYearlyMaxActivity()}.
     */
    private long calculateYearlyMaxActivity(LocalDate today) {
        if (activityService == null) return 0L;
        long maxActivity = 0L;
        LocalDate startDate = today.minusYears(1);
        for (LocalDate date = startDate; !date.isAfter(today); date = date.plusDays(1)) {
            ActivityData dayActivity = activityService.getActivityForDate(date);
            if (dayActivity.sessionsCount() > 0 || dayActivity.totalPlayTime() > 0L) {
                long dayScore = dayActivity.totalPlayTime() / 60000L + dayActivity.sessionsCount() * 5L;
                maxActivity = Math.max(maxActivity, dayScore);
            }
        }
        return maxActivity;
    }

    // в”Ђв”Ђ "Р–РёРІР°СЏ" Р°РєС‚РёРІРЅРѕСЃС‚СЊ С‚РµРєСѓС‰РµРіРѕ РґРЅСЏ в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /**
     * Р”РѕР±Р°РІР»СЏРµС‚ С‚РµРєСѓС‰СѓСЋ СЃРµСЃСЃРёСЋ Рє Р°РєС‚РёРІРЅРѕСЃС‚Рё СЃРµРіРѕРґРЅСЏС€РЅРµРіРѕ РґРЅСЏ.
     * 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code getCurrentDayActivityWithSession()}.
     */
    private ActivityData getCurrentDayActivityWithSession(
            String dateString, LocalDate date, ActivityData base) {
        long sessionStart = activityService != null ? activityService.getSessionStartTime() : 0L;
        if (sessionStart <= 0L) return base;
        long currentTime = System.currentTimeMillis();
        long currentSessionTime = currentTime - sessionStart;
        return new ActivityData(date,
                base.sessionsCount() + 1,
                base.totalPlayTime() + currentSessionTime);
    }

    // в”Ђв”Ђ Month labels в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /**
     * Р РµРЅРґРµСЂРёС‚ РЅР°Р·РІР°РЅРёСЏ РјРµСЃСЏС†РµРІ РЅР°Рґ СЃРµС‚РєРѕР№.
     * 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code renderMonthLabels()}.
     */
    private void renderMonthLabels(MatrixStack matrix, LocalDate startDate,
                                   float calendarX, float monthLabelY) {
        LocalDate currentMonth = null;
        for (int week = 0; week < this.weeksToShow; week++) {
            LocalDate weekStart = startDate.plusWeeks(week);
            if (currentMonth == null
                    || !weekStart.getMonth().equals(currentMonth.getMonth())
                    || weekStart.getYear() != currentMonth.getYear()) {
                currentMonth = weekStart;
                String monthKey = "calendar.month." + weekStart.getMonth()
                        .name().substring(0, 3).toLowerCase();
                String monthName = GuiLocalization.get(monthKey);
                Fonts.getSize(8).drawString(matrix, monthName,
                        calendarX + week * CELL_SPACING_TOTAL, monthLabelY + 5.0f,
                        GuiColors.DESCRIPTION_COLOR);
            }
        }
    }

    // в”Ђв”Ђ РЈС‚РёР»РёС‚С‹ в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /** Р’РѕР·РІСЂР°С‰Р°РµС‚ ActivityData РґР»СЏ РґР°С‚С‹ РёР· СЃРµСЂРІРёСЃР°, РёР»Рё РїСѓСЃС‚СѓСЋ Р·Р°РїРёСЃСЊ. */
    private ActivityData fetchActivity(String dateString, LocalDate date) {
        if (activityService == null) return makeEmpty(dateString, date);
        return activityService.getActivityForDate(date);
    }

    /** РџСѓСЃС‚Р°СЏ Р·Р°РїРёСЃСЊ (0 СЃРµСЃСЃРёР№, 0 РІСЂРµРјРµРЅРё). */
    private static ActivityData makeEmpty(String dateString, LocalDate date) {
        return ActivityData.forCount(date, 0);
    }

    /** РџСЂРѕРІРµСЂСЏРµС‚, РЅР°С…РѕРґРёС‚СЃСЏ Р»Рё РєСѓСЂСЃРѕСЂ РЅР°Рґ СЏС‡РµР№РєРѕР№ (mx, my) vs (cellX, cellY, CELL_SIZE Г— CELL_SIZE). */
    private static boolean isOver(double mx, double my, float cellX, float cellY) {
        return mx >= cellX && mx < cellX + CELL_SIZE && my >= cellY && my < cellY + CELL_SIZE;
    }

    /** 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code formatDateForTooltip()}. */
    private static String formatDateForTooltip(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        return date.format(TOOLTIP_DATE_FORMATTER);
    }

    /**
     * 1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code formatPlayTimeForTooltip()}.
     * FALLBACK: РµСЃР»Рё totalPlayTime==0 Рё sessionsCount>0 вЂ” РїРѕРєР°Р·С‹РІР°РµС‚ "N sessions".
     */
    private static String formatPlayTimeForTooltip(ActivityData activity) {
        long playTimeMs = activity.totalPlayTime();
        if (playTimeMs == 0L) {
            // FALLBACK: РЅРµС‚ playtime, РЅРѕ РµСЃС‚СЊ СЃС‡С‘С‚С‡РёРє СЃРµСЃСЃРёР№
            if (activity.sessionsCount() > 0) {
                int s = activity.sessionsCount();
                return s + (s == 1 ? " session" : " sessions");
            }
            return GuiLocalization.get("calendar.no_activity");
        }
        long hours = playTimeMs / 3600000L;
        long minutes = playTimeMs % 3600000L / 60000L;
        return hours > 0L
                ? String.format(GuiLocalization.get("calendar.hours_minutes_played"), hours, minutes)
                : String.format(GuiLocalization.get("calendar.minutes_played"), minutes);
    }
}
