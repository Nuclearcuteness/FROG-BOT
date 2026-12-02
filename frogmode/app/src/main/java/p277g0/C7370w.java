package p277g0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p004A3.C0109A;
import p009B0.C0307x;
import p062H0.InterfaceC1397n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5081E;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5153p;
import p188W.InterfaceC5094K0;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p206Y.C5709f;
import p384s.C10812C;
import p384s.C10843w;
import p384s.C10846z;

/* renamed from: g0.w */
/* loaded from: classes.dex */
public final class C7370w {

    /* renamed from: a */
    public final InterfaceC5042c f30209a;

    /* renamed from: b */
    public Object f30210b;

    /* renamed from: c */
    public C10843w f30211c;

    /* renamed from: j */
    public int f30218j;

    /* renamed from: d */
    public int f30212d = -1;

    /* renamed from: e */
    public final C0307x f30213e = new C0307x(11);

    /* renamed from: f */
    public final C10846z f30214f = new C10846z();

    /* renamed from: g */
    public final C10812C f30215g = new C10812C();

    /* renamed from: h */
    public final C5707d f30216h = new C5707d(new C5083F[16]);

    /* renamed from: i */
    public final C5153p f30217i = new C5153p(1, this);

    /* renamed from: k */
    public final C0307x f30219k = new C0307x(11);

    /* renamed from: l */
    public final HashMap f30220l = new HashMap();

    public C7370w(InterfaceC5042c interfaceC5042c) {
        this.f30209a = interfaceC5042c;
    }

