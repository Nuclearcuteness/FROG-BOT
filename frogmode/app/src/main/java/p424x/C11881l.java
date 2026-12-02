package p424x;

import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;

/* renamed from: x.l */
/* loaded from: classes3.dex */
public final class C11881l {

    /* renamed from: a */
    public final C5136g0 f50217a = AbstractC5157r.m8564S(C11878i.f50215a, C5112U.f20651r);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C11881l) {
            return AbstractC5444k.m9023c((AbstractC11880k) ((C11881l) obj).f50217a.getValue(), (AbstractC11880k) this.f50217a.getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC11880k) this.f50217a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((AbstractC11880k) this.f50217a.getValue()) + ')';
    }
}
