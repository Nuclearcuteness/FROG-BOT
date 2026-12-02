package p064H2;

import java.nio.ByteBuffer;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p262e2.C6939f;
import p271f3.AbstractC7166j;
import p279g2.AbstractC7434f;
import p403u3.C11272S;

/* renamed from: H2.b */
/* loaded from: classes3.dex */
public final class C1422b extends AbstractC7434f {

    /* renamed from: E */
    public final C6939f f4942E;

    /* renamed from: F */
    public final C5642y f4943F;

    /* renamed from: G */
    public InterfaceC1421a f4944G;

    /* renamed from: H */
    public long f4945H;

    public C1422b() {
        super(6);
        this.f4942E = new C6939f(1);
        this.f4943F = new C5642y();
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: H */
    public final void mo1086H() {
        InterfaceC1421a interfaceC1421a = this.f4944G;
        if (interfaceC1421a != null) {
            interfaceC1421a.mo3106k();
        }
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: J */
    public final void mo1087J(long j8, boolean z8) {
        this.f4945H = Long.MIN_VALUE;
        InterfaceC1421a interfaceC1421a = this.f4944G;
        if (interfaceC1421a != null) {
            interfaceC1421a.mo3106k();
        }
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: e */
    public final boolean mo1094e() {
        return true;
    }

    @Override // p279g2.InterfaceC7461s0, p279g2.InterfaceC7465u0
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: h */
    public final void mo1096h(long j8, long j9) {
        float[] fArr;
        while (!mo5920n() && this.f4945H < 100000 + j8) {
            C6939f c6939f = this.f4942E;
            c6939f.mo12234f();
            C11272S c11272s = this.f30583o;
            c11272s.m18497B();
            if (m12930Q(c11272s, c6939f, 0) != -4 || c6939f.m9532d(4)) {
                return;
            }
            long j10 = c6939f.f27788s;
            this.f4945H = j10;
            boolean z8 = j10 < this.f30592x;
            if (this.f4944G != null && !z8) {
                c6939f.m12237i();
                ByteBuffer byteBuffer = c6939f.f27786q;
                String str = AbstractC5617G.f22445a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    C5642y c5642y = this.f4943F;
                    c5642y.m9406L(limit, array);
                    c5642y.m9408N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i8 = 0; i8 < 3; i8++) {
                        fArr2[i8] = Float.intBitsToFloat(c5642y.m9422p());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f4944G.mo3105g(this.f4945H - this.f30591w, fArr);
                }
            }
        }
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: j */
    public final int mo1097j(C4711s c4711s) {
        return "application/x-camera-motion".equals(c4711s.f18564n) ? AbstractC7166j.m12515i(4, 0, 0, 0) : AbstractC7166j.m12515i(0, 0, 0, 0);
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7455p0
    /* renamed from: s */
    public final void mo2614s(int i8, Object obj) {
        if (i8 == 8) {
            this.f4944G = (InterfaceC1421a) obj;
        }
    }
}
