package p003A2;

import java.util.ArrayList;
import java.util.List;
import p029D2.InterfaceC0583x;
import p279g2.C7398A0;
import p279g2.C7414P;
import p279g2.C7415Q;

/* renamed from: A2.z0 */
/* loaded from: classes3.dex */
public final class C0108z0 implements InterfaceC0037F, InterfaceC0036E {

    /* renamed from: m */
    public final InterfaceC0037F f419m;

    /* renamed from: n */
    public final long f420n;

    /* renamed from: o */
    public InterfaceC0036E f421o;

    public C0108z0(InterfaceC0037F interfaceC0037F, long j8) {
        this.f419m = interfaceC0037F;
        this.f420n = j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        long j9 = this.f420n;
        return this.f419m.mo69b(j8 - j9, c7398a0) + j9;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        this.f421o = interfaceC0036E;
        this.f419m.mo70d(this, j8 - this.f420n);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f419m.mo156f();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        InterfaceC0088p0[] interfaceC0088p0Arr2 = new InterfaceC0088p0[interfaceC0088p0Arr.length];
        int i8 = 0;
        while (true) {
            InterfaceC0088p0 interfaceC0088p0 = null;
            if (i8 >= interfaceC0088p0Arr.length) {
                break;
            }
            C0106y0 c0106y0 = (C0106y0) interfaceC0088p0Arr[i8];
            if (c0106y0 != null) {
                interfaceC0088p0 = c0106y0.f410m;
            }
            interfaceC0088p0Arr2[i8] = interfaceC0088p0;
            i8++;
        }
        long j9 = this.f420n;
        long mo71g = this.f419m.mo71g(interfaceC0583xArr, zArr, interfaceC0088p0Arr2, zArr2, j8 - j9);
        for (int i9 = 0; i9 < interfaceC0088p0Arr.length; i9++) {
            InterfaceC0088p0 interfaceC0088p02 = interfaceC0088p0Arr2[i9];
            if (interfaceC0088p02 == null) {
                interfaceC0088p0Arr[i9] = null;
            } else {
                InterfaceC0088p0 interfaceC0088p03 = interfaceC0088p0Arr[i9];
                if (interfaceC0088p03 == null || ((C0106y0) interfaceC0088p03).f410m != interfaceC0088p02) {
                    interfaceC0088p0Arr[i9] = new C0106y0(interfaceC0088p02, j9);
                }
            }
        }
        return mo71g + j9;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        return this.f419m.mo72h(arrayList);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        C7414P c7414p = new C7414P();
        c7414p.f30483b = c7415q.f30486b;
        c7414p.f30484c = c7415q.f30487c;
        c7414p.f30482a = c7415q.f30485a - this.f420n;
        return this.f419m.mo157j(new C7415Q(c7414p));
    }

    @Override // p003A2.InterfaceC0036E
    /* renamed from: k */
    public final void mo68k(InterfaceC0037F interfaceC0037F) {
        InterfaceC0036E interfaceC0036E = this.f421o;
        interfaceC0036E.getClass();
        interfaceC0036E.mo68k(this);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        long mo158l = this.f419m.mo158l();
        if (mo158l == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return mo158l + this.f420n;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        long mo73m = this.f419m.mo73m();
        if (mo73m == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return mo73m + this.f420n;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        return this.f419m.mo74o();
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        long mo159p = this.f419m.mo159p();
        if (mo159p == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return mo159p + this.f420n;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        this.f419m.mo75r();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        this.f419m.mo76s(j8 - this.f420n, z8);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        long j9 = this.f420n;
        return this.f419m.mo77t(j8 - j9) + j9;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        this.f419m.mo160u(j8 - this.f420n);
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public final void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        InterfaceC0036E interfaceC0036E = this.f421o;
        interfaceC0036E.getClass();
        interfaceC0036E.mo161v(this);
    }
}