    /* renamed from: a */
    public final void m12750a(Object obj, C0109A c0109a, InterfaceC5040a interfaceC5040a) {
        int i8;
        char c6;
        Object obj2 = this.f30210b;
        C10843w c10843w = this.f30211c;
        int i9 = this.f30212d;
        this.f30210b = obj;
        this.f30211c = (C10843w) this.f30214f.m17466e(obj);
        if (this.f30212d == -1) {
            this.f30212d = AbstractC7361n.m12721k().mo12679d();
        }
        C5153p c5153p = this.f30217i;
        C5707d m8551F = AbstractC5157r.m8551F();
        try {
            m8551F.m9502b(c5153p);
            AbstractC7366s.m12744e(interfaceC5040a, c0109a);
            m8551F.m9514n(m8551F.f22632o - 1);
            Object obj3 = this.f30210b;
            AbstractC5444k.m9025e(obj3);
            int i10 = this.f30212d;
            C10843w c10843w2 = this.f30211c;
            if (c10843w2 != null) {
                long[] jArr = c10843w2.f46104a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j8 = jArr[i11];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j8 & 255) < 128) {
                                    int i14 = (i11 << 3) + i13;
                                    c6 = '\b';
                                    Object obj4 = c10843w2.f46105b[i14];
                                    i8 = i13;
                                    boolean z8 = c10843w2.f46106c[i14] != i10;
                                    if (z8) {
                                        m12753d(obj3, obj4);
                                    }
                                    if (z8) {
                                        c10843w2.m17452f(i14);
                                    }
                                } else {
                                    i8 = i13;
                                    c6 = '\b';
                                }
                                j8 >>= c6;
                                i13 = i8 + 1;
                            }
                            if (i12 != 8) {
                                break;
                            }
                        }
                        if (i11 == length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
            this.f30210b = obj2;
            this.f30211c = c10843w;
            this.f30212d = i9;
        } catch (Throwable th) {
            m8551F.m9514n(m8551F.f22632o - 1);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
    
        if (((p277g0.AbstractC7342B) r15).m12672d(2) == false) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0530 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m12751b(Set set) {
        C0307x c0307x;
        char c6;
        long j8;
        boolean z8;
        Iterator it;
        String str;
        Object m17466e;
        int i8;
        Object m17466e2;
        Object[] objArr;
        Iterator it2;
        String str2;
        int i9;
        Object[] objArr2;
        long j9;
        int i10;
        Object[] objArr3;
        int i11;
        C0307x c0307x2;
        int i12;
        C0307x c0307x3;
        C10843w c10843w;
        long[] jArr;
        C0307x c0307x4;
        int i13;
        long[] jArr2;
        int i14;
        C0307x c0307x5;
        C0307x c0307x6;
        int i15;
        int i16;
        long j10;
        Object m17466e3;
        long[] jArr3;
        long[] jArr4;
        C0307x c0307x7;
        Object[] objArr4;
        C0307x c0307x8;
        C0307x c0307x9;
        int i17;
        long j11;
        Object[] objArr5;
        long j12;
        HashMap hashMap = this.f30220l;
        boolean z9 = set instanceof C5709f;
        C5112U c5112u = C5112U.f20651r;
        String str3 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
        C5707d c5707d = this.f30216h;
        C0307x c0307x10 = this.f30219k;
        C0307x c0307x11 = this.f30213e;
        C10812C c10812c = this.f30215g;
        if (z9) {
            C10812C c10812c2 = ((C5709f) set).f22643m;
            Object[] objArr6 = c10812c2.f46015b;
            long[] jArr5 = c10812c2.f46014a;
            int length = jArr5.length - 2;
            if (length >= 0) {
                int i18 = 0;
                c6 = 7;
                z8 = false;
                j8 = -9187201950435737472L;
                while (true) {
                    long j13 = jArr5[i18];
                    Object[] objArr7 = objArr6;
                    C5112U c5112u2 = c5112u;
                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i19 = 8 - ((~(i18 - length)) >>> 31);
                        int i20 = 0;
                        while (i20 < i19) {
                            if ((j13 & 255) < 128) {
                                char c8 = '\b';
                                Object obj = objArr7[(i18 << 3) + i20];
                                if (obj instanceof AbstractC7342B) {
                                    jArr2 = jArr5;
                                } else {
                                    jArr2 = jArr5;
                                }
                                if (!((C10846z) c0307x10.f990n).m17463b(obj) || (m17466e3 = ((C10846z) c0307x10.f990n).m17466e(obj)) == null) {
                                    i14 = i20;
                                    c0307x5 = c0307x10;
                                    c0307x6 = c0307x11;
                                    i15 = length;
                                    i16 = i18;
                                    j10 = j13;
                                } else if (m17466e3 instanceof C10812C) {
                                    C10812C c10812c3 = (C10812C) m17466e3;
                                    Object[] objArr8 = c10812c3.f46015b;
                                    long[] jArr6 = c10812c3.f46014a;
                                    i14 = i20;
                                    int length2 = jArr6.length - 2;
                                    if (length2 >= 0) {
                                        j10 = j13;
                                        int i21 = 0;
                                        Object[] objArr9 = objArr8;
                                        while (true) {
                                            long j14 = jArr6[i21];
                                            i15 = length;
                                            i16 = i18;
                                            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i22 = 8 - ((~(i21 - length2)) >>> 31);
                                                int i23 = 0;
                                                while (i23 < i22) {
                                                    if ((j14 & 255) < 128) {
                                                        i17 = i23;
                                                        C5083F c5083f = (C5083F) objArr9[(i21 << 3) + i23];
                                                        AbstractC5444k.m9026f(c5083f, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                        j11 = j14;
                                                        Object obj2 = hashMap.get(c5083f);
                                                        InterfaceC5094K0 interfaceC5094K0 = c5083f.f20555o;
                                                        if (interfaceC5094K0 == null) {
                                                            interfaceC5094K0 = c5112u2;
                                                        }
                                                        objArr5 = objArr9;
                                                        if (interfaceC5094K0.mo8376a(c5083f.m8336g().f20549f, obj2)) {
                                                            c0307x8 = c0307x10;
                                                            c0307x9 = c0307x11;
                                                            c5707d.m9502b(c5083f);
                                                        } else {
                                                            Object m17466e4 = ((C10846z) c0307x11.f990n).m17466e(c5083f);
                                                            if (m17466e4 != null) {
                                                                if (m17466e4 instanceof C10812C) {
                                                                    C10812C c10812c4 = (C10812C) m17466e4;
                                                                    Object[] objArr10 = c10812c4.f46015b;
                                                                    long[] jArr7 = c10812c4.f46014a;
                                                                    int length3 = jArr7.length - 2;
                                                                    if (length3 >= 0) {
                                                                        c0307x8 = c0307x10;
                                                                        c0307x9 = c0307x11;
                                                                        int i24 = 0;
                                                                        while (true) {
                                                                            long j15 = jArr7[i24];
                                                                            long[] jArr8 = jArr7;
                                                                            Object[] objArr11 = objArr10;
                                                                            if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                int i25 = 8 - ((~(i24 - length3)) >>> 31);
                                                                                for (int i26 = 0; i26 < i25; i26++) {
                                                                                    if ((j15 & 255) < 128) {
                                                                                        j12 = j15;
                                                                                        c10812c.m17351a(objArr11[(i24 << 3) + i26]);
                                                                                        z8 = true;
                                                                                    } else {
                                                                                        j12 = j15;
                                                                                    }
                                                                                    j15 = j12 >> c8;
                                                                                }
                                                                                if (i25 != 8) {
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if (i24 == length3) {
                                                                                break;
                                                                            }
                                                                            i24++;
                                                                            objArr10 = objArr11;
                                                                            jArr7 = jArr8;
                                                                            c8 = '\b';
                                                                        }
                                                                    }
                                                                } else {
                                                                    c0307x8 = c0307x10;
                                                                    c0307x9 = c0307x11;
                                                                    c10812c.m17351a(m17466e4);
                                                                    z8 = true;
                                                                }
                                                            }
                                                            c0307x8 = c0307x10;
                                                            c0307x9 = c0307x11;
                                                        }
                                                    } else {
                                                        c0307x8 = c0307x10;
                                                        c0307x9 = c0307x11;
                                                        i17 = i23;
                                                        j11 = j14;
                                                        objArr5 = objArr9;
                                                    }
                                                    j14 = j11 >> 8;
                                                    i23 = i17 + 1;
                                                    objArr9 = objArr5;
                                                    c0307x10 = c0307x8;
                                                    c0307x11 = c0307x9;
                                                    c8 = '\b';
                                                }
                                                c0307x5 = c0307x10;
                                                c0307x7 = c0307x11;
                                                objArr4 = objArr9;
                                                if (i22 != 8) {
                                                    break;
                                                }
                                            } else {
                                                c0307x5 = c0307x10;
                                                c0307x7 = c0307x11;
                                                objArr4 = objArr9;
                                            }
                                            if (i21 == length2) {
                                                break;
                                            }
                                            i21++;
                                            length = i15;
                                            i18 = i16;
                                            objArr9 = objArr4;
                                            c0307x10 = c0307x5;
                                            c0307x11 = c0307x7;
                                            c8 = '\b';
                                        }
                                    } else {
                                        c0307x5 = c0307x10;
                                        c0307x7 = c0307x11;
                                        i15 = length;
                                        i16 = i18;
                                        j10 = j13;
                                    }
                                    c0307x6 = c0307x7;
                                } else {
                                    i14 = i20;
                                    c0307x5 = c0307x10;
                                    C0307x c0307x12 = c0307x11;
                                    i15 = length;
                                    i16 = i18;
                                    j10 = j13;
                                    C5083F c5083f2 = (C5083F) m17466e3;
                                    Object obj3 = hashMap.get(c5083f2);
                                    InterfaceC5094K0 interfaceC5094K02 = c5083f2.f20555o;
                                    if (interfaceC5094K02 == null) {
                                        interfaceC5094K02 = c5112u2;
                                    }
                                    if (interfaceC5094K02.mo8376a(c5083f2.m8336g().f20549f, obj3)) {
                                        c0307x6 = c0307x12;
                                        c5707d.m9502b(c5083f2);
                                    } else {
                                        c0307x6 = c0307x12;
                                        Object m17466e5 = ((C10846z) c0307x6.f990n).m17466e(c5083f2);
                                        if (m17466e5 != null) {
                                            if (m17466e5 instanceof C10812C) {
                                                C10812C c10812c5 = (C10812C) m17466e5;
                                                Object[] objArr12 = c10812c5.f46015b;
                                                long[] jArr9 = c10812c5.f46014a;
                                                int length4 = jArr9.length - 2;
                                                if (length4 >= 0) {
                                                    int i27 = 0;
                                                    while (true) {
                                                        long j16 = jArr9[i27];
                                                        if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i28 = 8 - ((~(i27 - length4)) >>> 31);
                                                            int i29 = 0;
                                                            while (i29 < i28) {
                                                                if ((j16 & 255) < 128) {
                                                                    jArr4 = jArr9;
                                                                    c10812c.m17351a(objArr12[(i27 << 3) + i29]);
                                                                    z8 = true;
                                                                } else {
                                                                    jArr4 = jArr9;
                                                                }
                                                                j16 >>= 8;
                                                                i29++;
                                                                jArr9 = jArr4;
                                                            }
                                                            jArr3 = jArr9;
                                                            if (i28 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            jArr3 = jArr9;
                                                        }
                                                        if (i27 == length4) {
                                                            break;
                                                        }
                                                        i27++;
                                                        jArr9 = jArr3;
                                                    }
                                                }
                                            } else {
                                                c10812c.m17351a(m17466e5);
                                                z8 = true;
                                            }
                                        }
                                    }
                                }
                                Object m17466e6 = ((C10846z) c0307x6.f990n).m17466e(obj);
                                if (m17466e6 != null) {
                                    if (m17466e6 instanceof C10812C) {
                                        C10812C c10812c6 = (C10812C) m17466e6;
                                        Object[] objArr13 = c10812c6.f46015b;
                                        long[] jArr10 = c10812c6.f46014a;
                                        int length5 = jArr10.length - 2;
                                        if (length5 >= 0) {
                                            int i30 = 0;
                                            while (true) {
                                                long j17 = jArr10[i30];
                                                if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i31 = 8 - ((~(i30 - length5)) >>> 31);
                                                    for (int i32 = 0; i32 < i31; i32++) {
                                                        if ((j17 & 255) < 128) {
                                                            c10812c.m17351a(objArr13[(i30 << 3) + i32]);
                                                            z8 = true;
                                                        }
                                                        j17 >>= 8;
                                                    }
                                                    if (i31 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i30 == length5) {
                                                    break;
                                                }
                                                i30++;
                                            }
                                        }
                                    } else {
                                        c10812c.m17351a(m17466e6);
                                        z8 = true;
                                    }
                                }
                                j13 = j10 >> 8;
                                c0307x11 = c0307x6;
                                length = i15;
                                i18 = i16;
                                c0307x10 = c0307x5;
                                i20 = i14 + 1;
                                jArr5 = jArr2;
                            } else {
                                jArr2 = jArr5;
                            }
                            i14 = i20;
                            c0307x5 = c0307x10;
                            c0307x6 = c0307x11;
                            i15 = length;
                            i16 = i18;
                            j10 = j13;
                            j13 = j10 >> 8;
                            c0307x11 = c0307x6;
                            length = i15;
                            i18 = i16;
                            c0307x10 = c0307x5;
                            i20 = i14 + 1;
                            jArr5 = jArr2;
                        }
                        jArr = jArr5;
                        c0307x4 = c0307x10;
                        c0307x = c0307x11;
                        int i33 = length;
                        int i34 = i18;
                        if (i19 != 8) {
                            break;
                        }
                        length = i33;
                        i13 = i34;
                    } else {
                        jArr = jArr5;
                        c0307x4 = c0307x10;
                        c0307x = c0307x11;
                        i13 = i18;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i18 = i13 + 1;
                    objArr6 = objArr7;
                    c0307x11 = c0307x;
                    c5112u = c5112u2;
                    jArr5 = jArr;
                    c0307x10 = c0307x4;
                }
            } else {
                c0307x = c0307x11;
                c6 = 7;
                j8 = -9187201950435737472L;
                z8 = false;
            }
        } else {
            C0307x c0307x13 = c0307x10;
            c0307x = c0307x11;
            c6 = 7;
            j8 = -9187201950435737472L;
            Iterator it3 = set.iterator();
            z8 = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof AbstractC7342B) || ((AbstractC7342B) next).m12672d(2)) {
                    C0307x c0307x14 = c0307x13;
                    if (((C10846z) c0307x14.f990n).m17463b(next) && (m17466e2 = ((C10846z) c0307x14.f990n).m17466e(next)) != null) {
                        if (m17466e2 instanceof C10812C) {
                            C10812C c10812c7 = (C10812C) m17466e2;
                            Object[] objArr14 = c10812c7.f46015b;
                            long[] jArr11 = c10812c7.f46014a;
                            int length6 = jArr11.length - 2;
                            if (length6 >= 0) {
                                int i35 = 0;
                                while (true) {
                                    long j18 = jArr11[i35];
                                    c0307x13 = c0307x14;
                                    long[] jArr12 = jArr11;
                                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i36 = 8 - ((~(i35 - length6)) >>> 31);
                                        int i37 = 0;
                                        while (i37 < i36) {
                                            if ((j18 & 255) < 128) {
                                                it2 = it3;
                                                C5083F c5083f3 = (C5083F) objArr14[(i35 << 3) + i37];
                                                AbstractC5444k.m9026f(c5083f3, str3);
                                                str2 = str3;
                                                Object obj4 = hashMap.get(c5083f3);
                                                i9 = i37;
                                                InterfaceC5094K0 interfaceC5094K03 = c5083f3.f20555o;
                                                if (interfaceC5094K03 == null) {
                                                    interfaceC5094K03 = c5112u;
                                                }
                                                objArr2 = objArr14;
                                                if (interfaceC5094K03.mo8376a(c5083f3.m8336g().f20549f, obj4)) {
                                                    j9 = j18;
                                                    c5707d.m9502b(c5083f3);
                                                } else {
                                                    Object m17466e7 = ((C10846z) c0307x.f990n).m17466e(c5083f3);
                                                    if (m17466e7 != null) {
                                                        if (m17466e7 instanceof C10812C) {
                                                            C10812C c10812c8 = (C10812C) m17466e7;
                                                            Object[] objArr15 = c10812c8.f46015b;
                                                            long[] jArr13 = c10812c8.f46014a;
                                                            int length7 = jArr13.length - 2;
                                                            if (length7 >= 0) {
                                                                j9 = j18;
                                                                int i38 = 0;
                                                                while (true) {
                                                                    long j19 = jArr13[i38];
                                                                    long[] jArr14 = jArr13;
                                                                    if ((((~j19) << 7) & j19 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i39 = 8 - ((~(i38 - length7)) >>> 31);
                                                                        for (int i40 = 0; i40 < i39; i40 = i10 + 1) {
                                                                            if ((j19 & 255) < 128) {
                                                                                i10 = i40;
                                                                                c10812c.m17351a(objArr15[(i38 << 3) + i40]);
                                                                                z8 = true;
                                                                            } else {
                                                                                i10 = i40;
                                                                            }
                                                                            j19 >>= 8;
                                                                        }
                                                                        if (i39 != 8) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    if (i38 == length7) {
                                                                        break;
                                                                    }
                                                                    i38++;
                                                                    jArr13 = jArr14;
                                                                }
                                                            }
                                                        } else {
                                                            j9 = j18;
                                                            c10812c.m17351a(m17466e7);
                                                            z8 = true;
                                                        }
                                                    }
                                                }
                                                j18 = j9 >> 8;
                                                i37 = i9 + 1;
                                                it3 = it2;
                                                str3 = str2;
                                                objArr14 = objArr2;
                                            } else {
                                                it2 = it3;
                                                str2 = str3;
                                                i9 = i37;
                                                objArr2 = objArr14;
                                            }
                                            j9 = j18;
                                            j18 = j9 >> 8;
                                            i37 = i9 + 1;
                                            it3 = it2;
                                            str3 = str2;
                                            objArr14 = objArr2;
                                        }
                                        it = it3;
                                        str = str3;
                                        objArr = objArr14;
                                        if (i36 != 8) {
                                            break;
                                        }
                                    } else {
                                        it = it3;
                                        str = str3;
                                        objArr = objArr14;
                                    }
                                    if (i35 == length6) {
                                        break;
                                    }
                                    i35++;
                                    it3 = it;
                                    jArr11 = jArr12;
                                    str3 = str;
                                    objArr14 = objArr;
                                    c0307x14 = c0307x13;
                                }
                            }
                        } else {
                            it = it3;
                            str = str3;
                            c0307x13 = c0307x14;
                            C5083F c5083f4 = (C5083F) m17466e2;
                            Object obj5 = hashMap.get(c5083f4);
                            InterfaceC5094K0 interfaceC5094K04 = c5083f4.f20555o;
                            if (interfaceC5094K04 == null) {
                                interfaceC5094K04 = c5112u;
                            }
                            if (interfaceC5094K04.mo8376a(c5083f4.m8336g().f20549f, obj5)) {
                                c5707d.m9502b(c5083f4);
                            } else {
                                Object m17466e8 = ((C10846z) c0307x.f990n).m17466e(c5083f4);
                                if (m17466e8 != null) {
                                    if (m17466e8 instanceof C10812C) {
                                        C10812C c10812c9 = (C10812C) m17466e8;
                                        Object[] objArr16 = c10812c9.f46015b;
                                        long[] jArr15 = c10812c9.f46014a;
                                        int length8 = jArr15.length - 2;
                                        if (length8 >= 0) {
                                            int i41 = 0;
                                            while (true) {
                                                long j20 = jArr15[i41];
                                                if ((((~j20) << 7) & j20 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i42 = 8 - ((~(i41 - length8)) >>> 31);
                                                    for (int i43 = 0; i43 < i42; i43++) {
                                                        if ((j20 & 255) < 128) {
                                                            c10812c.m17351a(objArr16[(i41 << 3) + i43]);
                                                            z8 = true;
                                                        }
                                                        j20 >>= 8;
                                                    }
                                                    if (i42 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i41 == length8) {
                                                    break;
                                                }
                                                i41++;
                                            }
                                        }
                                    } else {
                                        c10812c.m17351a(m17466e8);
                                        z8 = true;
                                    }
                                }
                            }
                        }
                        m17466e = ((C10846z) c0307x.f990n).m17466e(next);
                        if (m17466e != null) {
                            if (m17466e instanceof C10812C) {
                                C10812C c10812c10 = (C10812C) m17466e;
                                Object[] objArr17 = c10812c10.f46015b;
                                long[] jArr16 = c10812c10.f46014a;
                                int length9 = jArr16.length - 2;
                                if (length9 >= 0) {
                                    while (true) {
                                        long j21 = jArr16[i8];
                                        if ((((~j21) << 7) & j21 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i44 = 8 - ((~(i8 - length9)) >>> 31);
                                            for (int i45 = 0; i45 < i44; i45++) {
                                                if ((j21 & 255) < 128) {
                                                    c10812c.m17351a(objArr17[(i8 << 3) + i45]);
                                                    z8 = true;
                                                }
                                                j21 >>= 8;
                                            }
                                            if (i44 != 8) {
                                                break;
                                            }
                                        }
                                        i8 = i8 != length9 ? i8 + 1 : 0;
                                    }
                                }
                            } else {
                                c10812c.m17351a(m17466e);
                                z8 = true;
                            }
                        }
                    }
                    it = it3;
                    str = str3;
                    c0307x13 = c0307x14;
                    m17466e = ((C10846z) c0307x.f990n).m17466e(next);
                    if (m17466e != null) {
                    }
                } else {
                    it = it3;
                    str = str3;
                }
                it3 = it;
                str3 = str;
            }
        }
        if (!c5707d.m9512l()) {
            return z8;
        }
        int i46 = c5707d.f22632o;
        if (i46 > 0) {
            Object[] objArr18 = c5707d.f22630m;
            int i47 = 0;
            while (true) {
                C5083F c5083f5 = (C5083F) objArr18[i47];
                int mo12679d = AbstractC7361n.m12721k().mo12679d();
                Object m17466e9 = ((C10846z) c0307x.f990n).m17466e(c5083f5);
                if (m17466e9 != null) {
                    boolean z10 = m17466e9 instanceof C10812C;
                    C10846z c10846z = this.f30214f;
                    if (z10) {
                        C10812C c10812c11 = (C10812C) m17466e9;
                        Object[] objArr19 = c10812c11.f46015b;
                        long[] jArr17 = c10812c11.f46014a;
                        int length10 = jArr17.length - 2;
                        if (length10 >= 0) {
                            int i48 = 0;
                            while (true) {
                                long j22 = jArr17[i48];
                                objArr3 = objArr18;
                                i11 = i47;
                                if ((((~j22) << c6) & j22 & j8) != j8) {
                                    int i49 = 8 - ((~(i48 - length10)) >>> 31);
                                    int i50 = 0;
                                    while (i50 < i49) {
                                        if ((j22 & 255) < 128) {
                                            i12 = i50;
                                            Object obj6 = objArr19[(i48 << 3) + i50];
                                            C10843w c10843w2 = (C10843w) c10846z.m17466e(obj6);
                                            c0307x3 = c0307x;
                                            if (c10843w2 == null) {
                                                c10843w = new C10843w();
                                                c10846z.m17470i(obj6, c10843w);
                                            } else {
                                                c10843w = c10843w2;
                                            }
                                            m12752c(c5083f5, mo12679d, obj6, c10843w);
                                        } else {
                                            i12 = i50;
                                            c0307x3 = c0307x;
                                        }
                                        j22 >>= 8;
                                        i50 = i12 + 1;
                                        c0307x = c0307x3;
                                    }
                                    c0307x2 = c0307x;
                                    if (i49 != 8) {
                                        break;
                                    }
                                } else {
                                    c0307x2 = c0307x;
                                }
                                if (i48 == length10) {
                                    break;
                                }
                                i48++;
                                i47 = i11;
                                objArr18 = objArr3;
                                c0307x = c0307x2;
                            }
                        } else {
                            objArr3 = objArr18;
                            i11 = i47;
                            c0307x2 = c0307x;
                        }
                    } else {
                        objArr3 = objArr18;
                        i11 = i47;
                        c0307x2 = c0307x;
                        C10843w c10843w3 = (C10843w) c10846z.m17466e(m17466e9);
                        if (c10843w3 == null) {
                            c10843w3 = new C10843w();
                            c10846z.m17470i(m17466e9, c10843w3);
                        }
                        m12752c(c5083f5, mo12679d, m17466e9, c10843w3);
                    }
                } else {
                    objArr3 = objArr18;
                    i11 = i47;
                    c0307x2 = c0307x;
                }
                int i51 = i11 + 1;
                if (i51 >= i46) {
                    break;
                }
                i47 = i51;
                objArr18 = objArr3;
                c0307x = c0307x2;
            }
        }
        c5707d.m9507g();
        return z8;
    }

    /* renamed from: c */
    public final void m12752c(Object obj, int i8, Object obj2, C10843w c10843w) {
        int i9;
        if (this.f30218j > 0) {
            return;
        }
        int m17448b = c10843w.m17448b(obj);
        if (m17448b < 0) {
            m17448b = ~m17448b;
            i9 = -1;
        } else {
            i9 = c10843w.f46106c[m17448b];
        }
        c10843w.f46105b[m17448b] = obj;
        c10843w.f46106c[m17448b] = i8;
        if ((obj instanceof C5083F) && i9 != i8) {
            C5081E m8336g = ((C5083F) obj).m8336g();
            this.f30220l.put(obj, m8336g.f20549f);
            C10843w c10843w2 = m8336g.f20548e;
            C0307x c0307x = this.f30219k;
            c0307x.m720L(obj);
            Object[] objArr = c10843w2.f46105b;
            long[] jArr = c10843w2.f46104a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j8 = jArr[i10];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((j8 & 255) < 128) {
                                InterfaceC7341A interfaceC7341A = (InterfaceC7341A) objArr[(i10 << 3) + i12];
                                if (interfaceC7341A instanceof AbstractC7342B) {
                                    ((AbstractC7342B) interfaceC7341A).m12673e(2);
                                }
                                c0307x.m735m(interfaceC7341A, obj);
                            }
                            j8 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        if (i9 == -1) {
            if (obj instanceof AbstractC7342B) {
                ((AbstractC7342B) obj).m12673e(2);
            }
            this.f30213e.m735m(obj, obj2);
        }
    }

    /* renamed from: d */
    public final void m12753d(Object obj, Object obj2) {
        C0307x c0307x = this.f30213e;
        c0307x.m719K(obj2, obj);
        if (!(obj2 instanceof C5083F) || ((C10846z) c0307x.f990n).m17463b(obj2)) {
            return;
        }
        this.f30219k.m720L(obj2);
        this.f30220l.remove(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12754e() {
        long[] jArr;
        long[] jArr2;
        long j8;
        long j9;
        boolean z8;
        long j10;
        C10846z c10846z = this.f30214f;
        long[] jArr3 = c10846z.f46118a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j11 = jArr3[i8];
            long j12 = -9187201950435737472L;
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((j11 & 255) < 128) {
                        int i11 = (i8 << 3) + i10;
                        Object obj = c10846z.f46119b[i11];
                        j9 = j12;
                        C10843w c10843w = (C10843w) c10846z.f46120c[i11];
                        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                        boolean mo2886z = ((InterfaceC1397n0) obj).mo2886z();
                        if (!mo2886z) {
                            Object[] objArr = c10843w.f46105b;
                            int[] iArr = c10843w.f46106c;
                            long[] jArr4 = c10843w.f46104a;
                            char c6 = '\b';
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j8 = j11;
                                int i12 = 0;
                                while (true) {
                                    long j13 = jArr4[i12];
                                    long[] jArr5 = jArr4;
                                    z8 = mo2886z;
                                    if ((((~j13) << 7) & j13 & j9) != j9) {
                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j13 & 255) < 128) {
                                                int i15 = (i12 << 3) + i14;
                                                j10 = j13;
                                                Object obj2 = objArr[i15];
                                                int i16 = iArr[i15];
                                                m12753d(obj, obj2);
                                            } else {
                                                j10 = j13;
                                            }
                                            j13 = j10 >> c6;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        }
                                    }
                                    if (i12 == length2) {
                                        break;
                                    }
                                    i12++;
                                    mo2886z = z8;
                                    jArr4 = jArr5;
                                    c6 = '\b';
                                }
                                if (!z8) {
                                    c10846z.m17469h(i11);
                                }
                            }
                        }
                        jArr2 = jArr3;
                        j8 = j11;
                        z8 = mo2886z;
                        if (!z8) {
                        }
                    } else {
                        jArr2 = jArr3;
                        j8 = j11;
                        j9 = j12;
                    }
                    i10++;
                    j11 = j8 >> 8;
                    j12 = j9;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i9 != 8) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i8 == length) {
                return;
            }
            i8++;
            jArr3 = jArr;
        }
    }
}
