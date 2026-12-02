package p060G7;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import p016B7.AbstractC0387c;
import p042E7.C0940m;
import p051F7.AbstractC1163f;
import p136P7.C3569E;
import p136P7.C3588j;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;
import p449z7.C12470D;
import p449z7.C12503x;
import p449z7.C12505z;

/* renamed from: G7.d */
/* loaded from: classes.dex */
public final class C1336d extends AbstractC1334b {

    /* renamed from: p */
    public final C12505z f4607p;

    /* renamed from: q */
    public long f4608q;

    /* renamed from: r */
    public boolean f4609r;

    /* renamed from: s */
    public final /* synthetic */ C1340h f4610s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1336d(C1340h c1340h, C12505z c12505z) {
        super(c1340h);
        AbstractC5444k.m9028h(c12505z, "url");
        this.f4610s = c1340h;
        this.f4607p = c12505z;
        this.f4608q = -1L;
        this.f4609r = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4602n) {
            return;
        }
        if (this.f4609r) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!AbstractC0387c.m939i(this)) {
                ((C0940m) this.f4610s.f4620c).m2027l();
                m2815b();
            }
        }
        this.f4602n = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0075, code lost:
    
        if (r12 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0119, code lost:
    
        if (r18.f4609r == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0078, code lost:
    
        p129P.AbstractC3487a.m6356w(16);
        r2 = java.lang.Integer.toString(r4, 16);
        p195W6.AbstractC5444k.m9027g(r2, "toString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0091, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r2));
     */
    @Override // p060G7.AbstractC1334b, p136P7.InterfaceC3575K
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo1177d(C3588j c3588j, long j8) {
        C3588j c3588j2;
        long j9;
        AbstractC5444k.m9028h(c3588j, "sink");
        long j10 = 0;
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        if (this.f4602n) {
            throw new IllegalStateException("closed");
        }
        if (this.f4609r) {
            long j11 = this.f4608q;
            C1340h c1340h = this.f4610s;
            if (j11 == 0 || j11 == -1) {
                if (j11 != -1) {
                    ((C3569E) c1340h.f4621d).m6562B(Long.MAX_VALUE);
                }
                try {
                    C3569E c3569e = (C3569E) c1340h.f4621d;
                    c3569e.m6564E(1L);
                    int i8 = 0;
                    while (true) {
                        int i9 = i8 + 1;
                        boolean mo6574j = c3569e.mo6574j(i9);
                        c3588j2 = c3569e.f12942n;
                        if (!mo6574j) {
                            j9 = j10;
                            break;
                        }
                        j9 = j10;
                        byte m6669l = c3588j2.m6669l(i8);
                        if ((m6669l < 48 || m6669l > 57) && ((m6669l < 97 || m6669l > 102) && (m6669l < 65 || m6669l > 70))) {
                            break;
                        }
                        i8 = i9;
                        j10 = j9;
                    }
                    this.f4608q = c3588j2.m6644H();
                    String obj = AbstractC7049p.m12333E1(((C3569E) c1340h.f4621d).m6562B(Long.MAX_VALUE)).toString();
                    if (this.f4608q < j9 || (obj.length() > 0 && !AbstractC7056w.m12391I0(obj, ";", false))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f4608q + obj + '\"');
                    }
                    if (this.f4608q == j9) {
                        this.f4609r = false;
                        C1333a c1333a = (C1333a) c1340h.f4623f;
                        c1333a.getClass();
                        C5144k0 c5144k0 = new C5144k0(4);
                        while (true) {
                            String m6562B = c1333a.f4599a.m6562B(c1333a.f4600b);
                            c1333a.f4600b -= m6562B.length();
                            if (m6562B.length() == 0) {
                                break;
                            }
                            c5144k0.m8399c(m6562B);
                        }
                        c1340h.f4624g = c5144k0.m8404h();
                        C12470D c12470d = (C12470D) c1340h.f4619b;
                        AbstractC5444k.m9025e(c12470d);
                        C12503x c12503x = (C12503x) c1340h.f4624g;
                        AbstractC5444k.m9025e(c12503x);
                        AbstractC1163f.m2379b(c12470d.f52566v, this.f4607p, c12503x);
                        m2815b();
                    }
                } catch (NumberFormatException e3) {
                    throw new ProtocolException(e3.getMessage());
                }
            }
            long mo1177d = super.mo1177d(c3588j, Math.min(j8, this.f4608q));
            if (mo1177d != -1) {
                this.f4608q -= mo1177d;
                return mo1177d;
            }
            ((C0940m) c1340h.f4620c).m2027l();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m2815b();
            throw protocolException;
        }
        return -1L;
    }
}
