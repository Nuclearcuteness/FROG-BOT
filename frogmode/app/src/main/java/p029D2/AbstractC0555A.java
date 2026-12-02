package p029D2;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p003A2.C0031B0;
import p003A2.C0039H;
import p003A2.C0044M;
import p037E2.InterfaceC0722d;
import p058G5.AbstractC1302e;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4708q0;
import p172U1.C4710r0;
import p172U1.C4714t0;
import p199X1.AbstractC5617G;
import p241b7.AbstractC6437i;
import p271f3.AbstractC7166j;
import p279g2.C7469w0;
import p279g2.InterfaceC7465u0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: D2.A */
/* loaded from: classes3.dex */
public abstract class AbstractC0555A extends AbstractC0558D {
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02c9, code lost:
    
        if (p301i6.AbstractC8304C.f35887a.mo13892d(r5.f2008n, r12.f2008n).mo13892d(r5.f2007m, r12.f2007m).mo13894f() > 0) goto L148;
     */
    /* JADX WARN: Removed duplicated region for block: B:250:0x049c  */
    /* JADX WARN: Type inference failed for: r14v0, types: [int[], java.lang.Cloneable] */
    @Override // p029D2.AbstractC0558D
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0559E mo1371g(InterfaceC7465u0[] interfaceC7465u0Arr, C0031B0 c0031b0, C0039H c0039h, AbstractC4706p0 abstractC4706p0) {
        final C0572m c0572m;
        C0031B0[] c0031b0Arr;
        int[] iArr;
        final boolean z8;
        String str;
        int i8;
        Pair m1426q;
        String str2;
        Pair m1426q2;
        CaptioningManager captioningManager;
        Locale locale;
        C0031B0[] c0031b0Arr2;
        int i9;
        InterfaceC0583x[] interfaceC0583xArr;
        int i10;
        C8354n0 c8354n0;
        C0581v c0581v;
        int i11;
        C0031B0[] c0031b0Arr3;
        int[] iArr2;
        C0581v c0581v2;
        int[] iArr3;
        int i12;
        Context context;
        int[] iArr4;
        int i13 = 5;
        int[] iArr5 = new int[interfaceC7465u0Arr.length + 1];
        int length = interfaceC7465u0Arr.length + 1;
        C4708q0[][] c4708q0Arr = new C4708q0[length][];
        int[][][] iArr6 = new int[interfaceC7465u0Arr.length + 1][][];
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = c0031b0.f58a;
            c4708q0Arr[i14] = new C4708q0[i15];
            iArr6[i14] = new int[i15][];
        }
        int length2 = interfaceC7465u0Arr.length;
        final ?? r14 = new int[length2];
        for (int i16 = 0; i16 < length2; i16++) {
            r14[i16] = interfaceC7465u0Arr[i16].mo5970q();
        }
        int i17 = 0;
        while (i17 < c0031b0.f58a) {
            C4708q0 m43a = c0031b0.m43a(i17);
            boolean z9 = m43a.f18451c == i13;
            int length3 = interfaceC7465u0Arr.length;
            int i18 = 0;
            boolean z10 = true;
            for (int i19 = 0; i19 < interfaceC7465u0Arr.length; i19++) {
                InterfaceC7465u0 interfaceC7465u0 = interfaceC7465u0Arr[i19];
                int i20 = 0;
                for (int i21 = 0; i21 < m43a.f18449a; i21++) {
                    i20 = Math.max(i20, interfaceC7465u0.mo1097j(m43a.f18452d[i21]) & 7);
                }
                boolean z11 = iArr5[i19] == 0;
                if (i20 > i18 || (i20 == i18 && z9 && !z10 && z11)) {
                    z10 = z11;
                    i18 = i20;
                    length3 = i19;
                }
            }
            if (length3 == interfaceC7465u0Arr.length) {
                iArr4 = new int[m43a.f18449a];
            } else {
                InterfaceC7465u0 interfaceC7465u02 = interfaceC7465u0Arr[length3];
                int[] iArr7 = new int[m43a.f18449a];
                for (int i22 = 0; i22 < m43a.f18449a; i22++) {
                    iArr7[i22] = interfaceC7465u02.mo1097j(m43a.f18452d[i22]);
                }
                iArr4 = iArr7;
            }
            int i23 = iArr5[length3];
            c4708q0Arr[length3][i23] = m43a;
            iArr6[length3][i23] = iArr4;
            iArr5[length3] = i23 + 1;
            i17++;
            i13 = 5;
        }
        C0031B0[] c0031b0Arr4 = new C0031B0[interfaceC7465u0Arr.length];
        String[] strArr = new String[interfaceC7465u0Arr.length];
        int[] iArr8 = new int[interfaceC7465u0Arr.length];
        for (int i24 = 0; i24 < interfaceC7465u0Arr.length; i24++) {
            int i25 = iArr5[i24];
            c0031b0Arr4[i24] = new C0031B0((C4708q0[]) AbstractC5617G.m9279X(i25, c4708q0Arr[i24]));
            iArr6[i24] = (int[][]) AbstractC5617G.m9279X(i25, iArr6[i24]);
            strArr[i24] = interfaceC7465u0Arr[i24].getName();
            iArr8[i24] = interfaceC7465u0Arr[i24].mo5968i();
        }
        C0585z c0585z = new C0585z(iArr8, c0031b0Arr4, (int[]) r14, iArr6, new C0031B0((C4708q0[]) AbstractC5617G.m9279X(iArr5[interfaceC7465u0Arr.length], c4708q0Arr[interfaceC7465u0Arr.length])));
        final C0580u c0580u = (C0580u) this;
        synchronized (c0580u.f2084c) {
            c0580u.f2088g = Thread.currentThread();
            c0572m = c0580u.f2087f;
        }
        if (c0580u.f2091j == null && (context = c0580u.f2085d) != null) {
            c0580u.f2091j = Boolean.valueOf(AbstractC5617G.m9274S(context));
        }
        if (c0572m.f2042s0 && Build.VERSION.SDK_INT >= 32 && c0580u.f2089h == null) {
            c0580u.f2089h = new C0575p(c0580u.f2085d, c0580u, c0580u.f2091j);
        }
        int i26 = c0585z.f2095a;
        C0581v[] c0581vArr = new C0581v[i26];
        int i27 = 0;
        while (true) {
            c0031b0Arr = (C0031B0[]) c0585z.f2098d;
            iArr = (int[]) c0585z.f2096b;
            if (i27 >= c0585z.f2095a) {
                z8 = false;
                break;
            }
            if (2 == iArr[i27] && c0031b0Arr[i27].f58a > 0) {
                z8 = true;
                break;
            }
            i27++;
        }
        Pair m1426q3 = C0580u.m1426q(1, c0585z, iArr6, new InterfaceC0577r() { // from class: D2.g
            @Override // p029D2.InterfaceC0577r
            /* renamed from: d */
            public final C8354n0 mo90d(int i28, C4708q0 c4708q0, int[] iArr9) {
                C0580u c0580u2 = C0580u.this;
                C0572m c0572m2 = c0572m;
                C0567h c0567h = new C0567h(c0580u2, c0572m2);
                int i29 = r14[i28];
                C8316O c8316o = AbstractC8318Q.f35904n;
                AbstractC8367u.m13979g(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i30 = 0;
                int i31 = 0;
                while (i30 < c4708q0.f18449a) {
                    int i32 = i28;
                    C4708q0 c4708q02 = c4708q0;
                    C0568i c0568i = new C0568i(i32, c4708q02, i30, c0572m2, iArr9[i30], z8, c0567h, i29);
                    int i33 = i31 + 1;
                    int m13903g = AbstractC8312K.m13903g(objArr.length, i33);
                    if (m13903g > objArr.length) {
                        objArr = Arrays.copyOf(objArr, m13903g);
                    }
                    objArr[i31] = c0568i;
                    i30++;
                    i31 = i33;
                    i28 = i32;
                    c4708q0 = c4708q02;
                }
                return AbstractC8318Q.m13920n(i31, objArr);
            }
        }, new C0562c(4));
        if (m1426q3 != null) {
            c0581vArr[((Integer) m1426q3.second).intValue()] = (C0581v) m1426q3.first;
        }
        if (m1426q3 == null) {
            str = null;
        } else {
            C0581v c0581v3 = (C0581v) m1426q3.first;
            str = c0581v3.f2092a.f18452d[c0581v3.f2093b[0]].f18554d;
        }
        int i28 = c0572m.f18682u.f18586a;
        Context context2 = c0580u.f2085d;
        if (i28 == 2) {
            m1426q = null;
            i8 = 2;
        } else {
            i8 = 2;
            m1426q = C0580u.m1426q(2, c0585z, iArr6, new C0565f(c0572m, str, r14, (!c0572m.f18672k || context2 == null) ? null : AbstractC5617G.m9320z(context2)), new C0562c(3));
        }
        boolean z12 = c0572m.f18657A;
        C4714t0 c4714t0 = c0572m.f18682u;
        Pair m1426q4 = ((z12 || m1426q == null) && c4714t0.f18586a != i8) ? C0580u.m1426q(4, c0585z, iArr6, new C0564e(c0572m), new C0562c(i8)) : null;
        if (m1426q4 != null) {
            c0581vArr[((Integer) m1426q4.second).intValue()] = (C0581v) m1426q4.first;
        } else if (m1426q != null) {
            c0581vArr[((Integer) m1426q.second).intValue()] = (C0581v) m1426q.first;
        }
        if (c4714t0.f18586a == 2) {
            m1426q2 = null;
        } else {
            if (!c0572m.f18685x || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                str2 = null;
            } else {
                String str3 = AbstractC5617G.f22445a;
                str2 = locale.toLanguageTag();
            }
            m1426q2 = C0580u.m1426q(3, c0585z, iArr6, new C0044M(c0572m, str, str2, 1), new C0562c(5));
        }
        if (m1426q2 != null) {
            c0581vArr[((Integer) m1426q2.second).intValue()] = (C0581v) m1426q2.first;
        }
        int i29 = 0;
        while (i29 < i26) {
            int i30 = iArr[i29];
            if (i30 == 2 || i30 == 1 || i30 == 3 || i30 == 4) {
                i11 = i29;
                c0031b0Arr3 = c0031b0Arr;
                iArr2 = iArr;
            } else {
                C0031B0 c0031b02 = c0031b0Arr[i29];
                int[][] iArr9 = iArr6[i29];
                if (c4714t0.f18586a == 2) {
                    i11 = i29;
                    c0031b0Arr3 = c0031b0Arr;
                    iArr2 = iArr;
                } else {
                    C4708q0 c4708q0 = null;
                    C0570k c0570k = null;
                    int i31 = 0;
                    int i32 = 0;
                    while (i31 < c0031b02.f58a) {
                        C4708q0 m43a2 = c0031b02.m43a(i31);
                        int[] iArr10 = iArr9[i31];
                        int i33 = i29;
                        C0031B0[] c0031b0Arr5 = c0031b0Arr;
                        C0570k c0570k2 = c0570k;
                        int i34 = 0;
                        while (i34 < m43a2.f18449a) {
                            int i35 = i34;
                            if (AbstractC7166j.m12516j(iArr10[i34], c0572m.f2043t0)) {
                                iArr3 = iArr;
                                C0570k c0570k3 = new C0570k(iArr10[i35], m43a2.f18452d[i35]);
                                if (c0570k2 != null) {
                                    i12 = i31;
                                } else {
                                    i12 = i31;
                                }
                                c0570k2 = c0570k3;
                                c4708q0 = m43a2;
                                i32 = i35;
                            } else {
                                iArr3 = iArr;
                                i12 = i31;
                            }
                            i34 = i35 + 1;
                            iArr = iArr3;
                            i31 = i12;
                        }
                        i31++;
                        i29 = i33;
                        c0031b0Arr = c0031b0Arr5;
                        c0570k = c0570k2;
                    }
                    i11 = i29;
                    c0031b0Arr3 = c0031b0Arr;
                    iArr2 = iArr;
                    if (c4708q0 != null) {
                        c0581v2 = new C0581v(c4708q0, new int[]{i32});
                        c0581vArr[i11] = c0581v2;
                    }
                }
                c0581v2 = null;
                c0581vArr[i11] = c0581v2;
            }
            i29 = i11 + 1;
            c0031b0Arr = c0031b0Arr3;
            iArr = iArr2;
        }
        int i36 = c0585z.f2095a;
        HashMap hashMap = new HashMap();
        int i37 = 0;
        while (true) {
            c0031b0Arr2 = (C0031B0[]) c0585z.f2098d;
            if (i37 >= i36) {
                break;
            }
            C0580u.m1422j(c0031b0Arr2[i37], c0572m, hashMap);
            i37++;
        }
        C0580u.m1422j((C0031B0) c0585z.f2100f, c0572m, hashMap);
        int i38 = 0;
        while (true) {
            i9 = -1;
            if (i38 >= i36) {
                break;
            }
            C4710r0 c4710r0 = (C4710r0) hashMap.get(Integer.valueOf(((int[]) c0585z.f2096b)[i38]));
            if (c4710r0 != null) {
                AbstractC8318Q abstractC8318Q = c4710r0.f18497b;
                if (!abstractC8318Q.isEmpty()) {
                    C0031B0 c0031b03 = c0031b0Arr2[i38];
                    C4708q0 c4708q02 = c4710r0.f18496a;
                    if (c0031b03.m44b(c4708q02) != -1) {
                        c0581v = new C0581v(c4708q02, AbstractC6437i.m11026P(abstractC8318Q));
                        c0581vArr[i38] = c0581v;
                    }
                }
                c0581v = null;
                c0581vArr[i38] = c0581v;
            }
            i38++;
        }
        int i39 = c0585z.f2095a;
        for (int i40 = 0; i40 < i39; i40++) {
            C0031B0 c0031b04 = ((C0031B0[]) c0585z.f2098d)[i40];
            Map map = (Map) c0572m.f2045v0.get(i40);
            if (map != null && map.containsKey(c0031b04)) {
                Map map2 = (Map) c0572m.f2045v0.get(i40);
                if (map2 != null && map2.get(c0031b04) != null) {
                    throw new ClassCastException();
                }
                c0581vArr[i40] = null;
            }
        }
        for (int i41 = 0; i41 < i26; i41++) {
            int i42 = ((int[]) c0585z.f2096b)[i41];
            if (c0572m.f2046w0.get(i41) || c0572m.f18661E.contains(Integer.valueOf(i42))) {
                c0581vArr[i41] = null;
            }
        }
        InterfaceC0582w interfaceC0582w = c0580u.f2086e;
        InterfaceC0722d interfaceC0722d = c0580u.f1944b;
        AbstractC3489c.m6427G(interfaceC0722d);
        InterfaceC0583x[] mo1431l = interfaceC0582w.mo1431l(c0581vArr, interfaceC0722d);
        C7469w0[] c7469w0Arr = new C7469w0[i26];
        for (int i43 = 0; i43 < i26; i43++) {
            c7469w0Arr[i43] = (c0572m.f2046w0.get(i43) || c0572m.f18661E.contains(Integer.valueOf(((int[]) c0585z.f2096b)[i43])) || (((int[]) c0585z.f2096b)[i43] != -2 && mo1431l[i43] == null)) ? null : C7469w0.f30766c;
        }
        if (c0572m.f18682u.f18586a != 0) {
            int i44 = 0;
            int i45 = 0;
            while (i44 < c0585z.f2095a) {
                int i46 = ((int[]) c0585z.f2096b)[i44];
                InterfaceC0583x interfaceC0583x = mo1431l[i44];
                int i47 = 1;
                if (i46 == 1 || interfaceC0583x == null) {
                    if (i46 == 1 && interfaceC0583x != null && interfaceC0583x.length() == 1) {
                        i47 = 1;
                        if (C0580u.m1425p(c0572m, iArr6[i44][((C0031B0[]) c0585z.f2098d)[i44].m44b(interfaceC0583x.mo145l())][interfaceC0583x.mo140g(0)], interfaceC0583x.mo146m())) {
                            i45++;
                            i9 = i44;
                        }
                    }
                    i44 += i47;
                }
            }
            if (i45 == 1) {
                int i48 = c0572m.f18682u.f18587b ? 1 : 2;
                C7469w0 c7469w0 = c7469w0Arr[i9];
                c7469w0Arr[i9] = new C7469w0(i48, c7469w0 != null && c7469w0.f30768b);
            }
            Pair create = Pair.create(c7469w0Arr, mo1431l);
            interfaceC0583xArr = (InterfaceC0583x[]) create.second;
            List[] listArr = new List[interfaceC0583xArr.length];
            for (i10 = 0; i10 < interfaceC0583xArr.length; i10++) {
                InterfaceC0583x interfaceC0583x2 = interfaceC0583xArr[i10];
                if (interfaceC0583x2 != null) {
                    c8354n0 = AbstractC8318Q.m13924t(interfaceC0583x2);
                } else {
                    C8316O c8316o = AbstractC8318Q.f35904n;
                    c8354n0 = C8354n0.f35980q;
                }
                listArr[i10] = c8354n0;
            }
            return new C0559E((C7469w0[]) create.first, (InterfaceC0583x[]) create.second, AbstractC1302e.m2730j(c0585z, listArr), c0585z);
        }
        Pair create2 = Pair.create(c7469w0Arr, mo1431l);
        interfaceC0583xArr = (InterfaceC0583x[]) create2.second;
        List[] listArr2 = new List[interfaceC0583xArr.length];
        while (i10 < interfaceC0583xArr.length) {
        }
        return new C0559E((C7469w0[]) create2.first, (InterfaceC0583x[]) create2.second, AbstractC1302e.m2730j(c0585z, listArr2), c0585z);
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: e */
    public final void mo1370e(C0585z c0585z) {
    }
}
