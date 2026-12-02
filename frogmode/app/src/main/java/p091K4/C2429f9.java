package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: K4.f9 */
/* loaded from: classes3.dex */
public final class C2429f9 {
    public static final C2415e9 Companion = new C2415e9();

    /* renamed from: a */
    public final int f8792a;

    /* renamed from: b */
    public final String f8793b;

    /* renamed from: c */
    public final String f8794c;

    /* renamed from: d */
    public final String f8795d;

    /* renamed from: e */
    public final C2708z8 f8796e;

    public /* synthetic */ C2429f9(int i8, int i9, String str, String str2, String str3, C2708z8 c2708z8) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C2401d9.INSTANCE.getDescriptor());
            throw null;
        }
        this.f8792a = i9;
        this.f8793b = str;
        if ((i8 & 4) == 0) {
            this.f8794c = null;
        } else {
            this.f8794c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f8795d = null;
        } else {
            this.f8795d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f8796e = null;
        } else {
            this.f8796e = c2708z8;
        }
    }

    /* renamed from: a */
    public final C2708z8 m4616a() {
        return this.f8796e;
    }

    /* renamed from: b */
    public final int m4617b() {
        return this.f8792a;
    }

    /* renamed from: c */
    public final String m4618c() {
        return this.f8795d;
    }

    /* renamed from: d */
    public final String m4619d() {
        return this.f8793b;
    }

    /* renamed from: e */
    public final String m4620e() {
        return this.f8794c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2429f9)) {
            return false;
        }
        C2429f9 c2429f9 = (C2429f9) obj;
        return this.f8792a == c2429f9.f8792a && AbstractC5444k.m9023c(this.f8793b, c2429f9.f8793b) && AbstractC5444k.m9023c(this.f8794c, c2429f9.f8794c) && AbstractC5444k.m9023c(this.f8795d, c2429f9.f8795d) && AbstractC5444k.m9023c(this.f8796e, c2429f9.f8796e);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f8792a * 31, 31, this.f8793b);
        String str = this.f8794c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8795d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C2708z8 c2708z8 = this.f8796e;
        return hashCode2 + (c2708z8 != null ? c2708z8.hashCode() : 0);
    }

    public final String toString() {
        return "MalUser(id=" + this.f8792a + ", name=" + this.f8793b + ", picture=" + this.f8794c + ", joinedAt=" + this.f8795d + ", animeStatistics=" + this.f8796e + ")";
    }
}
