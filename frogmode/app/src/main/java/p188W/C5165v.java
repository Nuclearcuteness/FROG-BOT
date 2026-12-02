package p188W;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p009B0.C0307x;
import p041E6.C0911j;
import p062H0.C1373b0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p197X.C5581a;
import p206Y.C5709f;
import p243c0.C6445c;
import p247c4.C6491A;
import p261e0.C6928a;
import p277g0.AbstractC7342B;
import p277g0.InterfaceC7341A;
import p384s.C10811B;
import p384s.C10812C;
import p384s.C10838r;
import p384s.C10843w;
import p384s.C10846z;

/* renamed from: W.v */
/* loaded from: classes.dex */
public final class C5165v implements InterfaceC5159s {

    /* renamed from: A */
    public boolean f20803A;

    /* renamed from: B */
    public final C5112U f20804B;

    /* renamed from: C */
    public final C5155q f20805C;

    /* renamed from: D */
    public boolean f20806D;

    /* renamed from: m */
    public final AbstractC5161t f20807m;

    /* renamed from: n */
    public final C6491A f20808n;

    /* renamed from: o */
    public final AtomicReference f20809o = new AtomicReference(null);

    /* renamed from: p */
    public final Object f20810p = new Object();

    /* renamed from: q */
    public final C10811B f20811q;

    /* renamed from: r */
    public final C5080D0 f20812r;

    /* renamed from: s */
    public final C0307x f20813s;

    /* renamed from: t */
    public final C10812C f20814t;

    /* renamed from: u */
    public final C10812C f20815u;

    /* renamed from: v */
    public final C0307x f20816v;

    /* renamed from: w */
    public final C5581a f20817w;

    /* renamed from: x */
    public final C5581a f20818x;

    /* renamed from: y */
    public final C0307x f20819y;

    /* renamed from: z */
    public C0307x f20820z;

    public C5165v(AbstractC5161t abstractC5161t, C6491A c6491a) {
        this.f20807m = abstractC5161t;
        this.f20808n = c6491a;
        C10811B c10811b = new C10811B(new C10812C());
        this.f20811q = c10811b;
        C5080D0 c5080d0 = new C5080D0();
        if (abstractC5161t.mo8460c()) {
            c5080d0.f20544v = new C10838r();
        }
        if (abstractC5161t.mo8462e()) {
            c5080d0.m8327h();
        }
        this.f20812r = c5080d0;
        this.f20813s = new C0307x(11);
        this.f20814t = new C10812C();
        this.f20815u = new C10812C();
        this.f20816v = new C0307x(11);
        C5581a c5581a = new C5581a();
        this.f20817w = c5581a;
        C5581a c5581a2 = new C5581a();
        this.f20818x = c5581a2;
        this.f20819y = new C0307x(11);
        this.f20820z = new C0307x(11);
        this.f20804B = new C5112U(6);
        C5155q c5155q = new C5155q(c6491a, abstractC5161t, c5080d0, c10811b, c5581a, c5581a2, this);
        abstractC5161t.mo8468k(c5155q);
        this.f20805C = c5155q;
        boolean z8 = abstractC5161t instanceof C5168w0;
        C6928a c6928a = AbstractC5139i.f20684a;
    }

    /* renamed from: a */
    public final void m8607a() {
        this.f20809o.set(null);
        this.f20817w.f22385e.m9224k0();
        this.f20818x.f22385e.m9224k0();
        C10811B c10811b = this.f20811q;
        if (c10811b.f46012m.m17357g()) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (c10811b.f46012m.m17357g()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c10811b.iterator();
            while (true) {
                C6445c c6445c = (C6445c) it;
                if (!c6445c.hasNext()) {
                    return;
                }
                InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) c6445c.next();
                c6445c.remove();
                interfaceC5170x0.mo1541c();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: b */
    public final void m8608b(Object obj, boolean z8) {
        char c6;
        Object m17466e = ((C10846z) this.f20813s.f990n).m17466e(obj);
        if (m17466e == null) {
            return;
        }
        boolean z9 = m17466e instanceof C10812C;
        C10812C c10812c = this.f20814t;
        C10812C c10812c2 = this.f20815u;
        C0307x c0307x = this.f20819y;
        if (!z9) {
            C5154p0 c5154p0 = (C5154p0) m17466e;
            if (c0307x.m719K(obj, c5154p0) || c5154p0.m8478c(obj) == 1) {
                return;
            }
            if (c5154p0.f20724g == null || z8) {
                c10812c.m17351a(c5154p0);
                return;
            } else {
                c10812c2.m17351a(c5154p0);
                return;
            }
        }
        C10812C c10812c3 = (C10812C) m17466e;
        Object[] objArr = c10812c3.f46015b;
        long[] jArr = c10812c3.f46014a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j8 = jArr[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((j8 & 255) < 128) {
                        C5154p0 c5154p02 = (C5154p0) objArr[(i8 << 3) + i10];
                        if (!c0307x.m719K(obj, c5154p02)) {
                            c6 = '\b';
                            if (c5154p02.m8478c(obj) != 1) {
                                if (c5154p02.f20724g == null || z8) {
                                    c10812c.m17351a(c5154p02);
                                } else {
                                    c10812c2.m17351a(c5154p02);
                                }
                            }
                            j8 >>= c6;
                        }
                    }
                    c6 = '\b';
                    j8 >>= c6;
                }
                if (i9 != 8) {
                    return;
                }
            }
            if (i8 == length) {
                return;
            } else {
                i8++;
            }
        }
    }

