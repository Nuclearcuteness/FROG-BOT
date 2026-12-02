package p189W0;

import p064H2.C1426f;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;

/* renamed from: W0.y */
/* loaded from: classes3.dex */
public final class C5211y implements InterfaceC5196j {

    /* renamed from: a */
    public final int f20959a;

    /* renamed from: b */
    public final int f20960b;

    public C5211y(int i8, int i9) {
        this.f20959a = i8;
        this.f20960b = i9;
    }

    @Override // p189W0.InterfaceC5196j
    /* renamed from: a */
    public final void mo5030a(C5197k c5197k) {
        if (c5197k.f20936d != -1) {
            c5197k.f20936d = -1;
            c5197k.f20937e = -1;
        }
        C1426f c1426f = (C1426f) c5197k.f20938f;
        int m6301E = AbstractC3487a.m6301E(this.f20959a, 0, c1426f.m3116i());
        int m6301E2 = AbstractC3487a.m6301E(this.f20960b, 0, c1426f.m3116i());
        if (m6301E != m6301E2) {
            if (m6301E < m6301E2) {
                c5197k.m8683k(m6301E, m6301E2);
            } else {
                c5197k.m8683k(m6301E2, m6301E);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5211y)) {
            return false;
        }
        C5211y c5211y = (C5211y) obj;
        return this.f20959a == c5211y.f20959a && this.f20960b == c5211y.f20960b;
    }

    public final int hashCode() {
        return (this.f20959a * 31) + this.f20960b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.f20959a);
        sb.append(", end=");
        return AbstractC5147m.m8446q(sb, this.f20960b, ')');
    }
}
