package p228a5;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a5.u */
/* loaded from: classes3.dex */
public final class EnumC6012u {

    /* renamed from: o */
    public static final EnumC6012u f23893o;

    /* renamed from: p */
    public static final EnumC6012u f23894p;

    /* renamed from: q */
    public static final EnumC6012u f23895q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC6012u[] f23896r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f23897s;

    /* renamed from: m */
    public final String f23898m;

    /* renamed from: n */
    public final String f23899n;

    static {
        EnumC6012u enumC6012u = new EnumC6012u(0, "WATCHLIST", "My watchlist", "Watchlist");
        f23893o = enumC6012u;
        EnumC6012u enumC6012u2 = new EnumC6012u(1, "WATCHING", "Watching", "Watching");
        f23894p = enumC6012u2;
        EnumC6012u enumC6012u3 = new EnumC6012u(2, "REWATCHING", "Re-watching", "Re-watching");
        EnumC6012u enumC6012u4 = new EnumC6012u(3, "PAUSED", "Paused", "Paused");
        EnumC6012u enumC6012u5 = new EnumC6012u(4, "COMPLETED", "Completed", "Completed");
        f23895q = enumC6012u5;
        EnumC6012u[] enumC6012uArr = {enumC6012u, enumC6012u2, enumC6012u3, enumC6012u4, enumC6012u5, new EnumC6012u(5, "DROPPED", "Dropped", "Dropped")};
        f23896r = enumC6012uArr;
        f23897s = AbstractC12295c.m19540q(enumC6012uArr);
    }

    public EnumC6012u(int i8, String str, String str2, String str3) {
        this.f23898m = str2;
        this.f23899n = str3;
    }

    public static EnumC6012u valueOf(String str) {
        return (EnumC6012u) Enum.valueOf(EnumC6012u.class, str);
    }

    public static EnumC6012u[] values() {
        return (EnumC6012u[]) f23896r.clone();
    }
}
