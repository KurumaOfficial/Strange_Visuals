package dev.kuruma.features.client.nameprotect;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.text.NameProtectionService;
import net.minecraft.client.Minecraft;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible NameProtect feature.
 *
 * <p>Replaces the local player name (and, when enabled, friend names) in every rendered string
 * through the {@link NameProtectionService} consumed by the text-visit hook. Matching is
 * case-insensitive and respects word boundaries, so chat, tab list, nametags, scoreboard and HUD
 * text all show the configured replacement.</p>
 */
public final class NameProtectFeature implements Feature, NameProtectionService {
    /** Stable feature identifier. */
    public static final String ID = "nameprotect";

    private final NameProtectSettings settings;
    private final FriendService friends;
    private final String localName;
    private boolean active;

    /**
     * Creates the NameProtect feature using the current session name.
     *
     * @param friends friend lookup
     */
    public NameProtectFeature(FriendService friends) {
        this(friends, Minecraft.getInstance().getUser().getName());
    }

    NameProtectFeature(FriendService friends, String localName) {
        this.settings = new NameProtectSettings();
        this.friends = Objects.requireNonNull(friends, "friends");
        this.localName = Objects.requireNonNull(localName, "localName");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
    }

    @Override
    public String protect(String text) {
        if (!active || text == null || text.isEmpty()) {
            return text;
        }
        String replacement = settings.name();
        if (replacement.isEmpty()) {
            return text;
        }
        String protectedText = replaceName(text, localName, replacement);
        if (!settings.friends()) {
            return protectedText;
        }
        for (String friend : friends.friendNames()) {
            protectedText = replaceName(protectedText, friend, replacement);
        }
        return protectedText;
    }

    /**
     * Replaces whole-word, case-insensitive occurrences of a name.
     *
     * <p>Returns the original instance when no occurrence exists, so the hot text path allocates
     * only for actual replacements.</p>
     *
     * @param text        source text
     * @param target      protected name, may be empty
     * @param replacement replacement name
     * @return original or replaced text
     */
    static String replaceName(String text, String target, String replacement) {
        if (text == null || text.isEmpty() || target == null || target.isEmpty()
            || target.equalsIgnoreCase(replacement)) {
            return text;
        }
        int targetLength = target.length();
        int searchFrom = 0;
        int copiedUntil = 0;
        StringBuilder builder = null;
        while (searchFrom <= text.length() - targetLength) {
            int index = indexOfIgnoreCase(text, target, searchFrom);
            if (index < 0) {
                break;
            }
            int end = index + targetLength;
            boolean leftBoundary = index == 0 || !isWordCharacter(text.charAt(index - 1));
            boolean rightBoundary = end == text.length() || !isWordCharacter(text.charAt(end));
            if (leftBoundary && rightBoundary) {
                if (builder == null) {
                    builder = new StringBuilder(text.length() + replacement.length());
                }
                builder.append(text, copiedUntil, index).append(replacement);
                copiedUntil = end;
                searchFrom = end;
            } else {
                searchFrom = index + 1;
            }
        }
        if (builder == null) {
            return text;
        }
        builder.append(text, copiedUntil, text.length());
        return builder.toString();
    }

    private static int indexOfIgnoreCase(String text, String target, int from) {
        int last = text.length() - target.length();
        for (int index = from; index <= last; index++) {
            if (text.regionMatches(true, index, target, 0, target.length())) {
                return index;
            }
        }
        return -1;
    }

    private static boolean isWordCharacter(char character) {
        return Character.isLetterOrDigit(character) || character == '_';
    }
}
