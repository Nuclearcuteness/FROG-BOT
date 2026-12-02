package p408v0;

import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p129P.AbstractC3487a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10549y;
import p359p0.C10524d;
import p359p0.C10532h;
import p359p0.C10539o;
import p359p0.C10540p;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.C10739a;
import p377r0.C10740b;
import p377r0.InterfaceC10742d;

/* renamed from: v0.F */
/* loaded from: classes.dex */
public final class C11416F extends AbstractC11414D {

    /* renamed from: b */
    public final C11425d f48438b;

    /* renamed from: c */
    public String f48439c;

    /* renamed from: d */
    public boolean f48440d;

    /* renamed from: e */
    public final C11422a f48441e;

    /* renamed from: f */
    public AbstractC5445l f48442f;

    /* renamed from: g */
    public final C5136g0 f48443g;

    /* renamed from: h */
    public C10539o f48444h;

    /* renamed from: i */
    public final C5136g0 f48445i;

    /* renamed from: j */
    public long f48446j;

    /* renamed from: k */
    public float f48447k;

    /* renamed from: l */
    public float f48448l;

    /* renamed from: m */
    public final C11415E f48449m;

    public C11416F(C11425d c11425d) {
        this.f48438b = c11425d;
        c11425d.f48498i = new C11415E(this, 0);
        this.f48439c = "";
        this.f48440d = true;
        this.f48441e = new C11422a();
        this.f48442f = C11429h.f48543p;
        C5112U c5112u = C5112U.f20651r;
        this.f48443g = AbstractC5157r.m8564S(null, c5112u);
        this.f48445i = AbstractC5157r.m8564S(new C10336f(0L), c5112u);
        this.f48446j = 9205357640488583168L;
        this.f48447k = 1.0f;
        this.f48448l = 1.0f;
        this.f48449m = new C11415E(this, 1);
    }

