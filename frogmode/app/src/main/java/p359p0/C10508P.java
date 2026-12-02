package p359p0;

import p195W6.AbstractC5444k;
import p350o0.C10334d;

/* renamed from: p0.P */
/* loaded from: classes.dex */
public final class C10508P extends AbstractC10510S {

    /* renamed from: a */
    public final C10334d f44623a;

    public C10508P(C10334d c10334d) {
        this.f44623a = c10334d;
    }

    @Override // p359p0.AbstractC10510S
    /* renamed from: a */
    public final C10334d mo16879a() {
        return this.f44623a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10508P) {
            return AbstractC5444k.m9023c(this.f44623a, ((C10508P) obj).f44623a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f44623a.hashCode();
    }
}
