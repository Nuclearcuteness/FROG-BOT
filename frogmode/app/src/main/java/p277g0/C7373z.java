package p277g0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import p204X6.InterfaceC5668a;

/* renamed from: g0.z */
/* loaded from: classes3.dex */
public final class C7373z implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final C7368u f30233m;

    /* renamed from: n */
    public final Iterator f30234n;

    /* renamed from: o */
    public int f30235o;

    /* renamed from: p */
    public Map.Entry f30236p;

    /* renamed from: q */
    public Map.Entry f30237q;

    /* renamed from: r */
    public final /* synthetic */ int f30238r;

    public C7373z(C7368u c7368u, Iterator it, int i8) {
        this.f30238r = i8;
        this.f30233m = c7368u;
        this.f30234n = it;
        this.f30235o = c7368u.m12748c().f30203d;
        m12760a();
    }

    /* renamed from: a */
    public final void m12760a() {
        this.f30236p = this.f30237q;
        Iterator it = this.f30234n;
        this.f30237q = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30237q != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f30238r) {
            case 0:
                m12760a();
                if (this.f30236p != null) {
                    return new C7372y(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = this.f30237q;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                m12760a();
                return entry.getKey();
            default:
                Map.Entry entry2 = this.f30237q;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                m12760a();
                return entry2.getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        C7368u c7368u = this.f30233m;
        if (c7368u.m12748c().f30203d != this.f30235o) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.f30236p;
        if (entry == null) {
            throw new IllegalStateException();
        }
        c7368u.remove(entry.getKey());
        this.f30236p = null;
        this.f30235o = c7368u.m12748c().f30203d;
    }
}
