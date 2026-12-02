package p301i6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p304j$.util.Objects;

/* renamed from: i6.c */
/* loaded from: classes3.dex */
public final class C8331c implements Iterator {

    /* renamed from: m */
    public final Iterator f35933m;

    /* renamed from: n */
    public Object f35934n = null;

    /* renamed from: o */
    public Collection f35935o = null;

    /* renamed from: p */
    public Iterator f35936p = EnumC8330b0.f35931m;

    /* renamed from: q */
    public final /* synthetic */ AbstractC8329b f35937q;

    public C8331c(AbstractC8329b abstractC8329b) {
        this.f35937q = abstractC8329b;
        this.f35933m = abstractC8329b.f35929p.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35933m.hasNext() || this.f35936p.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f35936p.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f35933m.next();
            this.f35934n = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f35935o = collection;
            this.f35936p = collection.iterator();
        }
        return this.f35936p.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f35936p.remove();
        Collection collection = this.f35935o;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f35933m.remove();
        }
        AbstractC8329b abstractC8329b = this.f35937q;
        abstractC8329b.f35930q--;
    }
}
