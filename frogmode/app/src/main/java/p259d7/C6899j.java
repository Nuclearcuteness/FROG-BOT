package p259d7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p152R6.C3998j;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: d7.j */
/* loaded from: classes3.dex */
public final class C6899j implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f27697m;

    /* renamed from: n */
    public final Iterator f27698n;

    /* renamed from: o */
    public int f27699o;

    /* renamed from: p */
    public Object f27700p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC6902m f27701q;

    public C6899j(C6900k c6900k) {
        this.f27697m = 0;
        this.f27701q = c6900k;
        this.f27698n = c6900k.f27702a.iterator();
    }

    /* renamed from: a */
    public void m12192a() {
        Iterator it = this.f27698n;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((InterfaceC5042c) ((C3998j) this.f27701q).f14687c).mo350c(next)).booleanValue()) {
                this.f27699o = 1;
                this.f27700p = next;
                return;
            }
        }
        this.f27699o = 0;
    }

    /* renamed from: c */
    public boolean m12193c() {
        Iterator it;
        Iterator it2 = (Iterator) this.f27700p;
        if (it2 != null && it2.hasNext()) {
            this.f27699o = 1;
            return true;
        }
        do {
            Iterator it3 = this.f27698n;
            if (!it3.hasNext()) {
                this.f27699o = 2;
                this.f27700p = null;
                return false;
            }
            Object next = it3.next();
            C6900k c6900k = (C6900k) this.f27701q;
            it = (Iterator) c6900k.f27704c.mo350c(c6900k.f27703b.mo350c(next));
        } while (!it.hasNext());
        this.f27700p = it;
        this.f27699o = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f27697m) {
            case 0:
                int i8 = this.f27699o;
                if (i8 == 1) {
                    return true;
                }
                if (i8 == 2) {
                    return false;
                }
                return m12193c();
            default:
                if (this.f27699o == -1) {
                    m12192a();
                }
                return this.f27699o == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f27697m) {
            case 0:
                int i8 = this.f27699o;
                if (i8 == 2) {
                    throw new NoSuchElementException();
                }
                if (i8 == 0 && !m12193c()) {
                    throw new NoSuchElementException();
                }
                this.f27699o = 0;
                Iterator it = (Iterator) this.f27700p;
                AbstractC5444k.m9025e(it);
                return it.next();
            default:
                if (this.f27699o == -1) {
                    m12192a();
                }
                if (this.f27699o == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f27700p;
                this.f27700p = null;
                this.f27699o = -1;
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f27697m) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C6899j(C3998j c3998j) {
        this.f27697m = 1;
        this.f27701q = c3998j;
        this.f27698n = ((InterfaceC6902m) c3998j.f14686b).iterator();
        this.f27699o = -1;
    }
}
