package p072I2;

import p188W.AbstractC5147m;

/* renamed from: I2.B */
/* loaded from: classes3.dex */
public final class C1717B {

    /* renamed from: a */
    public final C1719D f6112a;

    /* renamed from: b */
    public final C1719D f6113b;

    public C1717B(C1719D c1719d, C1719D c1719d2) {
        this.f6112a = c1719d;
        this.f6113b = c1719d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1717B.class == obj.getClass()) {
            C1717B c1717b = (C1717B) obj;
            if (this.f6112a.equals(c1717b.f6112a) && this.f6113b.equals(c1717b.f6113b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6113b.hashCode() + (this.f6112a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        C1719D c1719d = this.f6112a;
        sb.append(c1719d);
        C1719D c1719d2 = this.f6113b;
        if (c1719d.equals(c1719d2)) {
            str = "";
        } else {
            str = ", " + c1719d2;
        }
        return AbstractC5147m.m8448s(sb, str, "]");
    }
}
