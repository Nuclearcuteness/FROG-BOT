package p247c4;

import p166T3.EnumC4493I;
import p195W6.AbstractC5444k;

/* renamed from: c4.q */
/* loaded from: classes.dex */
public final class C6508q {

    /* renamed from: a */
    public String f26253a;

    /* renamed from: b */
    public EnumC4493I f26254b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6508q)) {
            return false;
        }
        C6508q c6508q = (C6508q) obj;
        return AbstractC5444k.m9023c(this.f26253a, c6508q.f26253a) && this.f26254b == c6508q.f26254b;
    }

    public final int hashCode() {
        return this.f26254b.hashCode() + (this.f26253a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f26253a + ", state=" + this.f26254b + ')';
    }
}
