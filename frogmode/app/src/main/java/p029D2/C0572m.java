package p029D2;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Map;
import p003A2.C0031B0;
import p003A2.C0061c;
import p008B.AbstractC0203L;
import p172U1.C4716u0;
import p172U1.C4718v0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p241b7.AbstractC6437i;
import p304j$.util.Objects;

/* renamed from: D2.m */
/* loaded from: classes3.dex */
public final class C0572m extends C4718v0 {

    /* renamed from: A0 */
    public static final String f2018A0;

    /* renamed from: B0 */
    public static final String f2019B0;

    /* renamed from: C0 */
    public static final String f2020C0;

    /* renamed from: D0 */
    public static final String f2021D0;

    /* renamed from: E0 */
    public static final String f2022E0;

    /* renamed from: F0 */
    public static final String f2023F0;

    /* renamed from: G0 */
    public static final String f2024G0;

    /* renamed from: H0 */
    public static final String f2025H0;

    /* renamed from: I0 */
    public static final String f2026I0;

    /* renamed from: J0 */
    public static final String f2027J0;

    /* renamed from: K0 */
    public static final String f2028K0;

    /* renamed from: L0 */
    public static final String f2029L0;

    /* renamed from: M0 */
    public static final String f2030M0;

    /* renamed from: N0 */
    public static final String f2031N0;

    /* renamed from: O0 */
    public static final String f2032O0;

    /* renamed from: P0 */
    public static final String f2033P0;

    /* renamed from: Q0 */
    public static final String f2034Q0;

    /* renamed from: x0 */
    public static final C0572m f2035x0 = new C0572m(new C0571l());

    /* renamed from: y0 */
    public static final String f2036y0;

    /* renamed from: z0 */
    public static final String f2037z0;

    /* renamed from: o0 */
    public final boolean f2038o0;

    /* renamed from: p0 */
    public final boolean f2039p0;

    /* renamed from: q0 */
    public final boolean f2040q0;

    /* renamed from: r0 */
    public final boolean f2041r0;

    /* renamed from: s0 */
    public final boolean f2042s0;

    /* renamed from: t0 */
    public final boolean f2043t0;

    /* renamed from: u0 */
    public final boolean f2044u0;

    /* renamed from: v0 */
    public final SparseArray f2045v0;

    /* renamed from: w0 */
    public final SparseBooleanArray f2046w0;

    static {
        String str = AbstractC5617G.f22445a;
        f2036y0 = Integer.toString(1000, 36);
        f2037z0 = Integer.toString(1001, 36);
        f2018A0 = Integer.toString(1002, 36);
        f2019B0 = Integer.toString(1003, 36);
        f2020C0 = Integer.toString(1004, 36);
        f2021D0 = Integer.toString(1005, 36);
        f2022E0 = Integer.toString(1006, 36);
        f2023F0 = Integer.toString(1007, 36);
        f2024G0 = Integer.toString(1008, 36);
        f2025H0 = Integer.toString(1009, 36);
        f2026I0 = Integer.toString(1010, 36);
        f2027J0 = Integer.toString(1011, 36);
        f2028K0 = Integer.toString(1012, 36);
        f2029L0 = Integer.toString(1013, 36);
        f2030M0 = Integer.toString(1014, 36);
        f2031N0 = Integer.toString(1015, 36);
        f2032O0 = Integer.toString(1016, 36);
        f2033P0 = Integer.toString(1017, 36);
        f2034Q0 = Integer.toString(1018, 36);
    }

    public C0572m(C0571l c0571l) {
        super(c0571l);
        this.f2038o0 = c0571l.f2009F;
        this.f2039p0 = c0571l.f2010G;
        this.f2040q0 = c0571l.f2011H;
        this.f2041r0 = c0571l.f2012I;
        this.f2042s0 = c0571l.f2013J;
        this.f2043t0 = c0571l.f2014K;
        this.f2044u0 = c0571l.f2015L;
        this.f2045v0 = c0571l.f2016M;
        this.f2046w0 = c0571l.f2017N;
    }

    @Override // p172U1.C4718v0
    /* renamed from: a */
    public final C4716u0 mo1404a() {
        return new C0571l(this);
    }

