package p427x2;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import p003A2.C0031B0;
import p003A2.C0047P;
import p003A2.C0085o;
import p003A2.InterfaceC0036E;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0088p0;
import p003A2.InterfaceC0090q0;
import p003A2.InterfaceC0092r0;
import p011B2.C0324h;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p037E2.InterfaceC0735q;
import p101L5.C2967i;
import p112N.C3113J;
import p172U1.AbstractC4668T;
import p172U1.C4692i0;
import p172U1.C4708q0;
import p172U1.C4709r;
import p172U1.C4711s;
import p194W5.C5429g;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p279g2.C7398A0;
import p279g2.C7415Q;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p335m2.C10132m;
import p335m2.InterfaceC10135p;
import p396t3.C11049W0;
import p435y2.C12060b;
import p435y2.C12061c;

/* renamed from: x2.b */
/* loaded from: classes3.dex */
public final class C11888b implements InterfaceC0037F, InterfaceC0090q0 {

    /* renamed from: m */
    public final C3113J f50235m;

    /* renamed from: n */
    public final InterfaceC5874I f50236n;

    /* renamed from: o */
    public final InterfaceC0735q f50237o;

    /* renamed from: p */
    public final InterfaceC10135p f50238p;

    /* renamed from: q */
    public final C10132m f50239q;

    /* renamed from: r */
    public final C2967i f50240r;

    /* renamed from: s */
    public final C0047P f50241s;

    /* renamed from: t */
    public final C0723e f50242t;

    /* renamed from: u */
    public final C0031B0 f50243u;

    /* renamed from: v */
    public final C2967i f50244v;

    /* renamed from: w */
    public InterfaceC0036E f50245w;

    /* renamed from: x */
    public C12061c f50246x;

    /* renamed from: y */
    public C0324h[] f50247y;

    /* renamed from: z */
    public C0085o f50248z;

