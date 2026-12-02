package p041E6;

import java.io.Serializable;
import p195W6.AbstractC5444k;

/* renamed from: E6.l */
/* loaded from: classes.dex */
public final class C0913l implements Serializable {

    /* renamed from: m */
    public final Throwable f3270m;

    public C0913l(Throwable th) {
        AbstractC5444k.m9028h(th, "exception");
        this.f3270m = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0913l) {
            return AbstractC5444k.m9023c(this.f3270m, ((C0913l) obj).f3270m);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3270m.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f3270m + ')';
    }
}
