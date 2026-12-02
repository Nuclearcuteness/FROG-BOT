package p290h4;

import p195W6.AbstractC5444k;
import p380r4.C10789p;
import p400u0.AbstractC11205b;

/* renamed from: h4.h */
/* loaded from: classes.dex */
public final class C7577h extends AbstractC7578i {

    /* renamed from: a */
    public final AbstractC11205b f31295a;

    /* renamed from: b */
    public final C10789p f31296b;

    public C7577h(AbstractC11205b abstractC11205b, C10789p c10789p) {
        this.f31295a = abstractC11205b;
        this.f31296b = c10789p;
    }

    @Override // p290h4.AbstractC7578i
    /* renamed from: a */
    public final AbstractC11205b mo13175a() {
        return this.f31295a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7577h)) {
            return false;
        }
        C7577h c7577h = (C7577h) obj;
        return AbstractC5444k.m9023c(this.f31295a, c7577h.f31295a) && AbstractC5444k.m9023c(this.f31296b, c7577h.f31296b);
    }

    public final int hashCode() {
        return this.f31296b.hashCode() + (this.f31295a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.f31295a + ", result=" + this.f31296b + ')';
    }
}
