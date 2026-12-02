package p342n0;

import java.util.Arrays;
import java.util.Comparator;
import p050F6.AbstractC1145n;
import p062H0.AbstractC1382g;
import p062H0.C1351G;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;

/* renamed from: n0.x */
/* loaded from: classes3.dex */
public final class C10265x implements Comparator {

    /* renamed from: m */
    public static final C10265x f43739m = new C10265x();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C10263v c10263v = (C10263v) obj;
        C10263v c10263v2 = (C10263v) obj2;
        int i8 = 0;
        if (AbstractC10108l.m16131j0(c10263v) && AbstractC10108l.m16131j0(c10263v2)) {
            C1351G m3016q = AbstractC1382g.m3016q(c10263v);
            C1351G m3016q2 = AbstractC1382g.m3016q(c10263v2);
            if (!AbstractC5444k.m9023c(m3016q, m3016q2)) {
                Object[] objArr = new C1351G[16];
                int i9 = 0;
                while (m3016q != null) {
                    int i10 = i9 + 1;
                    if (objArr.length < i10) {
                        objArr = Arrays.copyOf(objArr, Math.max(i10, objArr.length * 2));
                        AbstractC5444k.m9027g(objArr, "copyOf(this, newSize)");
                    }
                    if (i9 != 0) {
                        AbstractC1145n.m2266Z(0 + 1, 0, i9, objArr, objArr);
                    }
                    objArr[0] = m3016q;
                    i9++;
                    m3016q = m3016q.m2879s();
                }
                Object[] objArr2 = new C1351G[16];
                int i11 = 0;
                while (m3016q2 != null) {
                    int i12 = i11 + 1;
                    if (objArr2.length < i12) {
                        objArr2 = Arrays.copyOf(objArr2, Math.max(i12, objArr2.length * 2));
                        AbstractC5444k.m9027g(objArr2, "copyOf(this, newSize)");
                    }
                    if (i11 != 0) {
                        AbstractC1145n.m2266Z(0 + 1, 0, i11, objArr2, objArr2);
                    }
                    objArr2[0] = m3016q2;
                    i11++;
                    m3016q2 = m3016q2.m2879s();
                }
                int min = Math.min(i9 - 1, i11 - 1);
                if (min >= 0) {
                    while (AbstractC5444k.m9023c(objArr[i8], objArr2[i8])) {
                        if (i8 != min) {
                            i8++;
                        }
                    }
                    return AbstractC5444k.m9029i(((C1351G) objArr[i8]).m2880t(), ((C1351G) objArr2[i8]).m2880t());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (AbstractC10108l.m16131j0(c10263v)) {
                return -1;
            }
            if (AbstractC10108l.m16131j0(c10263v2)) {
                return 1;
            }
        }
        return 0;
    }
}
