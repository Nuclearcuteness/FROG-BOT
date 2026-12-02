package p189W0;

import p008B.AbstractC0203L;
import p064H2.C1426f;
import p188W.AbstractC5147m;

/* renamed from: W0.i */
/* loaded from: classes3.dex */
public final class C5195i implements InterfaceC5196j {

    /* renamed from: a */
    public final int f20931a;

    /* renamed from: b */
    public final int f20932b;

    public C5195i(int i8, int i9) {
        this.f20931a = i8;
        this.f20932b = i9;
        if (i8 < 0 || i9 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m510k(i8, i9, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    @Override // p189W0.InterfaceC5196j
    /* renamed from: a */
    public final void mo5030a(C5197k c5197k) {
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i9 < this.f20931a) {
                int i11 = i10 + 1;
                int i12 = c5197k.f20934b;
                if (i12 <= i11) {
                    i10 = i12;
                    break;
                } else {
                    i10 = (Character.isHighSurrogate(c5197k.m8679g((i12 - i11) + (-1))) && Character.isLowSurrogate(c5197k.m8679g(c5197k.f20934b - i11))) ? i10 + 2 : i11;
                    i9++;
                }
            } else {
                break;
            }
        }
        int i13 = 0;
        while (true) {
            if (i8 >= this.f20932b) {
                break;
            }
            int i14 = i13 + 1;
            int i15 = c5197k.f20935c + i14;
            C1426f c1426f = (C1426f) c5197k.f20938f;
            if (i15 >= c1426f.m3116i()) {
                i13 = c1426f.m3116i() - c5197k.f20935c;
                break;
            } else {
                i13 = (Character.isHighSurrogate(c5197k.m8679g((c5197k.f20935c + i14) + (-1))) && Character.isLowSurrogate(c5197k.m8679g(c5197k.f20935c + i14))) ? i13 + 2 : i14;
                i8++;
            }
        }
        int i16 = c5197k.f20935c;
        c5197k.m8677e(i16, i13 + i16);
        int i17 = c5197k.f20934b;
        c5197k.m8677e(i17 - i10, i17);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5195i)) {
            return false;
        }
        C5195i c5195i = (C5195i) obj;
        return this.f20931a == c5195i.f20931a && this.f20932b == c5195i.f20932b;
    }

    public final int hashCode() {
        return (this.f20931a * 31) + this.f20932b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.f20931a);
        sb.append(", lengthAfterCursor=");
        return AbstractC5147m.m8446q(sb, this.f20932b, ')');
    }
}
