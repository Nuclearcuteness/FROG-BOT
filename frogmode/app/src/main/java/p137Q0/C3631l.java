package p137Q0;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Q0.l */
/* loaded from: classes3.dex */
public final class C3631l extends AbstractC3632m {

    /* renamed from: a */
    public final String f13163a;

    /* renamed from: b */
    public final C3614J f13164b;

    public C3631l(String str, C3614J c3614j) {
        this.f13163a = str;
        this.f13164b = c3614j;
    }

    @Override // p137Q0.AbstractC3632m
    /* renamed from: a */
    public final C3614J mo6750a() {
        return this.f13164b;
    }

    /* renamed from: b */
    public final String m6752b() {
        return this.f13163a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3631l)) {
            return false;
        }
        C3631l c3631l = (C3631l) obj;
        if (!AbstractC5444k.m9023c(this.f13163a, c3631l.f13163a)) {
            return false;
        }
        if (!AbstractC5444k.m9023c(this.f13164b, c3631l.f13164b)) {
            return false;
        }
        c3631l.getClass();
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f13163a.hashCode() * 31;
        C3614J c3614j = this.f13164b;
        return (hashCode + (c3614j != null ? c3614j.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("LinkAnnotation.Url(url="), this.f13163a, ')');
    }
}
