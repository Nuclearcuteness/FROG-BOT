package p449z7;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B7.AbstractC0387c;
import p017C.C0399L;
import p025C7.C0471c;
import p035E.C0698o0;
import p050F6.C1157z;
import p068H7.C1497g;
import p085J7.C1967n;
import p100L4.C2792A;
import p129P.AbstractC3488b;
import p136P7.AbstractC3580b;
import p136P7.C3567C;
import p136P7.C3569E;
import p136P7.C3587i;
import p136P7.C3588j;
import p136P7.C3591m;
import p136P7.InterfaceC3575K;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p442z0.AbstractC12295c;

/* renamed from: z7.e */
/* loaded from: classes.dex */
public final class C12484e {

    /* renamed from: k */
    public static final String f52640k;

    /* renamed from: l */
    public static final String f52641l;

    /* renamed from: a */
    public final C12505z f52642a;

    /* renamed from: b */
    public final C12503x f52643b;

    /* renamed from: c */
    public final String f52644c;

    /* renamed from: d */
    public final EnumC12471E f52645d;

    /* renamed from: e */
    public final int f52646e;

    /* renamed from: f */
    public final String f52647f;

    /* renamed from: g */
    public final C12503x f52648g;

    /* renamed from: h */
    public final C12502w f52649h;

    /* renamed from: i */
    public final long f52650i;

    /* renamed from: j */
    public final long f52651j;

    static {
        C1967n c1967n = C1967n.f7104a;
        C1967n.f7104a.getClass();
        f52640k = "OkHttp-Sent-Millis";
        C1967n.f7104a.getClass();
        f52641l = "OkHttp-Received-Millis";
    }

