package p290h4;

import p195W6.AbstractC5444k;
import p380r4.C10777d;
import p400u0.AbstractC11205b;

/* renamed from: h4.f */
/* loaded from: classes.dex */
public final class C7575f extends AbstractC7578i {

    /* renamed from: a */
    public final AbstractC11205b f31292a;

    /* renamed from: b */
    public final C10777d f31293b;

    public C7575f(AbstractC11205b abstractC11205b, C10777d c10777d) {
        this.f31292a = abstractC11205b;
        this.f31293b = c10777d;
    }

    @Override // p290h4.AbstractC7578i
    /* renamed from: a */
    public final AbstractC11205b mo13175a() {
        return this.f31292a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7575f)) {
            return false;
        }
        C7575f c7575f = (C7575f) obj;
        return AbstractC5444k.m9023c(this.f31292a, c7575f.f31292a) && AbstractC5444k.m9023c(this.f31293b, c7575f.f31293b);
    }

    public final int hashCode() {
        AbstractC11205b abstractC11205b = this.f31292a;
        return this.f31293b.hashCode() + ((abstractC11205b == null ? 0 : abstractC11205b.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.f31292a + ", result=" + this.f31293b + ')';
    }
}
