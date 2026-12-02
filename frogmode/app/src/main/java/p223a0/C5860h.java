package p223a0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* renamed from: a0.h */
/* loaded from: classes3.dex */
public final class C5860h extends AbstractC5853a {

    /* renamed from: o */
    public final C5858f f23096o;

    /* renamed from: p */
    public int f23097p;

    /* renamed from: q */
    public C5863k f23098q;

    /* renamed from: r */
    public int f23099r;

    public C5860h(C5858f c5858f, int i8) {
        super(i8, c5858f.f23093t);
        this.f23096o = c5858f;
        this.f23097p = c5858f.m9719l();
        this.f23099r = -1;
        m9734c();
    }

    /* renamed from: a */
    public final void m9733a() {
        if (this.f23097p != this.f23096o.m9719l()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p223a0.AbstractC5853a, java.util.ListIterator
    public final void add(Object obj) {
        m9733a();
        int i8 = this.f23077m;
        C5858f c5858f = this.f23096o;
        c5858f.add(i8, obj);
        this.f23077m++;
        this.f23078n = c5858f.mo2246a();
        this.f23097p = c5858f.m9719l();
        this.f23099r = -1;
        m9734c();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* renamed from: c */
    public final void m9734c() {
        C5858f c5858f = this.f23096o;
        Object[] objArr = c5858f.f23091r;
        if (objArr == null) {
            this.f23098q = null;
            return;
        }
        int i8 = (c5858f.f23093t - 1) & (-32);
        int i9 = this.f23077m;
        if (i9 > i8) {
            i9 = i8;
        }
        int i10 = (c5858f.f23089p / 5) + 1;
        C5863k c5863k = this.f23098q;
        if (c5863k == null) {
            this.f23098q = new C5863k(objArr, i9, i8, i10);
            return;
        }
        c5863k.f23077m = i9;
        c5863k.f23078n = i8;
        c5863k.f23103o = i10;
        if (c5863k.f23104p.length < i10) {
            c5863k.f23104p = new Object[i10];
        }
        c5863k.f23104p[0] = objArr;
        ?? r62 = i9 == i8 ? 1 : 0;
        c5863k.f23105q = r62;
        c5863k.m9736c(i9 - r62, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m9733a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f23077m;
        this.f23099r = i8;
        C5863k c5863k = this.f23098q;
        C5858f c5858f = this.f23096o;
        if (c5863k == null) {
            Object[] objArr = c5858f.f23092s;
            this.f23077m = i8 + 1;
            return objArr[i8];
        }
        if (c5863k.hasNext()) {
            this.f23077m++;
            return c5863k.next();
        }
        Object[] objArr2 = c5858f.f23092s;
        int i9 = this.f23077m;
        this.f23077m = i9 + 1;
        return objArr2[i9 - c5863k.f23078n];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m9733a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f23077m;
        this.f23099r = i8 - 1;
        C5863k c5863k = this.f23098q;
        C5858f c5858f = this.f23096o;
        if (c5863k == null) {
            Object[] objArr = c5858f.f23092s;
            int i9 = i8 - 1;
            this.f23077m = i9;
            return objArr[i9];
        }
        int i10 = c5863k.f23078n;
        if (i8 <= i10) {
            this.f23077m = i8 - 1;
            return c5863k.previous();
        }
        Object[] objArr2 = c5858f.f23092s;
        int i11 = i8 - 1;
        this.f23077m = i11;
        return objArr2[i11 - i10];
    }

    @Override // p223a0.AbstractC5853a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m9733a();
        int i8 = this.f23099r;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        C5858f c5858f = this.f23096o;
        c5858f.mo2247h(i8);
        int i9 = this.f23099r;
        if (i9 < this.f23077m) {
            this.f23077m = i9;
        }
        this.f23078n = c5858f.mo2246a();
        this.f23097p = c5858f.m9719l();
        this.f23099r = -1;
        m9734c();
    }

    @Override // p223a0.AbstractC5853a, java.util.ListIterator
    public final void set(Object obj) {
        m9733a();
        int i8 = this.f23099r;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        C5858f c5858f = this.f23096o;
        c5858f.set(i8, obj);
        this.f23097p = c5858f.m9719l();
        m9734c();
    }
}
