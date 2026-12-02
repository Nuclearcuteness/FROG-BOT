package p180V0;

import p195W6.AbstractC5444k;

/* renamed from: V0.d */
/* loaded from: classes.dex */
public final class C4855d {

    /* renamed from: a */
    public final Object f19445a;

    public final boolean equals(Object obj) {
        if (obj instanceof C4855d) {
            return AbstractC5444k.m9023c(this.f19445a, ((C4855d) obj).f19445a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f19445a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.f19445a + ')';
    }
}
