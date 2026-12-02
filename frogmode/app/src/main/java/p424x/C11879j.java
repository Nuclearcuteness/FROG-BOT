package p424x;

import p271f3.AbstractC7166j;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: x.j */
/* loaded from: classes3.dex */
public final class C11879j extends AbstractC11880k {

    /* renamed from: a */
    public final long f50216a;

    public C11879j(long j8) {
        this.f50216a = j8;
        if (!AbstractC10102f.m16064l0(j8)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11879j)) {
            return false;
        }
        return C10333c.m16530c(this.f50216a, ((C11879j) obj).f50216a);
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f50216a);
    }

    public final String toString() {
        return "Open(offset=" + ((Object) C10333c.m16539l(this.f50216a)) + ')';
    }
}
