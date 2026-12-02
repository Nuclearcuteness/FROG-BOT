package p189W0;

import p008B.AbstractC0203L;
import p064H2.C1426f;
import p188W.AbstractC5147m;

/* renamed from: W0.h */
/* loaded from: classes3.dex */
public final class C5194h implements InterfaceC5196j {

    /* renamed from: a */
    public final int f20929a;

    /* renamed from: b */
    public final int f20930b;

    public C5194h(int i8, int i9) {
        this.f20929a = i8;
        this.f20930b = i9;
        if (i8 < 0 || i9 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m510k(i8, i9, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    @Override // p189W0.InterfaceC5196j
    /* renamed from: a */
    public final void mo5030a(C5197k c5197k) {
        int i8 = c5197k.f20935c;
        int i9 = this.f20930b;
        int i10 = i8 + i9;
        int i11 = (i8 ^ i10) & (i9 ^ i10);
        C1426f c1426f = (C1426f) c5197k.f20938f;
        if (i11 < 0) {
            i10 = c1426f.m3116i();
        }
        c5197k.m8677e(c5197k.f20935c, Math.min(i10, c1426f.m3116i()));
        int i12 = c5197k.f20934b;
        int i13 = this.f20929a;
        int i14 = i12 - i13;
        if (((i12 ^ i14) & (i13 ^ i12)) < 0) {
            i14 = 0;
        }
        c5197k.m8677e(Math.max(0, i14), c5197k.f20934b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5194h)) {
            return false;
        }
        C5194h c5194h = (C5194h) obj;
        return this.f20929a == c5194h.f20929a && this.f20930b == c5194h.f20930b;
    }

    public final int hashCode() {
        return (this.f20929a * 31) + this.f20930b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.f20929a);
        sb.append(", lengthAfterCursor=");
        return AbstractC5147m.m8446q(sb, this.f20930b, ')');
    }
}
