package p223a0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p050F6.AbstractC1137f;
import p159S4.AbstractC4069E1;
import p204X6.InterfaceC5668a;

/* renamed from: a0.c */
/* loaded from: classes.dex */
public abstract class AbstractC5855c extends AbstractC1137f implements List, Collection, InterfaceC5668a {
    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public abstract AbstractC5855c mo9688h(int i8, Object obj);

    @Override // p050F6.AbstractC1137f, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public abstract AbstractC5855c mo9689j(Object obj);

    /* renamed from: k */
    public AbstractC5855c mo9690k(Collection collection) {
        C5858f mo9691l = mo9691l();
        mo9691l.addAll(collection);
        return mo9691l.m9718j();
    }

    /* renamed from: l */
    public abstract C5858f mo9691l();

    @Override // p050F6.AbstractC1137f, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* renamed from: m */
    public abstract AbstractC5855c mo9692m(C5854b c5854b);

    /* renamed from: n */
    public abstract AbstractC5855c mo9693n(int i8);

    /* renamed from: o */
    public abstract AbstractC5855c mo9694o(int i8, Object obj);

    @Override // p050F6.AbstractC1137f, java.util.List
    public final List subList(int i8, int i9) {
        return AbstractC4069E1.m7222h(this, i8, i9);
    }
}
