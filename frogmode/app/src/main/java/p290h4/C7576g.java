package p290h4;

import p195W6.AbstractC5444k;
import p400u0.AbstractC11205b;

/* renamed from: h4.g */
/* loaded from: classes.dex */
public final class C7576g extends AbstractC7578i {

    /* renamed from: a */
    public final AbstractC11205b f31294a;

    public C7576g(AbstractC11205b abstractC11205b) {
        this.f31294a = abstractC11205b;
    }

    @Override // p290h4.AbstractC7578i
    /* renamed from: a */
    public final AbstractC11205b mo13175a() {
        return this.f31294a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7576g) && AbstractC5444k.m9023c(this.f31294a, ((C7576g) obj).f31294a);
    }

    public final int hashCode() {
        AbstractC11205b abstractC11205b = this.f31294a;
        if (abstractC11205b == null) {
            return 0;
        }
        return abstractC11205b.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.f31294a + ')';
    }
}
