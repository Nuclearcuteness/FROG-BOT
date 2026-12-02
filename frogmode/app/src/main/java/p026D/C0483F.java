package p026D;

import java.util.ArrayList;
import p035E.C0683h;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p222a.AbstractC5852a;

/* renamed from: D.F */
/* loaded from: classes3.dex */
public final class C0483F {

    /* renamed from: a */
    public final C0507o f1712a;

    /* renamed from: b */
    public final ArrayList f1713b;

    /* renamed from: c */
    public int f1714c;

    /* renamed from: d */
    public int f1715d;

    /* renamed from: e */
    public int f1716e;

    /* renamed from: f */
    public int f1717f;

    /* renamed from: g */
    public final ArrayList f1718g;

    /* renamed from: h */
    public Object f1719h;

    /* renamed from: i */
    public int f1720i;

    public C0483F(C0507o c0507o) {
        this.f1712a = c0507o;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0480C(0, 0));
        this.f1713b = arrayList;
        this.f1717f = -1;
        this.f1718g = new ArrayList();
        this.f1719h = C1157z.f3959m;
    }

    /* renamed from: a */
    public final int m1254a() {
        return ((int) Math.sqrt((m1257d() * 1.0d) / this.f1720i)) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        if (r9 < r7) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0482E m1255b(int i8) {
        int i9;
        int i10;
        int i11;
        ArrayList arrayList;
        boolean z8 = true;
        if (!this.f1712a.f1794d) {
            int i12 = this.f1720i;
            int i13 = i8 * i12;
            int m1257d = m1257d() - i13;
            if (i12 > m1257d) {
                i12 = m1257d;
            }
            if (i12 < 0) {
                i12 = 0;
            }
            if (i12 == this.f1719h.size()) {
                arrayList = this.f1719h;
            } else {
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i14 = 0; i14 < i12; i14++) {
                    arrayList2.add(new C0498f(AbstractC5852a.m9666e(1)));
                }
                this.f1719h = arrayList2;
                arrayList = arrayList2;
            }
            return new C0482E(i13, 0, arrayList);
        }
        int m1254a = i8 / m1254a();
        ArrayList arrayList3 = this.f1713b;
        int min = Math.min(m1254a, arrayList3.size() - 1);
        int m1254a2 = m1254a() * min;
        int i15 = ((C0480C) arrayList3.get(min)).f1705a;
        int i16 = ((C0480C) arrayList3.get(min)).f1706b;
        int i17 = this.f1714c;
        ArrayList arrayList4 = this.f1718g;
        if (m1254a2 <= i17 && i17 <= i8) {
            i15 = this.f1715d;
            i16 = this.f1716e;
            m1254a2 = i17;
        } else if (min == this.f1717f && (i9 = i8 - m1254a2) < arrayList4.size()) {
            i15 = ((Number) arrayList4.get(i9)).intValue();
            m1254a2 = i8;
            i16 = 0;
        }
        if (m1254a2 % m1254a() == 0) {
            int m1254a3 = m1254a();
            int i18 = i8 - m1254a2;
            if (2 <= i18) {
            }
        }
        z8 = false;
        if (z8) {
            this.f1717f = min;
            arrayList4.clear();
        }
        if (m1254a2 > i8) {
            throw new IllegalStateException("currentLine > lineIndex");
        }
        while (m1254a2 < i8 && i15 < m1257d()) {
            if (z8) {
                arrayList4.add(Integer.valueOf(i15));
            }
            int i19 = 0;
            while (i19 < this.f1720i && i15 < m1257d()) {
                if (i16 == 0) {
                    i11 = i16;
                    i16 = m1258e(i15);
                } else {
                    i11 = 0;
                }
                i19 += i16;
                if (i19 > this.f1720i) {
                    break;
                }
                i15++;
                i16 = i11;
            }
            m1254a2++;
            if (m1254a2 % m1254a() == 0 && i15 < m1257d()) {
                if (arrayList3.size() != m1254a2 / m1254a()) {
                    throw new IllegalStateException("invalid starting point");
                }
                arrayList3.add(new C0480C(i15, i16));
            }
        }
        this.f1714c = i8;
        this.f1715d = i15;
        this.f1716e = i16;
        ArrayList arrayList5 = new ArrayList();
        int i20 = i15;
        int i21 = 0;
        while (i21 < this.f1720i && i20 < m1257d()) {
            if (i16 == 0) {
                int i22 = i16;
                i16 = m1258e(i20);
                i10 = i22;
            } else {
                i10 = 0;
            }
            i21 += i16;
            if (i21 > this.f1720i) {
                break;
            }
            i20++;
            arrayList5.add(new C0498f(AbstractC5852a.m9666e(i16)));
            i16 = i10;
        }
        return new C0482E(i15, 0, arrayList5);
    }

    /* renamed from: c */
    public final int m1256c(int i8) {
        int i9;
        if (m1257d() <= 0) {
            return 0;
        }
        if (i8 >= m1257d()) {
            throw new IllegalArgumentException("ItemIndex > total count");
        }
        if (!this.f1712a.f1794d) {
            return i8 / this.f1720i;
        }
        ArrayList arrayList = this.f1713b;
        int size = arrayList.size();
        AbstractC1148q.m2350m0(arrayList.size(), size);
        int i10 = size - 1;
        int i11 = 0;
        while (true) {
            if (i11 > i10) {
                i9 = -(i11 + 1);
                break;
            }
            i9 = (i11 + i10) >>> 1;
            int i12 = ((C0480C) arrayList.get(i9)).f1705a - i8;
            if (i12 >= 0) {
                if (i12 <= 0) {
                    break;
                }
                i10 = i9 - 1;
            } else {
                i11 = i9 + 1;
            }
        }
        if (i9 < 0) {
            i9 = (-i9) - 2;
        }
        int m1254a = m1254a() * i9;
        int i13 = ((C0480C) arrayList.get(i9)).f1705a;
        if (i13 > i8) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex");
        }
        int i14 = 0;
        while (i13 < i8) {
            int i15 = i13 + 1;
            int m1258e = m1258e(i13);
            i14 += m1258e;
            int i16 = this.f1720i;
            if (i14 >= i16) {
                if (i14 == i16) {
                    m1254a++;
                    i14 = 0;
                } else {
                    m1254a++;
                    i14 = m1258e;
                }
            }
            if (m1254a % m1254a() == 0 && m1254a / m1254a() >= arrayList.size()) {
                arrayList.add(new C0480C(i15 - (i14 > 0 ? 1 : 0), 0));
            }
            i13 = i15;
        }
        return m1258e(i8) + i14 > this.f1720i ? m1254a + 1 : m1254a;
    }

    /* renamed from: d */
    public final int m1257d() {
        return this.f1712a.f1793c.f2457n;
    }

    /* renamed from: e */
    public final int m1258e(int i8) {
        C0481D c0481d = C0481D.f1707a;
        C0481D.f1708b = this.f1720i;
        C0683h m1561e = this.f1712a.f1793c.m1561e(i8);
        return (int) ((C0498f) ((C0502j) m1561e.f2397c).f1780b.mo3i(c0481d, Integer.valueOf(i8 - m1561e.f2395a))).f1761a;
    }
}
