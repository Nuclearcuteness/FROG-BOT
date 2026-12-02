package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.e0 */
/* loaded from: classes3.dex */
public final class C6137e0 implements Iterator {

    /* renamed from: m */
    public int f24685m = -1;

    /* renamed from: n */
    public boolean f24686n;

    /* renamed from: o */
    public Iterator f24687o;

    /* renamed from: p */
    public final /* synthetic */ C6133c0 f24688p;

    public C6137e0(C6133c0 c6133c0) {
        this.f24688p = c6133c0;
    }

    /* renamed from: a */
    public final Iterator m10422a() {
        if (this.f24687o == null) {
            this.f24687o = this.f24688p.f24676n.entrySet().iterator();
        }
        return this.f24687o;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i8 = this.f24685m + 1;
        C6133c0 c6133c0 = this.f24688p;
        return i8 < c6133c0.f24675m.size() || (!c6133c0.f24676n.isEmpty() && m10422a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f24686n = true;
        int i8 = this.f24685m + 1;
        this.f24685m = i8;
        C6133c0 c6133c0 = this.f24688p;
        return i8 < c6133c0.f24675m.size() ? (Map.Entry) c6133c0.f24675m.get(this.f24685m) : (Map.Entry) m10422a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f24686n) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f24686n = false;
        int i8 = C6133c0.f24674r;
        C6133c0 c6133c0 = this.f24688p;
        c6133c0.m10411c();
        if (this.f24685m >= c6133c0.f24675m.size()) {
            m10422a().remove();
            return;
        }
        int i9 = this.f24685m;
        this.f24685m = i9 - 1;
        c6133c0.m10416i(i9);
    }
}
