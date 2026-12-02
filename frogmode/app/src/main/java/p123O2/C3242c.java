package p123O2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import p199X1.C5642y;

/* renamed from: O2.c */
/* loaded from: classes3.dex */
public final class C3242c extends AbstractC3243d {

    /* renamed from: o */
    public long f11715o;

    /* renamed from: p */
    public long[] f11716p;

    /* renamed from: q */
    public long[] f11717q;

    /* renamed from: Z0 */
    public static Serializable m5645Z0(int i8, C5642y c5642y) {
        if (i8 == 0) {
            return Double.valueOf(Double.longBitsToDouble(c5642y.m9428v()));
        }
        if (i8 == 1) {
            return Boolean.valueOf(c5642y.m9396B() == 1);
        }
        if (i8 == 2) {
            return m5647b1(c5642y);
        }
        if (i8 != 3) {
            if (i8 == 8) {
                return m5646a1(c5642y);
            }
            if (i8 != 10) {
                if (i8 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(c5642y.m9428v()));
                c5642y.m9409O(2);
                return date;
            }
            int m9400F = c5642y.m9400F();
            ArrayList arrayList = new ArrayList(m9400F);
            for (int i9 = 0; i9 < m9400F; i9++) {
                Serializable m5645Z0 = m5645Z0(c5642y.m9396B(), c5642y);
                if (m5645Z0 != null) {
                    arrayList.add(m5645Z0);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String m5647b1 = m5647b1(c5642y);
            int m9396B = c5642y.m9396B();
            if (m9396B == 9) {
                return hashMap;
            }
            Serializable m5645Z02 = m5645Z0(m9396B, c5642y);
            if (m5645Z02 != null) {
                hashMap.put(m5647b1, m5645Z02);
            }
        }
    }

    /* renamed from: a1 */
    public static HashMap m5646a1(C5642y c5642y) {
        int m9400F = c5642y.m9400F();
        HashMap hashMap = new HashMap(m9400F);
        for (int i8 = 0; i8 < m9400F; i8++) {
            String m5647b1 = m5647b1(c5642y);
            Serializable m5645Z0 = m5645Z0(c5642y.m9396B(), c5642y);
            if (m5645Z0 != null) {
                hashMap.put(m5647b1, m5645Z0);
            }
        }
        return hashMap;
    }

    /* renamed from: b1 */
    public static String m5647b1(C5642y c5642y) {
        int m9402H = c5642y.m9402H();
        int i8 = c5642y.f22536b;
        c5642y.m9409O(m9402H);
        return new String(c5642y.f22535a, i8, m9402H);
    }
}
