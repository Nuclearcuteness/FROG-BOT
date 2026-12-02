package p243c0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p050F6.AbstractC1148q;
import p091K4.C2698yc;
import p129P.AbstractC3487a;
import p152R6.C3998j;
import p204X6.InterfaceC5668a;
import p259d7.C6897h;
import p259d7.C6898i;
import p259d7.C6903n;
import p259d7.C6909t;
import p384s.C10810A;
import p384s.C10812C;

/* renamed from: c0.c */
/* loaded from: classes3.dex */
public final class C6445c implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f25975m;

    /* renamed from: n */
    public int f25976n;

    /* renamed from: o */
    public Object f25977o;

    /* renamed from: p */
    public final Object f25978p;

    public C6445c(Object obj, Map map) {
        this.f25975m = 0;
        this.f25977o = obj;
        this.f25978p = map;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C6909t c6909t;
        Iterator it;
        switch (this.f25975m) {
            case 0:
                return this.f25976n < ((Map) this.f25978p).size();
            case 1:
                break;
            case 2:
                return ((Iterator) this.f25977o).hasNext();
            default:
                return ((C6903n) this.f25977o).hasNext();
        }
        while (true) {
            int i8 = this.f25976n;
            c6909t = (C6909t) this.f25978p;
            int i9 = c6909t.f27717b;
            it = (Iterator) this.f25977o;
            if (i8 < i9 && it.hasNext()) {
                it.next();
                this.f25976n++;
            }
        }
        return this.f25976n < c6909t.f27718c && it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        C6909t c6909t;
        Iterator it;
        switch (this.f25975m) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f25977o;
                this.f25976n++;
                Object obj2 = ((Map) this.f25978p).get(obj);
                if (obj2 != null) {
                    this.f25977o = ((C6443a) obj2).f25970b;
                    return obj;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
            case 1:
                break;
            case 2:
                C2698yc c2698yc = (C2698yc) ((C3998j) this.f25978p).f14687c;
                int i8 = this.f25976n;
                this.f25976n = i8 + 1;
                if (i8 >= 0) {
                    return c2698yc.mo3i(Integer.valueOf(i8), ((Iterator) this.f25977o).next());
                }
                AbstractC1148q.m2353p0();
                throw null;
            default:
                return ((C6903n) this.f25977o).next();
        }
        while (true) {
            int i9 = this.f25976n;
            c6909t = (C6909t) this.f25978p;
            int i10 = c6909t.f27717b;
            it = (Iterator) this.f25977o;
            if (i9 < i10 && it.hasNext()) {
                it.next();
                this.f25976n++;
            }
        }
        int i11 = this.f25976n;
        if (i11 >= c6909t.f27718c) {
            throw new NoSuchElementException();
        }
        this.f25976n = i11 + 1;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f25975m) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                int i8 = this.f25976n;
                if (i8 != -1) {
                    ((C10812C) this.f25978p).m17361k(i8);
                    this.f25976n = -1;
                    return;
                }
                return;
        }
    }

    public C6445c(C3998j c3998j) {
        this.f25975m = 2;
        this.f25978p = c3998j;
        this.f25977o = new C6897h((C6898i) c3998j.f14686b);
    }

    public C6445c(C6909t c6909t) {
        this.f25975m = 1;
        this.f25978p = c6909t;
        this.f25977o = c6909t.f27716a.iterator();
    }

    public C6445c(C10812C c10812c) {
        this.f25975m = 3;
        this.f25978p = c10812c;
        this.f25976n = -1;
        this.f25977o = AbstractC3487a.m6316V(new C10810A(c10812c, this, null));
    }
}
