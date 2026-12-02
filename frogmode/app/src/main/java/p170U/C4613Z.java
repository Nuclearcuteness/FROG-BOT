package p170U;

import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p244c1.C6455j;
import p295i0.C7729h;

/* renamed from: U.Z */
/* loaded from: classes3.dex */
public final class C4613Z implements InterfaceC4595G {

    /* renamed from: a */
    public final C7729h f17891a;

    /* renamed from: b */
    public final int f17892b;

    public C4613Z(C7729h c7729h, int i8) {
        this.f17891a = c7729h;
        this.f17892b = i8;
    }

    @Override // p170U.InterfaceC4595G
    /* renamed from: a */
    public final int mo7670a(C6455j c6455j, long j8, int i8) {
        int i9 = (int) (j8 & 4294967295L);
        int i10 = this.f17892b;
        if (i8 < i9 - (i10 * 2)) {
            return AbstractC3487a.m6301E(this.f17891a.m13356a(i8, i9), i10, (i9 - i10) - i8);
        }
        return Math.round((1 + 0.0f) * ((i9 - i8) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4613Z)) {
            return false;
        }
        C4613Z c4613z = (C4613Z) obj;
        return this.f17891a.equals(c4613z.f17891a) && this.f17892b == c4613z.f17892b;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f17891a.f31616a) * 31) + this.f17892b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(alignment=");
        sb.append(this.f17891a);
        sb.append(", margin=");
        return AbstractC5147m.m8446q(sb, this.f17892b, ')');
    }
}
