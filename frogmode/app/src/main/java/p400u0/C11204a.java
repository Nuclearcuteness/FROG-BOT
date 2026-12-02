package p400u0;

import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p244c1.C6454i;
import p244c1.C6457l;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10549y;
import p359p0.C10532h;
import p377r0.InterfaceC10742d;

/* renamed from: u0.a */
/* loaded from: classes.dex */
public final class C11204a extends AbstractC11205b {

    /* renamed from: q */
    public final C10532h f47642q;

    /* renamed from: r */
    public final long f47643r;

    /* renamed from: s */
    public int f47644s = 1;

    /* renamed from: t */
    public final long f47645t;

    /* renamed from: u */
    public float f47646u;

    /* renamed from: v */
    public AbstractC10549y f47647v;

    public C11204a(C10532h c10532h, long j8) {
        int i8;
        int i9;
        this.f47642q = c10532h;
        this.f47643r = j8;
        if (((int) 0) < 0 || ((int) 0) < 0 || (i8 = (int) (j8 >> 32)) < 0 || (i9 = (int) (4294967295L & j8)) < 0 || i8 > c10532h.f44691a.getWidth() || i9 > c10532h.f44691a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f47645t = j8;
        this.f47646u = 1.0f;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: a */
    public final void mo13176a(float f8) {
        this.f47646u = f8;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: e */
    public final void mo13177e(AbstractC10549y abstractC10549y) {
        this.f47647v = abstractC10549y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11204a)) {
            return false;
        }
        C11204a c11204a = (C11204a) obj;
        return AbstractC5444k.m9023c(this.f47642q, c11204a.f47642q) && C6454i.m11108b(0L, 0L) && C6457l.m11147a(this.f47643r, c11204a.f47643r) && this.f47644s == c11204a.f47644s;
    }

    public final int hashCode() {
        return ((AbstractC7166j.m12518l(this.f47643r) + ((AbstractC7166j.m12518l(0L) + (this.f47642q.hashCode() * 31)) * 31)) * 31) + this.f47644s;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: i */
    public final long mo13178i() {
        return AbstractC3487a.m6335h0(this.f47645t);
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: j */
    public final void mo13179j(InterfaceC10742d interfaceC10742d) {
        long m6332g = AbstractC3487a.m6332g(Math.round(C10336f.m16555e(interfaceC10742d.mo2902c())), Math.round(C10336f.m16552b(interfaceC10742d.mo2902c())));
        float f8 = this.f47646u;
        AbstractC10549y abstractC10549y = this.f47647v;
        int i8 = this.f47644s;
        AbstractC10303E.m16452f(interfaceC10742d, this.f47642q, this.f47643r, 0L, m6332g, f8, abstractC10549y, i8, 328);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f47642q);
        sb.append(", srcOffset=");
        sb.append((Object) C6454i.m11111e(0L));
        sb.append(", srcSize=");
        sb.append((Object) C6457l.m11148b(this.f47643r));
        sb.append(", filterQuality=");
        int i8 = this.f47644s;
        sb.append((Object) (i8 == 0 ? "None" : i8 == 1 ? "Low" : i8 == 2 ? "Medium" : i8 == 3 ? "High" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
