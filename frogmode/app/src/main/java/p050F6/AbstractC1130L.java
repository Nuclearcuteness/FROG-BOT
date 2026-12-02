package p050F6;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: F6.L */
/* loaded from: classes.dex */
public abstract class AbstractC1130L extends AbstractC12295c {
    /* renamed from: S */
    public static LinkedHashSet m2240S(Set set, Object obj) {
        AbstractC5444k.m9028h(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1125G.m2224c0(set.size()));
        boolean z8 = false;
        for (Object obj2 : set) {
            boolean z9 = true;
            if (!z8 && AbstractC5444k.m9023c(obj2, obj)) {
                z8 = true;
                z9 = false;
            }
            if (z9) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    /* renamed from: T */
    public static Set m2241T(Set set, Iterable iterable) {
        AbstractC5444k.m9028h(set, "<this>");
        AbstractC5444k.m9028h(iterable, "elements");
        Collection<?> m2362w0 = AbstractC1154w.m2362w0(iterable);
        if (m2362w0.isEmpty()) {
            return AbstractC1147p.m2337w1(set);
        }
        if (!(m2362w0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(m2362w0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) m2362w0).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    /* renamed from: U */
    public static LinkedHashSet m2242U(Set set, Iterable iterable) {
        AbstractC5444k.m9028h(set, "<this>");
        AbstractC5444k.m9028h(iterable, "elements");
        Integer valueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1125G.m2224c0(valueOf != null ? set.size() + valueOf.intValue() : set.size() * 2));
        linkedHashSet.addAll(set);
        AbstractC1154w.m2361v0(linkedHashSet, iterable);
        return linkedHashSet;
    }

    /* renamed from: V */
    public static LinkedHashSet m2243V(Set set, Object obj) {
        AbstractC5444k.m9028h(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1125G.m2224c0(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    /* renamed from: W */
    public static Set m2244W(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return C1120B.f3914m;
        }
        if (length == 1) {
            return AbstractC12295c.m19518M(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1125G.m2224c0(objArr.length));
        AbstractC1145n.m2286t0(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
