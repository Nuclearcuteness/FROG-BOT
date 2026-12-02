package p301i6;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p129P.AbstractC3487a;

/* renamed from: i6.v */
/* loaded from: classes3.dex */
public final class C8369v implements Iterator {

    /* renamed from: m */
    public int f36014m;

    /* renamed from: n */
    public int f36015n;

    /* renamed from: o */
    public int f36016o;

    /* renamed from: p */
    public final /* synthetic */ C8375y f36017p;

    /* renamed from: q */
    public final /* synthetic */ int f36018q;

    /* renamed from: r */
    public final /* synthetic */ C8375y f36019r;

    public C8369v(C8375y c8375y, int i8) {
        this.f36018q = i8;
        this.f36019r = c8375y;
        this.f36017p = c8375y;
        this.f36014m = c8375y.f36034q;
        this.f36015n = c8375y.isEmpty() ? -1 : 0;
        this.f36016o = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f36015n >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        C8375y c8375y = this.f36017p;
        if (c8375y.f36034q != this.f36014m) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f36015n;
        this.f36016o = i8;
        switch (this.f36018q) {
            case 0:
                obj = this.f36019r.m14008k()[i8];
                break;
            case 1:
                obj = new C8373x(this.f36019r, i8);
                break;
            default:
                obj = this.f36019r.m14009l()[i8];
                break;
        }
        int i9 = this.f36015n + 1;
        if (i9 >= c8375y.f36035r) {
            i9 = -1;
        }
        this.f36015n = i9;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C8375y c8375y = this.f36017p;
        if (c8375y.f36034q != this.f36014m) {
            throw new ConcurrentModificationException();
        }
        AbstractC3487a.m6358y("no calls to next() since the last call to remove()", this.f36016o >= 0);
        this.f36014m += 32;
        c8375y.remove(c8375y.m14008k()[this.f36016o]);
        this.f36015n--;
        this.f36016o = -1;
    }
}
