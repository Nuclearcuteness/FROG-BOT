package p050F6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p008B.AbstractC0203L;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p221Z6.AbstractC5851d;
import p241b7.C6434f;
import p442z0.AbstractC12295c;

/* renamed from: F6.q */
/* loaded from: classes.dex */
public abstract class AbstractC1148q extends AbstractC4759u {
    /* renamed from: d0 */
    public static ArrayList m2341d0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C1143l(objArr, true));
    }

    /* renamed from: e0 */
    public static int m2342e0(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        AbstractC5444k.m9028h(arrayList, "<this>");
        m2350m0(arrayList.size(), size);
        int i8 = size - 1;
        int i9 = 0;
        while (i9 <= i8) {
            int i10 = (i9 + i8) >>> 1;
            int m19535l = AbstractC12295c.m19535l((Comparable) arrayList.get(i10), comparable);
            if (m19535l < 0) {
                i9 = i10 + 1;
            } else {
                if (m19535l <= 0) {
                    return i10;
                }
                i8 = i10 - 1;
            }
        }
        return -(i9 + 1);
    }

    /* renamed from: f0 */
    public static C6434f m2343f0(Collection collection) {
        AbstractC5444k.m9028h(collection, "<this>");
        return new C6434f(0, collection.size() - 1, 1);
    }

    /* renamed from: g0 */
    public static int m2344g0(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        return list.size() - 1;
    }

    /* renamed from: h0 */
    public static List m2345h0(Object... objArr) {
        AbstractC5444k.m9028h(objArr, "elements");
        return objArr.length > 0 ? AbstractC1145n.m2259S(objArr) : C1157z.f3959m;
    }

    /* renamed from: i0 */
    public static ArrayList m2346i0(Object... objArr) {
        return AbstractC1145n.m2276j0(objArr);
    }

    /* renamed from: j0 */
    public static List m2347j0(Object obj) {
        return obj != null ? AbstractC4759u.m7871M(obj) : C1157z.f3959m;
    }

    /* renamed from: k0 */
    public static ArrayList m2348k0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C1143l(objArr, true));
    }

    /* renamed from: l0 */
    public static final List m2349l0(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : AbstractC4759u.m7871M(list.get(0)) : C1157z.f3959m;
    }

    /* renamed from: m0 */
    public static final void m2350m0(int i8, int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("fromIndex (0) is greater than toIndex (", i9, ")."));
        }
        if (i9 > i8) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m510k(i9, i8, "toIndex (", ") is greater than size (", ")."));
        }
    }

    /* renamed from: n0 */
    public static List m2351n0(Iterable iterable, AbstractC5851d abstractC5851d) {
        AbstractC5444k.m9028h(abstractC5851d, "random");
        List m2335u1 = AbstractC1147p.m2335u1(iterable);
        for (int m2344g0 = m2344g0(m2335u1); m2344g0 > 0; m2344g0--) {
            int mo9635c = abstractC5851d.mo9635c(m2344g0 + 1);
            ArrayList arrayList = (ArrayList) m2335u1;
            arrayList.set(mo9635c, arrayList.set(m2344g0, arrayList.get(mo9635c)));
        }
        return m2335u1;
    }

    /* renamed from: o0 */
    public static void m2352o0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* renamed from: p0 */
    public static void m2353p0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
