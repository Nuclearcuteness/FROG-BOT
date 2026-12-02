package com.google.android.gms.internal.cast;

import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.cast.L2 */
/* loaded from: classes3.dex */
public abstract class AbstractC6616L2 {

    /* renamed from: a */
    public static final Class f26852a;

    /* renamed from: b */
    public static final C6628O2 f26853b;

    /* renamed from: c */
    public static final C6628O2 f26854c;

    static {
        Class<?> cls;
        Class<?> cls2;
        C6628O2 c6628o2 = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f26852a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                c6628o2 = (C6628O2) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        f26853b = c6628o2;
        f26854c = new C6628O2();
    }

    /* renamed from: a */
    public static void m11837a(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                int intValue = ((Integer) list.get(i9)).intValue();
                c6684c2.m11926O(i8 << 3);
                c6684c2.m11926O((intValue >> 31) ^ (intValue + intValue));
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int intValue2 = ((Integer) list.get(i11)).intValue();
            i10 += C6684c2.m11915T((intValue2 >> 31) ^ (intValue2 + intValue2));
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            int intValue3 = ((Integer) list.get(i9)).intValue();
            c6684c2.m11926O((intValue3 >> 31) ^ (intValue3 + intValue3));
            i9++;
        }
    }

    /* renamed from: b */
    public static void m11838b(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                long longValue = ((Long) list.get(i9)).longValue();
                c6684c2.m11927P(i8, (longValue >> 63) ^ (longValue + longValue));
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            long longValue2 = ((Long) list.get(i11)).longValue();
            i10 += C6684c2.m11916U((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            long longValue3 = ((Long) list.get(i9)).longValue();
            c6684c2.m11928Q((longValue3 >> 63) ^ (longValue3 + longValue3));
            i9++;
        }
    }

    /* renamed from: c */
    public static void m11839c(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                int intValue = ((Integer) list.get(i9)).intValue();
                c6684c2.m11926O(i8 << 3);
                c6684c2.m11926O(intValue);
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6684c2.m11915T(((Integer) list.get(i11)).intValue());
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11926O(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* renamed from: d */
    public static void m11840d(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6684c2.m11927P(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6684c2.m11916U(((Long) list.get(i11)).longValue());
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11928Q(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* renamed from: e */
    public static boolean m11841e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: f */
    public static int m11842f(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C6712j2)) {
            int i9 = 0;
            while (i8 < size) {
                i9 += C6684c2.m11913R(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return i9;
        }
        C6712j2 c6712j2 = (C6712j2) list;
        int i10 = 0;
        while (i8 < size) {
            c6712j2.m12012h(i8);
            i10 += C6684c2.m11913R(c6712j2.f27115n[i8]);
            i8++;
        }
        return i10;
    }

    /* renamed from: g */
    public static int m11843g(int i8, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6684c2.m11915T(i8 << 3) + 4) * size;
    }

    /* renamed from: h */
    public static int m11844h(int i8, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6684c2.m11915T(i8 << 3) + 8) * size;
    }

    /* renamed from: i */
    public static int m11845i(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C6712j2)) {
            int i9 = 0;
            while (i8 < size) {
                i9 += C6684c2.m11913R(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return i9;
        }
        C6712j2 c6712j2 = (C6712j2) list;
        int i10 = 0;
        while (i8 < size) {
            c6712j2.m12012h(i8);
            i10 += C6684c2.m11913R(c6712j2.f27115n[i8]);
            i8++;
        }
        return i10;
    }

    /* renamed from: j */
    public static int m11846j(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C6760v2)) {
            int i9 = 0;
            while (i8 < size) {
                i9 += C6684c2.m11916U(((Long) list.get(i8)).longValue());
                i8++;
            }
            return i9;
        }
        C6760v2 c6760v2 = (C6760v2) list;
        int i10 = 0;
        while (i8 < size) {
            c6760v2.m12050b(i8);
            i10 += C6684c2.m11916U(c6760v2.f27180n[i8]);
            i8++;
        }
        return i10;
    }

    /* renamed from: k */
    public static int m11847k(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C6712j2)) {
            int i9 = 0;
            while (i8 < size) {
                int intValue = ((Integer) list.get(i8)).intValue();
                i9 += C6684c2.m11915T((intValue >> 31) ^ (intValue + intValue));
                i8++;
            }
            return i9;
        }
        C6712j2 c6712j2 = (C6712j2) list;
        int i10 = 0;
        while (i8 < size) {
            c6712j2.m12012h(i8);
            int i11 = c6712j2.f27115n[i8];
            i10 += C6684c2.m11915T((i11 >> 31) ^ (i11 + i11));
            i8++;
        }
        return i10;
    }

    /* renamed from: l */
    public static int m11848l(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C6760v2)) {
            int i9 = 0;
            while (i8 < size) {
                long longValue = ((Long) list.get(i8)).longValue();
                i9 += C6684c2.m11916U((longValue >> 63) ^ (longValue + longValue));
                i8++;
            }
            return i9;
        }
        C6760v2 c6760v2 = (C6760v2) list;
        int i10 = 0;
        while (i8 < size) {
            c6760v2.m12050b(i8);
            long j8 = c6760v2.f27180n[i8];
            i10 += C6684c2.m11916U((j8 >> 63) ^ (j8 + j8));
            i8++;
        }
        return i10;
    }

    /* renamed from: m */
    public static int m11849m(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C6712j2)) {
            int i9 = 0;
            while (i8 < size) {
                i9 += C6684c2.m11915T(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return i9;
        }
        C6712j2 c6712j2 = (C6712j2) list;
        int i10 = 0;
        while (i8 < size) {
            c6712j2.m12012h(i8);
            i10 += C6684c2.m11915T(c6712j2.f27115n[i8]);
            i8++;
        }
        return i10;
    }

    /* renamed from: n */
    public static int m11850n(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C6760v2)) {
            int i9 = 0;
            while (i8 < size) {
                i9 += C6684c2.m11916U(((Long) list.get(i8)).longValue());
                i8++;
            }
            return i9;
        }
        C6760v2 c6760v2 = (C6760v2) list;
        int i10 = 0;
        while (i8 < size) {
            c6760v2.m12050b(i8);
            i10 += C6684c2.m11916U(c6760v2.f27180n[i8]);
            i8++;
        }
        return i10;
    }

    /* renamed from: o */
    public static void m11851o(C6628O2 c6628o2, Object obj, Object obj2) {
        c6628o2.getClass();
        AbstractC6708i2 abstractC6708i2 = (AbstractC6708i2) obj;
        C6624N2 c6624n2 = abstractC6708i2.zzc;
        C6624N2 c6624n22 = ((AbstractC6708i2) obj2).zzc;
        C6624N2 c6624n23 = C6624N2.f26862e;
        if (!c6624n23.equals(c6624n22)) {
            if (c6624n23.equals(c6624n2)) {
                c6624n2.getClass();
                c6624n22.getClass();
                int[] copyOf = Arrays.copyOf(c6624n2.f26863a, 0);
                System.arraycopy(c6624n22.f26863a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(c6624n2.f26864b, 0);
                System.arraycopy(c6624n22.f26864b, 0, copyOf2, 0, 0);
                c6624n2 = new C6624N2(copyOf, copyOf2, true);
            } else {
                c6624n2.getClass();
                if (!c6624n22.equals(c6624n23)) {
                    if (!c6624n2.f26866d) {
                        throw new UnsupportedOperationException();
                    }
                    int[] iArr = c6624n2.f26863a;
                    int length = iArr.length;
                    System.arraycopy(c6624n22.f26863a, 0, iArr, 0, 0);
                    System.arraycopy(c6624n22.f26864b, 0, c6624n2.f26864b, 0, 0);
                }
            }
        }
        abstractC6708i2.zzc = c6624n2;
    }

    /* renamed from: p */
    public static void m11852p(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i9)).booleanValue();
                c6684c2.m11926O(i8 << 3);
                c6684c2.m11917F(booleanValue ? (byte) 1 : (byte) 0);
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Boolean) list.get(i11)).getClass();
            i10++;
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11917F(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : (byte) 0);
            i9++;
        }
    }

    /* renamed from: q */
    public static void m11853q(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6684c2.m11922K(i8, Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Double) list.get(i11)).getClass();
            i10 += 8;
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11923L(Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
            i9++;
        }
    }

    /* renamed from: r */
    public static void m11854r(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                int intValue = ((Integer) list.get(i9)).intValue();
                c6684c2.m11926O(i8 << 3);
                if (intValue >= 0) {
                    c6684c2.m11926O(intValue);
                } else {
                    c6684c2.m11928Q(intValue);
                }
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6684c2.m11913R(((Integer) list.get(i11)).intValue());
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            int intValue2 = ((Integer) list.get(i9)).intValue();
            if (intValue2 >= 0) {
                c6684c2.m11926O(intValue2);
            } else {
                c6684c2.m11928Q(intValue2);
            }
            i9++;
        }
    }

    /* renamed from: s */
    public static void m11855s(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6684c2.m11920I(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Integer) list.get(i11)).getClass();
            i10 += 4;
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11921J(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* renamed from: t */
    public static void m11856t(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6684c2.m11922K(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Long) list.get(i11)).getClass();
            i10 += 8;
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11923L(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* renamed from: u */
    public static void m11857u(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6684c2.m11920I(i8, Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Float) list.get(i11)).getClass();
            i10 += 4;
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11921J(Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
            i9++;
        }
    }

    /* renamed from: v */
    public static void m11858v(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                int intValue = ((Integer) list.get(i9)).intValue();
                c6684c2.m11926O(i8 << 3);
                if (intValue >= 0) {
                    c6684c2.m11926O(intValue);
                } else {
                    c6684c2.m11928Q(intValue);
                }
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6684c2.m11913R(((Integer) list.get(i11)).intValue());
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            int intValue2 = ((Integer) list.get(i9)).intValue();
            if (intValue2 >= 0) {
                c6684c2.m11926O(intValue2);
            } else {
                c6684c2.m11928Q(intValue2);
            }
            i9++;
        }
    }

    /* renamed from: w */
    public static void m11859w(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6684c2.m11927P(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6684c2.m11916U(((Long) list.get(i11)).longValue());
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11928Q(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* renamed from: x */
    public static void m11860x(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6684c2.m11920I(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Integer) list.get(i11)).getClass();
            i10 += 4;
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11921J(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* renamed from: y */
    public static void m11861y(int i8, List list, C6768x2 c6768x2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6684c2.m11922K(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        c6684c2.m11925N(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Long) list.get(i11)).getClass();
            i10 += 8;
        }
        c6684c2.m11926O(i10);
        while (i9 < list.size()) {
            c6684c2.m11923L(((Long) list.get(i9)).longValue());
            i9++;
        }
    }
}
