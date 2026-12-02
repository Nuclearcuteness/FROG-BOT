package p189W0;

import p137Q0.C3625f;
import p195W6.AbstractC5444k;

/* renamed from: W0.J */
/* loaded from: classes3.dex */
public final class C5184J {

    /* renamed from: a */
    public final C3625f f20898a;

    /* renamed from: b */
    public final InterfaceC5207u f20899b;

    public C5184J(C3625f c3625f, InterfaceC5207u interfaceC5207u) {
        this.f20898a = c3625f;
        this.f20899b = interfaceC5207u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5184J)) {
            return false;
        }
        C5184J c5184j = (C5184J) obj;
        return AbstractC5444k.m9023c(this.f20898a, c5184j.f20898a) && AbstractC5444k.m9023c(this.f20899b, c5184j.f20899b);
    }

    public final int hashCode() {
        return this.f20899b.hashCode() + (this.f20898a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f20898a) + ", offsetMapping=" + this.f20899b + ')';
    }
}
