package p154S;

import android.view.ViewGroup;
import java.util.LinkedHashMap;
import p009B0.C0309z;
import p017C.C0399L;
import p026D.C0510r;
import p062H0.C1353I;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5170x0;
import p213Y6.AbstractC5779a;
import p247c4.C6496e;
import p359p0.AbstractC10526e;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.C10740b;
import p415w.InterfaceC11659b0;

/* renamed from: S.a */
/* loaded from: classes3.dex */
public final class C4008a implements InterfaceC5170x0, InterfaceC4026s, InterfaceC11659b0 {

    /* renamed from: m */
    public final boolean f14719m;

    /* renamed from: n */
    public final C0309z f14720n;

    /* renamed from: o */
    public final boolean f14721o;

    /* renamed from: p */
    public final float f14722p;

    /* renamed from: q */
    public final InterfaceC5122Z f14723q;

    /* renamed from: r */
    public final InterfaceC5122Z f14724r;

    /* renamed from: s */
    public final ViewGroup f14725s;

    /* renamed from: t */
    public C4025r f14726t;

    /* renamed from: u */
    public final C5136g0 f14727u;

    /* renamed from: v */
    public final C5136g0 f14728v;

    /* renamed from: w */
    public long f14729w;

    /* renamed from: x */
    public int f14730x;

    /* renamed from: y */
    public final C0399L f14731y;

    public C4008a(boolean z8, float f8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, ViewGroup viewGroup) {
        this.f14719m = z8;
        this.f14720n = new C0309z(new C0510r(3, interfaceC5122Z2), z8);
        this.f14721o = z8;
        this.f14722p = f8;
        this.f14723q = interfaceC5122Z;
        this.f14724r = interfaceC5122Z2;
        this.f14725s = viewGroup;
        C5112U c5112u = C5112U.f20651r;
        this.f14727u = AbstractC5157r.m8564S(null, c5112u);
        this.f14728v = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
        this.f14729w = 0L;
        this.f14730x = -1;
        this.f14731y = new C0399L(12, this);
    }

    @Override // p154S.InterfaceC4026s
    /* renamed from: Z */
    public final void mo7189Z() {
        this.f14727u.setValue(null);
    }

    @Override // p415w.InterfaceC11659b0
    /* renamed from: a */
    public final void mo7190a(C1353I c1353i) {
        C10740b c10740b = c1353i.f4678m;
        this.f14729w = c10740b.f45701n.m11270B();
        float f8 = this.f14722p;
        this.f14730x = Float.isNaN(f8) ? AbstractC5779a.m9570M(AbstractC4024q.m7198a(c1353i, this.f14721o, c10740b.f45701n.m11270B())) : c1353i.mo611N(f8);
        long j8 = ((C10548x) this.f14723q.getValue()).f44723a;
        float f9 = ((C4015h) this.f14724r.getValue()).f14750d;
        c1353i.m2900a();
        this.f14720n.m770j(c1353i, Float.isNaN(f8) ? AbstractC4024q.m7198a(c1353i, this.f14719m, c1353i.mo2902c()) : c1353i.mo627y(f8), j8);
        InterfaceC10545u m11306w = c10740b.f45701n.m11306w();
        ((Boolean) this.f14728v.getValue()).booleanValue();
        C4027t c4027t = (C4027t) this.f14727u.getValue();
        if (c4027t != null) {
            c4027t.m7204e(c10740b.f45701n.m11270B(), j8, f9);
            c4027t.draw(AbstractC10526e.m17021b(m11306w));
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: c */
    public final void mo1541c() {
        C4025r c4025r = this.f14726t;
        if (c4025r != null) {
            mo7189Z();
            C6496e c6496e = c4025r.f14782p;
            C4027t c4027t = (C4027t) ((LinkedHashMap) c6496e.f26225n).get(this);
            if (c4027t != null) {
                c4027t.m7202c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c6496e.f26225n;
                C4027t c4027t2 = (C4027t) linkedHashMap.get(this);
                if (c4027t2 != null) {
                }
                linkedHashMap.remove(this);
                c4025r.f14781o.add(c4027t);
            }
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: d */
    public final void mo1542d() {
        C4025r c4025r = this.f14726t;
        if (c4025r != null) {
            mo7189Z();
            C6496e c6496e = c4025r.f14782p;
            C4027t c4027t = (C4027t) ((LinkedHashMap) c6496e.f26225n).get(this);
            if (c4027t != null) {
                c4027t.m7202c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c6496e.f26225n;
                C4027t c4027t2 = (C4027t) linkedHashMap.get(this);
                if (c4027t2 != null) {
                }
                linkedHashMap.remove(this);
                c4025r.f14781o.add(c4027t);
            }
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: b */
    public final void mo1540b() {
    }
}
