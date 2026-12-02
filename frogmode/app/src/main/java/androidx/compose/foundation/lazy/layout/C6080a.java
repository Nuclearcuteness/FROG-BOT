package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p035E.C0647D;
import p035E.C0649F;
import p035E.C0650G;
import p035E.C0651H;
import p035E.C0652I;
import p035E.C0659P;
import p035E.C0697o;
import p035E.C0698o0;
import p035E.C0714y;
import p035E.InterfaceC0660Q;
import p035E.InterfaceC0664V;
import p035E.InterfaceC0665W;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1153v;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p140Q3.AbstractC3656a;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p244c1.C6454i;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7738q;
import p340m7.C10207e;
import p359p0.InterfaceC10501I;
import p384s.AbstractC10815F;
import p384s.AbstractC10816G;
import p384s.C10812C;
import p384s.C10846z;
import p385s0.C10849c;
import p407v.C11368e0;

/* renamed from: androidx.compose.foundation.lazy.layout.a */
/* loaded from: classes.dex */
public final class C6080a {

    /* renamed from: a */
    public final C10846z f24423a;

    /* renamed from: b */
    public InterfaceC0660Q f24424b;

    /* renamed from: c */
    public int f24425c;

    /* renamed from: d */
    public final C10812C f24426d;

    /* renamed from: e */
    public final ArrayList f24427e;

    /* renamed from: f */
    public final ArrayList f24428f;

    /* renamed from: g */
    public final ArrayList f24429g;

    /* renamed from: h */
    public final ArrayList f24430h;

    /* renamed from: i */
    public final ArrayList f24431i;

    /* renamed from: j */
    public C0649F f24432j;

    /* renamed from: k */
    public final InterfaceC7738q f24433k;