    /* renamed from: c */
    public final void m8609c(Set set, boolean z8) {
        long j8;
        long j9;
        long j10;
        char c6;
        int i8;
        long[] jArr;
        String str;
        long[] jArr2;
        String str2;
        long j11;
        boolean m17353c;
        String str3;
        long j12;
        long[] jArr3;
        long[] jArr4;
        int i9;
        long j13;
        boolean z9;
        int i10;
        long j14;
        long[] jArr5;
        long[] jArr6;
        long j15;
        int i11;
        long[] jArr7;
        boolean z10 = set instanceof C5709f;
        C0307x c0307x = this.f20816v;
        Object obj = null;
        if (z10) {
            C10812C c10812c = ((C5709f) set).f22643m;
            Object[] objArr = c10812c.f46015b;
            long[] jArr8 = c10812c.f46014a;
            int length = jArr8.length - 2;
            if (length >= 0) {
                int i12 = 0;
                j8 = 128;
                j9 = 255;
                while (true) {
                    long j16 = jArr8[i12];
                    j10 = -9187201950435737472L;
                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j16 & 255) < 128) {
                                Object obj2 = objArr[(i12 << 3) + i14];
                                if (obj2 instanceof C5154p0) {
                                    ((C5154p0) obj2).m8478c(obj);
                                } else {
                                    m8608b(obj2, z8);
                                    Object m17466e = ((C10846z) c0307x.f990n).m17466e(obj2);
                                    if (m17466e != null) {
                                        if (m17466e instanceof C10812C) {
                                            C10812C c10812c2 = (C10812C) m17466e;
                                            Object[] objArr2 = c10812c2.f46015b;
                                            long[] jArr9 = c10812c2.f46014a;
                                            int length2 = jArr9.length - 2;
                                            if (length2 >= 0) {
                                                i11 = length;
                                                int i15 = 0;
                                                while (true) {
                                                    long j17 = jArr9[i15];
                                                    j15 = j16;
                                                    long[] jArr10 = jArr9;
                                                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                                        int i17 = 0;
                                                        while (i17 < i16) {
                                                            if ((j17 & 255) < 128) {
                                                                jArr7 = jArr8;
                                                                m8608b((C5083F) objArr2[(i15 << 3) + i17], z8);
                                                            } else {
                                                                jArr7 = jArr8;
                                                            }
                                                            j17 >>= 8;
                                                            i17++;
                                                            jArr8 = jArr7;
                                                        }
                                                        jArr6 = jArr8;
                                                        if (i16 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr6 = jArr8;
                                                    }
                                                    if (i15 == length2) {
                                                        break;
                                                    }
                                                    i15++;
                                                    jArr9 = jArr10;
                                                    j16 = j15;
                                                    jArr8 = jArr6;
                                                }
                                            }
                                        } else {
                                            jArr6 = jArr8;
                                            j15 = j16;
                                            i11 = length;
                                            m8608b((C5083F) m17466e, z8);
                                        }
                                    }
                                }
                                jArr6 = jArr8;
                                j15 = j16;
                                i11 = length;
                            } else {
                                jArr6 = jArr8;
                                j15 = j16;
                                i11 = length;
                            }
                            j16 = j15 >> 8;
                            i14++;
                            length = i11;
                            jArr8 = jArr6;
                            obj = null;
                        }
                        jArr5 = jArr8;
                        int i18 = length;
                        c6 = 7;
                        if (i13 != 8) {
                            break;
                        } else {
                            length = i18;
                        }
                    } else {
                        jArr5 = jArr8;
                        c6 = 7;
                    }
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                    jArr8 = jArr5;
                    obj = null;
                }
            } else {
                j8 = 128;
                j9 = 255;
                j10 = -9187201950435737472L;
                c6 = 7;
            }
        } else {
            j8 = 128;
            j9 = 255;
            j10 = -9187201950435737472L;
            c6 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof C5154p0) {
                    ((C5154p0) obj3).m8478c(null);
                } else {
                    m8608b(obj3, z8);
                    Object m17466e2 = ((C10846z) c0307x.f990n).m17466e(obj3);
                    if (m17466e2 != null) {
                        if (m17466e2 instanceof C10812C) {
                            C10812C c10812c3 = (C10812C) m17466e2;
                            Object[] objArr3 = c10812c3.f46015b;
                            long[] jArr11 = c10812c3.f46014a;
                            int length3 = jArr11.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j18 = jArr11[i8];
                                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i19 = 8 - ((~(i8 - length3)) >>> 31);
                                        for (int i20 = 0; i20 < i19; i20++) {
                                            if ((j18 & 255) < 128) {
                                                m8608b((C5083F) objArr3[(i8 << 3) + i20], z8);
                                            }
                                            j18 >>= 8;
                                        }
                                        if (i19 != 8) {
                                            break;
                                        }
                                    }
                                    i8 = i8 != length3 ? i8 + 1 : 0;
                                }
                            }
                        } else {
                            m8608b((C5083F) m17466e2, z8);
                        }
                    }
                }
            }
        }
        String str4 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        C0307x c0307x2 = this.f20813s;
        C10812C c10812c4 = this.f20814t;
        if (z8) {
            C10812C c10812c5 = this.f20815u;
            if (c10812c5.m17358h()) {
                C10846z c10846z = (C10846z) c0307x2.f990n;
                long[] jArr12 = c10846z.f46118a;
                int length4 = jArr12.length - 2;
                if (length4 >= 0) {
                    int i21 = 0;
                    while (true) {
                        long j19 = jArr12[i21];
                        if ((((~j19) << c6) & j19 & j10) != j10) {
                            int i22 = 8 - ((~(i21 - length4)) >>> 31);
                            int i23 = 0;
                            while (i23 < i22) {
                                if ((j19 & j9) < j8) {
                                    int i24 = (i21 << 3) + i23;
                                    Object obj4 = c10846z.f46119b[i24];
                                    Object obj5 = c10846z.f46120c[i24];
                                    if (obj5 instanceof C10812C) {
                                        AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                        C10812C c10812c6 = (C10812C) obj5;
                                        Object[] objArr4 = c10812c6.f46015b;
                                        long[] jArr13 = c10812c6.f46014a;
                                        int length5 = jArr13.length - 2;
                                        if (length5 >= 0) {
                                            j13 = j19;
                                            int i25 = 0;
                                            while (true) {
                                                long j20 = jArr13[i25];
                                                jArr4 = jArr12;
                                                i9 = length4;
                                                if ((((~j20) << c6) & j20 & j10) != j10) {
                                                    int i26 = 8 - ((~(i25 - length5)) >>> 31);
                                                    for (int i27 = 0; i27 < i26; i27 = i10 + 1) {
                                                        if ((j20 & j9) < j8) {
                                                            i10 = i27;
                                                            int i28 = (i25 << 3) + i10;
                                                            j14 = j20;
                                                            C5154p0 c5154p0 = (C5154p0) objArr4[i28];
                                                            if (c10812c5.m17353c(c5154p0) || c10812c4.m17353c(c5154p0)) {
                                                                c10812c6.m17361k(i28);
                                                            }
                                                        } else {
                                                            i10 = i27;
                                                            j14 = j20;
                                                        }
                                                        j20 = j14 >> 8;
                                                    }
                                                    if (i26 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i25 == length5) {
                                                    break;
                                                }
                                                i25++;
                                                length4 = i9;
                                                jArr12 = jArr4;
                                            }
                                        } else {
                                            jArr4 = jArr12;
                                            i9 = length4;
                                            j13 = j19;
                                        }
                                        z9 = c10812c6.m17357g();
                                    } else {
                                        jArr4 = jArr12;
                                        i9 = length4;
                                        j13 = j19;
                                        AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        C5154p0 c5154p02 = (C5154p0) obj5;
                                        z9 = c10812c5.m17353c(c5154p02) || c10812c4.m17353c(c5154p02);
                                    }
                                    if (z9) {
                                        c10846z.m17469h(i24);
                                    }
                                } else {
                                    jArr4 = jArr12;
                                    i9 = length4;
                                    j13 = j19;
                                }
                                j19 = j13 >> 8;
                                i23++;
                                length4 = i9;
                                jArr12 = jArr4;
                            }
                            jArr3 = jArr12;
                            int i29 = length4;
                            if (i22 != 8) {
                                break;
                            } else {
                                length4 = i29;
                            }
                        } else {
                            jArr3 = jArr12;
                        }
                        if (i21 == length4) {
                            break;
                        }
                        i21++;
                        jArr12 = jArr3;
                    }
                }
                c10812c5.m17352b();
                m8614h();
                return;
            }
        }
        if (c10812c4.m17358h()) {
            C10846z c10846z2 = (C10846z) c0307x2.f990n;
            long[] jArr14 = c10846z2.f46118a;
            int length6 = jArr14.length - 2;
            if (length6 >= 0) {
                int i30 = 0;
                while (true) {
                    long j21 = jArr14[i30];
                    if ((((~j21) << c6) & j21 & j10) != j10) {
                        int i31 = 8 - ((~(i30 - length6)) >>> 31);
                        int i32 = 0;
                        while (i32 < i31) {
                            if ((j21 & j9) < j8) {
                                int i33 = (i30 << 3) + i32;
                                Object obj6 = c10846z2.f46119b[i33];
                                Object obj7 = c10846z2.f46120c[i33];
                                if (obj7 instanceof C10812C) {
                                    AbstractC5444k.m9026f(obj7, str4);
                                    C10812C c10812c7 = (C10812C) obj7;
                                    Object[] objArr5 = c10812c7.f46015b;
                                    long[] jArr15 = c10812c7.f46014a;
                                    int length7 = jArr15.length - 2;
                                    jArr2 = jArr14;
                                    if (length7 >= 0) {
                                        j11 = j21;
                                        int i34 = 0;
                                        while (true) {
                                            long j22 = jArr15[i34];
                                            Object[] objArr6 = objArr5;
                                            long[] jArr16 = jArr15;
                                            if ((((~j22) << c6) & j22 & j10) != j10) {
                                                int i35 = 8 - ((~(i34 - length7)) >>> 31);
                                                int i36 = 0;
                                                while (i36 < i35) {
                                                    if ((j22 & j9) < j8) {
                                                        str3 = str4;
                                                        int i37 = (i34 << 3) + i36;
                                                        j12 = j22;
                                                        if (c10812c4.m17353c((C5154p0) objArr6[i37])) {
                                                            c10812c7.m17361k(i37);
                                                        }
                                                    } else {
                                                        str3 = str4;
                                                        j12 = j22;
                                                    }
                                                    i36++;
                                                    str4 = str3;
                                                    j22 = j12 >> 8;
                                                }
                                                str2 = str4;
                                                if (i35 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str4;
                                            }
                                            if (i34 == length7) {
                                                break;
                                            }
                                            i34++;
                                            objArr5 = objArr6;
                                            jArr15 = jArr16;
                                            str4 = str2;
                                        }
                                    } else {
                                        str2 = str4;
                                        j11 = j21;
                                    }
                                    m17353c = c10812c7.m17357g();
                                } else {
                                    jArr2 = jArr14;
                                    str2 = str4;
                                    j11 = j21;
                                    AbstractC5444k.m9026f(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    m17353c = c10812c4.m17353c((C5154p0) obj7);
                                }
                                if (m17353c) {
                                    c10846z2.m17469h(i33);
                                }
                            } else {
                                jArr2 = jArr14;
                                str2 = str4;
                                j11 = j21;
                            }
                            j21 = j11 >> 8;
                            i32++;
                            jArr14 = jArr2;
                            str4 = str2;
                        }
                        jArr = jArr14;
                        str = str4;
                        if (i31 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr14;
                        str = str4;
                    }
                    if (i30 == length6) {
                        break;
                    }
                    i30++;
                    jArr14 = jArr;
                    str4 = str;
                }
            }
            m8614h();
            c10812c4.m17352b();
        }
    }

    /* renamed from: d */
    public final void m8610d() {
        synchronized (this.f20810p) {
            try {
                m8611e(this.f20817w);
                m8620n();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f20811q.f46012m.m17357g()) {
                            C10811B c10811b = this.f20811q;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c10811b.f46012m.m17357g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c10811b.iterator();
                                    while (true) {
                                        C6445c c6445c = (C6445c) it;
                                        if (!c6445c.hasNext()) {
                                            break;
                                        }
                                        InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) c6445c.next();
                                        c6445c.remove();
                                        interfaceC5170x0.mo1541c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e3) {
                        m8607a();
                        throw e3;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c7  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8611e(C5581a c5581a) {
        C1373b0 c1373b0;
        long[] jArr;
        int i8;
        C1373b0 c1373b02;
        long[] jArr2;
        long j8;
        long j9;
        boolean z8;
        C6491A c6491a = this.f20808n;
        C5581a c5581a2 = this.f20818x;
        C1373b0 c1373b03 = new C1373b0(this.f20811q);
        try {
            if (c5581a.f22385e.m9226m0()) {
                if (c5581a2.f22385e.m9226m0()) {
                    c1373b03.m2984d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    C5084F0 m8329k = this.f20812r.m8329k();
                    try {
                        c5581a.f22385e.m9225l0(c6491a, m8329k, c1373b03);
                        m8329k.m8355e(true);
                        c6491a.m11277K();
                        Trace.endSection();
                        c1373b03.m2985e();
                        ArrayList arrayList = (ArrayList) c1373b03.f4810e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i9 = 0; i9 < size; i9++) {
                                    ((InterfaceC5040a) arrayList.get(i9)).mo15a();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.f20803A) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f20803A = false;
                                C10846z c10846z = (C10846z) this.f20813s.f990n;
                                long[] jArr3 = c10846z.f46118a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j10 = jArr3[i10];
                                        long j11 = -9187201950435737472L;
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                if ((j10 & 255) < 128) {
                                                    int i13 = (i10 << 3) + i12;
                                                    j9 = j11;
                                                    Object obj = c10846z.f46119b[i13];
                                                    Object obj2 = c10846z.f46120c[i13];
                                                    if (obj2 instanceof C10812C) {
                                                        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        C10812C c10812c = (C10812C) obj2;
                                                        Object[] objArr = c10812c.f46015b;
                                                        long[] jArr4 = c10812c.f46014a;
                                                        char c6 = '\b';
                                                        int length2 = jArr4.length - 2;
                                                        i8 = i12;
                                                        c1373b02 = c1373b03;
                                                        jArr2 = jArr3;
                                                        if (length2 >= 0) {
                                                            int i14 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j12 = jArr4[i14];
                                                                    j8 = j10;
                                                                    if ((((~j12) << 7) & j12 & j9) != j9) {
                                                                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                                        for (int i16 = 0; i16 < i15; i16++) {
                                                                            if ((j12 & 255) < 128) {
                                                                                int i17 = (i14 << 3) + i16;
                                                                                if (!((C5154p0) objArr[i17]).m8477b()) {
                                                                                    c10812c.m17361k(i17);
                                                                                }
                                                                            }
                                                                            j12 >>= c6;
                                                                        }
                                                                        if (i15 != 8) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    if (i14 == length2) {
                                                                        break;
                                                                    }
                                                                    i14++;
                                                                    c6 = '\b';
                                                                    j10 = j8;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j8 = j10;
                                                        }
                                                        z8 = c10812c.m17357g();
                                                    } else {
                                                        i8 = i12;
                                                        c1373b02 = c1373b03;
                                                        jArr2 = jArr3;
                                                        j8 = j10;
                                                        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        z8 = !((C5154p0) obj2).m8477b();
                                                    }
                                                    if (z8) {
                                                        c10846z.m17469h(i13);
                                                    }
                                                } else {
                                                    i8 = i12;
                                                    c1373b02 = c1373b03;
                                                    jArr2 = jArr3;
                                                    j8 = j10;
                                                    j9 = j11;
                                                }
                                                j10 = j8 >> 8;
                                                i12 = i8 + 1;
                                                j11 = j9;
                                                c1373b03 = c1373b02;
                                                jArr3 = jArr2;
                                            }
                                            c1373b0 = c1373b03;
                                            jArr = jArr3;
                                            if (i11 != 8) {
                                                break;
                                            }
                                        } else {
                                            c1373b0 = c1373b03;
                                            jArr = jArr3;
                                        }
                                        if (i10 == length) {
                                            break;
                                        }
                                        i10++;
                                        c1373b03 = c1373b0;
                                        jArr3 = jArr;
                                    }
                                } else {
                                    c1373b0 = c1373b03;
                                }
                                m8614h();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            c1373b0 = c1373b03;
                        }
                        if (c5581a2.f22385e.m9226m0()) {
                            c1373b0.m2984d();
                        }
                    } catch (Throwable th4) {
                        try {
                            m8329k.m8355e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (c5581a2.f22385e.m9226m0()) {
                    c1373b03.m2984d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (c5581a2.f22385e.m9226m0()) {
            }
            throw th;
        }
    }

    /* renamed from: f */
    public final void m8612f() {
        synchronized (this.f20810p) {
            try {
                if (this.f20818x.f22385e.m9227n0()) {
                    m8611e(this.f20818x);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f20811q.f46012m.m17357g()) {
                            C10811B c10811b = this.f20811q;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c10811b.f46012m.m17357g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c10811b.iterator();
                                    while (true) {
                                        C6445c c6445c = (C6445c) it;
                                        if (!c6445c.hasNext()) {
                                            break;
                                        }
                                        InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) c6445c.next();
                                        c6445c.remove();
                                        interfaceC5170x0.mo1541c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e3) {
                        m8607a();
                        throw e3;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* renamed from: g */
    public final void m8613g() {
        synchronized (this.f20810p) {
            try {
                this.f20805C.f20761u = null;
                if (!this.f20811q.f46012m.m17357g()) {
                    C10811B c10811b = this.f20811q;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c10811b.f46012m.m17357g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c10811b.iterator();
                            while (true) {
                                C6445c c6445c = (C6445c) it;
                                if (!c6445c.hasNext()) {
                                    break;
                                }
                                InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) c6445c.next();
                                c6445c.remove();
                                interfaceC5170x0.mo1541c();
                            }
                            Trace.endSection();
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f20811q.f46012m.m17357g()) {
                            C10811B c10811b2 = this.f20811q;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c10811b2.f46012m.m17357g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = c10811b2.iterator();
                                    while (true) {
                                        C6445c c6445c2 = (C6445c) it2;
                                        if (!c6445c2.hasNext()) {
                                            break;
                                        }
                                        InterfaceC5170x0 interfaceC5170x02 = (InterfaceC5170x0) c6445c2.next();
                                        c6445c2.remove();
                                        interfaceC5170x02.mo1541c();
                                    }
                                    Trace.endSection();
                                } finally {
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e3) {
                        m8607a();
                        throw e3;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: h */
    public final void m8614h() {
        long j8;
        long j9;
        long j10;
        char c6;
        long[] jArr;
        long[] jArr2;
        int i8;
        long j11;
        long j12;
        long j13;
        boolean z8;
        int i9;
        long j14;
        C10846z c10846z = (C10846z) this.f20816v.f990n;
        long[] jArr3 = c10846z.f46118a;
        int length = jArr3.length - 2;
        long j15 = 255;
        char c8 = 7;
        long j16 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j17 = jArr3[i10];
                j10 = 128;
                if ((((~j17) << c8) & j17 & j16) != j16) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j17 & j15) < 128) {
                            j12 = j15;
                            int i13 = (i10 << 3) + i12;
                            Object obj = c10846z.f46119b[i13];
                            Object obj2 = c10846z.f46120c[i13];
                            boolean z9 = obj2 instanceof C10812C;
                            j13 = j16;
                            C0307x c0307x = this.f20813s;
                            if (z9) {
                                AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                C10812C c10812c = (C10812C) obj2;
                                Object[] objArr = c10812c.f46015b;
                                long[] jArr4 = c10812c.f46014a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j11 = j17;
                                    int i14 = 0;
                                    while (true) {
                                        long j18 = jArr4[i14];
                                        jArr2 = jArr3;
                                        i8 = length;
                                        if ((((~j18) << 7) & j18 & j13) != j13) {
                                            int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                            int i16 = 0;
                                            while (i16 < i15) {
                                                if ((j18 & j12) < 128) {
                                                    i9 = i16;
                                                    int i17 = (i14 << 3) + i9;
                                                    j14 = j18;
                                                    if (!((C10846z) c0307x.f990n).m17463b((C5083F) objArr[i17])) {
                                                        c10812c.m17361k(i17);
                                                    }
                                                } else {
                                                    i9 = i16;
                                                    j14 = j18;
                                                }
                                                j18 = j14 >> 8;
                                                i16 = i9 + 1;
                                            }
                                            if (i15 != 8) {
                                                break;
                                            }
                                        }
                                        if (i14 == length2) {
                                            break;
                                        }
                                        i14++;
                                        jArr3 = jArr2;
                                        length = i8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i8 = length;
                                    j11 = j17;
                                }
                                z8 = c10812c.m17357g();
                            } else {
                                jArr2 = jArr3;
                                i8 = length;
                                j11 = j17;
                                AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                z8 = !((C10846z) c0307x.f990n).m17463b((C5083F) obj2);
                            }
                            if (z8) {
                                c10846z.m17469h(i13);
                            }
                        } else {
                            jArr2 = jArr3;
                            i8 = length;
                            j11 = j17;
                            j12 = j15;
                            j13 = j16;
                        }
                        j17 = j11 >> 8;
                        i12++;
                        j15 = j12;
                        j16 = j13;
                        jArr3 = jArr2;
                        length = i8;
                    }
                    jArr = jArr3;
                    int i18 = length;
                    j8 = j15;
                    j9 = j16;
                    c6 = 7;
                    if (i11 != 8) {
                        break;
                    } else {
                        length = i18;
                    }
                } else {
                    jArr = jArr3;
                    j8 = j15;
                    j9 = j16;
                    c6 = 7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                j15 = j8;
                j16 = j9;
                jArr3 = jArr;
                c8 = 7;
            }
        } else {
            j8 = 255;
            j9 = -9187201950435737472L;
            j10 = 128;
            c6 = 7;
        }
        C10812C c10812c2 = this.f20815u;
        if (!c10812c2.m17358h()) {
            return;
        }
        Object[] objArr2 = c10812c2.f46015b;
        long[] jArr5 = c10812c2.f46014a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i19 = 0;
        while (true) {
            long j19 = jArr5[i19];
            if ((((~j19) << c6) & j19 & j9) != j9) {
                int i20 = 8 - ((~(i19 - length3)) >>> 31);
                for (int i21 = 0; i21 < i20; i21++) {
                    if ((j19 & j8) < j10) {
                        int i22 = (i19 << 3) + i21;
                        if (!(((C5154p0) objArr2[i22]).f20724g != null)) {
                            c10812c2.m17361k(i22);
                        }
                    }
                    j19 >>= 8;
                }
                if (i20 != 8) {
                    return;
                }
            }
            if (i19 == length3) {
                return;
            } else {
                i19++;
            }
        }
    }

    /* renamed from: i */
    public final void m8615i(C6928a c6928a) {
        try {
            synchronized (this.f20810p) {
                m8619m();
                C0307x c0307x = this.f20820z;
                this.f20820z = new C0307x(11);
                try {
                    this.f20804B.getClass();
                    this.f20807m.getClass();
                    C5155q c5155q = this.f20805C;
                    if (!c5155q.f20745e.f22385e.m9226m0()) {
                        AbstractC5157r.m8546A("Expected applyChanges() to have been called");
                        throw null;
                    }
                    c5155q.m8534o(c0307x, c6928a);
                } catch (Exception e3) {
                    this.f20820z = c0307x;
                    throw e3;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f20811q.f46012m.m17357g()) {
                    C10811B c10811b = this.f20811q;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c10811b.f46012m.m17357g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c10811b.iterator();
                            while (true) {
                                C6445c c6445c = (C6445c) it;
                                if (!c6445c.hasNext()) {
                                    break;
                                }
                                InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) c6445c.next();
                                c6445c.remove();
                                interfaceC5170x0.mo1541c();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e8) {
                m8607a();
                throw e8;
            }
        }
    }

    /* renamed from: j */
    public final void m8616j(C6928a c6928a) {
        if (this.f20806D) {
            AbstractC5157r.m8585g0("The composition is disposed");
            throw null;
        }
        this.f20807m.mo8458a(this, c6928a);
    }

    /* renamed from: k */
    public final void m8617k() {
        synchronized (this.f20810p) {
            try {
                boolean z8 = this.f20812r.f20536n > 0;
                try {
                    if (!z8) {
                        if (!this.f20811q.f46012m.m17357g()) {
                        }
                        ((C10846z) this.f20813s.f990n).m17462a();
                        ((C10846z) this.f20816v.f990n).m17462a();
                        ((C10846z) this.f20820z.f990n).m17462a();
                        this.f20817w.f22385e.m9224k0();
                        this.f20818x.f22385e.m9224k0();
                        C5155q c5155q = this.f20805C;
                        c5155q.f20728D.f20693a.clear();
                        c5155q.f20758r.clear();
                        c5155q.f20745e.f22385e.m9224k0();
                        c5155q.f20761u = null;
                    }
                    C1373b0 c1373b0 = new C1373b0(this.f20811q);
                    if (z8) {
                        C5084F0 m8329k = this.f20812r.m8329k();
                        try {
                            AbstractC5157r.m8550E(m8329k, c1373b0);
                            m8329k.m8355e(true);
                            this.f20808n.m11277K();
                            c1373b0.m2985e();
                        } catch (Throwable th) {
                            m8329k.m8355e(false);
                            throw th;
                        }
                    }
                    c1373b0.m2984d();
                    Trace.endSection();
                    ((C10846z) this.f20813s.f990n).m17462a();
                    ((C10846z) this.f20816v.f990n).m17462a();
                    ((C10846z) this.f20820z.f990n).m17462a();
                    this.f20817w.f22385e.m9224k0();
                    this.f20818x.f22385e.m9224k0();
                    C5155q c5155q2 = this.f20805C;
                    c5155q2.f20728D.f20693a.clear();
                    c5155q2.f20758r.clear();
                    c5155q2.f20745e.f22385e.m9224k0();
                    c5155q2.f20761u = null;
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
                Trace.beginSection("Compose:deactivate");
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: l */
    public final void m8618l() {
        synchronized (this.f20810p) {
            try {
                C5155q c5155q = this.f20805C;
                if (c5155q.f20729E) {
                    AbstractC5157r.m8585g0("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.f20806D) {
                    this.f20806D = true;
                    C6928a c6928a = AbstractC5139i.f20685b;
                    C5581a c5581a = c5155q.f20735K;
                    if (c5581a != null) {
                        m8611e(c5581a);
                    }
                    boolean z8 = this.f20812r.f20536n > 0;
                    if (z8 || !this.f20811q.f46012m.m17357g()) {
                        C1373b0 c1373b0 = new C1373b0(this.f20811q);
                        if (z8) {
                            C5084F0 m8329k = this.f20812r.m8329k();
                            try {
                                AbstractC5157r.m8573a0(m8329k, c1373b0);
                                m8329k.m8355e(true);
                                this.f20808n.m11295g();
                                this.f20808n.m11277K();
                                c1373b0.m2985e();
                            } catch (Throwable th) {
                                m8329k.m8355e(false);
                                throw th;
                            }
                        }
                        c1373b0.m2984d();
                    }
                    C5155q c5155q2 = this.f20805C;
                    c5155q2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c5155q2.f20742b.mo8471n(c5155q2);
                        c5155q2.f20728D.f20693a.clear();
                        c5155q2.f20758r.clear();
                        c5155q2.f20745e.f22385e.m9224k0();
                        c5155q2.f20761u = null;
                        c5155q2.f20741a.m11295g();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f20807m.mo8472o(this);
    }

    /* renamed from: m */
    public final void m8619m() {
        AtomicReference atomicReference = this.f20809o;
        Object obj = AbstractC5157r.f20780g;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                AbstractC5157r.m8547B("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                m8609c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                AbstractC5157r.m8547B("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                m8609c(set, true);
            }
        }
    }

    /* renamed from: n */
    public final void m8620n() {
        AtomicReference atomicReference = this.f20809o;
        Object andSet = atomicReference.getAndSet(null);
        if (AbstractC5444k.m9023c(andSet, AbstractC5157r.f20780g)) {
            return;
        }
        if (andSet instanceof Set) {
            m8609c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                m8609c(set, false);
            }
            return;
        }
        if (andSet == null) {
            AbstractC5157r.m8547B("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        AbstractC5157r.m8547B("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    /* renamed from: o */
    public final void m8621o(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z8 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                z8 = true;
                break;
            } else if (!((AbstractC5118X) ((C0911j) arrayList.get(i8)).f3268m).m8383a().equals(this)) {
                break;
            } else {
                i8++;
            }
        }
        AbstractC5157r.m8575b0(z8);
        try {
            C5155q c5155q = this.f20805C;
            c5155q.getClass();
            try {
                c5155q.m8488F(arrayList);
                c5155q.m8526j();
            } catch (Throwable th) {
                c5155q.m8508a();
                throw th;
            }
        } catch (Throwable th2) {
            C10811B c10811b = this.f20811q;
            try {
                if (!c10811b.f46012m.m17357g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c10811b.f46012m.m17357g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c10811b.iterator();
                            while (true) {
                                C6445c c6445c = (C6445c) it;
                                if (!c6445c.hasNext()) {
                                    break;
                                }
                                InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) c6445c.next();
                                c6445c.remove();
                                interfaceC5170x0.mo1541c();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e3) {
                m8607a();
                throw e3;
            }
        }
    }

    /* renamed from: p */
    public final int m8622p(C5154p0 c5154p0, Object obj) {
        int m8577c0;
        int i8 = c5154p0.f20718a;
        if ((i8 & 2) != 0) {
            c5154p0.f20718a = i8 | 4;
        }
        C5127c c5127c = c5154p0.f20720c;
        if (c5127c != null && c5127c.m8384a()) {
            C5080D0 c5080d0 = this.f20812r;
            c5080d0.getClass();
            if (!(c5127c.m8384a() && (m8577c0 = AbstractC5157r.m8577c0(c5080d0.f20542t, c5127c.f20662a, c5080d0.f20536n)) >= 0 && AbstractC5444k.m9023c(c5080d0.f20542t.get(m8577c0), c5127c))) {
                synchronized (this.f20810p) {
                }
                return 1;
            }
            if (c5154p0.f20721d != null) {
                return m8624r(c5154p0, c5127c, obj);
            }
        }
        return 1;
    }

    /* renamed from: q */
    public final void m8623q() {
        C5165v c5165v;
        synchronized (this.f20810p) {
            try {
                for (Object obj : this.f20812r.f20537o) {
                    C5154p0 c5154p0 = obj instanceof C5154p0 ? (C5154p0) obj : null;
                    if (c5154p0 != null && (c5165v = c5154p0.f20719b) != null) {
                        c5165v.m8622p(c5154p0, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d8 A[RETURN] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m8624r(C5154p0 c5154p0, C5127c c5127c, Object obj) {
        int i8;
        int i9;
        synchronized (this.f20810p) {
            try {
                C5155q c5155q = this.f20805C;
                if (c5155q.f20729E && c5155q.m8517e0(c5154p0, obj)) {
                    return 4;
                }
                this.f20804B.getClass();
                this.f20807m.getClass();
                if (obj == null) {
                    ((C10846z) this.f20820z.f990n).m17470i(c5154p0, C5112U.f20650q);
                } else if (obj instanceof C5083F) {
                    Object m17466e = ((C10846z) this.f20820z.f990n).m17466e(c5154p0);
                    if (m17466e != null) {
                        if (m17466e instanceof C10812C) {
                            C10812C c10812c = (C10812C) m17466e;
                            Object[] objArr = c10812c.f46015b;
                            long[] jArr = c10812c.f46014a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i10 = 0;
                                loop0: while (true) {
                                    long j8 = jArr[i10];
                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j8 & 255) < 128) {
                                                i8 = 3;
                                                i9 = 2;
                                                if (objArr[(i10 << 3) + i12] == C5112U.f20650q) {
                                                    break loop0;
                                                }
                                            }
                                            j8 >>= 8;
                                        }
                                        i8 = 3;
                                        i9 = 2;
                                        if (i11 != 8) {
                                            break;
                                        }
                                    } else {
                                        i8 = 3;
                                        i9 = 2;
                                    }
                                    if (i10 == length) {
                                        break;
                                    }
                                    i10++;
                                }
                            }
                        } else {
                            i8 = 3;
                            i9 = 2;
                            if (m17466e == C5112U.f20650q) {
                            }
                            this.f20820z.m735m(c5154p0, obj);
                        }
                        this.f20807m.mo8466i(this);
                        return this.f20805C.f20729E ? i8 : i9;
                    }
                    i8 = 3;
                    i9 = 2;
                    this.f20820z.m735m(c5154p0, obj);
                    this.f20807m.mo8466i(this);
                    if (this.f20805C.f20729E) {
                    }
                } else {
                    ((C10846z) this.f20820z.f990n).m17470i(c5154p0, C5112U.f20650q);
                }
                i8 = 3;
                i9 = 2;
                this.f20807m.mo8466i(this);
                if (this.f20805C.f20729E) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: s */
    public final void m8625s(Object obj) {
        Object m17466e = ((C10846z) this.f20813s.f990n).m17466e(obj);
        if (m17466e == null) {
            return;
        }
        boolean z8 = m17466e instanceof C10812C;
        C0307x c0307x = this.f20819y;
        if (!z8) {
            C5154p0 c5154p0 = (C5154p0) m17466e;
            if (c5154p0.m8478c(obj) == 4) {
                c0307x.m735m(obj, c5154p0);
                return;
            }
            return;
        }
        C10812C c10812c = (C10812C) m17466e;
        Object[] objArr = c10812c.f46015b;
        long[] jArr = c10812c.f46014a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j8 = jArr[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j8) < 128) {
                        C5154p0 c5154p02 = (C5154p0) objArr[(i8 << 3) + i10];
                        if (c5154p02.m8478c(obj) == 4) {
                            c0307x.m735m(obj, c5154p02);
                        }
                    }
                    j8 >>= 8;
                }
                if (i9 != 8) {
                    return;
                }
            }
            if (i8 == length) {
                return;
            } else {
                i8++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        return true;
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8626t(Set set) {
        boolean z8 = set instanceof C5709f;
        C0307x c0307x = this.f20816v;
        C0307x c0307x2 = this.f20813s;
        if (z8) {
            C10812C c10812c = ((C5709f) set).f22643m;
            Object[] objArr = c10812c.f46015b;
            long[] jArr = c10812c.f46014a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i8 = 0;
                loop0: while (true) {
                    long j8 = jArr[i8];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8 - ((~(i8 - length)) >>> 31);
                        for (int i10 = 0; i10 < i9; i10++) {
                            if ((255 & j8) < 128) {
                                Object obj = objArr[(i8 << 3) + i10];
                                if (((C10846z) c0307x2.f990n).m17463b(obj) || ((C10846z) c0307x.f990n).m17463b(obj)) {
                                    break loop0;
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
                    }
                    i8++;
                }
            }
        } else {
            for (Object obj2 : set) {
                if (((C10846z) c0307x2.f990n).m17463b(obj2) || ((C10846z) c0307x.f990n).m17463b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: u */
    public final boolean m8627u() {
        boolean m8492J;
        synchronized (this.f20810p) {
            try {
                m8619m();
                try {
                    C0307x c0307x = this.f20820z;
                    this.f20820z = new C0307x(11);
                    try {
                        this.f20804B.getClass();
                        this.f20807m.getClass();
                        m8492J = this.f20805C.m8492J(c0307x);
                        if (!m8492J) {
                            m8620n();
                        }
                    } catch (Exception e3) {
                        this.f20820z = c0307x;
                        throw e3;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f20811q.f46012m.m17357g()) {
                            C10811B c10811b = this.f20811q;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c10811b.f46012m.m17357g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c10811b.iterator();
                                    while (true) {
                                        C6445c c6445c = (C6445c) it;
                                        if (!c6445c.hasNext()) {
                                            break;
                                        }
                                        InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) c6445c.next();
                                        c6445c.remove();
                                        interfaceC5170x0.mo1541c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e8) {
                        m8607a();
                        throw e8;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return m8492J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Set[]] */
    /* renamed from: v */
    public final void m8628v(C5709f c5709f) {
        C5709f c5709f2;
        while (true) {
            Object obj = this.f20809o.get();
            if (obj == null ? true : obj.equals(AbstractC5157r.f20780g)) {
                c5709f2 = c5709f;
            } else if (obj instanceof Set) {
                c5709f2 = new Set[]{obj, c5709f};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f20809o).toString());
                }
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                Set[] setArr = (Set[]) obj;
                AbstractC5444k.m9028h(setArr, "<this>");
                int length = setArr.length;
                ?? copyOf = Arrays.copyOf(setArr, length + 1);
                copyOf[length] = c5709f;
                c5709f2 = copyOf;
            }
            AtomicReference atomicReference = this.f20809o;
            while (!atomicReference.compareAndSet(obj, c5709f2)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.f20810p) {
                    m8620n();
                }
                return;
            }
            return;
        }
    }

    /* renamed from: w */
    public final void m8629w(Object obj) {
        C5154p0 m8484B;
        char c6;
        int i8;
        C5155q c5155q = this.f20805C;
        if (c5155q.f20766z <= 0 && (m8484B = c5155q.m8484B()) != null) {
            int i9 = m8484B.f20718a | 1;
            m8484B.f20718a = i9;
            if ((i9 & 32) == 0) {
                C10843w c10843w = m8484B.f20723f;
                if (c10843w == null) {
                    c10843w = new C10843w();
                    m8484B.f20723f = c10843w;
                }
                int i10 = m8484B.f20722e;
                int m17448b = c10843w.m17448b(obj);
                if (m17448b < 0) {
                    m17448b = ~m17448b;
                    i8 = -1;
                } else {
                    i8 = c10843w.f46106c[m17448b];
                }
                c10843w.f46105b[m17448b] = obj;
                c10843w.f46106c[m17448b] = i10;
                if (i8 == m8484B.f20722e) {
                    return;
                }
            }
            if (obj instanceof AbstractC7342B) {
                ((AbstractC7342B) obj).m12673e(1);
            }
            this.f20813s.m735m(obj, m8484B);
            if (obj instanceof C5083F) {
                C5083F c5083f = (C5083F) obj;
                C5081E m8336g = c5083f.m8336g();
                C0307x c0307x = this.f20816v;
                c0307x.m720L(obj);
                C10843w c10843w2 = m8336g.f20548e;
                Object[] objArr = c10843w2.f46105b;
                long[] jArr = c10843w2.f46104a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j8 = jArr[i11];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j8 & 255) < 128) {
                                    c6 = '\b';
                                    InterfaceC7341A interfaceC7341A = (InterfaceC7341A) objArr[(i11 << 3) + i13];
                                    if (interfaceC7341A instanceof AbstractC7342B) {
                                        ((AbstractC7342B) interfaceC7341A).m12673e(1);
                                    }
                                    c0307x.m735m(interfaceC7341A, obj);
                                } else {
                                    c6 = '\b';
                                }
                                j8 >>= c6;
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
                Object obj2 = m8336g.f20549f;
                C10846z c10846z = m8484B.f20724g;
                if (c10846z == null) {
                    c10846z = new C10846z();
                    m8484B.f20724g = c10846z;
                }
                c10846z.m17470i(c5083f, obj2);
            }
        }
    }

    /* renamed from: x */
    public final void m8630x(Object obj) {
        synchronized (this.f20810p) {
            try {
                m8625s(obj);
                Object m17466e = ((C10846z) this.f20816v.f990n).m17466e(obj);
                if (m17466e != null) {
                    if (m17466e instanceof C10812C) {
                        C10812C c10812c = (C10812C) m17466e;
                        Object[] objArr = c10812c.f46015b;
                        long[] jArr = c10812c.f46014a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i8 = 0;
                            while (true) {
                                long j8 = jArr[i8];
                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                                    for (int i10 = 0; i10 < i9; i10++) {
                                        if ((255 & j8) < 128) {
                                            m8625s((C5083F) objArr[(i8 << 3) + i10]);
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
                    } else {
                        m8625s((C5083F) m17466e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
