package p019C1;

import p195W6.AbstractC5444k;

/* renamed from: C1.f */
/* loaded from: classes.dex */
public final class C0436f {

    /* renamed from: a */
    public final String f1541a;

    public C0436f(String str) {
        AbstractC5444k.m9028h(str, "name");
        this.f1541a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0436f)) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f1541a, ((C0436f) obj).f1541a);
    }

    public final int hashCode() {
        return this.f1541a.hashCode();
    }

    public final String toString() {
        return this.f1541a;
    }
}
