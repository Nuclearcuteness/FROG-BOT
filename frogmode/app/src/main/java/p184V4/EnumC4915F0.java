package p184V4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: V4.F0 */
/* loaded from: classes.dex */
public final class EnumC4915F0 {

    /* renamed from: m */
    public static final EnumC4915F0 f19690m;

    /* renamed from: n */
    public static final EnumC4915F0 f19691n;

    /* renamed from: o */
    public static final EnumC4915F0 f19692o;

    /* renamed from: p */
    public static final EnumC4915F0 f19693p;

    /* renamed from: q */
    public static final EnumC4915F0 f19694q;

    /* renamed from: r */
    public static final EnumC4915F0 f19695r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC4915F0[] f19696s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f19697t;

    static {
        EnumC4915F0 enumC4915F0 = new EnumC4915F0("NEWEST", 0);
        f19690m = enumC4915F0;
        EnumC4915F0 enumC4915F02 = new EnumC4915F0("POPULAR", 1);
        f19691n = enumC4915F02;
        EnumC4915F0 enumC4915F03 = new EnumC4915F0("TRENDING", 2);
        f19692o = enumC4915F03;
        EnumC4915F0 enumC4915F04 = new EnumC4915F0("TOP_RATED", 3);
        f19693p = enumC4915F04;
        EnumC4915F0 enumC4915F05 = new EnumC4915F0("MOVIES", 4);
        f19694q = enumC4915F05;
        EnumC4915F0 enumC4915F06 = new EnumC4915F0("UPCOMING", 5);
        f19695r = enumC4915F06;
        EnumC4915F0[] enumC4915F0Arr = {enumC4915F0, enumC4915F02, enumC4915F03, enumC4915F04, enumC4915F05, enumC4915F06};
        f19696s = enumC4915F0Arr;
        f19697t = AbstractC12295c.m19540q(enumC4915F0Arr);
    }

    public static EnumC4915F0 valueOf(String str) {
        return (EnumC4915F0) Enum.valueOf(EnumC4915F0.class, str);
    }

    public static EnumC4915F0[] values() {
        return (EnumC4915F0[]) f19696s.clone();
    }
}
