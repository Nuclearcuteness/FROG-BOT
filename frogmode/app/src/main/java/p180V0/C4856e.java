package p180V0;

import p195W6.AbstractC5444k;

/* renamed from: V0.e */
/* loaded from: classes3.dex */
public final class C4856e {

    /* renamed from: a */
    public final C4876y f19446a;

    public C4856e(C4876y c4876y) {
        this.f19446a = c4876y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4856e) {
            return AbstractC5444k.m9023c(this.f19446a, ((C4856e) obj).f19446a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19446a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.f19446a + ", loaderKey=null)";
    }
}
