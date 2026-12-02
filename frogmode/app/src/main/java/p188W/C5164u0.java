package p188W;

import android.os.Trace;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p206Y.C5707d;
import p277g0.AbstractC7361n;
import p277g0.AbstractC7366s;
import p384s.C10812C;

/* renamed from: W.u0 */
/* loaded from: classes.dex */
public final class C5164u0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C5168w0 f20794n;

    /* renamed from: o */
    public final /* synthetic */ C10812C f20795o;

    /* renamed from: p */
    public final /* synthetic */ C10812C f20796p;

    /* renamed from: q */
    public final /* synthetic */ List f20797q;

    /* renamed from: r */
    public final /* synthetic */ List f20798r;

    /* renamed from: s */
    public final /* synthetic */ C10812C f20799s;

    /* renamed from: t */
    public final /* synthetic */ List f20800t;

    /* renamed from: u */
    public final /* synthetic */ C10812C f20801u;

    /* renamed from: v */
    public final /* synthetic */ Set f20802v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5164u0(C5168w0 c5168w0, C10812C c10812c, C10812C c10812c2, List list, List list2, C10812C c10812c3, List list3, C10812C c10812c4, Set set) {
        super(1);
        this.f20794n = c5168w0;
        this.f20795o = c10812c;
        this.f20796p = c10812c2;
        this.f20797q = list;
        this.f20798r = list2;
        this.f20799s = c10812c3;
        this.f20800t = list3;
        this.f20801u = c10812c4;
        this.f20802v = set;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long j8;
        long j9;
        long longValue = ((Number) obj).longValue();
        if (C5168w0.m8636r(this.f20794n)) {
            C5168w0 c5168w0 = this.f20794n;
            Trace.beginSection("Recomposer:animation");
            try {
                c5168w0.f20836a.m8395d(longValue);
                AbstractC7366s.m12747h();
            } finally {
            }
        }
        C5168w0 c5168w02 = this.f20794n;
        C10812C c10812c = this.f20795o;
        C10812C c10812c2 = this.f20796p;
        List list = this.f20797q;
        List list2 = this.f20798r;
        C10812C c10812c3 = this.f20799s;
        List list3 = this.f20800t;
        C10812C c10812c4 = this.f20801u;
        Set set = this.f20802v;
        Trace.beginSection("Recomposer:recompose");
        try {
            C5168w0.m8638t(c5168w02);
            synchronized (c5168w02.f20837b) {
                try {
                    C5707d c5707d = c5168w02.f20843h;
                    int i8 = c5707d.f22632o;
                    if (i8 > 0) {
                        Object[] objArr = c5707d.f22630m;
                        int i9 = 0;
                        do {
                            list.add((C5165v) objArr[i9]);
                            i9++;
                        } while (i9 < i8);
                    }
                    c5168w02.f20843h.m9507g();
                } finally {
                }
            }
            c10812c.m17352b();
            c10812c2.m17352b();
            while (true) {
                if (list.isEmpty() && list2.isEmpty()) {
                    break;
                }
                try {
                    try {
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            C5165v c5165v = (C5165v) list.get(i10);
                            C5165v m8637s = C5168w0.m8637s(c5168w02, c5165v, c10812c);
                            if (m8637s != null) {
                                list3.add(m8637s);
                            }
                            c10812c2.m17351a(c5165v);
                        }
                        list.clear();
                        if (c10812c.m17358h() || c5168w02.f20843h.m9512l()) {
                            synchronized (c5168w02.f20837b) {
                                try {
                                    List m8641A = c5168w02.m8641A();
                                    int size2 = m8641A.size();
                                    for (int i11 = 0; i11 < size2; i11++) {
                                        C5165v c5165v2 = (C5165v) m8641A.get(i11);
                                        if (!c10812c2.m17353c(c5165v2) && c5165v2.m8626t(set)) {
                                            list.add(c5165v2);
                                        }
                                    }
                                    C5707d c5707d2 = c5168w02.f20843h;
                                    int i12 = c5707d2.f22632o;
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < i12; i14++) {
                                        C5165v c5165v3 = (C5165v) c5707d2.f22630m[i14];
                                        if (!c10812c2.m17353c(c5165v3) && !list.contains(c5165v3)) {
                                            list.add(c5165v3);
                                            i13++;
                                        } else if (i13 > 0) {
                                            Object[] objArr2 = c5707d2.f22630m;
                                            objArr2[i14 - i13] = objArr2[i14];
                                        }
                                    }
                                    int i15 = i12 - i13;
                                    Arrays.fill(c5707d2.f22630m, i15, i12, (Object) null);
                                    c5707d2.f22632o = i15;
                                } finally {
                                }
                            }
                        }
                        if (list.isEmpty()) {
                            try {
                                C5166v0.m8632t(list2, c5168w02);
                                while (!list2.isEmpty()) {
                                    List m8644E = c5168w02.m8644E(list2, c10812c);
                                    c10812c3.getClass();
                                    for (Object obj2 : m8644E) {
                                        c10812c3.f46015b[c10812c3.m17354d(obj2)] = obj2;
                                    }
                                    C5166v0.m8632t(list2, c5168w02);
                                }
                            } catch (Exception e3) {
                                c5168w02.m8645F(e3, null);
                                C5166v0.m8631s(c5168w02, list, list2, list3, c10812c3, c10812c4, c10812c, c10812c2);
                            }
                        }
                    } catch (Exception e8) {
                        c5168w02.m8645F(e8, null);
                        C5166v0.m8631s(c5168w02, list, list2, list3, c10812c3, c10812c4, c10812c, c10812c2);
                        list.clear();
                    }
                } finally {
                    list.clear();
                }
            }
            if (!list3.isEmpty()) {
                try {
                    try {
                        int size3 = list3.size();
                        for (int i16 = 0; i16 < size3; i16++) {
                            c10812c4.m17351a((C5165v) list3.get(i16));
                        }
                        int size4 = list3.size();
                        for (int i17 = 0; i17 < size4; i17++) {
                            ((C5165v) list3.get(i17)).m8610d();
                        }
                        list3.clear();
                    } catch (Exception e9) {
                        c5168w02.m8645F(e9, null);
                        C5166v0.m8631s(c5168w02, list, list2, list3, c10812c3, c10812c4, c10812c, c10812c2);
                        list3.clear();
                    }
                } finally {
                    list3.clear();
                }
            }
            if (c10812c3.m17358h()) {
                try {
                    try {
                        c10812c4.m17359i(c10812c3);
                        Object[] objArr3 = c10812c3.f46015b;
                        j8 = 128;
                        long[] jArr = c10812c3.f46014a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i18 = 0;
                            j9 = 255;
                            while (true) {
                                long j10 = jArr[i18];
                                Object[] objArr4 = objArr3;
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i19 = 8 - ((~(i18 - length)) >>> 31);
                                    for (int i20 = 0; i20 < i19; i20++) {
                                        if ((j10 & 255) < 128) {
                                            ((C5165v) objArr4[(i18 << 3) + i20]).m8612f();
                                        }
                                        j10 >>= 8;
                                    }
                                    if (i19 != 8) {
                                        break;
                                    }
                                }
                                if (i18 == length) {
                                    break;
                                }
                                i18++;
                                objArr3 = objArr4;
                            }
                        } else {
                            j9 = 255;
                        }
                    } catch (Exception e10) {
                        c5168w02.m8645F(e10, null);
                        C5166v0.m8631s(c5168w02, list, list2, list3, c10812c3, c10812c4, c10812c, c10812c2);
                        c10812c3.m17352b();
                    }
                } finally {
                    c10812c3.m17352b();
                }
            } else {
                j8 = 128;
                j9 = 255;
            }
            try {
                if (c10812c4.m17358h()) {
                    try {
                        Object[] objArr5 = c10812c4.f46015b;
                        long[] jArr2 = c10812c4.f46014a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i21 = 0;
                            while (true) {
                                long j11 = jArr2[i21];
                                int i22 = length2;
                                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i23 = 8 - ((~(i21 - i22)) >>> 31);
                                    for (int i24 = 0; i24 < i23; i24++) {
                                        if ((j11 & j9) < j8) {
                                            ((C5165v) objArr5[(i21 << 3) + i24]).m8613g();
                                        }
                                        j11 >>= 8;
                                    }
                                    if (i23 != 8) {
                                        break;
                                    }
                                }
                                if (i21 == i22) {
                                    break;
                                }
                                i21++;
                                length2 = i22;
                            }
                        }
                    } catch (Exception e11) {
                        c5168w02.m8645F(e11, null);
                        C5166v0.m8631s(c5168w02, list, list2, list3, c10812c3, c10812c4, c10812c, c10812c2);
                        c10812c4.m17352b();
                    }
                }
                synchronized (c5168w02.f20837b) {
                    c5168w02.m8649x();
                }
                AbstractC7361n.m12721k().mo12687m();
                c10812c2.m17352b();
                c10812c.m17352b();
                c5168w02.f20849n = null;
                return C0900B.f3255a;
            } finally {
                c10812c4.m17352b();
            }
        } finally {
        }
    }
}
