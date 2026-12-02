package p008B;

import java.util.List;
import p044F0.InterfaceC0996I;
import p129P.AbstractC3489c;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p295i0.AbstractC7739r;
import p295i0.InterfaceC7738q;

/* renamed from: B.b */
/* loaded from: classes3.dex */
public abstract class AbstractC0220b {

    /* renamed from: a */
    public static final C0216Y f767a = new C0216Y(1);

    /* renamed from: b */
    public static final C0216Y f768b = new C0216Y(2);

    /* renamed from: a */
    public static int m539a(int i8, int i9, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * i9, i8);
        int size = list.size();
        float f8 = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i11);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            if (m9561B == 0.0f) {
                int min2 = Math.min(interfaceC0996I.mo2098U(Integer.MAX_VALUE), i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i8 - min);
                min += min2;
                i10 = Math.max(i10, interfaceC0996I.mo2101e(min2));
            } else if (m9561B > 0.0f) {
                f8 += m9561B;
            }
        }
        int round = f8 == 0.0f ? 0 : i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i8 - min, 0) / f8);
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i12);
            float m9561B2 = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I2));
            if (m9561B2 > 0.0f) {
                i10 = Math.max(i10, interfaceC0996I2.mo2101e(round != Integer.MAX_VALUE ? Math.round(round * m9561B2) : Integer.MAX_VALUE));
            }
        }
        return i10;
    }

    /* renamed from: b */
    public static int m540b(int i8, int i9, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        float f8 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i12);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            int mo2098U = interfaceC0996I.mo2098U(i8);
            if (m9561B == 0.0f) {
                i11 += mo2098U;
            } else if (m9561B > 0.0f) {
                f8 += m9561B;
                i10 = Math.max(i10, Math.round(mo2098U / m9561B));
            }
        }
        return ((list.size() - 1) * i9) + Math.round(i10 * f8) + i11;
    }

    /* renamed from: c */
    public static int m541c(int i8, int i9, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * i9, i8);
        int size = list.size();
        float f8 = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i11);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            if (m9561B == 0.0f) {
                int min2 = Math.min(interfaceC0996I.mo2098U(Integer.MAX_VALUE), i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i8 - min);
                min += min2;
                i10 = Math.max(i10, interfaceC0996I.mo2099W(min2));
            } else if (m9561B > 0.0f) {
                f8 += m9561B;
            }
        }
        int round = f8 == 0.0f ? 0 : i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i8 - min, 0) / f8);
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i12);
            float m9561B2 = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I2));
            if (m9561B2 > 0.0f) {
                i10 = Math.max(i10, interfaceC0996I2.mo2099W(round != Integer.MAX_VALUE ? Math.round(round * m9561B2) : Integer.MAX_VALUE));
            }
        }
        return i10;
    }

    /* renamed from: d */
    public static int m542d(int i8, int i9, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        float f8 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i12);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            int mo2097O = interfaceC0996I.mo2097O(i8);
            if (m9561B == 0.0f) {
                i11 += mo2097O;
            } else if (m9561B > 0.0f) {
                f8 += m9561B;
                i10 = Math.max(i10, Math.round(mo2097O / m9561B));
            }
        }
        return ((list.size() - 1) * i9) + Math.round(i10 * f8) + i11;
    }

    /* renamed from: e */
    public static int m543e(int i8, int i9, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        float f8 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i12);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            int mo2101e = interfaceC0996I.mo2101e(i8);
            if (m9561B == 0.0f) {
                i11 += mo2101e;
            } else if (m9561B > 0.0f) {
                f8 += m9561B;
                i10 = Math.max(i10, Math.round(mo2101e / m9561B));
            }
        }
        return ((list.size() - 1) * i9) + Math.round(i10 * f8) + i11;
    }

    /* renamed from: f */
    public static int m544f(int i8, int i9, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * i9, i8);
        int size = list.size();
        float f8 = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i11);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            if (m9561B == 0.0f) {
                int min2 = Math.min(interfaceC0996I.mo2101e(Integer.MAX_VALUE), i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i8 - min);
                min += min2;
                i10 = Math.max(i10, interfaceC0996I.mo2098U(min2));
            } else if (m9561B > 0.0f) {
                f8 += m9561B;
            }
        }
        int round = f8 == 0.0f ? 0 : i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i8 - min, 0) / f8);
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i12);
            float m9561B2 = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I2));
            if (m9561B2 > 0.0f) {
                i10 = Math.max(i10, interfaceC0996I2.mo2098U(round != Integer.MAX_VALUE ? Math.round(round * m9561B2) : Integer.MAX_VALUE));
            }
        }
        return i10;
    }

    /* renamed from: g */
    public static int m545g(int i8, int i9, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        float f8 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i12);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            int mo2099W = interfaceC0996I.mo2099W(i8);
            if (m9561B == 0.0f) {
                i11 += mo2099W;
            } else if (m9561B > 0.0f) {
                f8 += m9561B;
                i10 = Math.max(i10, Math.round(mo2099W / m9561B));
            }
        }
        return ((list.size() - 1) * i9) + Math.round(i10 * f8) + i11;
    }

    /* renamed from: h */
    public static int m546h(int i8, int i9, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * i9, i8);
        int size = list.size();
        float f8 = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i11);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            if (m9561B == 0.0f) {
                int min2 = Math.min(interfaceC0996I.mo2101e(Integer.MAX_VALUE), i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i8 - min);
                min += min2;
                i10 = Math.max(i10, interfaceC0996I.mo2097O(min2));
            } else if (m9561B > 0.0f) {
                f8 += m9561B;
            }
        }
        int round = f8 == 0.0f ? 0 : i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i8 - min, 0) / f8);
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i12);
            float m9561B2 = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I2));
            if (m9561B2 > 0.0f) {
                i10 = Math.max(i10, interfaceC0996I2.mo2097O(round != Integer.MAX_VALUE ? Math.round(round * m9561B2) : Integer.MAX_VALUE));
            }
        }
        return i10;
    }

    /* renamed from: i */
    public static long m547i(int i8, long j8) {
        return AbstractC3489c.m6449b(i8 == 1 ? C6446a.m11063j(j8) : C6446a.m11062i(j8), i8 == 1 ? C6446a.m11061h(j8) : C6446a.m11060g(j8), i8 == 1 ? C6446a.m11062i(j8) : C6446a.m11063j(j8), i8 == 1 ? C6446a.m11060g(j8) : C6446a.m11061h(j8));
    }

    /* renamed from: j */
    public static long m548j(int i8, long j8) {
        return AbstractC3489c.m6449b(0, C6446a.m11061h(j8), (i8 & 4) != 0 ? C6446a.m11062i(j8) : 0, C6446a.m11060g(j8));
    }

    /* renamed from: k */
    public static final InterfaceC7738q m549k(InterfaceC7738q interfaceC7738q) {
        return AbstractC7739r.m13358a(interfaceC7738q, new C0213V(3, 4));
    }

    /* renamed from: l */
    public static C0230g m550l(float f8) {
        return new C0230g(f8, false, null);
    }

    /* renamed from: m */
    public static final InterfaceC7738q m551m(InterfaceC7738q interfaceC7738q) {
        return AbstractC7739r.m13358a(interfaceC7738q, new C0213V(3, 6));
    }

    /* renamed from: n */
    public static final long m552n(long j8) {
        return AbstractC3489c.m6449b(C6446a.m11063j(j8), C6446a.m11061h(j8), C6446a.m11062i(j8), C6446a.m11060g(j8));
    }
}
