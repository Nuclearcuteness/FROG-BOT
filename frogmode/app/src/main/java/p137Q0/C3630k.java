package p137Q0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Q0.k */
/* loaded from: classes3.dex */
public final class C3630k extends AbstractC3632m {

    /* renamed from: a */
    public final String f13161a;

    /* renamed from: b */
    public final C3614J f13162b;

    public C3630k(String str, C3614J c3614j) {
        this.f13161a = str;
        this.f13162b = c3614j;
    }

    @Override // p137Q0.AbstractC3632m
    /* renamed from: a */
    public final C3614J mo6750a() {
        return this.f13162b;
    }

    /* renamed from: b */
    public final String m6751b() {
        return this.f13161a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3630k)) {
            return false;
        }
        C3630k c3630k = (C3630k) obj;
        if (!AbstractC5444k.m9023c(this.f13161a, c3630k.f13161a)) {
            return false;
        }
        if (!AbstractC5444k.m9023c(this.f13162b, c3630k.f13162b)) {
            return false;
        }
        c3630k.getClass();
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f13161a.hashCode() * 31;
        C3614J c3614j = this.f13162b;
        return (hashCode + (c3614j != null ? c3614j.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f13161a, ')');
    }
}
