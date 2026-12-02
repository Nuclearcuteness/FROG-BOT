package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.i2 */
/* loaded from: classes3.dex */
public final class EnumC2904i2 {

    /* renamed from: r */
    public static final /* synthetic */ EnumC2904i2[] f10456r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f10457s;

    /* renamed from: m */
    public final String f10458m;

    /* renamed from: n */
    public final EnumC2896g2 f10459n;

    /* renamed from: o */
    public final EnumC2892f2 f10460o;

    /* renamed from: p */
    public final EnumC2908j2 f10461p;

    /* renamed from: q */
    public final EnumC2900h2 f10462q;

    static {
        EnumC2896g2 enumC2896g2 = EnumC2896g2.f10422q;
        EnumC2892f2 enumC2892f2 = EnumC2892f2.f10395q;
        EnumC2908j2 enumC2908j2 = EnumC2908j2.f10477q;
        EnumC2904i2 enumC2904i2 = new EnumC2904i2("FROGMODE", 0, "FrogMode", enumC2896g2, enumC2892f2, enumC2908j2);
        EnumC2892f2 enumC2892f22 = EnumC2892f2.f10396r;
        EnumC2904i2 enumC2904i22 = new EnumC2904i2("MIDNIGHT", 1, "Midnight", enumC2896g2, enumC2892f22, enumC2908j2);
        EnumC2904i2 enumC2904i23 = new EnumC2904i2("CRIMSON_NIGHT", 2, "Crimson Night", enumC2896g2, EnumC2892f2.f10401w, enumC2908j2);
        EnumC2892f2 enumC2892f23 = EnumC2892f2.f10400v;
        EnumC2908j2 enumC2908j22 = EnumC2908j2.f10480t;
        EnumC2904i2 enumC2904i24 = new EnumC2904i2("TOXIC", 3, "Toxic", enumC2896g2, enumC2892f23, enumC2908j22);
        EnumC2904i2 enumC2904i25 = new EnumC2904i2("ROYAL", 4, "Royal", enumC2896g2, EnumC2892f2.f10399u, enumC2908j2);
        EnumC2904i2 enumC2904i26 = new EnumC2904i2("DEEP_SEA", 5, "Deep Sea", enumC2896g2, EnumC2892f2.f10402x, enumC2908j2);
        EnumC2904i2 enumC2904i27 = new EnumC2904i2("CYBER", 6, "Cyber", enumC2896g2, EnumC2892f2.f10403y, enumC2908j22);
        EnumC2896g2 enumC2896g22 = EnumC2896g2.f10423r;
        EnumC2892f2 enumC2892f24 = EnumC2892f2.f10404z;
        EnumC2908j2 enumC2908j23 = EnumC2908j2.f10478r;
        EnumC2904i2[] enumC2904i2Arr = {enumC2904i2, enumC2904i22, enumC2904i23, enumC2904i24, enumC2904i25, enumC2904i26, enumC2904i27, new EnumC2904i2("SAKURA", 7, "Sakura", enumC2896g22, enumC2892f24, enumC2908j23), new EnumC2904i2("EMBER", 8, "Ember", enumC2896g2, EnumC2892f2.f10389A, enumC2908j2), new EnumC2904i2("GILDED", 9, "Gilded", enumC2896g2, EnumC2892f2.f10390B, EnumC2908j2.f10479s), new EnumC2904i2("FOREST", 10, "Forest", enumC2896g22, EnumC2892f2.f10391C, enumC2908j23), new EnumC2904i2("HIGH_CONTRAST", 11, "High contrast", enumC2896g2, enumC2892f22, enumC2908j2, EnumC2900h2.f10437s)};
        f10456r = enumC2904i2Arr;
        f10457s = AbstractC12295c.m19540q(enumC2904i2Arr);
    }

    public EnumC2904i2(String str, int i8, String str2, EnumC2896g2 enumC2896g2, EnumC2892f2 enumC2892f2, EnumC2908j2 enumC2908j2, EnumC2900h2 enumC2900h2) {
        this.f10458m = str2;
        this.f10459n = enumC2896g2;
        this.f10460o = enumC2892f2;
        this.f10461p = enumC2908j2;
        this.f10462q = enumC2900h2;
    }

    public static EnumC2904i2 valueOf(String str) {
        return (EnumC2904i2) Enum.valueOf(EnumC2904i2.class, str);
    }

    public static EnumC2904i2[] values() {
        return (EnumC2904i2[]) f10456r.clone();
    }

    public /* synthetic */ EnumC2904i2(String str, int i8, String str2, EnumC2896g2 enumC2896g2, EnumC2892f2 enumC2892f2, EnumC2908j2 enumC2908j2) {
        this(str, i8, str2, enumC2896g2, enumC2892f2, enumC2908j2, EnumC2900h2.f10436r);
    }
}
