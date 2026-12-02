package p003A2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.Locale;
import p008B.AbstractC0203L;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p402u2.C11236h;
import p402u2.C11238j;
import p410v2.InterfaceC11463h;

/* renamed from: A2.D */
/* loaded from: classes3.dex */
public final class C0034D implements InterfaceC11463h {

    /* renamed from: m */
    public int f69m;

    /* renamed from: n */
    public long f70n;

    /* renamed from: o */
    public int f71o;

    /* renamed from: p */
    public long f72p;

    /* renamed from: q */
    public int f73q;

    /* renamed from: r */
    public final Object f74r;

    /* renamed from: s */
    public Object f75s;

    public C0034D(C11238j c11238j) {
        this.f74r = c11238j;
        this.f70n = -9223372036854775807L;
        this.f71o = -1;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public void mo56b(long j8, long j9) {
        this.f70n = j8;
        this.f72p = j9;
        this.f73q = 0;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 2);
        this.f75s = mo233B;
        String str = AbstractC5617G.f22445a;
        mo233B.mo298f(((C11238j) this.f74r).f47776c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if ((r24.m9417k() >> 6) == 0) goto L24;
     */
    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        int m18446a;
        int i9 = 1;
        AbstractC3489c.m6427G((InterfaceC1724I) this.f75s);
        int i10 = this.f71o;
        if (i10 != -1 && i8 != (m18446a = C11236h.m18446a(i10))) {
            String str = AbstractC5617G.f22445a;
            Locale locale = Locale.US;
            AbstractC5622e.m9364k("RtpMpeg4Reader", AbstractC0203L.m510k(m18446a, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
        }
        int m9410a = c5642y.m9410a();
        ((InterfaceC1724I) this.f75s).mo296d(m9410a, c5642y);
        if (this.f73q == 0) {
            byte[] bArr = c5642y.f22535a;
            byte[] bArr2 = {0, 0, 1, -74};
            AbstractC3487a.m6352s(bArr, "array");
            int i11 = 0;
            loop0: while (true) {
                if (i11 >= bArr.length - 3) {
                    i11 = -1;
                    break;
                }
                for (int i12 = 0; i12 < 4; i12++) {
                    if (bArr[i11 + i12] != bArr2[i12]) {
                        break;
                    }
                }
                break loop0;
                i11++;
            }
            if (i11 != -1) {
                c5642y.m9408N(i11 + 4);
            }
            i9 = 0;
            this.f69m = i9;
        }
        this.f73q += m9410a;
        if (z8) {
            if (this.f70n == -9223372036854775807L) {
                this.f70n = j8;
            }
            ((InterfaceC1724I) this.f75s).mo294b(AbstractC6581D.m11773A(this.f72p, j8, this.f70n, 90000), this.f69m, this.f73q, 0, null);
            this.f73q = 0;
        }
        this.f71o = i8;
    }

    public C0034D(int i8, int i9, C4711s c4711s, int i10, Object obj, long j8, long j9) {
        this.f69m = i8;
        this.f71o = i9;
        this.f74r = c4711s;
        this.f73q = i10;
        this.f75s = obj;
        this.f70n = j8;
        this.f72p = j9;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public void mo55a(long j8) {
    }
}
