package p290h4;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import p013B4.C0340b;
import p044F0.C1029i;
import p044F0.InterfaceC1031j;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5136g0;
import p188W.InterfaceC5170x0;
import p273f5.C7267i0;
import p281g4.C7494k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7640H0;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p333m0.AbstractC10108l;
import p338m5.C10158a;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p350o0.C10336f;
import p357o7.C10363e;
import p359p0.AbstractC10549y;
import p359p0.C10532h;
import p377r0.InterfaceC10742d;
import p380r4.AbstractC10782i;
import p380r4.C10775b;
import p380r4.C10780g;
import p380r4.C10781h;
import p380r4.C10789p;
import p400u0.AbstractC11205b;
import p404u4.C11309b;
import p404u4.InterfaceC11313f;
import p412v4.AbstractC11537c;

/* renamed from: h4.n */
/* loaded from: classes.dex */
public final class C7583n extends AbstractC11205b implements InterfaceC5170x0 {

    /* renamed from: F */
    public static final C0340b f31306F = new C0340b(24);

    /* renamed from: A */
    public int f31307A;

    /* renamed from: B */
    public boolean f31308B;

    /* renamed from: C */
    public final C5136g0 f31309C;

    /* renamed from: D */
    public final C5136g0 f31310D;

    /* renamed from: E */
    public final C5136g0 f31311E;

    /* renamed from: q */
    public C10207e f31312q;

    /* renamed from: r */
    public final C9528m0 f31313r = AbstractC9502Z.m15748b(new C10336f(0));

    /* renamed from: s */
    public final C5136g0 f31314s;

    /* renamed from: t */
    public final C5128c0 f31315t;

    /* renamed from: u */
    public final C5136g0 f31316u;

    /* renamed from: v */
    public AbstractC7578i f31317v;

    /* renamed from: w */
    public AbstractC11205b f31318w;

    /* renamed from: x */
    public InterfaceC5042c f31319x;

    /* renamed from: y */
    public C7267i0 f31320y;

    /* renamed from: z */
    public InterfaceC1031j f31321z;

