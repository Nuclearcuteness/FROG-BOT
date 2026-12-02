package p059G6;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p062H0.C1406s;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p295i0.AbstractC7737p;

/* renamed from: G6.a */
/* loaded from: classes3.dex */
public final class C1323a implements ListIterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f4558m;

    /* renamed from: n */
    public int f4559n;

    /* renamed from: o */
    public int f4560o;

    /* renamed from: p */
    public int f4561p;

    /* renamed from: q */
    public final Object f4562q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1323a(C1406s c1406s, int i8, int i9) {
        this(c1406s, (i9 & 1) != 0 ? 0 : i8, 0, c1406s.f4918p);
        this.f4558m = 1;
    }

    /* renamed from: a */
    public void m2783a() {
        int i8;
        i8 = ((AbstractList) ((C1324b) this.f4562q).f4567q).modCount;
        if (i8 != this.f4561p) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i8;
        switch (this.f4558m) {
            case 0:
                m2783a();
                int i9 = this.f4559n;
                this.f4559n = i9 + 1;
                C1324b c1324b = (C1324b) this.f4562q;
                c1324b.add(i9, obj);
                this.f4560o = -1;
                i8 = ((AbstractList) c1324b).modCount;
                this.f4561p = i8;
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4558m) {
            case 0:
                if (this.f4559n < ((C1324b) this.f4562q).f4565o) {
                }
                break;
            default:
                if (this.f4559n < this.f4561p) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f4558m) {
            case 0:
                if (this.f4559n > 0) {
                }
                break;
            default:
                if (this.f4559n > this.f4560o) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f4558m) {
            case 0:
                m2783a();
                int i8 = this.f4559n;
                C1324b c1324b = (C1324b) this.f4562q;
                if (i8 >= c1324b.f4565o) {
                    throw new NoSuchElementException();
                }
                this.f4559n = i8 + 1;
                this.f4560o = i8;
                return c1324b.f4563m[c1324b.f4564n + i8];
            default:
                Object[] objArr = ((C1406s) this.f4562q).f4915m;
                int i9 = this.f4559n;
                this.f4559n = i9 + 1;
                Object obj = objArr[i9];
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (AbstractC7737p) obj;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f4558m) {
            case 0:
                return this.f4559n;
            default:
                return this.f4559n - this.f4560o;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f4558m) {
            case 0:
                m2783a();
                int i8 = this.f4559n;
                if (i8 <= 0) {
                    throw new NoSuchElementException();
                }
                int i9 = i8 - 1;
                this.f4559n = i9;
                this.f4560o = i9;
                C1324b c1324b = (C1324b) this.f4562q;
                return c1324b.f4563m[c1324b.f4564n + i9];
            default:
                Object[] objArr = ((C1406s) this.f4562q).f4915m;
                int i10 = this.f4559n - 1;
                this.f4559n = i10;
                Object obj = objArr[i10];
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (AbstractC7737p) obj;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f4558m) {
            case 0:
                return this.f4559n - 1;
            default:
                return (this.f4559n - this.f4560o) - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i8;
        switch (this.f4558m) {
            case 0:
                m2783a();
                int i9 = this.f4560o;
                if (i9 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                C1324b c1324b = (C1324b) this.f4562q;
                c1324b.mo2247h(i9);
                this.f4559n = this.f4560o;
                this.f4560o = -1;
                i8 = ((AbstractList) c1324b).modCount;
                this.f4561p = i8;
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f4558m) {
            case 0:
                m2783a();
                int i8 = this.f4560o;
                if (i8 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C1324b) this.f4562q).set(i8, obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1323a(C1406s c1406s, int i8, int i9, int i10) {
        this.f4558m = 1;
        this.f4562q = c1406s;
        this.f4559n = i8;
        this.f4560o = i9;
        this.f4561p = i10;
    }

    public C1323a(C1324b c1324b, int i8) {
        int i9;
        this.f4558m = 0;
        this.f4562q = c1324b;
        this.f4559n = i8;
        this.f4560o = -1;
        i9 = ((AbstractList) c1324b).modCount;
        this.f4561p = i9;
    }
}
