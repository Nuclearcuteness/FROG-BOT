package p031D4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: D4.M */
/* loaded from: classes3.dex */
public final class EnumC0599M {

    /* renamed from: n */
    public static final EnumC0599M f2144n;

    /* renamed from: o */
    public static final EnumC0599M f2145o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC0599M[] f2146p;

    /* renamed from: m */
    public final String f2147m;

    static {
        EnumC0599M enumC0599M = new EnumC0599M("BROWSER", 0, "discord-1545324837306634250:/authorize/callback");
        f2144n = enumC0599M;
        EnumC0599M enumC0599M2 = new EnumC0599M("LOOPBACK", 1, "http://127.0.0.1/discord/callback");
        f2145o = enumC0599M2;
        EnumC0599M[] enumC0599MArr = {enumC0599M, enumC0599M2};
        f2146p = enumC0599MArr;
        AbstractC12295c.m19540q(enumC0599MArr);
    }

    public EnumC0599M(String str, int i8, String str2) {
        this.f2147m = str2;
    }

    public static EnumC0599M valueOf(String str) {
        return (EnumC0599M) Enum.valueOf(EnumC0599M.class, str);
    }

    public static EnumC0599M[] values() {
        return (EnumC0599M[]) f2146p.clone();
    }

    /* renamed from: a */
    public final String m1454a() {
        return this.f2147m;
    }
}
