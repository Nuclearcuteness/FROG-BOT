package p170U;

import p188W.AbstractC5147m;
import p244c1.C6455j;
import p244c1.EnumC6458m;
import p295i0.C7728g;
import p395t2.AbstractC10980c;

/* renamed from: U.d */
/* loaded from: classes3.dex */
public final class C4617d implements InterfaceC4594F {

    /* renamed from: a */
    public final C7728g f17899a;

    /* renamed from: b */
    public final C7728g f17900b;

    /* renamed from: c */
    public final int f17901c;

    public C4617d(C7728g c7728g, C7728g c7728g2, int i8) {
        this.f17899a = c7728g;
        this.f17900b = c7728g2;
        this.f17901c = i8;
    }

    @Override // p170U.InterfaceC4594F
    /* renamed from: a */
    public final int mo7669a(C6455j c6455j, long j8, int i8, EnumC6458m enumC6458m) {
        int i9 = c6455j.f25996c;
        int i10 = c6455j.f25994a;
        int mo13354a = this.f17900b.mo13354a(0, i9 - i10, enumC6458m);
        int i11 = -this.f17899a.mo13354a(0, i8, enumC6458m);
        EnumC6458m enumC6458m2 = EnumC6458m.f25999m;
        int i12 = this.f17901c;
        if (enumC6458m != enumC6458m2) {
            i12 = -i12;
        }
        return i10 + mo13354a + i11 + i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4617d)) {
            return false;
        }
        C4617d c4617d = (C4617d) obj;
        return this.f17899a.equals(c4617d.f17899a) && this.f17900b.equals(c4617d.f17900b) && this.f17901c == c4617d.f17901c;
    }

    public final int hashCode() {
        return AbstractC10980c.m17928j(this.f17900b.f31615a, Float.floatToIntBits(this.f17899a.f31615a) * 31, 31) + this.f17901c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
        sb.append(this.f17899a);
        sb.append(", anchorAlignment=");
        sb.append(this.f17900b);
        sb.append(", offset=");
        return AbstractC5147m.m8446q(sb, this.f17901c, ')');
    }
}
