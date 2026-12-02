package p091K4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: K4.ub */
/* loaded from: classes3.dex */
public final class EnumC2641ub {

    /* renamed from: m */
    public static final EnumC2641ub f9472m;

    /* renamed from: n */
    public static final EnumC2641ub f9473n;

    /* renamed from: o */
    public static final EnumC2641ub f9474o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC2641ub[] f9475p;

    static {
        EnumC2641ub enumC2641ub = new EnumC2641ub("ADD_PLANNED", 0);
        f9472m = enumC2641ub;
        EnumC2641ub enumC2641ub2 = new EnumC2641ub("REMOVE", 1);
        f9473n = enumC2641ub2;
        EnumC2641ub enumC2641ub3 = new EnumC2641ub("NONE", 2);
        f9474o = enumC2641ub3;
        EnumC2641ub[] enumC2641ubArr = {enumC2641ub, enumC2641ub2, enumC2641ub3};
        f9475p = enumC2641ubArr;
        AbstractC12295c.m19540q(enumC2641ubArr);
    }

    public static EnumC2641ub valueOf(String str) {
        return (EnumC2641ub) Enum.valueOf(EnumC2641ub.class, str);
    }

    public static EnumC2641ub[] values() {
        return (EnumC2641ub[]) f9475p.clone();
    }
}