    public C11888b(C12061c c12061c, C3113J c3113j, InterfaceC5874I interfaceC5874I, C2967i c2967i, InterfaceC10135p interfaceC10135p, C10132m c10132m, C2967i c2967i2, C0047P c0047p, InterfaceC0735q interfaceC0735q, C0723e c0723e) {
        this.f50246x = c12061c;
        this.f50235m = c3113j;
        this.f50236n = interfaceC5874I;
        this.f50237o = interfaceC0735q;
        this.f50238p = interfaceC10135p;
        this.f50239q = c10132m;
        this.f50240r = c2967i2;
        this.f50241s = c0047p;
        this.f50242t = c0723e;
        this.f50244v = c2967i;
        C4708q0[] c4708q0Arr = new C4708q0[c12061c.f50877f.length];
        int i8 = 0;
        while (true) {
            C12060b[] c12060bArr = c12061c.f50877f;
            if (i8 >= c12060bArr.length) {
                this.f50243u = new C0031B0(c4708q0Arr);
                this.f50247y = new C0324h[0];
                c2967i.getClass();
                C8316O c8316o = AbstractC8318Q.f35904n;
                C8354n0 c8354n0 = C8354n0.f35980q;
                this.f50248z = new C0085o(c8354n0, c8354n0);
                return;
            }
            C4711s[] c4711sArr = c12060bArr[i8].f50865j;
            C4711s[] c4711sArr2 = new C4711s[c4711sArr.length];
            for (int i9 = 0; i9 < c4711sArr.length; i9++) {
                C4711s c4711s = c4711sArr[i9];
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18467N = interfaceC10135p.mo8963F(c4711s);
                C4711s c4711s2 = new C4711s(m7810a);
                if (c3113j.f11144n && ((C5429g) c3113j.f11146p).mo8988j(c4711s2)) {
                    C4709r m7810a2 = c4711s2.m7810a();
                    m7810a2.f18480m = AbstractC4668T.m7742q("application/x-media3-cues");
                    m7810a2.f18464K = ((C5429g) c3113j.f11146p).mo8996v(c4711s2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(c4711s2.f18564n);
                    String str = c4711s2.f18561k;
                    sb.append(str != null ? " ".concat(str) : "");
                    m7810a2.f18477j = sb.toString();
                    m7810a2.f18485r = Long.MAX_VALUE;
                    c4711s2 = new C4711s(m7810a2);
                }
                c4711sArr2[i9] = c4711s2;
            }
            c4708q0Arr[i8] = new C4708q0(Integer.toString(i8), c4711sArr2);
            i8++;
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        for (C0324h c0324h : this.f50247y) {
            if (c0324h.f1059m == 2) {
                return c0324h.f1063q.mo830b(j8, c7398a0);
            }
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        this.f50245w = interfaceC0036E;
        interfaceC0036E.mo68k(this);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f50248z.mo156f();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        int i8;
        InterfaceC0583x interfaceC0583x;
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (i9 < interfaceC0583xArr.length) {
            InterfaceC0088p0 interfaceC0088p0 = interfaceC0088p0Arr[i9];
            if (interfaceC0088p0 != null) {
                C0324h c0324h = (C0324h) interfaceC0088p0;
                InterfaceC0583x interfaceC0583x2 = interfaceC0583xArr[i9];
                if (interfaceC0583x2 == null || !zArr[i9]) {
                    c0324h.m823D(null);
                    interfaceC0088p0Arr[i9] = null;
                } else {
                    ((C11887a) c0324h.f1063q).f50231e = interfaceC0583x2;
                    arrayList.add(c0324h);
                }
            }
            if (interfaceC0088p0Arr[i9] != null || (interfaceC0583x = interfaceC0583xArr[i9]) == null) {
                i8 = i9;
            } else {
                int m44b = this.f50243u.m44b(interfaceC0583x.mo145l());
                C12061c c12061c = this.f50246x;
                C3113J c3113j = this.f50235m;
                InterfaceC5884h mo254d = ((InterfaceC5883g) c3113j.f11145o).mo254d();
                InterfaceC5874I interfaceC5874I = this.f50236n;
                if (interfaceC5874I != null) {
                    mo254d.mo345s(interfaceC5874I);
                }
                C11887a c11887a = new C11887a(this.f50237o, c12061c, m44b, interfaceC0583x, mo254d, (C5429g) c3113j.f11146p, c3113j.f11144n);
                i8 = i9;
                C0324h c0324h2 = new C0324h(this.f50246x.f50877f[m44b].f50856a, null, null, c11887a, this, this.f50242t, j8, this.f50238p, this.f50239q, this.f50240r, this.f50241s, false);
                arrayList.add(c0324h2);
                interfaceC0088p0Arr[i8] = c0324h2;
                zArr2[i8] = true;
            }
            i9 = i8 + 1;
        }
        C0324h[] c0324hArr = new C0324h[arrayList.size()];
        this.f50247y = c0324hArr;
        arrayList.toArray(c0324hArr);
        AbstractList m13974F = AbstractC8367u.m13974F(new C11049W0(12), arrayList);
        this.f50244v.getClass();
        this.f50248z = new C0085o(arrayList, m13974F);
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            InterfaceC0583x interfaceC0583x = (InterfaceC0583x) arrayList.get(i8);
            int m44b = this.f50243u.m44b(interfaceC0583x.mo145l());
            for (int i9 = 0; i9 < interfaceC0583x.length(); i9++) {
                arrayList2.add(new C4692i0(0, m44b, interfaceC0583x.mo140g(i9)));
            }
        }
        return arrayList2;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        return this.f50248z.mo157j(c7415q);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        return this.f50248z.mo158l();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        return -9223372036854775807L;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        return this.f50243u;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        return this.f50248z.mo159p();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        this.f50237o.mo1596c();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        for (C0324h c0324h : this.f50247y) {
            c0324h.m825s(j8, z8);
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        for (C0324h c0324h : this.f50247y) {
            c0324h.m824E(j8);
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        this.f50248z.mo160u(j8);
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public final void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        InterfaceC0036E interfaceC0036E = this.f50245w;
        interfaceC0036E.getClass();
        interfaceC0036E.mo161v(this);
    }
}
