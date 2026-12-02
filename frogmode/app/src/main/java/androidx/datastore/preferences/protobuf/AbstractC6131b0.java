package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import p159S4.AbstractC4069E1;

/* renamed from: androidx.datastore.preferences.protobuf.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC6131b0 {

    /* renamed from: a */
    public static final Class f24669a;

    /* renamed from: b */
    public static final C6145i0 f24670b;

    /* renamed from: c */
    public static final C6145i0 f24671c;

    static {
        Class<?> cls;
        Class<?> cls2;
        C6125X c6125x = C6125X.f24658c;
        C6145i0 c6145i0 = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f24669a = cls;
        try {
            C6125X c6125x2 = C6125X.f24658c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                c6145i0 = (C6145i0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f24670b = c6145i0;
        f24671c = new C6145i0();
    }

    /* renamed from: a */
    public static int m10382a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC6176y) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 += C6150l.m10489V(((Integer) list.get(i9)).intValue());
        }
        return i8;
    }

    /* renamed from: b */
    public static int m10383b(int i8, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6150l.m10487T(i8) + 4) * size;
    }

    /* renamed from: c */
    public static int m10384c(int i8, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6150l.m10487T(i8) + 8) * size;
    }

    /* renamed from: d */
    public static int m10385d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC6176y) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 += C6150l.m10489V(((Integer) list.get(i9)).intValue());
        }
        return i8;
    }

    /* renamed from: e */
    public static int m10386e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC6110H) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 += C6150l.m10489V(((Long) list.get(i9)).longValue());
        }
        return i8;
    }

    /* renamed from: f */
    public static int m10387f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof AbstractC6176y)) {
                int i8 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += C6150l.m10488U((intValue >> 31) ^ (intValue << 1));
                }
                return i8;
            }
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    /* renamed from: g */
    public static int m10388g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof AbstractC6110H)) {
                int i8 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    long longValue = ((Long) list.get(i9)).longValue();
                    i8 += C6150l.m10489V((longValue >> 63) ^ (longValue << 1));
                }
                return i8;
            }
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    /* renamed from: h */
    public static int m10389h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC6176y) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 += C6150l.m10488U(((Integer) list.get(i9)).intValue());
        }
        return i8;
    }

    /* renamed from: i */
    public static int m10390i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC6110H) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 += C6150l.m10489V(((Long) list.get(i9)).longValue());
        }
        return i8;
    }

    /* renamed from: k */
    public static void m10392k(C6145i0 c6145i0, Object obj, Object obj2) {
        c6145i0.getClass();
        AbstractC6174x abstractC6174x = (AbstractC6174x) obj;
        C6143h0 c6143h0 = abstractC6174x.unknownFields;
        C6143h0 c6143h02 = ((AbstractC6174x) obj2).unknownFields;
        C6143h0 c6143h03 = C6143h0.f24695f;
        if (!c6143h03.equals(c6143h02)) {
            if (c6143h03.equals(c6143h0)) {
                int i8 = c6143h0.f24696a + c6143h02.f24696a;
                int[] copyOf = Arrays.copyOf(c6143h0.f24697b, i8);
                System.arraycopy(c6143h02.f24697b, 0, copyOf, c6143h0.f24696a, c6143h02.f24696a);
                Object[] copyOf2 = Arrays.copyOf(c6143h0.f24698c, i8);
                System.arraycopy(c6143h02.f24698c, 0, copyOf2, c6143h0.f24696a, c6143h02.f24696a);
                c6143h0 = new C6143h0(i8, copyOf, copyOf2, true);
            } else {
                c6143h0.getClass();
                if (!c6143h02.equals(c6143h03)) {
                    if (!c6143h0.f24700e) {
                        throw new UnsupportedOperationException();
                    }
                    int i9 = c6143h0.f24696a + c6143h02.f24696a;
                    c6143h0.m10425a(i9);
                    System.arraycopy(c6143h02.f24697b, 0, c6143h0.f24697b, c6143h0.f24696a, c6143h02.f24696a);
                    System.arraycopy(c6143h02.f24698c, 0, c6143h0.f24698c, c6143h0.f24696a, c6143h02.f24696a);
                    c6143h0.f24696a = i9;
                }
            }
        }
        abstractC6174x.unknownFields = c6143h0;
    }

    /* renamed from: l */
    public static boolean m10393l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: m */
    public static void m10394m(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6134d;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10499a0(i8, ((Boolean) list.get(i9)).booleanValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Boolean) list.get(i11)).getClass();
            Logger logger = C6150l.f24718q;
            i10++;
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10497Y(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : (byte) 0);
            i9++;
        }
    }

    /* renamed from: n */
    public static void m10395n(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6152m;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                double doubleValue = ((Double) list.get(i9)).doubleValue();
                c6150l.getClass();
                c6150l.m10504f0(i8, Double.doubleToRawLongBits(doubleValue));
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Double) list.get(i11)).getClass();
            Logger logger = C6150l.f24718q;
            i10 += 8;
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10505g0(Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
            i9++;
        }
    }

    /* renamed from: o */
    public static void m10396o(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6176y;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10506h0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6150l.m10489V(((Integer) list.get(i11)).intValue());
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10507i0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* renamed from: p */
    public static void m10397p(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6176y;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10502d0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Integer) list.get(i11)).getClass();
            Logger logger = C6150l.f24718q;
            i10 += 4;
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10503e0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* renamed from: q */
    public static void m10398q(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6110H;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10504f0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Long) list.get(i11)).getClass();
            Logger logger = C6150l.f24718q;
            i10 += 8;
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10505g0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* renamed from: r */
    public static void m10399r(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6166t;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                float floatValue = ((Float) list.get(i9)).floatValue();
                c6150l.getClass();
                c6150l.m10502d0(i8, Float.floatToRawIntBits(floatValue));
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Float) list.get(i11)).getClass();
            Logger logger = C6150l.f24718q;
            i10 += 4;
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10503e0(Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
            i9++;
        }
    }

    /* renamed from: s */
    public static void m10400s(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6176y;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10506h0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6150l.m10489V(((Integer) list.get(i11)).intValue());
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10507i0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* renamed from: t */
    public static void m10401t(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6110H;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10514p0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6150l.m10489V(((Long) list.get(i11)).longValue());
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10515q0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* renamed from: u */
    public static void m10402u(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6176y;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10502d0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Integer) list.get(i11)).getClass();
            Logger logger = C6150l.f24718q;
            i10 += 4;
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10503e0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* renamed from: v */
    public static void m10403v(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6110H;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10504f0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Long) list.get(i11)).getClass();
            Logger logger = C6150l.f24718q;
            i10 += 8;
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10505g0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* renamed from: w */
    public static void m10404w(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6176y;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                int intValue = ((Integer) list.get(i9)).intValue();
                c6150l.m10512n0(i8, (intValue >> 31) ^ (intValue << 1));
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int intValue2 = ((Integer) list.get(i11)).intValue();
            i10 += C6150l.m10488U((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            int intValue3 = ((Integer) list.get(i9)).intValue();
            c6150l.m10513o0((intValue3 >> 31) ^ (intValue3 << 1));
            i9++;
        }
    }

    /* renamed from: x */
    public static void m10405x(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6110H;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                long longValue = ((Long) list.get(i9)).longValue();
                c6150l.m10514p0(i8, (longValue >> 63) ^ (longValue << 1));
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            long longValue2 = ((Long) list.get(i11)).longValue();
            i10 += C6150l.m10489V((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            long longValue3 = ((Long) list.get(i9)).longValue();
            c6150l.m10515q0((longValue3 >> 63) ^ (longValue3 << 1));
            i9++;
        }
    }

    /* renamed from: y */
    public static void m10406y(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6176y;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10512n0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6150l.m10488U(((Integer) list.get(i11)).intValue());
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10513o0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* renamed from: z */
    public static void m10407z(int i8, List list, C6112J c6112j, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c6112j.getClass();
        boolean z9 = list instanceof AbstractC6110H;
        C6150l c6150l = (C6150l) c6112j.f24631a;
        if (z9) {
            AbstractC4069E1.m7237w(list);
            if (!z8) {
                throw null;
            }
            c6150l.m10511m0(i8, 2);
            throw null;
        }
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                c6150l.m10514p0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        c6150l.m10511m0(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += C6150l.m10489V(((Long) list.get(i11)).longValue());
        }
        c6150l.m10513o0(i10);
        while (i9 < list.size()) {
            c6150l.m10515q0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* renamed from: j */
    public static Object m10391j(Object obj, int i8, AbstractC6130b abstractC6130b, Object obj2, C6145i0 c6145i0) {
        return obj2;
    }
}
