package p117N4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: N4.f */
/* loaded from: classes3.dex */
public final class EnumC3175f {

    /* renamed from: n */
    public static final EnumC3175f f11457n;

    /* renamed from: o */
    public static final EnumC3175f f11458o;

    /* renamed from: p */
    public static final EnumC3175f f11459p;

    /* renamed from: q */
    public static final EnumC3175f f11460q;

    /* renamed from: r */
    public static final EnumC3175f f11461r;

    /* renamed from: s */
    public static final EnumC3175f f11462s;

    /* renamed from: t */
    public static final EnumC3175f f11463t;

    /* renamed from: u */
    public static final EnumC3175f f11464u;

    /* renamed from: v */
    public static final /* synthetic */ EnumC3175f[] f11465v;

    /* renamed from: m */
    public final String f11466m;

    static {
        EnumC3175f enumC3175f = new EnumC3175f("RETRY", 0, "Try again");
        f11457n = enumC3175f;
        EnumC3175f enumC3175f2 = new EnumC3175f("RETRY_EXPORT", 1, "Save again");
        f11458o = enumC3175f2;
        EnumC3175f enumC3175f3 = new EnumC3175f("FREE_SPACE", 2, "Free up space");
        f11459p = enumC3175f3;
        EnumC3175f enumC3175f4 = new EnumC3175f("CHANGE_SERVER", 3, "Try another server");
        f11460q = enumC3175f4;
        EnumC3175f enumC3175f5 = new EnumC3175f("SIGN_IN", 4, "Sign in");
        f11461r = enumC3175f5;
        EnumC3175f enumC3175f6 = new EnumC3175f("OPEN_SETTINGS", 5, "Open settings");
        f11462s = enumC3175f6;
        EnumC3175f enumC3175f7 = new EnumC3175f("CHOOSE_FILE", 6, "Choose a file");
        f11463t = enumC3175f7;
        EnumC3175f enumC3175f8 = new EnumC3175f("SEND_DIAGNOSTICS", 7, "Send diagnostics");
        f11464u = enumC3175f8;
        EnumC3175f[] enumC3175fArr = {enumC3175f, enumC3175f2, enumC3175f3, enumC3175f4, enumC3175f5, enumC3175f6, enumC3175f7, enumC3175f8};
        f11465v = enumC3175fArr;
        AbstractC12295c.m19540q(enumC3175fArr);
    }

    public EnumC3175f(String str, int i8, String str2) {
        this.f11466m = str2;
    }

    public static EnumC3175f valueOf(String str) {
        return (EnumC3175f) Enum.valueOf(EnumC3175f.class, str);
    }

    public static EnumC3175f[] values() {
        return (EnumC3175f[]) f11465v.clone();
    }
}
