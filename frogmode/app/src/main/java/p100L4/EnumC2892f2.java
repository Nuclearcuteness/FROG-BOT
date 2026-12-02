package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.f2 */
/* loaded from: classes.dex */
public final class EnumC2892f2 {

    /* renamed from: A */
    public static final EnumC2892f2 f10389A;

    /* renamed from: B */
    public static final EnumC2892f2 f10390B;

    /* renamed from: C */
    public static final EnumC2892f2 f10391C;

    /* renamed from: D */
    public static final /* synthetic */ EnumC2892f2[] f10392D;

    /* renamed from: E */
    public static final /* synthetic */ C3208b f10393E;

    /* renamed from: p */
    public static final C2792A f10394p;

    /* renamed from: q */
    public static final EnumC2892f2 f10395q;

    /* renamed from: r */
    public static final EnumC2892f2 f10396r;

    /* renamed from: s */
    public static final EnumC2892f2 f10397s;

    /* renamed from: t */
    public static final EnumC2892f2 f10398t;

    /* renamed from: u */
    public static final EnumC2892f2 f10399u;

    /* renamed from: v */
    public static final EnumC2892f2 f10400v;

    /* renamed from: w */
    public static final EnumC2892f2 f10401w;

    /* renamed from: x */
    public static final EnumC2892f2 f10402x;

    /* renamed from: y */
    public static final EnumC2892f2 f10403y;

    /* renamed from: z */
    public static final EnumC2892f2 f10404z;

    /* renamed from: m */
    public final String f10405m;

    /* renamed from: n */
    public final String f10406n;

    /* renamed from: o */
    public final Long f10407o;

    static {
        EnumC2892f2 enumC2892f2 = new EnumC2892f2("FROGMODE", 0, "frogmode", "FrogMode green", 4283223415L);
        f10395q = enumC2892f2;
        EnumC2892f2 enumC2892f22 = new EnumC2892f2("MONOCHROME", 1, "monochrome", "Monochrome", null);
        f10396r = enumC2892f22;
        EnumC2892f2 enumC2892f23 = new EnumC2892f2("WALLPAPER", 2, "wallpaper", "From wallpaper", null);
        f10397s = enumC2892f23;
        EnumC2892f2 enumC2892f24 = new EnumC2892f2("CUSTOM", 3, "custom", "Custom", null);
        f10398t = enumC2892f24;
        EnumC2892f2 enumC2892f25 = new EnumC2892f2("PURPLE", 4, "purple", "Purple", 4287323382L);
        f10399u = enumC2892f25;
        EnumC2892f2 enumC2892f26 = new EnumC2892f2("NEON_GREEN", 5, "neon_green", "Neon green", 4281990932L);
        f10400v = enumC2892f26;
        EnumC2892f2 enumC2892f27 = new EnumC2892f2("BLOOD_RED", 6, "blood_red", "Blood red", 4291891243L);
        f10401w = enumC2892f27;
        EnumC2892f2 enumC2892f28 = new EnumC2892f2("OCEAN_BLUE", 7, "ocean_blue", "Ocean blue", 4282090230L);
        f10402x = enumC2892f28;
        EnumC2892f2 enumC2892f29 = new EnumC2892f2("CYAN", 8, "cyan", "Cyan", 4280472558L);
        f10403y = enumC2892f29;
        EnumC2892f2 enumC2892f210 = new EnumC2892f2("SAKURA_PINK", 9, "sakura_pink", "Sakura pink", 4294210230L);
        f10404z = enumC2892f210;
        EnumC2892f2 enumC2892f211 = new EnumC2892f2("SUNSET_ORANGE", 10, "sunset_orange", "Sunset orange", 4294538006L);
        f10389A = enumC2892f211;
        EnumC2892f2 enumC2892f212 = new EnumC2892f2("GOLD", 11, "gold", "Gold", 4294626325L);
        f10390B = enumC2892f212;
        EnumC2892f2 enumC2892f213 = new EnumC2892f2("EMERALD", 12, "emerald", "Emerald", 4279286145L);
        f10391C = enumC2892f213;
        EnumC2892f2[] enumC2892f2Arr = {enumC2892f2, enumC2892f22, enumC2892f23, enumC2892f24, enumC2892f25, enumC2892f26, enumC2892f27, enumC2892f28, enumC2892f29, enumC2892f210, enumC2892f211, enumC2892f212, enumC2892f213};
        f10392D = enumC2892f2Arr;
        f10393E = AbstractC12295c.m19540q(enumC2892f2Arr);
        f10394p = new C2792A(4);
    }

    public EnumC2892f2(String str, int i8, String str2, String str3, Long l8) {
        this.f10405m = str2;
        this.f10406n = str3;
        this.f10407o = l8;
    }

    /* renamed from: a */
    public static C3208b m5205a() {
        return f10393E;
    }

    public static EnumC2892f2 valueOf(String str) {
        return (EnumC2892f2) Enum.valueOf(EnumC2892f2.class, str);
    }

    public static EnumC2892f2[] values() {
        return (EnumC2892f2[]) f10392D.clone();
    }
}
