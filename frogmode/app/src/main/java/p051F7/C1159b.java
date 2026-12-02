package p051F7;

import java.io.IOException;
import java.net.ProtocolException;
import p016B7.AbstractC0387c;
import p042E7.C0930c;
import p042E7.C0932e;
import p042E7.C0937j;
import p042E7.C0940m;
import p068H7.C1491a;
import p068H7.C1497g;
import p136P7.AbstractC3580b;
import p136P7.C3567C;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p300i5.AbstractC7972S3;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.AbstractC12500u;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.InterfaceC12467A;

/* renamed from: F7.b */
/* loaded from: classes.dex */
public final class C1159b implements InterfaceC12467A {

    /* renamed from: a */
    public final boolean f3962a;

    public C1159b(boolean z8) {
        this.f3962a = z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0161 A[Catch: IOException -> 0x0130, TryCatch #6 {IOException -> 0x0130, blocks: (B:27:0x011b, B:29:0x0124, B:38:0x0132, B:41:0x0158, B:43:0x0161, B:44:0x0167, B:45:0x017b), top: B:26:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b6 A[Catch: IOException -> 0x0195, TryCatch #1 {IOException -> 0x0195, blocks: (B:48:0x0180, B:52:0x0188, B:53:0x01a6, B:55:0x01b6, B:62:0x01cf, B:64:0x01d3, B:67:0x01e0, B:69:0x01f5, B:70:0x01ff, B:71:0x0209, B:75:0x01c0, B:76:0x0198), top: B:47:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d3 A[Catch: IOException -> 0x0195, TryCatch #1 {IOException -> 0x0195, blocks: (B:48:0x0180, B:52:0x0188, B:53:0x01a6, B:55:0x01b6, B:62:0x01cf, B:64:0x01d3, B:67:0x01e0, B:69:0x01f5, B:70:0x01ff, B:71:0x0209, B:75:0x01c0, B:76:0x0198), top: B:47:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e0 A[Catch: IOException -> 0x0195, TryCatch #1 {IOException -> 0x0195, blocks: (B:48:0x0180, B:52:0x0188, B:53:0x01a6, B:55:0x01b6, B:62:0x01cf, B:64:0x01d3, B:67:0x01e0, B:69:0x01f5, B:70:0x01ff, B:71:0x0209, B:75:0x01c0, B:76:0x0198), top: B:47:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0215  */
    /* JADX WARN: Type inference failed for: r8v1, types: [F7.e] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6 */
    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C12476J mo1178a(C1164g c1164g) {
        C12475I c12475i;
        InterfaceC1162e interfaceC1162e;
        boolean z8;
        IOException iOException;
        int i8;
        C12476J m19735a;
        AbstractC12477K abstractC12477K;
        IOException iOException2;
        boolean z9;
        boolean z10;
        C12475I c12475i2;
        AbstractC12474H abstractC12474H;
        C0932e c0932e = c1164g.f3970d;
        AbstractC5444k.m9025e(c0932e);
        AbstractC12500u abstractC12500u = (AbstractC12500u) c0932e.f3311c;
        C0937j c0937j = (C0937j) c0932e.f3310b;
        ?? r8 = (InterfaceC1162e) c0932e.f3313e;
        C0940m c0940m = (C0940m) c0932e.f3314f;
        C1497g c1497g = c1164g.f3971e;
        AbstractC12474H abstractC12474H2 = (AbstractC12474H) c1497g.f5257e;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                abstractC12500u.getClass();
                AbstractC5444k.m9028h(c0937j, "call");
                r8.mo2375f(c1497g);
                try {
                    if (!AbstractC5779a.m9567J((String) c1497g.f5256d) || abstractC12474H2 == null) {
                        interfaceC1162e = r8;
                        iOException2 = null;
                        c0937j.m2013i(c0932e, true, false, null);
                        c12475i = null;
                        z8 = true;
                    } else {
                        try {
                            if ("100-continue".equalsIgnoreCase(((C12503x) c1497g.f5255c).m19768a("Expect"))) {
                                try {
                                    try {
                                        r8.mo2374e();
                                        c12475i = c0932e.m1999d(true);
                                    } catch (IOException e3) {
                                        abstractC12500u.getClass();
                                        AbstractC5444k.m9028h(c0937j, "call");
                                        c0932e.m2000e(e3);
                                        throw e3;
                                    }
                                } catch (IOException e8) {
                                    e = e8;
                                    interfaceC1162e = r8;
                                    c12475i = null;
                                    z8 = true;
                                    if (e instanceof C1491a) {
                                    }
                                }
                                try {
                                    abstractC12500u.getClass();
                                    AbstractC5444k.m9028h(c0937j, "call");
                                    z9 = false;
                                } catch (IOException e9) {
                                    e = e9;
                                    interfaceC1162e = r8;
                                    z8 = true;
                                    if (e instanceof C1491a) {
                                    }
                                }
                            } else {
                                z9 = true;
                                c12475i = null;
                            }
                            try {
                                if (c12475i == null) {
                                    try {
                                        abstractC12474H = (AbstractC12474H) c1497g.f5257e;
                                        AbstractC5444k.m9025e(abstractC12474H);
                                        z10 = z9;
                                        c12475i2 = c12475i;
                                    } catch (IOException e10) {
                                        e = e10;
                                        interfaceC1162e = r8;
                                        z10 = z9;
                                        c12475i2 = c12475i;
                                    }
                                    try {
                                        long mo19720c = abstractC12474H.mo19720c();
                                        abstractC12500u.getClass();
                                        AbstractC5444k.m9028h(c0937j, "call");
                                        interfaceC1162e = r8;
                                        C3567C m6624b = AbstractC3580b.m6624b(new C0930c(c0932e, r8.mo2371b(c1497g, mo19720c), mo19720c));
                                        abstractC12474H2.mo19722n(m6624b);
                                        m6624b.close();
                                    } catch (IOException e11) {
                                        e = e11;
                                        interfaceC1162e = r8;
                                        c12475i = c12475i2;
                                        z8 = z10;
                                        if (e instanceof C1491a) {
                                        }
                                    }
                                } else {
                                    interfaceC1162e = r8;
                                    z10 = z9;
                                    c12475i2 = c12475i;
                                    c0937j.m2013i(c0932e, true, false, null);
                                    if (!(c0940m.f3357g != null)) {
                                        interfaceC1162e.mo2377h().m2027l();
                                    }
                                }
                                c12475i = c12475i2;
                                z8 = z10;
                                iOException2 = null;
                            } catch (IOException e12) {
                                e = e12;
                            }
                        } catch (IOException e13) {
                            e = e13;
                        }
                    }
                } catch (IOException e14) {
                    e = e14;
                    interfaceC1162e = r8;
                    r8 = 0;
                    c12475i = r8;
                    z8 = true;
                    if (e instanceof C1491a) {
                        throw e;
                    }
                    if (!c0932e.f3309a) {
                        throw e;
                    }
                    iOException = e;
                    if (c12475i == null) {
                    }
                    c12475i.f52587a = c1497g;
                    c12475i.f52591e = c0940m.f3355e;
                    c12475i.f52597k = currentTimeMillis;
                    c12475i.f52598l = System.currentTimeMillis();
                    C12476J m19735a2 = c12475i.m19735a();
                    i8 = m19735a2.f52603p;
                    if (i8 != 100) {
                    }
                    C12475I m1999d = c0932e.m1999d(false);
                    AbstractC5444k.m9025e(m1999d);
                    if (z8) {
                    }
                    m1999d.f52587a = c1497g;
                    m1999d.f52591e = c0940m.f3355e;
                    m1999d.f52597k = currentTimeMillis;
                    m1999d.f52598l = System.currentTimeMillis();
                    m19735a2 = m1999d.m19735a();
                    i8 = m19735a2.f52603p;
                    abstractC12500u.mo5325i(c0937j, m19735a2);
                    try {
                        if (this.f3962a) {
                        }
                        C12475I m19740i = m19735a2.m19740i();
                        m19740i.f52593g = c0932e.m1998c(m19735a2);
                        m19735a = m19740i.m19735a();
                        if (!"close".equalsIgnoreCase(((C12503x) m19735a.f52600m.f5255c).m19768a("Connection"))) {
                        }
                        interfaceC1162e.mo2377h().m2027l();
                        if (i8 != 204) {
                        }
                        abstractC12477K = m19735a.f52606s;
                        if ((abstractC12477K != null ? abstractC12477K.mo2382e() : -1L) > 0) {
                        }
                        return m19735a;
                    } catch (IOException e15) {
                        e = e15;
                        if (iOException != null) {
                            throw e;
                        }
                        AbstractC7972S3.m13597l(iOException, e);
                        throw iOException;
                    }
                }
            } catch (IOException e16) {
                e = e16;
            }
            try {
                interfaceC1162e.mo2373d();
                iOException = iOException2;
                if (c12475i == null) {
                    try {
                        c12475i = c0932e.m1999d(false);
                        AbstractC5444k.m9025e(c12475i);
                        if (z8) {
                            abstractC12500u.getClass();
                            AbstractC5444k.m9028h(c0937j, "call");
                            z8 = false;
                        }
                    } catch (IOException e17) {
                        e = e17;
                        if (iOException != null) {
                        }
                    }
                }
                c12475i.f52587a = c1497g;
                c12475i.f52591e = c0940m.f3355e;
                c12475i.f52597k = currentTimeMillis;
                c12475i.f52598l = System.currentTimeMillis();
                C12476J m19735a22 = c12475i.m19735a();
                i8 = m19735a22.f52603p;
                if (i8 != 100) {
                    if (102 <= i8 && i8 < 200) {
                    }
                    abstractC12500u.mo5325i(c0937j, m19735a22);
                    if (this.f3962a || i8 != 101) {
                        C12475I m19740i2 = m19735a22.m19740i();
                        m19740i2.f52593g = c0932e.m1998c(m19735a22);
                        m19735a = m19740i2.m19735a();
                    } else {
                        C12475I m19740i3 = m19735a22.m19740i();
                        m19740i3.f52593g = AbstractC0387c.f1315c;
                        m19735a = m19740i3.m19735a();
                    }
                    if (!"close".equalsIgnoreCase(((C12503x) m19735a.f52600m.f5255c).m19768a("Connection")) || "close".equalsIgnoreCase(C12476J.m19737c("Connection", m19735a))) {
                        interfaceC1162e.mo2377h().m2027l();
                    }
                    if (i8 != 204 || i8 == 205) {
                        abstractC12477K = m19735a.f52606s;
                        if ((abstractC12477K != null ? abstractC12477K.mo2382e() : -1L) > 0) {
                            StringBuilder sb = new StringBuilder("HTTP ");
                            sb.append(i8);
                            sb.append(" had non-zero Content-Length: ");
                            AbstractC12477K abstractC12477K2 = m19735a.f52606s;
                            sb.append(abstractC12477K2 != null ? Long.valueOf(abstractC12477K2.mo2382e()) : null);
                            throw new ProtocolException(sb.toString());
                        }
                    }
                    return m19735a;
                }
                C12475I m1999d2 = c0932e.m1999d(false);
                AbstractC5444k.m9025e(m1999d2);
                if (z8) {
                    abstractC12500u.getClass();
                    AbstractC5444k.m9028h(c0937j, "call");
                }
                m1999d2.f52587a = c1497g;
                m1999d2.f52591e = c0940m.f3355e;
                m1999d2.f52597k = currentTimeMillis;
                m1999d2.f52598l = System.currentTimeMillis();
                m19735a22 = m1999d2.m19735a();
                i8 = m19735a22.f52603p;
                abstractC12500u.mo5325i(c0937j, m19735a22);
                if (this.f3962a) {
                }
                C12475I m19740i22 = m19735a22.m19740i();
                m19740i22.f52593g = c0932e.m1998c(m19735a22);
                m19735a = m19740i22.m19735a();
                if (!"close".equalsIgnoreCase(((C12503x) m19735a.f52600m.f5255c).m19768a("Connection"))) {
                }
                interfaceC1162e.mo2377h().m2027l();
                if (i8 != 204) {
                }
                abstractC12477K = m19735a.f52606s;
                if ((abstractC12477K != null ? abstractC12477K.mo2382e() : -1L) > 0) {
                }
                return m19735a;
            } catch (IOException e18) {
                try {
                    c0932e.m2000e(e18);
                    throw e18;
                } catch (IOException e19) {
                    e = e19;
                    if (e instanceof C1491a) {
                    }
                }
            }
        } catch (IOException e20) {
            abstractC12500u.getClass();
            AbstractC5444k.m9028h(c0937j, "call");
            c0932e.m2000e(e20);
            throw e20;
        }
    }
}