    @Override // p172U1.C4718v0
    /* renamed from: c */
    public final Bundle mo1405c() {
        Bundle mo1405c = super.mo1405c();
        mo1405c.putBoolean(f2036y0, this.f2038o0);
        mo1405c.putBoolean(f2037z0, false);
        mo1405c.putBoolean(f2018A0, this.f2039p0);
        mo1405c.putBoolean(f2030M0, false);
        mo1405c.putBoolean(f2019B0, this.f2040q0);
        mo1405c.putBoolean(f2020C0, false);
        mo1405c.putBoolean(f2021D0, false);
        mo1405c.putBoolean(f2022E0, false);
        mo1405c.putBoolean(f2031N0, false);
        mo1405c.putBoolean(f2034Q0, this.f2041r0);
        mo1405c.putBoolean(f2032O0, this.f2042s0);
        mo1405c.putBoolean(f2023F0, this.f2043t0);
        mo1405c.putBoolean(f2024G0, false);
        mo1405c.putBoolean(f2025H0, this.f2044u0);
        mo1405c.putBoolean(f2033P0, false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        int i8 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f2045v0;
            if (i8 >= sparseArray2.size()) {
                SparseBooleanArray sparseBooleanArray = this.f2046w0;
                int[] iArr = new int[sparseBooleanArray.size()];
                for (int i9 = 0; i9 < sparseBooleanArray.size(); i9++) {
                    iArr[i9] = sparseBooleanArray.keyAt(i9);
                }
                mo1405c.putIntArray(f2029L0, iArr);
                return mo1405c;
            }
            int keyAt = sparseArray2.keyAt(i8);
            for (Map.Entry entry : ((Map) sparseArray2.valueAt(i8)).entrySet()) {
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                arrayList2.add((C0031B0) entry.getKey());
                arrayList.add(Integer.valueOf(keyAt));
            }
            mo1405c.putIntArray(f2026I0, AbstractC6437i.m11026P(arrayList));
            mo1405c.putParcelableArrayList(f2027J0, AbstractC5622e.m9363j(arrayList2, new C0061c(6)));
            SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>(sparseArray.size());
            if (sparseArray.size() > 0) {
                sparseArray.keyAt(0);
                AbstractC0203L.m524y(sparseArray.valueAt(0));
                throw null;
            }
            mo1405c.putSparseParcelableArray(f2028K0, sparseArray3);
            i8++;
        }
    }

    @Override // p172U1.C4718v0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0572m.class == obj.getClass()) {
            C0572m c0572m = (C0572m) obj;
            if (super.equals(c0572m) && this.f2038o0 == c0572m.f2038o0 && this.f2039p0 == c0572m.f2039p0 && this.f2040q0 == c0572m.f2040q0 && this.f2041r0 == c0572m.f2041r0 && this.f2042s0 == c0572m.f2042s0 && this.f2043t0 == c0572m.f2043t0 && this.f2044u0 == c0572m.f2044u0) {
                SparseBooleanArray sparseBooleanArray = this.f2046w0;
                int size = sparseBooleanArray.size();
                SparseBooleanArray sparseBooleanArray2 = c0572m.f2046w0;
                if (sparseBooleanArray2.size() == size) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size) {
                            SparseArray sparseArray = this.f2045v0;
                            int size2 = sparseArray.size();
                            SparseArray sparseArray2 = c0572m.f2045v0;
                            if (sparseArray2.size() == size2) {
                                for (int i9 = 0; i9 < size2; i9++) {
                                    int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i9));
                                    if (indexOfKey >= 0) {
                                        Map map = (Map) sparseArray.valueAt(i9);
                                        Map map2 = (Map) sparseArray2.valueAt(indexOfKey);
                                        if (map2.size() == map.size()) {
                                            for (Map.Entry entry : map.entrySet()) {
                                                C0031B0 c0031b0 = (C0031B0) entry.getKey();
                                                if (map2.containsKey(c0031b0) && Objects.equals(entry.getValue(), map2.get(c0031b0))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        } else {
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i8)) < 0) {
                                break;
                            }
                            i8++;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p172U1.C4718v0
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f2038o0 ? 1 : 0)) * 961) + (this.f2039p0 ? 1 : 0)) * 961) + (this.f2040q0 ? 1 : 0)) * 28629151) + (this.f2041r0 ? 1 : 0)) * 31) + (this.f2042s0 ? 1 : 0)) * 31) + (this.f2043t0 ? 1 : 0)) * 961) + (this.f2044u0 ? 1 : 0)) * 31;
    }
}
