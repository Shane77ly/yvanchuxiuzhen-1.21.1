package net.yvanchuxiuzhen.system.xiulian.api;

import com.mojang.serialization.Codec;

/**
 * 丹田中已开启的体质、金丹或元婴条目（对应编号 {@code tizhiopen_001}–{@code tizhiopen_999}）。
 */
public record ConstitutionEntry(int id) implements Comparable<ConstitutionEntry> {
    public static final Codec<ConstitutionEntry> CODEC = Codec.INT.xmap(ConstitutionEntry::new, ConstitutionEntry::id);

    public String flagName() {
        return flagName(id);
    }

    public String nameKey() {
        return nameKey(id);
    }

    public String descriptionKey() {
        return "tizhi.shuoming." + flagName();
    }

    @Override
    public int compareTo(ConstitutionEntry other) {
        return Integer.compare(this.id, other.id);
    }

    public static String flagName(int id) {
        return "tizhiopen_%03d".formatted(id);
    }

    public static String nameKey(int id) {
        return "tizhi." + flagName(id);
    }

    public static int parseId(String raw) {
        if (raw == null || raw.isBlank()) {
            return -1;
        }
        String digits = raw.startsWith("tizhiopen_") ? raw.substring("tizhiopen_".length()) : raw;
        try {
            int parsed = Integer.parseInt(digits);
            return parsed > 0 ? parsed : -1;
        } catch (NumberFormatException ignored) {
            return -1;
        }
    }
}
