package p133P4;

import p195W6.AbstractC5444k;

/* renamed from: P4.v */
/* loaded from: classes.dex */
public final class C3531v implements InterfaceC3532w {

    /* renamed from: a */
    public final Object f12820a;

    public C3531v(Object obj) {
        this.f12820a = obj;
    }

    /* renamed from: a */
    public final Object m6510a() {
        return this.f12820a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3531v) && AbstractC5444k.m9023c(this.f12820a, ((C3531v) obj).f12820a);
    }

    public final int hashCode() {
        Object obj = this.f12820a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Success(data=" + this.f12820a + ")";
    }
}
