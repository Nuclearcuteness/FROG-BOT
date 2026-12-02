package p188W;

import p195W6.AbstractC5444k;

/* renamed from: W.a0 */
/* loaded from: classes.dex */
public final class C5124a0 {

    /* renamed from: a */
    public final String f20658a;

    public C5124a0(String str) {
        this.f20658a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5124a0) && AbstractC5444k.m9023c(this.f20658a, ((C5124a0) obj).f20658a);
    }

    public final int hashCode() {
        return this.f20658a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("OpaqueKey(key="), this.f20658a, ')');
    }
}
