package p277g0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p026D.C0484G;
import p059G6.C1325c;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5670c;
import p223a0.AbstractC5855c;
import p223a0.C5854b;
import p223a0.C5858f;
import p223a0.C5862j;

/* renamed from: g0.r */
/* loaded from: classes.dex */
public final class C7365r implements InterfaceC7341A, List, RandomAccess, InterfaceC5670c {

    /* renamed from: m */
    public C7364q f30200m;

    public C7365r() {
        C5862j c5862j = C5862j.f23101n;
        C7364q c7364q = new C7364q(c5862j);
        if (AbstractC7361n.f30184a.m11304u() != null) {
            C7364q c7364q2 = new C7364q(c5862j);
            c7364q2.f30126a = 1;
            c7364q.f30127b = c7364q2;
        }
        this.f30200m = c7364q;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: a */
    public final AbstractC7343C mo8334a() {
        return this.f30200m;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i8;
        AbstractC5855c abstractC5855c;
        boolean z8;
        AbstractC7354g m12721k;
        do {
            Object obj2 = AbstractC7366s.f30201a;
            synchronized (obj2) {
                C7364q c7364q = this.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i8 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            AbstractC5855c mo9689j = abstractC5855c.mo9689j(obj);
            z8 = false;
            if (mo9689j.equals(abstractC5855c)) {
                return false;
            }
            C7364q c7364q3 = this.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, this, m12721k);
                synchronized (obj2) {
                    int i9 = c7364q4.f30198d;
                    if (i9 == i8) {
                        c7364q4.f30197c = mo9689j;
                        c7364q4.f30199e++;
                        c7364q4.f30198d = i9 + 1;
                        z8 = true;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i8, Collection collection) {
        return m12739m(new C0484G(i8, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        AbstractC7354g m12721k;
        C7364q c7364q = this.f30200m;
        AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (AbstractC7361n.f30185b) {
            m12721k = AbstractC7361n.m12721k();
            C7364q c7364q2 = (C7364q) AbstractC7361n.m12734x(c7364q, this, m12721k);
            synchronized (AbstractC7366s.f30201a) {
                c7364q2.f30197c = C5862j.f23101n;
                c7364q2.f30198d++;
                c7364q2.f30199e++;
            }
        }
        AbstractC7361n.m12725o(m12721k, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return m12737k().f30197c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return m12737k().f30197c.containsAll(collection);
    }

    @Override // java.util.List
    public final Object get(int i8) {
        return m12737k().f30197c.get(i8);
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: h */
    public final /* synthetic */ AbstractC7343C mo8388h(AbstractC7343C abstractC7343C, AbstractC7343C abstractC7343C2, AbstractC7343C abstractC7343C3) {
        return null;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return m12737k().f30197c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return m12737k().f30197c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: j */
    public final void mo8337j(AbstractC7343C abstractC7343C) {
        abstractC7343C.f30127b = this.f30200m;
        this.f30200m = (C7364q) abstractC7343C;
    }

    /* renamed from: k */
    public final C7364q m12737k() {
        C7364q c7364q = this.f30200m;
        AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (C7364q) AbstractC7361n.m12731u(c7364q, this);
    }

    /* renamed from: l */
    public final int m12738l() {
        C7364q c7364q = this.f30200m;
        AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((C7364q) AbstractC7361n.m12719i(c7364q)).f30199e;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return m12737k().f30197c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C1325c(this, 0);
    }

    /* renamed from: m */
    public final boolean m12739m(InterfaceC5042c interfaceC5042c) {
        int i8;
        AbstractC5855c abstractC5855c;
        Object mo350c;
        AbstractC7354g m12721k;
        boolean z8;
        do {
            Object obj = AbstractC7366s.f30201a;
            synchronized (obj) {
                C7364q c7364q = this.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i8 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            C5858f mo9691l = abstractC5855c.mo9691l();
            mo350c = interfaceC5042c.mo350c(mo9691l);
            AbstractC5855c m9718j = mo9691l.m9718j();
            if (AbstractC5444k.m9023c(m9718j, abstractC5855c)) {
                break;
            }
            C7364q c7364q3 = this.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, this, m12721k);
                synchronized (obj) {
                    int i9 = c7364q4.f30198d;
                    if (i9 == i8) {
                        c7364q4.f30197c = m9718j;
                        c7364q4.f30198d = i9 + 1;
                        z8 = true;
                        c7364q4.f30199e++;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return ((Boolean) mo350c).booleanValue();
    }

    @Override // java.util.List
    public final Object remove(int i8) {
        int i9;
        AbstractC5855c abstractC5855c;
        AbstractC7354g m12721k;
        boolean z8;
        Object obj = get(i8);
        do {
            Object obj2 = AbstractC7366s.f30201a;
            synchronized (obj2) {
                C7364q c7364q = this.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i9 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            AbstractC5855c mo9693n = abstractC5855c.mo9693n(i8);
            if (mo9693n.equals(abstractC5855c)) {
                break;
            }
            C7364q c7364q3 = this.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, this, m12721k);
                synchronized (obj2) {
                    int i10 = c7364q4.f30198d;
                    if (i10 == i9) {
                        c7364q4.f30197c = mo9693n;
                        z8 = true;
                        c7364q4.f30199e++;
                        c7364q4.f30198d = i10 + 1;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i8;
        AbstractC5855c abstractC5855c;
        boolean z8;
        AbstractC7354g m12721k;
        do {
            Object obj = AbstractC7366s.f30201a;
            synchronized (obj) {
                C7364q c7364q = this.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i8 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            AbstractC5855c mo9692m = abstractC5855c.mo9692m(new C5854b(0, collection));
            z8 = false;
            if (AbstractC5444k.m9023c(mo9692m, abstractC5855c)) {
                return false;
            }
            C7364q c7364q3 = this.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, this, m12721k);
                synchronized (obj) {
                    int i9 = c7364q4.f30198d;
                    if (i9 == i8) {
                        c7364q4.f30197c = mo9692m;
                        c7364q4.f30199e++;
                        c7364q4.f30198d = i9 + 1;
                        z8 = true;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return m12739m(new C5854b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i8, Object obj) {
        int i9;
        AbstractC5855c abstractC5855c;
        AbstractC7354g m12721k;
        boolean z8;
        Object obj2 = get(i8);
        do {
            Object obj3 = AbstractC7366s.f30201a;
            synchronized (obj3) {
                C7364q c7364q = this.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i9 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            AbstractC5855c mo9694o = abstractC5855c.mo9694o(i8, obj);
            if (mo9694o.equals(abstractC5855c)) {
                break;
            }
            C7364q c7364q3 = this.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, this, m12721k);
                synchronized (obj3) {
                    int i10 = c7364q4.f30198d;
                    if (i10 == i9) {
                        c7364q4.f30197c = mo9694o;
                        c7364q4.f30198d = i10 + 1;
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return m12737k().f30197c.size();
    }

    @Override // java.util.List
    public final List subList(int i8, int i9) {
        if (i8 >= 0 && i8 <= i9 && i9 <= size()) {
            return new C7345E(this, i8, i9);
        }
        AbstractC5157r.m8583f0("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC5443j.m9019a(this);
    }

    public final String toString() {
        C7364q c7364q = this.f30200m;
        AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((C7364q) AbstractC7361n.m12719i(c7364q)).f30197c + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i8;
        AbstractC5855c abstractC5855c;
        boolean z8;
        AbstractC7354g m12721k;
        do {
            Object obj = AbstractC7366s.f30201a;
            synchronized (obj) {
                C7364q c7364q = this.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i8 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            AbstractC5855c mo9690k = abstractC5855c.mo9690k(collection);
            z8 = false;
            if (AbstractC5444k.m9023c(mo9690k, abstractC5855c)) {
                return false;
            }
            C7364q c7364q3 = this.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, this, m12721k);
                synchronized (obj) {
                    int i9 = c7364q4.f30198d;
                    if (i9 == i8) {
                        c7364q4.f30197c = mo9690k;
                        c7364q4.f30199e++;
                        c7364q4.f30198d = i9 + 1;
                        z8 = true;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i8) {
        return new C1325c(this, i8);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC5443j.m9020b(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i8, Object obj) {
        int i9;
        AbstractC5855c abstractC5855c;
        AbstractC7354g m12721k;
        boolean z8;
        do {
            Object obj2 = AbstractC7366s.f30201a;
            synchronized (obj2) {
                C7364q c7364q = this.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i9 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            AbstractC5855c mo9688h = abstractC5855c.mo9688h(i8, obj);
            if (mo9688h.equals(abstractC5855c)) {
                return;
            }
            C7364q c7364q3 = this.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, this, m12721k);
                synchronized (obj2) {
                    int i10 = c7364q4.f30198d;
                    if (i10 == i9) {
                        c7364q4.f30197c = mo9688h;
                        z8 = true;
                        c7364q4.f30199e++;
                        c7364q4.f30198d = i10 + 1;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i8;
        AbstractC5855c abstractC5855c;
        boolean z8;
        AbstractC7354g m12721k;
        do {
            Object obj2 = AbstractC7366s.f30201a;
            synchronized (obj2) {
                C7364q c7364q = this.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i8 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            int indexOf = abstractC5855c.indexOf(obj);
            AbstractC5855c mo9693n = indexOf != -1 ? abstractC5855c.mo9693n(indexOf) : abstractC5855c;
            z8 = false;
            if (mo9693n.equals(abstractC5855c)) {
                return false;
            }
            C7364q c7364q3 = this.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, this, m12721k);
                synchronized (obj2) {
                    int i9 = c7364q4.f30198d;
                    if (i9 == i8) {
                        c7364q4.f30197c = mo9693n;
                        c7364q4.f30199e++;
                        c7364q4.f30198d = i9 + 1;
                        z8 = true;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return true;
    }
}
