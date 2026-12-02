package p050F6;

import p195W6.AbstractC5444k;

/* renamed from: F6.D */
/* loaded from: classes.dex */
public final class C1122D {

    /* renamed from: a */
    public final int f3915a;

    /* renamed from: b */
    public final Object f3916b;

    public C1122D(int i8, Object obj) {
        this.f3915a = i8;
        this.f3916b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1122D)) {
            return false;
        }
        C1122D c1122d = (C1122D) obj;
        return this.f3915a == c1122d.f3915a && AbstractC5444k.m9023c(this.f3916b, c1122d.f3916b);
    }

    public final int hashCode() {
        int i8 = this.f3915a * 31;
        Object obj = this.f3916b;
        return i8 + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f3915a + ", value=" + this.f3916b + ')';
    }
}
