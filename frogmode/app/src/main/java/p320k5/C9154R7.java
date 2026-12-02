package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.R7 */
/* loaded from: classes3.dex */
public final class C9154R7 {

    /* renamed from: a */
    public final C9167T2 f38483a;

    /* renamed from: b */
    public final String f38484b;

    public C9154R7(C9167T2 c9167t2, String str) {
        AbstractC5444k.m9028h(str, "token");
        this.f38483a = c9167t2;
        this.f38484b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9154R7)) {
            return false;
        }
        C9154R7 c9154r7 = (C9154R7) obj;
        return AbstractC5444k.m9023c(this.f38483a, c9154r7.f38483a) && AbstractC5444k.m9023c(this.f38484b, c9154r7.f38484b);
    }

    public final int hashCode() {
        return this.f38484b.hashCode() + (this.f38483a.hashCode() * 31);
    }

    public final String toString() {
        return "ServerLogin(server=" + this.f38483a + ", token=" + this.f38484b + ")";
    }
}
