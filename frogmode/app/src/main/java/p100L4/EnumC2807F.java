package p100L4;

import p101L5.C2967i;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.F */
/* loaded from: classes3.dex */
public final class EnumC2807F {

    /* renamed from: n */
    public static final C2967i f9912n;

    /* renamed from: o */
    public static final EnumC2807F f9913o;

    /* renamed from: p */
    public static final EnumC2807F f9914p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC2807F[] f9915q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f9916r;

    /* renamed from: m */
    public final String f9917m;

    static {
        EnumC2807F enumC2807F = new EnumC2807F("LIST", 0, "list");
        f9913o = enumC2807F;
        EnumC2807F enumC2807F2 = new EnumC2807F("TITLES", 1, "titles");
        f9914p = enumC2807F2;
        EnumC2807F[] enumC2807FArr = {enumC2807F, enumC2807F2};
        f9915q = enumC2807FArr;
        f9916r = AbstractC12295c.m19540q(enumC2807FArr);
        f9912n = new C2967i(23);
    }

    public EnumC2807F(String str, int i8, String str2) {
        this.f9917m = str2;
    }

    public static EnumC2807F valueOf(String str) {
        return (EnumC2807F) Enum.valueOf(EnumC2807F.class, str);
    }

    public static EnumC2807F[] values() {
        return (EnumC2807F[]) f9915q.clone();
    }
}
