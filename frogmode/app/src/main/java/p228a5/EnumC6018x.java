package p228a5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a5.x */
/* loaded from: classes3.dex */
public final class EnumC6018x {

    /* renamed from: o */
    public static final EnumC6018x f23933o;

    /* renamed from: p */
    public static final EnumC6018x f23934p;

    /* renamed from: q */
    public static final EnumC6018x f23935q;

    /* renamed from: r */
    public static final EnumC6018x f23936r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC6018x[] f23937s;

    /* renamed from: m */
    public final String f23938m;

    /* renamed from: n */
    public final String f23939n;

    static {
        EnumC6018x enumC6018x = new EnumC6018x(0, "TIMEOUT", "The login page is taking too long to open.", "Check your connection, then try again.");
        f23933o = enumC6018x;
        EnumC6018x enumC6018x2 = new EnumC6018x(1, "NETWORK", "Couldn't open the login page.", "Check your connection, private DNS, or VPN, then try again.");
        f23934p = enumC6018x2;
        EnumC6018x enumC6018x3 = new EnumC6018x(2, "HTTP", "The login service returned an error.", "The service may be temporarily unavailable. Try again shortly.");
        f23935q = enumC6018x3;
        EnumC6018x enumC6018x4 = new EnumC6018x(3, "WEBVIEW_UNAVAILABLE", "Secure login isn't available on this device.", "Install or enable Android System WebView, then restart Frog Anime and try again.");
        f23936r = enumC6018x4;
        EnumC6018x[] enumC6018xArr = {enumC6018x, enumC6018x2, enumC6018x3, enumC6018x4};
        f23937s = enumC6018xArr;
        AbstractC12295c.m19540q(enumC6018xArr);
    }

    public EnumC6018x(int i8, String str, String str2, String str3) {
        this.f23938m = str2;
        this.f23939n = str3;
    }

    public static EnumC6018x valueOf(String str) {
        return (EnumC6018x) Enum.valueOf(EnumC6018x.class, str);
    }

    public static EnumC6018x[] values() {
        return (EnumC6018x[]) f23937s.clone();
    }
}
