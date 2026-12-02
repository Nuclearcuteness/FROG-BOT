package p239b5;

import p066H4.C1450c;
import p195W6.AbstractC5444k;

/* renamed from: b5.b */
/* loaded from: classes3.dex */
public final class C6377b implements InterfaceC6387g {

    /* renamed from: a */
    public final C1450c f25777a;

    public C6377b(C1450c c1450c) {
        AbstractC5444k.m9028h(c1450c, "choice");
        this.f25777a = c1450c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6377b) && AbstractC5444k.m9023c(this.f25777a, ((C6377b) obj).f25777a);
    }

    public final int hashCode() {
        return this.f25777a.hashCode();
    }

    public final String toString() {
        return "Character(choice=" + this.f25777a + ")";
    }
}
