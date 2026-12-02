package p003A2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p029D2.InterfaceC0583x;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p046F2.ExecutorC1060a;
import p101L5.C2967i;
import p172U1.C4708q0;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p279g2.C7398A0;
import p279g2.C7415Q;

/* renamed from: A2.w0 */
/* loaded from: classes3.dex */
public final class C0102w0 implements InterfaceC0037F, InterfaceC0728j {

    /* renamed from: m */
    public final C5889m f378m;

    /* renamed from: n */
    public final InterfaceC5883g f379n;

    /* renamed from: o */
    public final InterfaceC5874I f380o;

    /* renamed from: p */
    public final C2967i f381p;

    /* renamed from: q */
    public final C0047P f382q;

    /* renamed from: r */
    public final C0031B0 f383r;

    /* renamed from: s */
    public final ArrayList f384s = new ArrayList();

    /* renamed from: t */
    public final long f385t;

    /* renamed from: u */
    public final C0734p f386u;

    /* renamed from: v */
    public final C4711s f387v;

    /* renamed from: w */
    public final boolean f388w;

    /* renamed from: x */
    public boolean f389x;

    /* renamed from: y */
    public byte[] f390y;

    /* renamed from: z */
    public int f391z;

    public C0102w0(C5889m c5889m, InterfaceC5883g interfaceC5883g, InterfaceC5874I interfaceC5874I, C4711s c4711s, long j8, C2967i c2967i, C0047P c0047p, boolean z8, ExecutorC1060a executorC1060a) {
        this.f378m = c5889m;
        this.f379n = interfaceC5883g;
        this.f380o = interfaceC5874I;
        this.f387v = c4711s;
        this.f385t = j8;
        this.f381p = c2967i;
        this.f382q = c0047p;
        this.f388w = z8;
        this.f383r = new C0031B0(new C4708q0("", c4711s));
        this.f386u = executorC1060a != null ? new C0734p(executorC1060a) : new C0734p("SingleSampleMediaPeriod");
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        interfaceC0036E.mo68k(this);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f386u.m1597d();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        for (int i8 = 0; i8 < interfaceC0583xArr.length; i8++) {
            InterfaceC0088p0 interfaceC0088p0 = interfaceC0088p0Arr[i8];
            ArrayList arrayList = this.f384s;
            if (interfaceC0088p0 != null && (interfaceC0583xArr[i8] == null || !zArr[i8])) {
                arrayList.remove(interfaceC0088p0);
                interfaceC0088p0Arr[i8] = null;
            }
            if (interfaceC0088p0Arr[i8] == null && interfaceC0583xArr[i8] != null) {
                C0098u0 c0098u0 = new C0098u0(this);
                arrayList.add(c0098u0);
                interfaceC0088p0Arr[i8] = c0098u0;
                zArr2[i8] = true;
            }
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        return Collections.EMPTY_LIST;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        if (this.f389x) {
            return false;
        }
        C0734p c0734p = this.f386u;
        if (c0734p.m1597d() || c0734p.m1595b()) {
            return false;
        }
        InterfaceC5884h mo254d = this.f379n.mo254d();
        InterfaceC5874I interfaceC5874I = this.f380o;
        if (interfaceC5874I != null) {
            mo254d.mo345s(interfaceC5874I);
        }
        C0100v0 c0100v0 = new C0100v0(mo254d, this.f378m);
        this.f381p.getClass();
        c0734p.m1599f(c0100v0, this, 3);
        return true;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    public final C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        C0727i c0727i;
        C5872G c5872g = ((C0100v0) interfaceC0730l).f375n;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        AbstractC5617G.m9307m0(this.f385t);
        long mo5258C = this.f381p.mo5258C(new C0047P(c0105y, iOException, i8, 3));
        boolean z8 = mo5258C == -9223372036854775807L || i8 >= 3;
        if (this.f388w && z8) {
            AbstractC5622e.m9365l("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f389x = true;
            c0727i = C0734p.f2567q;
        } else {
            c0727i = mo5258C != -9223372036854775807L ? new C0727i(0, mo5258C, false) : C0734p.f2568r;
        }
        C0727i c0727i2 = c0727i;
        this.f382q.m121s(c0105y, 1, -1, this.f387v, 0, null, 0L, this.f385t, iOException, !c0727i2.m1591a());
        return c0727i2;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        return (this.f389x || this.f386u.m1597d()) ? Long.MIN_VALUE : 0L;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        return -9223372036854775807L;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public final void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        C0100v0 c0100v0 = (C0100v0) interfaceC0730l;
        this.f391z = (int) c0100v0.f375n.f23124n;
        byte[] bArr = c0100v0.f376o;
        bArr.getClass();
        this.f390y = bArr;
        this.f389x = true;
        C0105y c0105y = new C0105y(c0100v0.f375n.f23125o, j9, this.f391z);
        this.f381p.getClass();
        this.f382q.m120r(c0105y, 1, -1, this.f387v, 0, null, 0L, this.f385t);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        return this.f383r;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        return this.f389x ? Long.MIN_VALUE : 0L;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: q */
    public final void mo246q(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
        C0100v0 c0100v0 = (C0100v0) interfaceC0730l;
        C5872G c5872g = c0100v0.f375n;
        this.f382q.m124v(i8 == 0 ? new C0105y(c0100v0.f374m) : new C0105y(c5872g.f23125o, j9, c5872g.f23124n), 1, -1, this.f387v, 0, null, 0L, this.f385t, i8);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f384s;
            if (i8 >= arrayList.size()) {
                return j8;
            }
            C0098u0 c0098u0 = (C0098u0) arrayList.get(i8);
            if (c0098u0.f371m == 2) {
                c0098u0.f371m = 1;
            }
            i8++;
        }
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public final void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        C5872G c5872g = ((C0100v0) interfaceC0730l).f375n;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f381p.getClass();
        this.f382q.m116n(c0105y, 1, -1, null, 0, null, 0L, this.f385t);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
    }
}
