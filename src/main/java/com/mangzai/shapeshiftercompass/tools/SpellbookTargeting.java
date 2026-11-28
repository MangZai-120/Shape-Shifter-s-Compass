package com.mangzai.shapeshiftercompass.tools;

/** Explicit locations never fall back to another book. Generic requests prefer the equipped book. */
public final class SpellbookTargeting {
    private SpellbookTargeting() {}
    public static String resolve(String requested, boolean held, boolean equipped) {
        if (requested.equals("auto")) {
            if (equipped) return "equipped";
            if (held) return "held";
            throw new IllegalArgumentException("你手上和饰品槽里都没有月尘魔法书。先把想加经验的那本拿在手里，或者戴上它。");
        }
        if (requested.equals("equipped") && equipped) return "equipped";
        if (requested.equals("held") && held) return "held";
        if (requested.equals("equipped")) throw new IllegalArgumentException("你现在没戴月尘魔法书。" + (held ? "手里那本我没动。想给它加经验的话，跟我说「给手里的书加经验」就行。" : "先把书戴到饰品槽里吧。"));
        if (requested.equals("held")) throw new IllegalArgumentException("你手上没拿月尘魔法书。" + (equipped ? "饰品槽里那本我没动。要加的是那本的话，可以说「给戴着的书加经验」。" : "先在快捷栏选中它，或者把它拿到副手。"));
        throw new IllegalArgumentException("target只能是auto、equipped或held。");
    }
}
