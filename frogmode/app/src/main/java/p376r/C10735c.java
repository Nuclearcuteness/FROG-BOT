package p376r;

import java.util.Map;

/* renamed from: r.c */
/* loaded from: classes.dex */
public final class C10735c implements Map.Entry {

    /* renamed from: m */
    public final Object f45685m;

    /* renamed from: n */
    public final Object f45686n;

    /* renamed from: o */
    public C10735c f45687o;

    /* renamed from: p */
    public C10735c f45688p;

    public C10735c(Object obj, Object obj2) {
        this.f45685m = obj;
        this.f45686n = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10735c)) {
            return false;
        }
        C10735c c10735c = (C10735c) obj;
        return this.f45685m.equals(c10735c.f45685m) && this.f45686n.equals(c10735c.f45686n);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f45685m;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f45686n;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f45685m.hashCode() ^ this.f45686n.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f45685m + "=" + this.f45686n;
    }
}
