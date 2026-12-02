package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.l */
/* loaded from: classes.dex */
public final class EnumC2913l {

    /* renamed from: o */
    public static final C0027a f10505o;

    /* renamed from: p */
    public static final EnumC2913l f10506p;

    /* renamed from: q */
    public static final EnumC2913l f10507q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2913l[] f10508r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f10509s;

    /* renamed from: m */
    public final String f10510m;

    /* renamed from: n */
    public final String f10511n;

    static {
        EnumC2913l enumC2913l = new EnumC2913l(0, "BOTTOM", "bottom", "Bottom");
        f10506p = enumC2913l;
        EnumC2913l enumC2913l2 = new EnumC2913l(1, "TOP", "top", "Top");
        f10507q = enumC2913l2;
        EnumC2913l[] enumC2913lArr = {enumC2913l, enumC2913l2};
        f10508r = enumC2913lArr;
        f10509s = AbstractC12295c.m19540q(enumC2913lArr);
        f10505o = new C0027a(18);
    }

    public EnumC2913l(int i8, String str, String str2, String str3) {
        this.f10510m = str2;
        this.f10511n = str3;
    }

    public static EnumC2913l valueOf(String str) {
        return (EnumC2913l) Enum.valueOf(EnumC2913l.class, str);
    }

    public static EnumC2913l[] values() {
        return (EnumC2913l[]) f10508r.clone();
    }
}
