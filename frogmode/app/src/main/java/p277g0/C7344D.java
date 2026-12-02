package p277g0;

import java.util.ListIterator;
import p195W6.C5455v;
import p204X6.InterfaceC5668a;

/* renamed from: g0.D */
/* loaded from: classes3.dex */
public final class C7344D implements ListIterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ C5455v f30128m;

    /* renamed from: n */
    public final /* synthetic */ C7345E f30129n;

    public C7344D(C5455v c5455v, C7345E c7345e) {
        this.f30128m = c5455v;
        this.f30129n = c7345e;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f30128m.f22111m < this.f30129n.f30133p - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f30128m.f22111m >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        C5455v c5455v = this.f30128m;
        int i8 = c5455v.f22111m + 1;
        C7345E c7345e = this.f30129n;
        AbstractC7366s.m12740a(i8, c7345e.f30133p);
        c5455v.f22111m = i8;
        return c7345e.get(i8);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f30128m.f22111m + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        C5455v c5455v = this.f30128m;
        int i8 = c5455v.f22111m;
        C7345E c7345e = this.f30129n;
        AbstractC7366s.m12740a(i8, c7345e.f30133p);
        c5455v.f22111m = i8 - 1;
        return c7345e.get(i8);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f30128m.f22111m;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }
}
