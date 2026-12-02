package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.z */
/* loaded from: classes.dex */
public final class EnumC2956z {

    /* renamed from: o */
    public static final C0027a f10680o;

    /* renamed from: p */
    public static final EnumC2956z f10681p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC2956z[] f10682q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f10683r;

    /* renamed from: m */
    public final String f10684m;

    /* renamed from: n */
    public final String f10685n;

    static {
        EnumC2956z enumC2956z = new EnumC2956z(0, "FIT", "fit", "Fit");
        f10681p = enumC2956z;
        EnumC2956z[] enumC2956zArr = {enumC2956z, new EnumC2956z(1, "CROP", "crop", "Crop"), new EnumC2956z(2, "FILL", "fill", "Fill")};
        f10682q = enumC2956zArr;
        f10683r = AbstractC12295c.m19540q(enumC2956zArr);
        f10680o = new C0027a(29);
    }

    public EnumC2956z(int i8, String str, String str2, String str3) {
        this.f10684m = str2;
        this.f10685n = str3;
    }

    /* renamed from: a */
    public static C3208b m5232a() {
        return f10683r;
    }

    public static EnumC2956z valueOf(String str) {
        return (EnumC2956z) Enum.valueOf(EnumC2956z.class, str);
    }

    public static EnumC2956z[] values() {
        return (EnumC2956z[]) f10682q.clone();
    }
}
