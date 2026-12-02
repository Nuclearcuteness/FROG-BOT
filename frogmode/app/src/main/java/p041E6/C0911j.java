package p041E6;

import java.io.Serializable;
import p195W6.AbstractC5444k;

/* renamed from: E6.j */
/* loaded from: classes.dex */
public final class C0911j implements Serializable {

    /* renamed from: m */
    public final Object f3268m;

    /* renamed from: n */
    public final Object f3269n;

    public C0911j(Object obj, Object obj2) {
        this.f3268m = obj;
        this.f3269n = obj2;
    }

    /* renamed from: a */
    public final Object m1986a() {
        return this.f3268m;
    }

    /* renamed from: b */
    public final Object m1987b() {
        return this.f3269n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0911j)) {
            return false;
        }
        C0911j c0911j = (C0911j) obj;
        return AbstractC5444k.m9023c(this.f3268m, c0911j.f3268m) && AbstractC5444k.m9023c(this.f3269n, c0911j.f3269n);
    }

    public final int hashCode() {
        Object obj = this.f3268m;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f3269n;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f3268m + ", " + this.f3269n + ')';
    }
}
