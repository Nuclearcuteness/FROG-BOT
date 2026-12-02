package p384s;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p195W6.AbstractC5444k;

/* renamed from: s.c */
/* loaded from: classes3.dex */
public final class C10823c implements Iterator, Map.Entry {

    /* renamed from: m */
    public int f46039m;

    /* renamed from: n */
    public int f46040n = -1;

    /* renamed from: o */
    public boolean f46041o;

    /* renamed from: p */
    public final /* synthetic */ C10825e f46042p;

    public C10823c(C10825e c10825e) {
        this.f46042p = c10825e;
        this.f46039m = c10825e.f46025o - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f46041o) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i8 = this.f46040n;
        C10825e c10825e = this.f46042p;
        return AbstractC5444k.m9023c(key, c10825e.m17372f(i8)) && AbstractC5444k.m9023c(entry.getValue(), c10825e.m17375i(this.f46040n));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f46041o) {
            return this.f46042p.m17372f(this.f46040n);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f46041o) {
            return this.f46042p.m17375i(this.f46040n);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46040n < this.f46039m;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f46041o) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i8 = this.f46040n;
        C10825e c10825e = this.f46042p;
        Object m17372f = c10825e.m17372f(i8);
        Object m17375i = c10825e.m17375i(this.f46040n);
        return (m17372f == null ? 0 : m17372f.hashCode()) ^ (m17375i != null ? m17375i.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f46040n++;
        this.f46041o = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f46041o) {
            throw new IllegalStateException();
        }
        this.f46042p.m17373g(this.f46040n);
        this.f46040n--;
        this.f46039m--;
        this.f46041o = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f46041o) {
            return this.f46042p.m17374h(this.f46040n, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
