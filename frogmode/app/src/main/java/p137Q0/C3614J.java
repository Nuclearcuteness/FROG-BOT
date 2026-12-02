package p137Q0;

import p195W6.AbstractC5444k;

/* renamed from: Q0.J */
/* loaded from: classes3.dex */
public final class C3614J {

    /* renamed from: a */
    public final C3608D f13111a;

    /* renamed from: b */
    public final C3608D f13112b;

    /* renamed from: c */
    public final C3608D f13113c;

    /* renamed from: d */
    public final C3608D f13114d;

    public C3614J(C3608D c3608d, C3608D c3608d2, C3608D c3608d3, C3608D c3608d4) {
        this.f13111a = c3608d;
        this.f13112b = c3608d2;
        this.f13113c = c3608d3;
        this.f13114d = c3608d4;
    }

    /* renamed from: a */
    public final C3608D m6710a() {
        return this.f13112b;
    }

    /* renamed from: b */
    public final C3608D m6711b() {
        return this.f13113c;
    }

    /* renamed from: c */
    public final C3608D m6712c() {
        return this.f13114d;
    }

    /* renamed from: d */
    public final C3608D m6713d() {
        return this.f13111a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3614J)) {
            return false;
        }
        C3614J c3614j = (C3614J) obj;
        return AbstractC5444k.m9023c(this.f13111a, c3614j.f13111a) && AbstractC5444k.m9023c(this.f13112b, c3614j.f13112b) && AbstractC5444k.m9023c(this.f13113c, c3614j.f13113c) && AbstractC5444k.m9023c(this.f13114d, c3614j.f13114d);
    }

    public final int hashCode() {
        C3608D c3608d = this.f13111a;
        int hashCode = (c3608d != null ? c3608d.hashCode() : 0) * 31;
        C3608D c3608d2 = this.f13112b;
        int hashCode2 = (hashCode + (c3608d2 != null ? c3608d2.hashCode() : 0)) * 31;
        C3608D c3608d3 = this.f13113c;
        int hashCode3 = (hashCode2 + (c3608d3 != null ? c3608d3.hashCode() : 0)) * 31;
        C3608D c3608d4 = this.f13114d;
        return hashCode3 + (c3608d4 != null ? c3608d4.hashCode() : 0);
    }
}