    @Override // p408v0.AbstractC11414D
    /* renamed from: a */
    public final void mo18642a(InterfaceC10742d interfaceC10742d) {
        m18646e(interfaceC10742d, 1.0f, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0109, code lost:
    
        if (r10.f48485d == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008a  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18646e(InterfaceC10742d interfaceC10742d, float f8, AbstractC10549y abstractC10549y) {
        int i8;
        boolean z8;
        C11422a c11422a;
        C10539o c10539o;
        C10532h c10532h;
        Throwable th;
        char c6;
        long j8;
        InterfaceC10742d interfaceC10742d2;
        AbstractC10549y abstractC10549y2;
        C10532h c10532h2;
        C10532h c10532h3;
        int i9;
        int i10;
        C11425d c11425d = this.f48438b;
        boolean z9 = c11425d.f48493d;
        C5136g0 c5136g0 = this.f48443g;
        if (z9 && c11425d.f48494e != 16) {
            AbstractC10549y abstractC10549y3 = (AbstractC10549y) c5136g0.getValue();
            int i11 = AbstractC11418H.f48460a;
            if (!(abstractC10549y3 instanceof C10539o) ? abstractC10549y3 == null : !((i10 = ((C10539o) abstractC10549y3).f44705c) != 5 && i10 != 3)) {
                if (!(abstractC10549y instanceof C10539o) ? abstractC10549y == null : !((i9 = ((C10539o) abstractC10549y).f44705c) != 5 && i9 != 3)) {
                    i8 = 1;
                    z8 = this.f48440d;
                    c11422a = this.f48441e;
                    if (!z8 && C10336f.m16551a(this.f48446j, interfaceC10742d.mo2902c())) {
                        c10532h3 = c11422a.f48482a;
                        if (i8 == (c10532h3 == null ? c10532h3.m17030a() : 0)) {
                            interfaceC10742d2 = interfaceC10742d;
                            th = null;
                            if (abstractC10549y != null) {
                                abstractC10549y2 = abstractC10549y;
                            } else {
                                abstractC10549y2 = ((AbstractC10549y) c5136g0.getValue()) != null ? (AbstractC10549y) c5136g0.getValue() : this.f48444h;
                            }
                            c10532h2 = c11422a.f48482a;
                            if (c10532h2 != null) {
                                AbstractC10303E.m16452f(interfaceC10742d2, c10532h2, c11422a.f48484c, 0L, 0L, f8, abstractC10549y2, 0, 858);
                                return;
                            } else {
                                AbstractC5779a.m9577U("drawCachedImage must be invoked first before attempting to draw the result into another destination");
                                throw th;
                            }
                        }
                    }
                    if (i8 != 1) {
                        long j9 = c11425d.f48494e;
                        c10539o = new C10539o(j9, 5, Build.VERSION.SDK_INT >= 29 ? C10540p.f44706a.m17056a(j9, 5) : new PorterDuffColorFilter(AbstractC10513V.m16884E(j9), AbstractC10513V.m16886G(5)));
                    } else {
                        c10539o = null;
                    }
                    this.f48444h = c10539o;
                    float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c());
                    C5136g0 c5136g02 = this.f48445i;
                    this.f48447k = m16555e / C10336f.m16555e(((C10336f) c5136g02.getValue()).f44147a);
                    this.f48448l = C10336f.m16552b(interfaceC10742d.mo2902c()) / C10336f.m16552b(((C10336f) c5136g02.getValue()).f44147a);
                    long m6332g = AbstractC3487a.m6332g((int) Math.ceil(C10336f.m16555e(interfaceC10742d.mo2902c())), (int) Math.ceil(C10336f.m16552b(interfaceC10742d.mo2902c())));
                    EnumC6458m layoutDirection = interfaceC10742d.getLayoutDirection();
                    c10532h = c11422a.f48482a;
                    C10524d c10524d = c11422a.f48483b;
                    if (c10532h != null || c10524d == null) {
                        th = null;
                        c6 = ' ';
                        j8 = 4294967295L;
                    } else {
                        th = null;
                        c6 = ' ';
                        int i12 = (int) (m6332g >> 32);
                        Bitmap bitmap = c10532h.f44691a;
                        j8 = 4294967295L;
                        if (i12 <= bitmap.getWidth()) {
                            if (((int) (m6332g & 4294967295L)) <= bitmap.getHeight()) {
                            }
                        }
                    }
                    c10532h = AbstractC10513V.m16897g((int) (m6332g >> c6), (int) (m6332g & j8), i8, 24);
                    c10524d = AbstractC10513V.m16891a(c10532h);
                    c11422a.f48482a = c10532h;
                    c11422a.f48483b = c10524d;
                    c11422a.f48485d = i8;
                    c11422a.f48484c = m6332g;
                    long m6335h0 = AbstractC3487a.m6335h0(m6332g);
                    C10740b c10740b = c11422a.f48486e;
                    C10739a c10739a = c10740b.f45700m;
                    InterfaceC6447b interfaceC6447b = c10739a.f45696a;
                    EnumC6458m enumC6458m = c10739a.f45697b;
                    InterfaceC10545u interfaceC10545u = c10739a.f45698c;
                    long j10 = c10739a.f45699d;
                    interfaceC10742d2 = interfaceC10742d;
                    c10739a.f45696a = interfaceC10742d2;
                    c10739a.f45697b = layoutDirection;
                    c10739a.f45698c = c10524d;
                    c10739a.f45699d = m6335h0;
                    c10524d.mo17011m();
                    AbstractC10303E.m16458l(c10740b, C10548x.f44714b, 0L, 0L, 0.0f, null, 0, 62);
                    this.f48449m.mo350c(c10740b);
                    c10524d.mo17009k();
                    C10739a c10739a2 = c10740b.f45700m;
                    c10739a2.f45696a = interfaceC6447b;
                    c10739a2.f45697b = enumC6458m;
                    c10739a2.f45698c = interfaceC10545u;
                    c10739a2.f45699d = j10;
                    c10532h.f44691a.prepareToDraw();
                    this.f48440d = false;
                    this.f48446j = interfaceC10742d2.mo2902c();
                    if (abstractC10549y != null) {
                    }
                    c10532h2 = c11422a.f48482a;
                    if (c10532h2 != null) {
                    }
                }
            }
        }
        i8 = 0;
        z8 = this.f48440d;
        c11422a = this.f48441e;
        if (!z8) {
            c10532h3 = c11422a.f48482a;
            if (i8 == (c10532h3 == null ? c10532h3.m17030a() : 0)) {
            }
        }
        if (i8 != 1) {
        }
        this.f48444h = c10539o;
        float m16555e2 = C10336f.m16555e(interfaceC10742d.mo2902c());
        C5136g0 c5136g022 = this.f48445i;
        this.f48447k = m16555e2 / C10336f.m16555e(((C10336f) c5136g022.getValue()).f44147a);
        this.f48448l = C10336f.m16552b(interfaceC10742d.mo2902c()) / C10336f.m16552b(((C10336f) c5136g022.getValue()).f44147a);
        long m6332g2 = AbstractC3487a.m6332g((int) Math.ceil(C10336f.m16555e(interfaceC10742d.mo2902c())), (int) Math.ceil(C10336f.m16552b(interfaceC10742d.mo2902c())));
        EnumC6458m layoutDirection2 = interfaceC10742d.getLayoutDirection();
        c10532h = c11422a.f48482a;
        C10524d c10524d2 = c11422a.f48483b;
        if (c10532h != null) {
        }
        th = null;
        c6 = ' ';
        j8 = 4294967295L;
        c10532h = AbstractC10513V.m16897g((int) (m6332g2 >> c6), (int) (m6332g2 & j8), i8, 24);
        c10524d2 = AbstractC10513V.m16891a(c10532h);
        c11422a.f48482a = c10532h;
        c11422a.f48483b = c10524d2;
        c11422a.f48485d = i8;
        c11422a.f48484c = m6332g2;
        long m6335h02 = AbstractC3487a.m6335h0(m6332g2);
        C10740b c10740b2 = c11422a.f48486e;
        C10739a c10739a3 = c10740b2.f45700m;
        InterfaceC6447b interfaceC6447b2 = c10739a3.f45696a;
        EnumC6458m enumC6458m2 = c10739a3.f45697b;
        InterfaceC10545u interfaceC10545u2 = c10739a3.f45698c;
        long j102 = c10739a3.f45699d;
        interfaceC10742d2 = interfaceC10742d;
        c10739a3.f45696a = interfaceC10742d2;
        c10739a3.f45697b = layoutDirection2;
        c10739a3.f45698c = c10524d2;
        c10739a3.f45699d = m6335h02;
        c10524d2.mo17011m();
        AbstractC10303E.m16458l(c10740b2, C10548x.f44714b, 0L, 0L, 0.0f, null, 0, 62);
        this.f48449m.mo350c(c10740b2);
        c10524d2.mo17009k();
        C10739a c10739a22 = c10740b2.f45700m;
        c10739a22.f45696a = interfaceC6447b2;
        c10739a22.f45697b = enumC6458m2;
        c10739a22.f45698c = interfaceC10545u2;
        c10739a22.f45699d = j102;
        c10532h.f44691a.prepareToDraw();
        this.f48440d = false;
        this.f48446j = interfaceC10742d2.mo2902c();
        if (abstractC10549y != null) {
        }
        c10532h2 = c11422a.f48482a;
        if (c10532h2 != null) {
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.f48439c);
        sb.append("\n\tviewportWidth: ");
        C5136g0 c5136g0 = this.f48445i;
        sb.append(C10336f.m16555e(((C10336f) c5136g0.getValue()).f44147a));
        sb.append("\n\tviewportHeight: ");
        sb.append(C10336f.m16552b(((C10336f) c5136g0.getValue()).f44147a));
        sb.append("\n");
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