    public C12484e(InterfaceC3575K interfaceC3575K) {
        C12505z c12505z;
        AbstractC5444k.m9028h(interfaceC3575K, "rawSource");
        try {
            C3569E m6625c = AbstractC3580b.m6625c(interfaceC3575K);
            String m6562B = m6625c.m6562B(Long.MAX_VALUE);
            try {
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, m6562B);
                c12505z = c12504y.m19777d();
            } catch (IllegalArgumentException unused) {
                c12505z = null;
            }
            if (c12505z == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(m6562B));
                C1967n c1967n = C1967n.f7104a;
                C1967n.f7104a.getClass();
                C1967n.m4131i(5, "cache corruption", iOException);
                throw iOException;
            }
            this.f52642a = c12505z;
            this.f52644c = m6625c.m6562B(Long.MAX_VALUE);
            C5144k0 c5144k0 = new C5144k0(4);
            int m19732l = AbstractC12474H.m19732l(m6625c);
            for (int i8 = 0; i8 < m19732l; i8++) {
                c5144k0.m8399c(m6625c.m6562B(Long.MAX_VALUE));
            }
            this.f52643b = c5144k0.m8404h();
            C0698o0 m19514I = AbstractC12295c.m19514I(m6625c.m6562B(Long.MAX_VALUE));
            this.f52645d = (EnumC12471E) m19514I.f2458o;
            this.f52646e = m19514I.f2457n;
            this.f52647f = (String) m19514I.f2459p;
            C5144k0 c5144k02 = new C5144k0(4);
            int m19732l2 = AbstractC12474H.m19732l(m6625c);
            for (int i9 = 0; i9 < m19732l2; i9++) {
                c5144k02.m8399c(m6625c.m6562B(Long.MAX_VALUE));
            }
            String str = f52640k;
            String m8408l = c5144k02.m8408l(str);
            String str2 = f52641l;
            String m8408l2 = c5144k02.m8408l(str2);
            c5144k02.m8416t(str);
            c5144k02.m8416t(str2);
            this.f52650i = m8408l != null ? Long.parseLong(m8408l) : 0L;
            this.f52651j = m8408l2 != null ? Long.parseLong(m8408l2) : 0L;
            this.f52648g = c5144k02.m8404h();
            if (AbstractC5444k.m9023c(this.f52642a.f52732a, "https")) {
                String m6562B2 = m6625c.m6562B(Long.MAX_VALUE);
                if (m6562B2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + m6562B2 + '\"');
                }
                this.f52649h = new C12502w(!m6625c.m6569b() ? AbstractC12474H.m19725e(m6625c.m6562B(Long.MAX_VALUE)) : EnumC12479M.SSL_3_0, C12492m.f52673b.m19753e(m6625c.m6562B(Long.MAX_VALUE)), AbstractC0387c.m955y(m19755a(m6625c)), new C0399L(25, AbstractC0387c.m955y(m19755a(m6625c))));
            } else {
                this.f52649h = null;
            }
            interfaceC3575K.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(interfaceC3575K, th);
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static List m19755a(C3569E c3569e) {
        int m19732l = AbstractC12474H.m19732l(c3569e);
        if (m19732l == -1) {
            return C1157z.f3959m;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(m19732l);
            for (int i8 = 0; i8 < m19732l; i8++) {
                String m6562B = c3569e.m6562B(Long.MAX_VALUE);
                C3588j c3588j = new C3588j();
                C3591m c3591m = C3591m.f12992p;
                C3591m m5105j = C2792A.m5105j(m6562B);
                if (m5105j == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                c3588j.m6654W(m5105j);
                arrayList.add(certificateFactory.generateCertificate(new C3587i(c3588j)));
            }
            return arrayList;
        } catch (CertificateException e3) {
            throw new IOException(e3.getMessage());
        }
    }

    /* renamed from: b */
    public static void m19756b(C3567C c3567c, List list) {
        try {
            c3567c.mo6557L(list.size());
            c3567c.mo6560s(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                C3591m c3591m = C3591m.f12992p;
                AbstractC5444k.m9027g(encoded, "bytes");
                c3567c.mo6556K(C2792A.m5116v(encoded).mo6591a());
                c3567c.mo6560s(10);
            }
        } catch (CertificateEncodingException e3) {
            throw new IOException(e3.getMessage());
        }
    }

    /* renamed from: c */
    public final void m19757c(C0471c c0471c) {
        C12505z c12505z = this.f52642a;
        C12502w c12502w = this.f52649h;
        C12503x c12503x = this.f52648g;
        C12503x c12503x2 = this.f52643b;
        C3567C m6624b = AbstractC3580b.m6624b(c0471c.m1186h(0));
        try {
            m6624b.mo6556K(c12505z.f52740i);
            m6624b.mo6560s(10);
            m6624b.mo6556K(this.f52644c);
            m6624b.mo6560s(10);
            m6624b.mo6557L(c12503x2.size());
            m6624b.mo6560s(10);
            int size = c12503x2.size();
            for (int i8 = 0; i8 < size; i8++) {
                m6624b.mo6556K(c12503x2.m19769h(i8));
                m6624b.mo6556K(": ");
                m6624b.mo6556K(c12503x2.m19772l(i8));
                m6624b.mo6560s(10);
            }
            EnumC12471E enumC12471E = this.f52645d;
            int i9 = this.f52646e;
            String str = this.f52647f;
            AbstractC5444k.m9028h(enumC12471E, "protocol");
            AbstractC5444k.m9028h(str, "message");
            StringBuilder sb = new StringBuilder();
            if (enumC12471E == EnumC12471E.HTTP_1_0) {
                sb.append("HTTP/1.0");
            } else {
                sb.append("HTTP/1.1");
            }
            sb.append(' ');
            sb.append(i9);
            sb.append(' ');
            sb.append(str);
            String sb2 = sb.toString();
            AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
            m6624b.mo6556K(sb2);
            m6624b.mo6560s(10);
            m6624b.mo6557L(c12503x.size() + 2);
            m6624b.mo6560s(10);
            int size2 = c12503x.size();
            for (int i10 = 0; i10 < size2; i10++) {
                m6624b.mo6556K(c12503x.m19769h(i10));
                m6624b.mo6556K(": ");
                m6624b.mo6556K(c12503x.m19772l(i10));
                m6624b.mo6560s(10);
            }
            m6624b.mo6556K(f52640k);
            m6624b.mo6556K(": ");
            m6624b.mo6557L(this.f52650i);
            m6624b.mo6560s(10);
            m6624b.mo6556K(f52641l);
            m6624b.mo6556K(": ");
            m6624b.mo6557L(this.f52651j);
            m6624b.mo6560s(10);
            if (AbstractC5444k.m9023c(c12505z.f52732a, "https")) {
                m6624b.mo6560s(10);
                AbstractC5444k.m9025e(c12502w);
                m6624b.mo6556K(c12502w.f52719b.f52692a);
                m6624b.mo6560s(10);
                m19756b(m6624b, c12502w.m19767a());
                m19756b(m6624b, c12502w.f52720c);
                m6624b.mo6556K(c12502w.f52718a.f52623m);
                m6624b.mo6560s(10);
            }
            m6624b.close();
        } finally {
        }
    }

    public C12484e(C12476J c12476j) {
        C12503x c12503x;
        C1497g c1497g = c12476j.f52600m;
        this.f52642a = (C12505z) c1497g.f5254b;
        C12476J c12476j2 = c12476j.f52607t;
        AbstractC5444k.m9025e(c12476j2);
        C12503x c12503x2 = (C12503x) c12476j2.f52600m.f5255c;
        C12503x c12503x3 = c12476j.f52605r;
        Set m19733m = AbstractC12474H.m19733m(c12503x3);
        if (m19733m.isEmpty()) {
            c12503x = AbstractC0387c.f1314b;
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size = c12503x2.size();
            for (int i8 = 0; i8 < size; i8++) {
                String m19769h = c12503x2.m19769h(i8);
                if (m19733m.contains(m19769h)) {
                    String m19772l = c12503x2.m19772l(i8);
                    AbstractC5444k.m9028h(m19769h, "name");
                    AbstractC5444k.m9028h(m19772l, "value");
                    AbstractC12474H.m19723a(m19769h);
                    AbstractC12474H.m19724b(m19772l, m19769h);
                    arrayList.add(m19769h);
                    arrayList.add(AbstractC7049p.m12333E1(m19772l).toString());
                }
            }
            c12503x = new C12503x((String[]) arrayList.toArray(new String[0]));
        }
        this.f52643b = c12503x;
        this.f52644c = (String) c1497g.f5256d;
        this.f52645d = c12476j.f52601n;
        this.f52646e = c12476j.f52603p;
        this.f52647f = c12476j.f52602o;
        this.f52648g = c12503x3;
        this.f52649h = c12476j.f52604q;
        this.f52650i = c12476j.f52610w;
        this.f52651j = c12476j.f52611x;
    }
}
