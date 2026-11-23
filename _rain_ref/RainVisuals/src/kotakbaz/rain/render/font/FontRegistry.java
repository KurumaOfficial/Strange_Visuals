package kotakbaz.rain.render.font;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class FontRegistry {
    @NotNull private static final Lazy all$delegate;
    @NotNull private static final Lazy LOGO$delegate;
    @NotNull private static final String ICONS = "icons";
    @NotNull private static final Lazy GS_MEDIUM$delegate;
    @NotNull private static final Lazy ICON$delegate;
    @NotNull private static final Lazy ICON2$delegate;
    @NotNull private static final String BRANDING = "branding";
    @NotNull private static final Lazy GS_SEMI$delegate;
    @NotNull public static final String GS = "google_sans";
    @NotNull public static final FontRegistry INSTANCE;
    @NotNull private static final Lazy GS_REGULAR$delegate;

    @NotNull
    public final List<MsdfFont> getAll() {
        Lazy var1 = all$delegate;
        return (List<MsdfFont>) var1.getValue();
    }

    @NotNull
    public final MsdfFont getICON2() {
        Lazy var1 = ICON2$delegate;
        return (MsdfFont) var1.getValue();
    }

    private FontRegistry() {}

    private static final MsdfFont GS_SEMI_delegate$lambda$0() {
        return INSTANCE.get("google_sans", "google_sans_semi");
    }

    private static final MsdfFont ICON2_delegate$lambda$0() {
        return INSTANCE.get("icons", "icon2");
    }

    private static final List all_delegate$lambda$0() {
        MsdfFont[] var0 =
                new MsdfFont[] {
                    INSTANCE.getGS_SEMI(),
                    INSTANCE.getGS_MEDIUM(),
                    INSTANCE.getGS_REGULAR(),
                    INSTANCE.getICON(),
                    INSTANCE.getICON2(),
                    INSTANCE.getLOGO()
                };
        return CollectionsKt.listOf(var0);
    }

    private final MsdfFont get(String var1, String var2) {
        return new FontBuilder().find(var1 + "/" + var2).build();
    }

    private static final MsdfFont LOGO_delegate$lambda$0() {
        return INSTANCE.get("branding", "logo");
    }

    @NotNull
    public final MsdfFont getGS_SEMI() {
        Lazy var1 = GS_SEMI$delegate;
        return (MsdfFont) var1.getValue();
    }

    @NotNull
    public final MsdfFont getGS_MEDIUM() {
        Lazy var1 = GS_MEDIUM$delegate;
        return (MsdfFont) var1.getValue();
    }

    private static final MsdfFont ICON_delegate$lambda$0() {
        return INSTANCE.get("icons", "icon");
    }

    @NotNull
    public final MsdfFont getICON() {
        Lazy var1 = ICON$delegate;
        return (MsdfFont) var1.getValue();
    }

    @NotNull
    public final MsdfFont getLOGO() {
        Lazy var1 = LOGO$delegate;
        return (MsdfFont) var1.getValue();
    }

    private static final MsdfFont GS_REGULAR_delegate$lambda$0() {
        return INSTANCE.get("google_sans", "google_sans_regular");
    }

    private static final MsdfFont GS_MEDIUM_delegate$lambda$0() {
        return INSTANCE.get("google_sans", "google_sans_medium");
    }

    @NotNull
    public final MsdfFont getGS_REGULAR() {
        Lazy var1 = GS_REGULAR$delegate;
        return (MsdfFont) var1.getValue();
    }

    static {
        INSTANCE = new FontRegistry();
        GS_SEMI$delegate = LazyKt.lazy(FontRegistry::GS_SEMI_delegate$lambda$0);
        GS_MEDIUM$delegate = LazyKt.lazy(FontRegistry::GS_MEDIUM_delegate$lambda$0);
        GS_REGULAR$delegate = LazyKt.lazy(FontRegistry::GS_REGULAR_delegate$lambda$0);
        ICON$delegate = LazyKt.lazy(FontRegistry::ICON_delegate$lambda$0);
        ICON2$delegate = LazyKt.lazy(FontRegistry::ICON2_delegate$lambda$0);
        LOGO$delegate = LazyKt.lazy(FontRegistry::LOGO_delegate$lambda$0);
        all$delegate = LazyKt.lazy(FontRegistry::all_delegate$lambda$0);
    }
}
