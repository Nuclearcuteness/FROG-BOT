package p003A2;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import p029D2.InterfaceC0583x;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.C4708q0;
import p172U1.C4709r;
import p172U1.C4711s;
import p279g2.C7398A0;
import p279g2.C7415Q;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: A2.U */
/* loaded from: classes3.dex */
public final class C0051U implements InterfaceC0037F, InterfaceC0036E {

    /* renamed from: m */
    public final InterfaceC0037F[] f110m;

    /* renamed from: n */
    public final boolean[] f111n;

    /* renamed from: o */
    public final IdentityHashMap f112o;

    /* renamed from: p */
    public final C2967i f113p;

    /* renamed from: q */
    public final ArrayList f114q = new ArrayList();

    /* renamed from: r */
    public final HashMap f115r = new HashMap();

    /* renamed from: s */
    public InterfaceC0036E f116s;

    /* renamed from: t */
    public C0031B0 f117t;

    /* renamed from: u */
    public InterfaceC0037F[] f118u;

    /* renamed from: v */
    public C0085o f119v;

    public C0051U(C2967i c2967i, long[] jArr, InterfaceC0037F... interfaceC0037FArr) {
        this.f113p = c2967i;
        this.f110m = interfaceC0037FArr;
        c2967i.getClass();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        this.f119v = new C0085o(c8354n0, c8354n0);
        this.f112o = new IdentityHashMap();
        this.f118u = new InterfaceC0037F[0];
        this.f111n = new boolean[interfaceC0037FArr.length];
        for (int i8 = 0; i8 < interfaceC0037FArr.length; i8++) {
            long j8 = jArr[i8];
            if (j8 != 0) {
                this.f111n[i8] = true;
                this.f110m[i8] = new C0108z0(interfaceC0037FArr[i8], j8);
            }
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        InterfaceC0037F[] interfaceC0037FArr = this.f118u;
        return (interfaceC0037FArr.length > 0 ? interfaceC0037FArr[0] : this.f110m[0]).mo69b(j8, c7398a0);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        this.f116s = interfaceC0036E;
        ArrayList arrayList = this.f114q;
        InterfaceC0037F[] interfaceC0037FArr = this.f110m;
        Collections.addAll(arrayList, interfaceC0037FArr);
        for (InterfaceC0037F interfaceC0037F : interfaceC0037FArr) {
            interfaceC0037F.mo70d(this, j8);
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f119v.mo156f();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[interfaceC0583xArr.length];
        int[] iArr3 = new int[interfaceC0583xArr.length];
        int i8 = 0;
        while (true) {
            int length = interfaceC0583xArr.length;
            identityHashMap = this.f112o;
            if (i8 >= length) {
                break;
            }
            InterfaceC0088p0 interfaceC0088p0 = interfaceC0088p0Arr[i8];
            Integer num = interfaceC0088p0 == null ? null : (Integer) identityHashMap.get(interfaceC0088p0);
            iArr2[i8] = num == null ? -1 : num.intValue();
            InterfaceC0583x interfaceC0583x = interfaceC0583xArr[i8];
            if (interfaceC0583x != null) {
                String str = interfaceC0583x.mo145l().f18450b;
                iArr3[i8] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i8] = -1;
            }
            i8++;
        }
        identityHashMap.clear();
        int length2 = interfaceC0583xArr.length;
        InterfaceC0088p0[] interfaceC0088p0Arr2 = new InterfaceC0088p0[length2];
        InterfaceC0088p0[] interfaceC0088p0Arr3 = new InterfaceC0088p0[interfaceC0583xArr.length];
        InterfaceC0583x[] interfaceC0583xArr2 = new InterfaceC0583x[interfaceC0583xArr.length];
        InterfaceC0037F[] interfaceC0037FArr = this.f110m;
        ArrayList arrayList = new ArrayList(interfaceC0037FArr.length);
        long j9 = j8;
        int i9 = 0;
        while (i9 < interfaceC0037FArr.length) {
            int i10 = 0;
            while (i10 < interfaceC0583xArr.length) {
                interfaceC0088p0Arr3[i10] = iArr2[i10] == i9 ? interfaceC0088p0Arr[i10] : null;
                if (iArr3[i10] == i9) {
                    InterfaceC0583x interfaceC0583x2 = interfaceC0583xArr[i10];
                    interfaceC0583x2.getClass();
                    iArr = iArr2;
                    C4708q0 c4708q0 = (C4708q0) this.f115r.get(interfaceC0583x2.mo145l());
                    c4708q0.getClass();
                    interfaceC0583xArr2[i10] = new C0050T(interfaceC0583x2, c4708q0);
                } else {
                    iArr = iArr2;
                    interfaceC0583xArr2[i10] = null;
                }
                i10++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            InterfaceC0037F[] interfaceC0037FArr2 = interfaceC0037FArr;
            int i11 = i9;
            long mo71g = interfaceC0037FArr2[i9].mo71g(interfaceC0583xArr2, zArr, interfaceC0088p0Arr3, zArr2, j9);
            if (i11 == 0) {
                j9 = mo71g;
            } else if (mo71g != j9) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z8 = false;
            for (int i12 = 0; i12 < interfaceC0583xArr.length; i12++) {
                if (iArr3[i12] == i11) {
                    InterfaceC0088p0 interfaceC0088p02 = interfaceC0088p0Arr3[i12];
                    interfaceC0088p02.getClass();
                    interfaceC0088p0Arr2[i12] = interfaceC0088p0Arr3[i12];
                    identityHashMap.put(interfaceC0088p02, Integer.valueOf(i11));
                    z8 = true;
                } else if (iArr4[i12] == i11) {
                    AbstractC3489c.m6426F(interfaceC0088p0Arr3[i12] == null);
                }
            }
            if (z8) {
                arrayList.add(interfaceC0037FArr2[i11]);
            }
            i9 = i11 + 1;
            interfaceC0037FArr = interfaceC0037FArr2;
            iArr2 = iArr4;
        }
        System.arraycopy(interfaceC0088p0Arr2, 0, interfaceC0088p0Arr, 0, length2);
        this.f118u = (InterfaceC0037F[]) arrayList.toArray(new InterfaceC0037F[0]);
        AbstractList m13974F = AbstractC8367u.m13974F(new C0061c(1), arrayList);
        this.f113p.getClass();
        this.f119v = new C0085o(arrayList, m13974F);
        return j9;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        return Collections.EMPTY_LIST;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        ArrayList arrayList = this.f114q;
        if (arrayList.isEmpty()) {
            return this.f119v.mo157j(c7415q);
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((InterfaceC0037F) arrayList.get(i8)).mo157j(c7415q);
        }
        return false;
    }

    @Override // p003A2.InterfaceC0036E
    /* renamed from: k */
    public final void mo68k(InterfaceC0037F interfaceC0037F) {
        ArrayList arrayList = this.f114q;
        arrayList.remove(interfaceC0037F);
        if (arrayList.isEmpty()) {
            InterfaceC0037F[] interfaceC0037FArr = this.f110m;
            int i8 = 0;
            for (InterfaceC0037F interfaceC0037F2 : interfaceC0037FArr) {
                i8 += interfaceC0037F2.mo74o().f58a;
            }
            C4708q0[] c4708q0Arr = new C4708q0[i8];
            int i9 = 0;
            for (int i10 = 0; i10 < interfaceC0037FArr.length; i10++) {
                C0031B0 mo74o = interfaceC0037FArr[i10].mo74o();
                int i11 = mo74o.f58a;
                int i12 = 0;
                while (i12 < i11) {
                    C4708q0 m43a = mo74o.m43a(i12);
                    int i13 = m43a.f18449a;
                    C4711s[] c4711sArr = new C4711s[i13];
                    for (int i14 = 0; i14 < i13; i14++) {
                        C4711s c4711s = m43a.f18452d[i14];
                        C4709r m7810a = c4711s.m7810a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i10);
                        sb.append(":");
                        String str = c4711s.f18551a;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        m7810a.f18468a = sb.toString();
                        c4711sArr[i14] = new C4711s(m7810a);
                    }
                    C4708q0 c4708q0 = new C4708q0(i10 + ":" + m43a.f18450b, c4711sArr);
                    this.f115r.put(c4708q0, m43a);
                    c4708q0Arr[i9] = c4708q0;
                    i12++;
                    i9++;
                }
            }
            this.f117t = new C0031B0(c4708q0Arr);
            InterfaceC0036E interfaceC0036E = this.f116s;
            interfaceC0036E.getClass();
            interfaceC0036E.mo68k(this);
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        return this.f119v.mo158l();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        long j8 = -9223372036854775807L;
        for (InterfaceC0037F interfaceC0037F : this.f118u) {
            long mo73m = interfaceC0037F.mo73m();
            if (mo73m != -9223372036854775807L) {
                if (j8 == -9223372036854775807L) {
                    for (InterfaceC0037F interfaceC0037F2 : this.f118u) {
                        if (interfaceC0037F2 == interfaceC0037F) {
                            break;
                        }
                        if (interfaceC0037F2.mo77t(mo73m) != mo73m) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j8 = mo73m;
                } else if (mo73m != j8) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j8 != -9223372036854775807L && interfaceC0037F.mo77t(j8) != j8) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        C0031B0 c0031b0 = this.f117t;
        c0031b0.getClass();
        return c0031b0;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        return this.f119v.mo159p();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        for (InterfaceC0037F interfaceC0037F : this.f110m) {
            interfaceC0037F.mo75r();
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        for (InterfaceC0037F interfaceC0037F : this.f118u) {
            interfaceC0037F.mo76s(j8, z8);
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        long mo77t = this.f118u[0].mo77t(j8);
        int i8 = 1;
        while (true) {
            InterfaceC0037F[] interfaceC0037FArr = this.f118u;
            if (i8 >= interfaceC0037FArr.length) {
                return mo77t;
            }
            if (interfaceC0037FArr[i8].mo77t(mo77t) != mo77t) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i8++;
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        this.f119v.mo160u(j8);
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public final void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        InterfaceC0036E interfaceC0036E = this.f116s;
        interfaceC0036E.getClass();
        interfaceC0036E.mo161v(this);
    }
}
