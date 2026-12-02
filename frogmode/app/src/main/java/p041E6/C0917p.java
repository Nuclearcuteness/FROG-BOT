package p041E6;

import java.io.Serializable;
import p195W6.AbstractC5444k;

/* renamed from: E6.p */
/* loaded from: classes3.dex */
public final class C0917p implements Serializable {

    /* renamed from: m */
    public final Object f3278m;

    /* renamed from: n */
    public final Object f3279n;

    /* renamed from: o */
    public final Object f3280o;

    public C0917p(Object obj, Object obj2, Object obj3) {
        this.f3278m = obj;
        this.f3279n = obj2;
        this.f3280o = obj3;
    }

    /* renamed from: a */
    public final Object m1990a() {
        return this.f3280o;
    }

    /* renamed from: b */
    public final Object m1991b() {
        return this.f3278m;
    }

    /* renamed from: c */
    public final Object m1992c() {
        return this.f3279n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0917p)) {
            return false;
        }
        C0917p c0917p = (C0917p) obj;
        return AbstractC5444k.m9023c(this.f3278m, c0917p.f3278m) && AbstractC5444k.m9023c(this.f3279n, c0917p.f3279n) && AbstractC5444k.m9023c(this.f3280o, c0917p.f3280o);
    }

    public final int hashCode() {
        Object obj = this.f3278m;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f3279n;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f3280o;
        return hashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f3278m + ", " + this.f3279n + ", " + this.f3280o + ')';
    }
}
