package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.t */
/* loaded from: classes.dex */
public final class EnumC2938t {

    /* renamed from: n */
    public static final C0027a f10612n;

    /* renamed from: o */
    public static final EnumC2938t f10613o;

    /* renamed from: p */
    public static final EnumC2938t f10614p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC2938t[] f10615q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f10616r;

    /* renamed from: m */
    public final String f10617m;

    static {
        EnumC2938t enumC2938t = new EnumC2938t("LIST", 0, "list");
        f10613o = enumC2938t;
        EnumC2938t enumC2938t2 = new EnumC2938t("GRID", 1, "grid");
        f10614p = enumC2938t2;
        EnumC2938t[] enumC2938tArr = {enumC2938t, enumC2938t2};
        f10615q = enumC2938tArr;
        f10616r = AbstractC12295c.m19540q(enumC2938tArr);
        f10612n = new C0027a(25);
    }

    public EnumC2938t(String str, int i8, String str2) {
        this.f10617m = str2;
    }

    public static EnumC2938t valueOf(String str) {
        return (EnumC2938t) Enum.valueOf(EnumC2938t.class, str);
    }

    public static EnumC2938t[] values() {
        return (EnumC2938t[]) f10615q.clone();
    }
}
