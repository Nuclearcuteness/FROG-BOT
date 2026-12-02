package p255d3;

import java.util.Arrays;
import p003A2.C0076j0;
import p072I2.AbstractC1730b;
import p072I2.C1749u;
import p095L.C2770w;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.C5642y;
import p403u3.C11272S;

/* renamed from: d3.c */
/* loaded from: classes3.dex */
public final class C6826c extends AbstractC6832i {

    /* renamed from: n */
    public C1749u f27325n;

    /* renamed from: o */
    public C0076j0 f27326o;

    @Override // p255d3.AbstractC6832i
    /* renamed from: b */
    public final long mo12144b(C5642y c5642y) {
        byte[] bArr = c5642y.f22535a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i8 = (bArr[2] & 255) >> 4;
        if (i8 == 6 || i8 == 7) {
            c5642y.m9409O(4);
            c5642y.m9403I();
        }
        int m3813w = AbstractC1730b.m3813w(i8, c5642y);
        c5642y.m9408N(0);
        return m3813w;
    }

    @Override // p255d3.AbstractC6832i
    /* renamed from: c */
    public final boolean mo12145c(C5642y c5642y, long j8, C11272S c11272s) {
        byte[] bArr = c5642y.f22535a;
        C1749u c1749u = this.f27325n;
        if (c1749u == null) {
            C1749u c1749u2 = new C1749u(17, bArr);
            this.f27325n = c1749u2;
            C4709r m7810a = c1749u2.m3833c(Arrays.copyOfRange(bArr, 9, c5642y.f22537c), null).m7810a();
            m7810a.f18479l = AbstractC4668T.m7742q("audio/ogg");
            c11272s.f47926n = new C4711s(m7810a);
            return true;
        }
        byte b8 = bArr[0];
        if ((b8 & Byte.MAX_VALUE) != 3) {
            if (b8 != -1) {
                return true;
            }
            C0076j0 c0076j0 = this.f27326o;
            if (c0076j0 != null) {
                c0076j0.f265m = j8;
                c11272s.f47927o = c0076j0;
            }
            ((C4711s) c11272s.f47926n).getClass();
            return false;
        }
        C2770w m3814x = AbstractC1730b.m3814x(c5642y);
        C1749u c1749u3 = new C1749u(c1749u.f6242a, c1749u.f6243b, c1749u.f6244c, c1749u.f6245d, c1749u.f6246e, c1749u.f6248g, c1749u.f6249h, c1749u.f6251j, m3814x, c1749u.f6253l);
        this.f27325n = c1749u3;
        C0076j0 c0076j02 = new C0076j0();
        c0076j02.f267o = c1749u3;
        c0076j02.f268p = m3814x;
        c0076j02.f265m = -1L;
        c0076j02.f266n = -1L;
        this.f27326o = c0076j02;
        return true;
    }

    @Override // p255d3.AbstractC6832i
    /* renamed from: d */
    public final void mo12146d(boolean z8) {
        super.mo12146d(z8);
        if (z8) {
            this.f27325n = null;
            this.f27326o = null;
        }
    }
}
