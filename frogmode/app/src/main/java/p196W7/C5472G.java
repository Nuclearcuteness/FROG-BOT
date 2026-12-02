package p196W7;

import p304j$.util.Objects;

/* renamed from: W7.G */
/* loaded from: classes3.dex */
public final class C5472G implements Cloneable {

    /* renamed from: m */
    public final String f22191m;

    /* renamed from: n */
    public String f22192n;

    /* renamed from: o */
    public final String f22193o;

    /* renamed from: p */
    public int f22194p = 0;

    public C5472G(String str, String str2, String str3) {
        this.f22192n = str;
        this.f22193o = str2;
        this.f22191m = str3;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5472G clone() {
        try {
            return (C5472G) super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* renamed from: b */
    public final String m9047b() {
        return this.f22192n;
    }

    /* renamed from: c */
    public final boolean m9048c(int i8) {
        return (i8 & this.f22194p) != 0;
    }

    /* renamed from: d */
    public final boolean m9049d() {
        return (this.f22194p & 4) != 0;
    }

    /* renamed from: e */
    public final boolean m9050e() {
        return (this.f22194p & 2) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5472G)) {
            return false;
        }
        C5472G c5472g = (C5472G) obj;
        return Objects.equals(this.f22192n, c5472g.f22192n) && Objects.equals(this.f22191m, c5472g.f22191m) && Objects.equals(this.f22193o, c5472g.f22193o) && this.f22194p == c5472g.f22194p;
    }

    /* renamed from: f */
    public final boolean m9051f() {
        return (this.f22194p & 1) != 0;
    }

    /* renamed from: g */
    public final boolean m9052g() {
        int i8 = this.f22194p;
        return ((i8 & 16) == 0 && (i8 & 2) == 0) ? false : true;
    }

    /* renamed from: h */
    public final String m9053h() {
        return this.f22191m;
    }

    public final int hashCode() {
        return Objects.hash(this.f22192n, this.f22191m);
    }

    /* renamed from: i */
    public final String m9054i() {
        return this.f22193o;
    }

    /* renamed from: j */
    public final boolean m9055j() {
        return (this.f22194p & 64) != 0;
    }

    /* renamed from: k */
    public final void m9056k(int i8) {
        this.f22194p = i8 | this.f22194p | 1;
    }

    /* renamed from: l */
    public final EnumC5549m1 m9057l() {
        if (m9048c(128)) {
            return EnumC5549m1.f22345o;
        }
        if (m9048c(256)) {
            return EnumC5549m1.f22349q;
        }
        return null;
    }

    public final String toString() {
        return this.f22192n;
    }
}
