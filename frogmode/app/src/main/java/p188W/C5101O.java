package p188W;

import p195W6.AbstractC5444k;

/* renamed from: W.O */
/* loaded from: classes.dex */
public final class C5101O {

    /* renamed from: a */
    public final Object f20610a;

    /* renamed from: b */
    public final Object f20611b;

    public C5101O(Object obj, Object obj2) {
        this.f20610a = obj;
        this.f20611b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5101O)) {
            return false;
        }
        C5101O c5101o = (C5101O) obj;
        return AbstractC5444k.m9023c(this.f20610a, c5101o.f20610a) && AbstractC5444k.m9023c(this.f20611b, c5101o.f20611b);
    }

    public final int hashCode() {
        Object obj = this.f20610a;
        int i8 = 0;
        int ordinal = (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f20611b;
        if (obj2 instanceof Enum) {
            i8 = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            i8 = obj2.hashCode();
        }
        return i8 + ordinal;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f20610a + ", right=" + this.f20611b + ')';
    }
}
