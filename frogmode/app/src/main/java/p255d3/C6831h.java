package p255d3;

import java.util.ArrayList;
import java.util.Arrays;
import p072I2.AbstractC1730b;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.C5642y;
import p301i6.AbstractC8318Q;
import p403u3.C11272S;

/* renamed from: d3.h */
/* loaded from: classes3.dex */
public final class C6831h extends AbstractC6832i {

    /* renamed from: o */
    public static final byte[] f27342o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p */
    public static final byte[] f27343p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n */
    public boolean f27344n;

    /* renamed from: e */
    public static boolean m12152e(C5642y c5642y, byte[] bArr) {
        if (c5642y.m9410a() < bArr.length) {
            return false;
        }
        int i8 = c5642y.f22536b;
        byte[] bArr2 = new byte[bArr.length];
        c5642y.m9418l(bArr2, 0, bArr.length);
        c5642y.m9408N(i8);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p255d3.AbstractC6832i
    /* renamed from: b */
    public final long mo12144b(C5642y c5642y) {
        byte[] bArr = c5642y.f22535a;
        return (this.f27353i * AbstractC1730b.m3803m(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // p255d3.AbstractC6832i
    /* renamed from: c */
    public final boolean mo12145c(C5642y c5642y, long j8, C11272S c11272s) {
        if (m12152e(c5642y, f27342o)) {
            byte[] copyOf = Arrays.copyOf(c5642y.f22535a, c5642y.f22537c);
            int i8 = copyOf[9] & 255;
            ArrayList m3793c = AbstractC1730b.m3793c(copyOf);
            if (((C4711s) c11272s.f47926n) == null) {
                C4709r c4709r = new C4709r();
                c4709r.f18479l = AbstractC4668T.m7742q("audio/ogg");
                c4709r.f18480m = AbstractC4668T.m7742q("audio/opus");
                c4709r.f18458E = i8;
                c4709r.f18459F = 48000;
                c4709r.f18483p = m3793c;
                c11272s.f47926n = new C4711s(c4709r);
                return true;
            }
        } else {
            if (!m12152e(c5642y, f27343p)) {
                AbstractC3489c.m6427G((C4711s) c11272s.f47926n);
                return false;
            }
            AbstractC3489c.m6427G((C4711s) c11272s.f47926n);
            if (!this.f27344n) {
                this.f27344n = true;
                c5642y.m9409O(8);
                C4667S m3812v = AbstractC1730b.m3812v(AbstractC8318Q.m13923q(AbstractC1730b.m3815y(c5642y, false, false).f6141n));
                if (m3812v != null) {
                    C4709r m7810a = ((C4711s) c11272s.f47926n).m7810a();
                    m7810a.f18478k = m3812v.m7725b(((C4711s) c11272s.f47926n).f18562l);
                    c11272s.f47926n = new C4711s(m7810a);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // p255d3.AbstractC6832i
    /* renamed from: d */
    public final void mo12146d(boolean z8) {
        super.mo12146d(z8);
        if (z8) {
            this.f27344n = false;
        }
    }
}
