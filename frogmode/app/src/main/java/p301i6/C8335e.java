package p301i6;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import p129P.AbstractC3487a;

/* renamed from: i6.e */
/* loaded from: classes3.dex */
public class C8335e implements Iterator {

    /* renamed from: m */
    public final /* synthetic */ int f35943m = 0;

    /* renamed from: n */
    public final Iterator f35944n;

    /* renamed from: o */
    public Object f35945o;

    /* renamed from: p */
    public final /* synthetic */ Object f35946p;

    public C8335e(C8353n c8353n) {
        this.f35946p = c8353n;
        Collection collection = c8353n.f35975n;
        this.f35945o = collection;
        this.f35944n = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* renamed from: a */
    public void m13950a() {
        C8353n c8353n = (C8353n) this.f35946p;
        c8353n.m13963b();
        if (c8353n.f35975n != ((Collection) this.f35945o)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f35943m) {
            case 0:
                break;
            case 1:
                break;
            default:
                m13950a();
                break;
        }
        return this.f35944n.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f35943m) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f35944n.next();
                this.f35945o = (Collection) entry.getValue();
                return ((C8337f) this.f35946p).m13951a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f35944n.next();
                this.f35945o = entry2;
                return entry2.getKey();
            default:
                m13950a();
                return this.f35944n.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f35943m) {
            case 0:
                AbstractC3487a.m6358y("no calls to next() since the last call to remove()", ((Collection) this.f35945o) != null);
                this.f35944n.remove();
                C8337f c8337f = (C8337f) this.f35946p;
                c8337f.f35952p.f35930q -= ((Collection) this.f35945o).size();
                ((Collection) this.f35945o).clear();
                this.f35945o = null;
                break;
            case 1:
                AbstractC3487a.m6358y("no calls to next() since the last call to remove()", ((Map.Entry) this.f35945o) != null);
                Collection collection = (Collection) ((Map.Entry) this.f35945o).getValue();
                this.f35944n.remove();
                C8339g c8339g = (C8339g) this.f35946p;
                c8339g.f35956n.f35930q -= collection.size();
                collection.clear();
                this.f35945o = null;
                break;
            default:
                this.f35944n.remove();
                C8353n c8353n = (C8353n) this.f35946p;
                AbstractC8329b abstractC8329b = c8353n.f35978q;
                abstractC8329b.f35930q--;
                c8353n.m13964h();
                break;
        }
    }

    public C8335e(C8353n c8353n, ListIterator listIterator) {
        this.f35946p = c8353n;
        this.f35945o = c8353n.f35975n;
        this.f35944n = listIterator;
    }

    public C8335e(C8339g c8339g, Iterator it) {
        this.f35944n = it;
        this.f35946p = c8339g;
    }

    public C8335e(C8337f c8337f) {
        this.f35946p = c8337f;
        this.f35944n = c8337f.f35951o.entrySet().iterator();
    }
}
