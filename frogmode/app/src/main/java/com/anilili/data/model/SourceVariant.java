package com.anilili.data.model;

import java.util.Locale;
import p119N6.InterfaceC3207a;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SourceVariant {
    private static final /* synthetic */ InterfaceC3207a $ENTRIES;
    private static final /* synthetic */ SourceVariant[] $VALUES;
    public static final Companion Companion;
    public static final SourceVariant DUB;
    public static final SourceVariant GENERIC_SUB;
    public static final SourceVariant HARD_SUB;
    public static final SourceVariant SOFT_SUB;
    private final String api;
    private final Category category;
    private final String label;
    private final String route;

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }

        public final SourceVariant defaultFor(Category category) {
            AbstractC5444k.m9028h(category, "category");
            return category == Category.DUB ? SourceVariant.DUB : SourceVariant.GENERIC_SUB;
        }

        public final SourceVariant fromRoute(String str) {
            AbstractC5444k.m9028h(str, "value");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            int hashCode = lowerCase.hashCode();
            if (hashCode != 99825) {
                if (hashCode != 3212504) {
                    if (hashCode == 3540205 && lowerCase.equals("ssub")) {
                        return SourceVariant.SOFT_SUB;
                    }
                } else if (lowerCase.equals("hsub")) {
                    return SourceVariant.HARD_SUB;
                }
            } else if (lowerCase.equals("dub")) {
                return SourceVariant.DUB;
            }
            return SourceVariant.GENERIC_SUB;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SourceVariant[] $values() {
        return new SourceVariant[]{GENERIC_SUB, HARD_SUB, SOFT_SUB, DUB};
    }

    static {
        Category category = Category.SUB;
        GENERIC_SUB = new SourceVariant("GENERIC_SUB", 0, "sub", "sub", category, "SUB");
        HARD_SUB = new SourceVariant("HARD_SUB", 1, "sub", "hsub", category, "H-SUB");
        SOFT_SUB = new SourceVariant("SOFT_SUB", 2, "ssub", "ssub", category, "S-SUB");
        DUB = new SourceVariant("DUB", 3, "dub", "dub", Category.DUB, "DUB");
        SourceVariant[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC12295c.m19540q($values);
        Companion = new Companion(null);
    }

    private SourceVariant(String str, int i8, String str2, String str3, Category category, String str4) {
        this.api = str2;
        this.route = str3;
        this.category = category;
        this.label = str4;
    }

    public static InterfaceC3207a getEntries() {
        return $ENTRIES;
    }

    public static SourceVariant valueOf(String str) {
        return (SourceVariant) Enum.valueOf(SourceVariant.class, str);
    }

    public static SourceVariant[] values() {
        return (SourceVariant[]) $VALUES.clone();
    }

    public final String getApi() {
        return this.api;
    }

    public final Category getCategory() {
        return this.category;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRoute() {
        return this.route;
    }

    public final boolean isExactSubtitleVariant() {
        return this == HARD_SUB || this == SOFT_SUB;
    }
}
