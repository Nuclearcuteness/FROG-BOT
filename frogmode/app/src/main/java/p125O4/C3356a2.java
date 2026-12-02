package p125O4;

import p050F6.AbstractC1130L;
import p195W6.AbstractC5444k;

/* renamed from: O4.a2 */
/* loaded from: classes3.dex */
public final class C3356a2 {

    /* renamed from: a */
    public final String f12094a;

    /* renamed from: b */
    public final C3374e0 f12095b;

    /* renamed from: c */
    public final C3395i1 f12096c;

    public C3356a2(String str, C3374e0 c3374e0, C3395i1 c3395i1) {
        AbstractC5444k.m9028h(str, "id");
        this.f12094a = str;
        this.f12095b = c3374e0;
        this.f12096c = c3395i1;
    }

    /* renamed from: a */
    public final String m5989a() {
        return this.f12094a;
    }

    /* renamed from: b */
    public final C3389h0 m5990b() {
        C3389h0 c3389h0;
        C3374e0 c3374e0 = this.f12095b;
        if (c3374e0 != null && (c3389h0 = c3374e0.f12177c) != null) {
            return c3389h0;
        }
        C3395i1 c3395i1 = this.f12096c;
        if (c3395i1 != null) {
            return c3395i1.f12273d;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* renamed from: c */
    public final long m5991c() {
        C3395i1 c3395i1 = this.f12096c;
        if (c3395i1 != null) {
            Long valueOf = Long.valueOf(c3395i1.f12274e);
            if (valueOf.longValue() <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                return valueOf.longValue();
            }
        }
        C3374e0 c3374e0 = this.f12095b;
        if (c3374e0 != null) {
            return c3374e0.f12180f;
        }
        return 0L;
    }

    /* renamed from: d */
    public final long m5992d() {
        C3374e0 c3374e0 = this.f12095b;
        long j8 = c3374e0 != null ? c3374e0.f12182h : 0L;
        C3395i1 c3395i1 = this.f12096c;
        return Math.max(j8, c3395i1 != null ? c3395i1.f12275f : 0L);
    }

    /* renamed from: e */
    public final boolean m5993e() {
        C3374e0 c3374e0 = this.f12095b;
        return c3374e0 != null && AbstractC1130L.m2244W(EnumC3399j0.f12287m, EnumC3399j0.f12288n, EnumC3399j0.f12292r, EnumC3399j0.f12293s).contains(c3374e0.f12178d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3356a2)) {
            return false;
        }
        C3356a2 c3356a2 = (C3356a2) obj;
        return AbstractC5444k.m9023c(this.f12094a, c3356a2.f12094a) && AbstractC5444k.m9023c(this.f12095b, c3356a2.f12095b) && AbstractC5444k.m9023c(this.f12096c, c3356a2.f12096c);
    }

    /* renamed from: f */
    public final boolean m5994f() {
        C3374e0 c3374e0 = this.f12095b;
        return (c3374e0 != null && c3374e0.m6065j()) || this.f12096c != null;
    }

    public final int hashCode() {
        int hashCode = this.f12094a.hashCode() * 31;
        C3374e0 c3374e0 = this.f12095b;
        int hashCode2 = (hashCode + (c3374e0 == null ? 0 : c3374e0.hashCode())) * 31;
        C3395i1 c3395i1 = this.f12096c;
        return hashCode2 + (c3395i1 != null ? c3395i1.hashCode() : 0);
    }

    public final String toString() {
        return "OfflineEpisode(id=" + this.f12094a + ", download=" + this.f12095b + ", exported=" + this.f12096c + ")";
    }
}