    public C7583n(C10781h c10781h, C7494k c7494k) {
        C5112U c5112u = C5112U.f20651r;
        this.f31314s = AbstractC5157r.m8564S(null, c5112u);
        this.f31315t = AbstractC5157r.m8561P(1.0f);
        this.f31316u = AbstractC5157r.m8564S(null, c5112u);
        C7574e c7574e = C7574e.f31291a;
        this.f31317v = c7574e;
        this.f31319x = f31306F;
        this.f31321z = C1029i.f3680b;
        this.f31307A = 1;
        this.f31309C = AbstractC5157r.m8564S(c7574e, c5112u);
        this.f31310D = AbstractC5157r.m8564S(c10781h, c5112u);
        this.f31311E = AbstractC5157r.m8564S(c7494k, c5112u);
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: a */
    public final void mo13176a(float f8) {
        this.f31315t.m8387g(f8);
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: b */
    public final void mo1540b() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            if (this.f31312q == null) {
                C7640H0 m13223d = AbstractC7635F.m13223d();
                C10363e c10363e = AbstractC7655P.f31475a;
                C10207e m13221b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(m13223d, AbstractC10217o.f43607a.f36049r));
                this.f31312q = m13221b;
                Object obj = this.f31318w;
                InterfaceC5170x0 interfaceC5170x0 = obj instanceof InterfaceC5170x0 ? (InterfaceC5170x0) obj : null;
                if (interfaceC5170x0 != null) {
                    interfaceC5170x0.mo1540b();
                }
                if (this.f31308B) {
                    C10780g m17339a = C10781h.m17339a((C10781h) this.f31310D.getValue());
                    m17339a.f45882b = ((C7494k) this.f31311E.getValue()).f30909b;
                    m17339a.f45902v = null;
                    Drawable drawable = m17339a.m17337a().f45904B.f45863j;
                    C10775b c10775b = AbstractC11537c.f49122a;
                    m13181l(new C7576g(drawable != null ? m13180k(drawable) : null));
                } else {
                    AbstractC7635F.m13243x(m13221b, null, null, new C7581l(this, null), 3);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: c */
    public final void mo1541c() {
        C10207e c10207e = this.f31312q;
        if (c10207e != null) {
            AbstractC7635F.m13228i(c10207e, null);
        }
        this.f31312q = null;
        Object obj = this.f31318w;
        InterfaceC5170x0 interfaceC5170x0 = obj instanceof InterfaceC5170x0 ? (InterfaceC5170x0) obj : null;
        if (interfaceC5170x0 != null) {
            interfaceC5170x0.mo1541c();
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: d */
    public final void mo1542d() {
        C10207e c10207e = this.f31312q;
        if (c10207e != null) {
            AbstractC7635F.m13228i(c10207e, null);
        }
        this.f31312q = null;
        Object obj = this.f31318w;
        InterfaceC5170x0 interfaceC5170x0 = obj instanceof InterfaceC5170x0 ? (InterfaceC5170x0) obj : null;
        if (interfaceC5170x0 != null) {
            interfaceC5170x0.mo1542d();
        }
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: e */
    public final void mo13177e(AbstractC10549y abstractC10549y) {
        this.f31316u.setValue(abstractC10549y);
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: i */
    public final long mo13178i() {
        AbstractC11205b abstractC11205b = (AbstractC11205b) this.f31314s.getValue();
        if (abstractC11205b != null) {
            return abstractC11205b.mo13178i();
        }
        return 9205357640488583168L;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: j */
    public final void mo13179j(InterfaceC10742d interfaceC10742d) {
        C10336f c10336f = new C10336f(interfaceC10742d.mo2902c());
        C9528m0 c9528m0 = this.f31313r;
        c9528m0.getClass();
        c9528m0.m15773k(null, c10336f);
        AbstractC11205b abstractC11205b = (AbstractC11205b) this.f31314s.getValue();
        if (abstractC11205b != null) {
            abstractC11205b.m18416g(interfaceC10742d, interfaceC10742d.mo2902c(), this.f31315t.m8386f(), (AbstractC10549y) this.f31316u.getValue());
        }
    }

    /* renamed from: k */
    public final AbstractC11205b m13180k(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? AbstractC10108l.m16104G(new C10532h(((BitmapDrawable) drawable).getBitmap()), this.f31307A) : new C10158a(drawable.mutate());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13181l(AbstractC7578i abstractC7578i) {
        AbstractC10782i abstractC10782i;
        AbstractC11205b abstractC11205b;
        C7267i0 c7267i0;
        InterfaceC5170x0 interfaceC5170x0;
        InterfaceC5170x0 interfaceC5170x02;
        AbstractC7578i abstractC7578i2 = this.f31317v;
        AbstractC7578i abstractC7578i3 = (AbstractC7578i) this.f31319x.mo350c(abstractC7578i);
        this.f31317v = abstractC7578i3;
        this.f31309C.setValue(abstractC7578i3);
        if (!(abstractC7578i3 instanceof C7577h)) {
            if (abstractC7578i3 instanceof C7575f) {
                abstractC10782i = ((C7575f) abstractC7578i3).f31293b;
            }
            abstractC11205b = null;
            if (abstractC11205b == null) {
                abstractC11205b = abstractC7578i3.mo13175a();
            }
            this.f31318w = abstractC11205b;
            this.f31314s.setValue(abstractC11205b);
            if (this.f31312q != null && abstractC7578i2.mo13175a() != abstractC7578i3.mo13175a()) {
                Object mo13175a = abstractC7578i2.mo13175a();
                interfaceC5170x0 = !(mo13175a instanceof InterfaceC5170x0) ? (InterfaceC5170x0) mo13175a : null;
                if (interfaceC5170x0 != null) {
                    interfaceC5170x0.mo1542d();
                }
                Object mo13175a2 = abstractC7578i3.mo13175a();
                interfaceC5170x02 = mo13175a2 instanceof InterfaceC5170x0 ? (InterfaceC5170x0) mo13175a2 : null;
                if (interfaceC5170x02 != null) {
                    interfaceC5170x02.mo1540b();
                }
            }
            c7267i0 = this.f31320y;
            if (c7267i0 != null) {
                c7267i0.mo350c(abstractC7578i3);
                return;
            }
            return;
        }
        abstractC10782i = ((C7577h) abstractC7578i3).f31296b;
        InterfaceC11313f mo18533a = abstractC10782i.mo17336b().f45913i.mo18533a(AbstractC7585p.f31322a, abstractC10782i);
        if (mo18533a instanceof C11309b) {
            abstractC11205b = new C7592w(abstractC7578i2 instanceof C7576g ? abstractC7578i2.mo13175a() : null, abstractC7578i3.mo13175a(), this.f31321z, ((C11309b) mo18533a).f48030c, ((abstractC10782i instanceof C10789p) && ((C10789p) abstractC10782i).f45957g) ? false : true);
            if (abstractC11205b == null) {
            }
            this.f31318w = abstractC11205b;
            this.f31314s.setValue(abstractC11205b);
            if (this.f31312q != null) {
                Object mo13175a3 = abstractC7578i2.mo13175a();
                if (!(mo13175a3 instanceof InterfaceC5170x0)) {
                }
                if (interfaceC5170x0 != null) {
                }
                Object mo13175a22 = abstractC7578i3.mo13175a();
                if (mo13175a22 instanceof InterfaceC5170x0) {
                }
                if (interfaceC5170x02 != null) {
                }
            }
            c7267i0 = this.f31320y;
            if (c7267i0 != null) {
            }
        }
        abstractC11205b = null;
        if (abstractC11205b == null) {
        }
        this.f31318w = abstractC11205b;
        this.f31314s.setValue(abstractC11205b);
        if (this.f31312q != null) {
        }
        c7267i0 = this.f31320y;
        if (c7267i0 != null) {
        }
    }
}