    public C6080a() {
        long[] jArr = AbstractC10815F.f46021a;
        this.f24423a = new C10846z();
        int i8 = AbstractC10816G.f46022a;
        this.f24426d = new C10812C();
        this.f24427e = new ArrayList();
        this.f24428f = new ArrayList();
        this.f24429g = new ArrayList();
        this.f24430h = new ArrayList();
        this.f24431i = new ArrayList();
        this.f24433k = new AbstractC1368Y(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement

            /* renamed from: m */
            public final C6080a f24416m;

            {
                this.f24416m = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && AbstractC5444k.m9023c(this.f24416m, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).f24416m);
            }

            public final int hashCode() {
                return this.f24416m.hashCode();
            }

            @Override // p062H0.AbstractC1368Y
            /* renamed from: i */
            public final AbstractC7737p mo2971i() {
                C0649F c0649f = new C0649F();
                c0649f.f2309z = this.f24416m;
                return c0649f;
            }

            @Override // p062H0.AbstractC1368Y
            /* renamed from: o */
            public final void mo2972o(AbstractC7737p abstractC7737p) {
                C0649F c0649f = (C0649F) abstractC7737p;
                C6080a c6080a = c0649f.f2309z;
                C6080a c6080a2 = this.f24416m;
                if (AbstractC5444k.m9023c(c6080a, c6080a2) || !c0649f.f31625m.f31637y) {
                    return;
                }
                c0649f.f2309z.m10237f();
                c6080a2.f24432j = c0649f;
                c0649f.f2309z = c6080a2;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.f24416m + ')';
            }
        };
    }

    /* renamed from: c */
    public static void m10231c(InterfaceC0664V interfaceC0664V, int i8, C0650G c0650g) {
        int i9 = 0;
        long mo1003f = interfaceC0664V.mo1003f(0);
        long m11107a = interfaceC0664V.mo1000c() ? C6454i.m11107a(0, i8, 1, mo1003f) : C6454i.m11107a(i8, 0, 2, mo1003f);
        C0647D[] c0647dArr = c0650g.f2310a;
        int length = c0647dArr.length;
        int i10 = 0;
        while (i9 < length) {
            C0647D c0647d = c0647dArr[i9];
            int i11 = i10 + 1;
            if (c0647d != null) {
                c0647d.f2301j = C6454i.m11110d(m11107a, C6454i.m11109c(interfaceC0664V.mo1003f(i10), mo1003f));
            }
            i9++;
            i10 = i11;
        }
    }

    /* renamed from: h */
    public static int m10232h(int[] iArr, InterfaceC0664V interfaceC0664V) {
        int mo1006i = interfaceC0664V.mo1006i();
        int mo1004g = interfaceC0664V.mo1004g() + mo1006i;
        int i8 = 0;
        while (mo1006i < mo1004g) {
            int mo1002e = interfaceC0664V.mo1002e() + iArr[mo1006i];
            iArr[mo1006i] = mo1002e;
            i8 = Math.max(i8, mo1002e);
            mo1006i++;
        }
        return i8;
    }

    /* renamed from: a */
    public final C0647D m10233a(int i8, Object obj) {
        C0650G c0650g = (C0650G) this.f24423a.m17466e(obj);
        if (c0650g != null) {
            return c0650g.f2310a[i8];
        }
        return null;
    }

    /* renamed from: b */
    public final long m10234b() {
        ArrayList arrayList = this.f24431i;
        int size = arrayList.size();
        long j8 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            C0647D c0647d = (C0647D) arrayList.get(i8);
            C10849c c10849c = c0647d.f2303l;
            if (c10849c != null) {
                j8 = AbstractC3487a.m6332g(Math.max((int) (j8 >> 32), ((int) (c0647d.f2301j >> 32)) + ((int) (c10849c.f46148t >> 32))), Math.max((int) (j8 & 4294967295L), ((int) (c0647d.f2301j & 4294967295L)) + ((int) (c10849c.f46148t & 4294967295L))));
            }
        }
        return j8;
    }

    /* renamed from: d */
    public final void m10235d(int i8, int i9, int i10, ArrayList arrayList, C0698o0 c0698o0, InterfaceC0665W interfaceC0665W, boolean z8, boolean z9, int i11, boolean z10, int i12, int i13, C10207e c10207e, InterfaceC10501I interfaceC10501I) {
        C10846z c10846z;
        Object obj;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C0698o0 c0698o02;
        ArrayList arrayList5;
        ArrayList arrayList6;
        C10812C c10812c;
        boolean z11;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int mo1002e;
        int i19;
        ArrayList arrayList7;
        long[] jArr;
        ArrayList arrayList8;
        long j8;
        int i20;
        long[] jArr2;
        C0647D[] c0647dArr;
        C0647D[] c0647dArr2;
        int i21;
        int i22;
        int i23;
        C10812C c10812c2;
        int i24;
        C10812C c10812c3;
        long j9;
        InterfaceC0660Q interfaceC0660Q = this.f24424b;
        this.f24424b = c0698o0;
        int size = arrayList.size();
        int i25 = 0;
        loop0: while (true) {
            c10846z = this.f24423a;
            if (i25 < size) {
                InterfaceC0664V interfaceC0664V = (InterfaceC0664V) arrayList.get(i25);
                int mo999b = interfaceC0664V.mo999b();
                obj = null;
                for (int i26 = 0; i26 < mo999b; i26++) {
                    Object mo1005h = interfaceC0664V.mo1005h(i26);
                    if ((mo1005h instanceof C0697o ? (C0697o) mo1005h : null) != null) {
                        break loop0;
                    }
                }
                i25++;
            } else {
                obj = null;
                if (c10846z.f46122e == 0) {
                    m10237f();
                    return;
                }
            }
        }
        int i27 = this.f24425c;
        InterfaceC0664V interfaceC0664V2 = (InterfaceC0664V) AbstractC1147p.m2301M0(arrayList);
        this.f24425c = interfaceC0664V2 != null ? interfaceC0664V2.getIndex() : 0;
        long m6465j = z8 ? AbstractC3489c.m6465j(0, i8) : AbstractC3489c.m6465j(i8, 0);
        boolean z12 = z9 || !z10;
        Object[] objArr = c10846z.f46119b;
        long[] jArr3 = c10846z.f46118a;
        int length = jArr3.length - 2;
        C10812C c10812c4 = this.f24426d;
        if (length >= 0) {
            int i28 = 0;
            while (true) {
                long j10 = jArr3[i28];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i29 = 8 - ((~(i28 - length)) >>> 31);
                    for (int i30 = 0; i30 < i29; i30++) {
                        if ((j10 & 255) < 128) {
                            j9 = j10;
                            c10812c4.m17351a(objArr[(i28 << 3) + i30]);
                        } else {
                            j9 = j10;
                        }
                        j10 = j9 >> 8;
                    }
                    if (i29 != 8) {
                        break;
                    }
                }
                if (i28 == length) {
                    break;
                } else {
                    i28++;
                }
            }
        }
        int size2 = arrayList.size();
        int i31 = 0;
        while (true) {
            arrayList2 = this.f24431i;
            arrayList3 = this.f24428f;
            arrayList4 = this.f24427e;
            if (i31 >= size2) {
                break;
            }
            InterfaceC0664V interfaceC0664V3 = (InterfaceC0664V) arrayList.get(i31);
            c10812c4.m17360j(interfaceC0664V3.getKey());
            int mo999b2 = interfaceC0664V3.mo999b();
            int i32 = size2;
            int i33 = 0;
            while (true) {
                if (i33 >= mo999b2) {
                    i23 = i31;
                    c10812c2 = c10812c4;
                    m10236e(interfaceC0664V3.getKey());
                    break;
                }
                i23 = i31;
                Object mo1005h2 = interfaceC0664V3.mo1005h(i33);
                int i34 = i33;
                if ((mo1005h2 instanceof C0697o ? (C0697o) mo1005h2 : obj) != null) {
                    C0650G c0650g = (C0650G) c10846z.m17466e(interfaceC0664V3.getKey());
                    int mo1532b = interfaceC0660Q != null ? interfaceC0660Q.mo1532b(interfaceC0664V3.getKey()) : -1;
                    boolean z13 = mo1532b == -1 && interfaceC0660Q != null;
                    if (c0650g == null) {
                        C0650G c0650g2 = new C0650G(this);
                        C0650G.m1515b(c0650g2, interfaceC0664V3, c10207e, interfaceC10501I, i12, i13);
                        c10846z.m17470i(interfaceC0664V3.getKey(), c0650g2);
                        if (interfaceC0664V3.getIndex() == mo1532b || mo1532b == -1) {
                            long mo1003f = interfaceC0664V3.mo1003f(0);
                            m10231c(interfaceC0664V3, (int) (interfaceC0664V3.mo1000c() ? mo1003f & 4294967295L : mo1003f >> 32), c0650g2);
                            if (z13) {
                                C0647D[] c0647dArr3 = c0650g2.f2310a;
                                for (C0647D c0647d : c0647dArr3) {
                                    if (c0647d != null) {
                                        c0647d.m1510a();
                                    }
                                }
                            }
                        } else if (mo1532b < i27) {
                            arrayList4.add(interfaceC0664V3);
                        } else {
                            arrayList3.add(interfaceC0664V3);
                        }
                    } else if (z12) {
                        C0650G.m1515b(c0650g, interfaceC0664V3, c10207e, interfaceC10501I, i12, i13);
                        C0647D[] c0647dArr4 = c0650g.f2310a;
                        int length2 = c0647dArr4.length;
                        int i35 = 0;
                        while (i35 < length2) {
                            boolean z14 = z13;
                            C0647D c0647d2 = c0647dArr4[i35];
                            C0647D[] c0647dArr5 = c0647dArr4;
                            int i36 = length2;
                            if (c0647d2 != null) {
                                long j11 = c0647d2.f2301j;
                                int i37 = C0647D.f2291r;
                                i24 = i35;
                                c10812c3 = c10812c4;
                                if (!C6454i.m11108b(j11, AbstractC3656a.m6778C())) {
                                    c0647d2.f2301j = C6454i.m11110d(c0647d2.f2301j, m6465j);
                                }
                            } else {
                                i24 = i35;
                                c10812c3 = c10812c4;
                            }
                            i35 = i24 + 1;
                            c0647dArr4 = c0647dArr5;
                            length2 = i36;
                            z13 = z14;
                            c10812c4 = c10812c3;
                        }
                        c10812c2 = c10812c4;
                        if (z13) {
                            for (C0647D c0647d3 : c0650g.f2310a) {
                                if (c0647d3 != null) {
                                    if (c0647d3.m1511b()) {
                                        arrayList2.remove(c0647d3);
                                        C0649F c0649f = this.f24432j;
                                        if (c0649f != null) {
                                            AbstractC1382g.m3009j(c0649f);
                                        }
                                    }
                                    c0647d3.m1510a();
                                }
                            }
                        }
                        m10238g(interfaceC0664V3, false);
                    }
                    c10812c2 = c10812c4;
                } else {
                    i33 = i34 + 1;
                    i31 = i23;
                }
            }
            i31 = i23 + 1;
            c10812c4 = c10812c2;
            size2 = i32;
        }
        int i38 = i11;
        C10812C c10812c5 = c10812c4;
        int[] iArr = new int[i38];
        for (int i39 = 0; i39 < i38; i39++) {
            iArr[i39] = 0;
        }
        if (z12 && interfaceC0660Q != null) {
            if (arrayList4.isEmpty()) {
                i21 = 1;
                i22 = 0;
            } else {
                int i40 = 1;
                if (arrayList4.size() > 1) {
                    AbstractC1153v.m2357t0(new C0651H(interfaceC0660Q, i40), arrayList4);
                }
                int size3 = arrayList4.size();
                for (int i41 = 0; i41 < size3; i41++) {
                    InterfaceC0664V interfaceC0664V4 = (InterfaceC0664V) arrayList4.get(i41);
                    int m10232h = i12 - m10232h(iArr, interfaceC0664V4);
                    Object m17466e = c10846z.m17466e(interfaceC0664V4.getKey());
                    AbstractC5444k.m9025e(m17466e);
                    m10231c(interfaceC0664V4, m10232h, (C0650G) m17466e);
                    m10238g(interfaceC0664V4, false);
                }
                i21 = 1;
                i22 = 0;
                Arrays.fill(iArr, 0, i38, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > i21) {
                    AbstractC1153v.m2357t0(new C0651H(interfaceC0660Q, i22), arrayList3);
                }
                int size4 = arrayList3.size();
                for (int i42 = 0; i42 < size4; i42++) {
                    InterfaceC0664V interfaceC0664V5 = (InterfaceC0664V) arrayList3.get(i42);
                    int m10232h2 = (m10232h(iArr, interfaceC0664V5) + i13) - interfaceC0664V5.mo1002e();
                    Object m17466e2 = c10846z.m17466e(interfaceC0664V5.getKey());
                    AbstractC5444k.m9025e(m17466e2);
                    m10231c(interfaceC0664V5, m10232h2, (C0650G) m17466e2);
                    m10238g(interfaceC0664V5, false);
                }
                Arrays.fill(iArr, 0, i38, 0);
            }
        }
        Object[] objArr2 = c10812c5.f46015b;
        long[] jArr4 = c10812c5.f46014a;
        int length3 = jArr4.length - 2;
        ArrayList arrayList9 = this.f24430h;
        ArrayList arrayList10 = this.f24429g;
        if (length3 >= 0) {
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            c10812c = c10812c5;
            int i43 = 0;
            while (true) {
                long j12 = jArr4[i43];
                z11 = z12;
                Object[] objArr3 = objArr2;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i44 = 8 - ((~(i43 - length3)) >>> 31);
                    int i45 = 0;
                    while (i45 < i44) {
                        if ((j12 & 255) < 128) {
                            j8 = j12;
                            Object obj2 = objArr3[(i43 << 3) + i45];
                            Object m17466e3 = c10846z.m17466e(obj2);
                            AbstractC5444k.m9025e(m17466e3);
                            C0650G c0650g3 = (C0650G) m17466e3;
                            i20 = i45;
                            jArr2 = jArr4;
                            int mo1532b2 = c0698o0.mo1532b(obj2);
                            int min = Math.min(i38, c0650g3.f2314e);
                            c0650g3.f2314e = min;
                            c0650g3.f2313d = Math.min(i38 - min, c0650g3.f2313d);
                            if (mo1532b2 == -1) {
                                C0647D[] c0647dArr6 = c0650g3.f2310a;
                                int length4 = c0647dArr6.length;
                                int i46 = 0;
                                boolean z15 = false;
                                int i47 = 0;
                                while (i46 < length4) {
                                    int i48 = i46;
                                    C0647D c0647d4 = c0647dArr6[i48];
                                    int i49 = i47 + 1;
                                    if (c0647d4 != null) {
                                        if (c0647d4.m1511b()) {
                                            c0647dArr2 = c0647dArr6;
                                        } else {
                                            c0647dArr2 = c0647dArr6;
                                            if (((Boolean) c0647d4.f2300i.getValue()).booleanValue()) {
                                                c0647d4.m1512c();
                                                c0650g3.f2310a[i47] = obj;
                                                arrayList2.remove(c0647d4);
                                                C0649F c0649f2 = this.f24432j;
                                                if (c0649f2 != null) {
                                                    AbstractC1382g.m3009j(c0649f2);
                                                }
                                            } else {
                                                if (c0647d4.f2303l != null) {
                                                    c0647d4.m1511b();
                                                }
                                                if (c0647d4.m1511b()) {
                                                    arrayList2.add(c0647d4);
                                                    C0649F c0649f3 = this.f24432j;
                                                    if (c0649f3 != null) {
                                                        AbstractC1382g.m3009j(c0649f3);
                                                    }
                                                } else {
                                                    c0647d4.m1512c();
                                                    c0650g3.f2310a[i47] = obj;
                                                }
                                            }
                                        }
                                        z15 = true;
                                        i46 = i48 + 1;
                                        i47 = i49;
                                        c0647dArr6 = c0647dArr2;
                                    } else {
                                        c0647dArr2 = c0647dArr6;
                                    }
                                    i46 = i48 + 1;
                                    i47 = i49;
                                    c0647dArr6 = c0647dArr2;
                                }
                                if (!z15) {
                                    m10236e(obj2);
                                }
                                arrayList8 = arrayList2;
                            } else {
                                C6446a c6446a = c0650g3.f2311b;
                                AbstractC5444k.m9025e(c6446a);
                                arrayList8 = arrayList2;
                                InterfaceC0664V mo995a = interfaceC0665W.mo995a(mo1532b2, c0650g3.f2313d, c0650g3.f2314e, c6446a.f25979a);
                                mo995a.mo1001d();
                                C0647D[] c0647dArr7 = c0650g3.f2310a;
                                int length5 = c0647dArr7.length;
                                int i50 = 0;
                                while (true) {
                                    if (i50 < length5) {
                                        int i51 = i50;
                                        C0647D c0647d5 = c0647dArr7[i51];
                                        if (c0647d5 != null) {
                                            c0647dArr = c0647dArr7;
                                            if (((Boolean) c0647d5.f2297f.getValue()).booleanValue()) {
                                                break;
                                            }
                                        } else {
                                            c0647dArr = c0647dArr7;
                                        }
                                        i50 = i51 + 1;
                                        c0647dArr7 = c0647dArr;
                                    } else if (interfaceC0660Q != null && mo1532b2 == interfaceC0660Q.mo1532b(obj2)) {
                                        m10236e(obj2);
                                    }
                                }
                                c0650g3.m1516a(mo995a, c10207e, interfaceC10501I, i12, i13, c0650g3.f2312c);
                                if (mo1532b2 < this.f24425c) {
                                    arrayList10.add(mo995a);
                                } else {
                                    arrayList9.add(mo995a);
                                }
                            }
                        } else {
                            arrayList8 = arrayList2;
                            j8 = j12;
                            i20 = i45;
                            jArr2 = jArr4;
                        }
                        j12 = j8 >> 8;
                        i38 = i11;
                        i45 = i20 + 1;
                        arrayList2 = arrayList8;
                        jArr4 = jArr2;
                    }
                    c0698o02 = c0698o0;
                    arrayList7 = arrayList2;
                    jArr = jArr4;
                    i14 = 1;
                    if (i44 != 8) {
                        break;
                    }
                } else {
                    c0698o02 = c0698o0;
                    arrayList7 = arrayList2;
                    jArr = jArr4;
                    i14 = 1;
                }
                if (i43 == length3) {
                    break;
                }
                i43 += i14;
                i38 = i11;
                arrayList2 = arrayList7;
                z12 = z11;
                objArr2 = objArr3;
                jArr4 = jArr;
            }
        } else {
            c0698o02 = c0698o0;
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            c10812c = c10812c5;
            z11 = z12;
            i14 = 1;
        }
        if (arrayList10.isEmpty()) {
            i15 = i9;
            i16 = i10;
            i17 = 1;
            i18 = 0;
        } else {
            if (arrayList10.size() > i14) {
                AbstractC1153v.m2357t0(new C0652I(c0698o02, i14), arrayList10);
            }
            int size5 = arrayList10.size();
            for (int i52 = 0; i52 < size5; i52++) {
                InterfaceC0664V interfaceC0664V6 = (InterfaceC0664V) arrayList10.get(i52);
                Object m17466e4 = c10846z.m17466e(interfaceC0664V6.getKey());
                AbstractC5444k.m9025e(m17466e4);
                C0650G c0650g4 = (C0650G) m17466e4;
                int m10232h3 = m10232h(iArr, interfaceC0664V6);
                if (z9) {
                    InterfaceC0664V interfaceC0664V7 = (InterfaceC0664V) AbstractC1147p.m2299K0(arrayList);
                    long mo1003f2 = interfaceC0664V7.mo1003f(0);
                    i19 = interfaceC0664V7.mo1000c() ? (int) (mo1003f2 & 4294967295L) : (int) (mo1003f2 >> 32);
                } else {
                    i19 = c0650g4.f2315f;
                }
                interfaceC0664V6.mo1008k(i19 - m10232h3, c0650g4.f2312c, i9, i10);
                if (z11) {
                    m10238g(interfaceC0664V6, true);
                }
            }
            i15 = i9;
            i16 = i10;
            i17 = 1;
            i18 = 0;
            Arrays.fill(iArr, 0, i11, 0);
        }
        if (!arrayList9.isEmpty()) {
            if (arrayList9.size() > i17) {
                AbstractC1153v.m2357t0(new C0652I(c0698o02, i18), arrayList9);
            }
            int size6 = arrayList9.size();
            for (int i53 = 0; i53 < size6; i53++) {
                InterfaceC0664V interfaceC0664V8 = (InterfaceC0664V) arrayList9.get(i53);
                Object m17466e5 = c10846z.m17466e(interfaceC0664V8.getKey());
                AbstractC5444k.m9025e(m17466e5);
                C0650G c0650g5 = (C0650G) m17466e5;
                int m10232h4 = m10232h(iArr, interfaceC0664V8);
                if (z9) {
                    InterfaceC0664V interfaceC0664V9 = (InterfaceC0664V) AbstractC1147p.m2307S0(arrayList);
                    long mo1003f3 = interfaceC0664V9.mo1003f(0);
                    mo1002e = (int) (interfaceC0664V9.mo1000c() ? mo1003f3 & 4294967295L : mo1003f3 >> 32);
                } else {
                    mo1002e = c0650g5.f2316g - interfaceC0664V8.mo1002e();
                }
                interfaceC0664V8.mo1008k(mo1002e + m10232h4, c0650g5.f2312c, i15, i16);
                if (z11) {
                    m10238g(interfaceC0664V8, true);
                }
            }
        }
        Collections.reverse(arrayList10);
        arrayList.addAll(0, arrayList10);
        arrayList.addAll(arrayList9);
        arrayList6.clear();
        arrayList5.clear();
        arrayList10.clear();
        arrayList9.clear();
        c10812c.m17352b();
    }

    /* renamed from: e */
    public final void m10236e(Object obj) {
        C0647D[] c0647dArr;
        C0650G c0650g = (C0650G) this.f24423a.m17468g(obj);
        if (c0650g == null || (c0647dArr = c0650g.f2310a) == null) {
            return;
        }
        for (C0647D c0647d : c0647dArr) {
            if (c0647d != null) {
                c0647d.m1512c();
            }
        }
    }

    /* renamed from: f */
    public final void m10237f() {
        C10846z c10846z = this.f24423a;
        if (c10846z.f46122e != 0) {
            Object[] objArr = c10846z.f46120c;
            long[] jArr = c10846z.f46118a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i8 = 0;
                while (true) {
                    long j8 = jArr[i8];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8 - ((~(i8 - length)) >>> 31);
                        for (int i10 = 0; i10 < i9; i10++) {
                            if ((255 & j8) < 128) {
                                for (C0647D c0647d : ((C0650G) objArr[(i8 << 3) + i10]).f2310a) {
                                    if (c0647d != null) {
                                        c0647d.m1512c();
                                    }
                                }
                            }
                            j8 >>= 8;
                        }
                        if (i9 != 8) {
                            break;
                        }
                    }
                    if (i8 == length) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            c10846z.m17462a();
        }
        this.f24424b = C0659P.f2339m;
        this.f24425c = -1;
    }

    /* renamed from: g */
    public final void m10238g(InterfaceC0664V interfaceC0664V, boolean z8) {
        Object m17466e = this.f24423a.m17466e(interfaceC0664V.getKey());
        AbstractC5444k.m9025e(m17466e);
        C0647D[] c0647dArr = ((C0650G) m17466e).f2310a;
        int length = c0647dArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            C0647D c0647d = c0647dArr[i8];
            int i10 = i9 + 1;
            if (c0647d != null) {
                long mo1003f = interfaceC0664V.mo1003f(i9);
                long j8 = c0647d.f2301j;
                int i11 = C0647D.f2291r;
                if (!C6454i.m11108b(j8, AbstractC3656a.m6778C()) && !C6454i.m11108b(j8, mo1003f)) {
                    long m11109c = C6454i.m11109c(mo1003f, j8);
                    C11368e0 c11368e0 = c0647d.f2295d;
                    if (c11368e0 != null) {
                        long m11109c2 = C6454i.m11109c(((C6454i) c0647d.f2306o.getValue()).f25992a, m11109c);
                        c0647d.m1514e(m11109c2);
                        c0647d.m1513d(true);
                        c0647d.f2296e = z8;
                        AbstractC7635F.m13243x(c0647d.f2292a, null, null, new C0714y(c0647d, c11368e0, m11109c2, null), 3);
                        c0647d.f2301j = mo1003f;
                    }
                }
                c0647d.f2301j = mo1003f;
            }
            i8++;
            i9 = i10;
        }
    }
}
