package com.anilili.data.model;

import p119N6.InterfaceC3207a;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Category {
    private static final /* synthetic */ InterfaceC3207a $ENTRIES;
    private static final /* synthetic */ Category[] $VALUES;
    public static final Companion Companion;
    private final String api;
    public static final Category SUB = new Category("SUB", 0, "sub");
    public static final Category DUB = new Category("DUB", 1, "dub");

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }

        public final Category from(String str) {
            AbstractC5444k.m9028h(str, "api");
            return str.equalsIgnoreCase("dub") ? Category.DUB : Category.SUB;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ Category[] $values() {
        return new Category[]{SUB, DUB};
    }

    static {
        Category[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC12295c.m19540q($values);
        Companion = new Companion(null);
    }

    private Category(String str, int i8, String str2) {
        this.api = str2;
    }

    public static InterfaceC3207a getEntries() {
        return $ENTRIES;
    }

    public static Category valueOf(String str) {
        return (Category) Enum.valueOf(Category.class, str);
    }

    public static Category[] values() {
        return (Category[]) $VALUES.clone();
    }

    public final String getApi() {
        return this.api;
    }
}
