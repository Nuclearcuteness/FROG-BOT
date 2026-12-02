package p117N4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: N4.g */
/* loaded from: classes3.dex */
public final class EnumC3176g {

    /* renamed from: A */
    public static final EnumC3176g f11467A;

    /* renamed from: B */
    public static final /* synthetic */ EnumC3176g[] f11468B;

    /* renamed from: o */
    public static final EnumC3176g f11469o;

    /* renamed from: p */
    public static final EnumC3176g f11470p;

    /* renamed from: q */
    public static final EnumC3176g f11471q;

    /* renamed from: r */
    public static final EnumC3176g f11472r;

    /* renamed from: s */
    public static final EnumC3176g f11473s;

    /* renamed from: t */
    public static final EnumC3176g f11474t;

    /* renamed from: u */
    public static final EnumC3176g f11475u;

    /* renamed from: v */
    public static final EnumC3176g f11476v;

    /* renamed from: w */
    public static final EnumC3176g f11477w;

    /* renamed from: x */
    public static final EnumC3176g f11478x;

    /* renamed from: y */
    public static final EnumC3176g f11479y;

    /* renamed from: z */
    public static final EnumC3176g f11480z;

    /* renamed from: m */
    public final String f11481m;

    /* renamed from: n */
    public final String f11482n;

    static {
        EnumC3176g enumC3176g = new EnumC3176g(0, "NETWORK", "NET", "Network");
        f11469o = enumC3176g;
        EnumC3176g enumC3176g2 = new EnumC3176g(1, "SOURCE", "SRC", "Sources");
        f11470p = enumC3176g2;
        EnumC3176g enumC3176g3 = new EnumC3176g(2, "PLAYBACK", "PLAY", "Playback");
        f11471q = enumC3176g3;
        EnumC3176g enumC3176g4 = new EnumC3176g(3, "SUBTITLE", "SUB", "Subtitles");
        f11472r = enumC3176g4;
        EnumC3176g enumC3176g5 = new EnumC3176g(4, "DOWNLOAD", "DL", "Downloads");
        f11473s = enumC3176g5;
        EnumC3176g enumC3176g6 = new EnumC3176g(5, "EXPORT", "EXP", "Saving to device");
        f11474t = enumC3176g6;
        EnumC3176g enumC3176g7 = new EnumC3176g(6, "ACCOUNT", "ACC", "Accounts");
        f11475u = enumC3176g7;
        EnumC3176g enumC3176g8 = new EnumC3176g(7, "BACKUP", "BAK", "Backup");
        f11476v = enumC3176g8;
        EnumC3176g enumC3176g9 = new EnumC3176g(8, "PAIRING", "PAIR", "TV pairing");
        f11477w = enumC3176g9;
        EnumC3176g enumC3176g10 = new EnumC3176g(9, "UPDATE", "UPD", "Updates");
        f11478x = enumC3176g10;
        EnumC3176g enumC3176g11 = new EnumC3176g(10, "DIAGNOSTICS", "DIAG", "Diagnostics");
        f11479y = enumC3176g11;
        EnumC3176g enumC3176g12 = new EnumC3176g(11, "LINK", "DLINK", "Links");
        f11480z = enumC3176g12;
        EnumC3176g enumC3176g13 = new EnumC3176g(12, "APP", "APP", "App");
        f11467A = enumC3176g13;
        EnumC3176g[] enumC3176gArr = {enumC3176g, enumC3176g2, enumC3176g3, enumC3176g4, enumC3176g5, enumC3176g6, enumC3176g7, enumC3176g8, enumC3176g9, enumC3176g10, enumC3176g11, enumC3176g12, enumC3176g13};
        f11468B = enumC3176gArr;
        AbstractC12295c.m19540q(enumC3176gArr);
    }

    public EnumC3176g(int i8, String str, String str2, String str3) {
        this.f11481m = str2;
        this.f11482n = str3;
    }

    public static EnumC3176g valueOf(String str) {
        return (EnumC3176g) Enum.valueOf(EnumC3176g.class, str);
    }

    public static EnumC3176g[] values() {
        return (EnumC3176g[]) f11468B.clone();
    }
}
