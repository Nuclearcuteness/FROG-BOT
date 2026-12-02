package p206Y;

import java.util.List;
import java.util.ListIterator;
import p204X6.InterfaceC5668a;

/* renamed from: Y.c */
/* loaded from: classes.dex */
public final class C5706c implements ListIterator, InterfaceC5668a {

    /* renamed from: m */
    public final Object f22628m;

    /* renamed from: n */
    public int f22629n;

    public C5706c(int i8, List list) {
        this.f22628m = list;
        this.f22629n = i8;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f22628m.add(this.f22629n, obj);
        this.f22629n++;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f22629n < this.f22628m.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22629n > 0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i8 = this.f22629n;
        this.f22629n = i8 + 1;
        return this.f22628m.get(i8);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22629n;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i8 = this.f22629n - 1;
        this.f22629n = i8;
        return this.f22628m.get(i8);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22629n - 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i8 = this.f22629n - 1;
        this.f22629n = i8;
        this.f22628m.remove(i8);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f22628m.set(this.f22629n, obj);
    }
}
