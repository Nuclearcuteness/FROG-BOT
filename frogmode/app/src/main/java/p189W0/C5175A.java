package p189W0;

import p064H2.C1426f;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;

/* renamed from: W0.A */
/* loaded from: classes3.dex */
public final class C5175A implements InterfaceC5196j {

    /* renamed from: a */
    public final int f20865a;

    /* renamed from: b */
    public final int f20866b;

    public C5175A(int i8, int i9) {
        this.f20865a = i8;
        this.f20866b = i9;
    }

    @Override // p189W0.InterfaceC5196j
    /* renamed from: a */
    public final void mo5030a(C5197k c5197k) {
        int m6301E = AbstractC3487a.m6301E(this.f20865a, 0, ((C1426f) c5197k.f20938f).m3116i());
        int m6301E2 = AbstractC3487a.m6301E(this.f20866b, 0, ((C1426f) c5197k.f20938f).m3116i());
        if (m6301E < m6301E2) {
            c5197k.m8684l(m6301E, m6301E2);
        } else {
            c5197k.m8684l(m6301E2, m6301E);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5175A)) {
            return false;
        }
        C5175A c5175a = (C5175A) obj;
        return this.f20865a == c5175a.f20865a && this.f20866b == c5175a.f20866b;
    }

    public final int hashCode() {
        return (this.f20865a * 31) + this.f20866b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.f20865a);
        sb.append(", end=");
        return AbstractC5147m.m8446q(sb, this.f20866b, ')');
    }
}
