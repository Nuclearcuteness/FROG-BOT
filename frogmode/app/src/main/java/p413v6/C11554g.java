package p413v6;

import p013B4.C0340b;
import p195W6.AbstractC5444k;
import p439y6.AbstractC12273a;
import p439y6.EnumC12276d;

/* renamed from: v6.g */
/* loaded from: classes.dex */
public final class C11554g {
    /* renamed from: c */
    public static C11549b m18825c(AbstractC12273a abstractC12273a) {
        AbstractC5444k.m9028h(abstractC12273a, "scheme");
        return abstractC12273a.f51854c ? new C11549b("surface_bright", new C11551d(6), new C11551d(7), true, null, null, null) : new C11549b("surface_dim", new C11552e(2), new C11552e(3), true, null, null, null);
    }

    /* renamed from: d */
    public static C11549b m18826d() {
        return new C11549b("inverse_surface", new C11553f(4), new C11553f(5), false, null, null, null);
    }

    /* renamed from: a */
    public final C11549b m18827a() {
        return new C11549b("error", new C11553f(0), new C11553f(1), true, new C11550c(this, 26), new C11548a(3.0d, 4.5d, 7.0d, 7.0d), new C11550c(this, 27));
    }

    /* renamed from: b */
    public final C11549b m18828b() {
        return new C11549b("error_container", new C11551d(19), new C11551d(20), true, new C11550c(this, 11), new C11548a(1.0d, 1.0d, 3.0d, 4.5d), new C11550c(this, 13));
    }

    /* renamed from: e */
    public final boolean m18829e(AbstractC12273a abstractC12273a) {
        EnumC12276d enumC12276d = abstractC12273a.f51853b;
        return enumC12276d == EnumC12276d.f51869q || enumC12276d == EnumC12276d.f51870r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11554g)) {
            return false;
        }
        ((C11554g) obj).getClass();
        return true;
    }

    /* renamed from: f */
    public final C11549b m18830f() {
        return new C11549b("primary", new C0340b(27), new C0340b(28), true, new C11550c(this, 2), new C11548a(3.0d, 4.5d, 7.0d, 7.0d), new C11550c(this, 3));
    }

    /* renamed from: g */
    public final C11549b m18831g() {
        return new C11549b("primary_container", new C11551d(23), new C11550c(this, 16), true, new C11550c(this, 17), new C11548a(1.0d, 1.0d, 3.0d, 4.5d), new C11550c(this, 18));
    }

    /* renamed from: h */
    public final C11549b m18832h() {
        return new C11549b("secondary", new C11553f(11), new C0340b(26), true, new C11550c(this, 0), new C11548a(3.0d, 4.5d, 7.0d, 7.0d), new C11550c(this, 1));
    }

    public final int hashCode() {
        return 1237;
    }

    /* renamed from: i */
    public final C11549b m18833i() {
        return new C11549b("secondary_container", new C11551d(25), new C11550c(this, 21), true, new C11550c(this, 22), new C11548a(1.0d, 1.0d, 3.0d, 4.5d), new C11550c(this, 23));
    }

    /* renamed from: j */
    public final C11549b m18834j() {
        return new C11549b("tertiary", new C11551d(21), new C11551d(22), true, new C11550c(this, 14), new C11548a(3.0d, 4.5d, 7.0d, 7.0d), new C11550c(this, 15));
    }

    /* renamed from: k */
    public final C11549b m18835k() {
        return new C11549b("tertiary_container", new C11551d(8), new C11550c(this, 7), true, new C11550c(this, 8), new C11548a(1.0d, 1.0d, 3.0d, 4.5d), new C11550c(this, 9));
    }

    public final String toString() {
        return "MaterialDynamicColors(isExtendedFidelity=false)";
    }
}
