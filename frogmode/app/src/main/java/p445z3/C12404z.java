package p445z3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p204X6.InterfaceC5668a;
import p384s.AbstractC10819J;
import p384s.C10818I;

/* renamed from: z3.z */
/* loaded from: classes.dex */
public final class C12404z implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public int f52363m = -1;

    /* renamed from: n */
    public boolean f52364n;

    /* renamed from: o */
    public final /* synthetic */ C12360A f52365o;

    public C12404z(C12360A c12360a) {
        this.f52365o = c12360a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f52363m + 1 < this.f52365o.f52186v.m17381f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f52364n = true;
        C10818I c10818i = this.f52365o.f52186v;
        int i8 = this.f52363m + 1;
        this.f52363m = i8;
        return (AbstractC12403y) c10818i.m17382g(i8);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f52364n) {
            throw new IllegalStateException("You must call next() before you can remove an element");
        }
        C12360A c12360a = this.f52365o;
        int i8 = this.f52363m;
        C10818I c10818i = c12360a.f52186v;
        ((AbstractC12403y) c10818i.m17382g(i8)).f52356n = null;
        int i9 = this.f52363m;
        Object[] objArr = c10818i.f46028o;
        Object obj = objArr[i9];
        Object obj2 = AbstractC10819J.f46030a;
        if (obj != obj2) {
            objArr[i9] = obj2;
            c10818i.f46026m = true;
        }
        this.f52363m = i9 - 1;
        this.f52364n = false;
    }
}
