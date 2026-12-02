package p100L4;

import p101L5.C2967i;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.l2 */
/* loaded from: classes3.dex */
public final class EnumC2916l2 {

    /* renamed from: p */
    public static final C2967i f10516p;

    /* renamed from: q */
    public static final EnumC2916l2 f10517q;

    /* renamed from: r */
    public static final EnumC2916l2 f10518r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC2916l2[] f10519s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f10520t;

    /* renamed from: m */
    public final String f10521m;

    /* renamed from: n */
    public final String f10522n;

    /* renamed from: o */
    public final Long f10523o;

    static {
        EnumC2916l2 enumC2916l2 = new EnumC2916l2("AUTOMATIC", 0, "auto", "Automatic", null);
        f10517q = enumC2916l2;
        EnumC2916l2 enumC2916l22 = new EnumC2916l2("OFF", 1, "off", "Off", 0L);
        f10518r = enumC2916l22;
        EnumC2916l2[] enumC2916l2Arr = {enumC2916l2, enumC2916l22, new EnumC2916l2("MB_256", 2, "256", "256 MB", 268435456L), new EnumC2916l2("MB_512", 3, "512", "512 MB", 536870912L), new EnumC2916l2("GB_1", 4, "1024", "1 GB", 1073741824L), new EnumC2916l2("GB_2", 5, "2048", "2 GB", 2147483648L)};
        f10519s = enumC2916l2Arr;
        f10520t = AbstractC12295c.m19540q(enumC2916l2Arr);
        f10516p = new C2967i(25);
    }

    public EnumC2916l2(String str, int i8, String str2, String str3, Long l8) {
        this.f10521m = str2;
        this.f10522n = str3;
        this.f10523o = l8;
    }

    /* renamed from: a */
    public static C3208b m5213a() {
        return f10520t;
    }

    public static EnumC2916l2 valueOf(String str) {
        return (EnumC2916l2) Enum.valueOf(EnumC2916l2.class, str);
    }

    public static EnumC2916l2[] values() {
        return (EnumC2916l2[]) f10519s.clone();
    }
}
