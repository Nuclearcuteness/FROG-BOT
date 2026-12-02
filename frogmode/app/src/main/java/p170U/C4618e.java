package p170U;

import p188W.AbstractC5147m;
import p244c1.C6455j;
import p295i0.C7729h;
import p395t2.AbstractC10980c;

/* renamed from: U.e */
/* loaded from: classes3.dex */
public final class C4618e implements InterfaceC4595G {

    /* renamed from: a */
    public final C7729h f17902a;

    /* renamed from: b */
    public final C7729h f17903b;

    /* renamed from: c */
    public final int f17904c;

    public C4618e(C7729h c7729h, C7729h c7729h2, int i8) {
        this.f17902a = c7729h;
        this.f17903b = c7729h2;
        this.f17904c = i8;
    }

    @Override // p170U.InterfaceC4595G
    /* renamed from: a */
    public final int mo7670a(C6455j c6455j, long j8, int i8) {
        int m13356a = this.f17903b.m13356a(0, c6455j.m11112a());
        return c6455j.f25995b + m13356a + (-this.f17902a.m13356a(0, i8)) + this.f17904c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4618e)) {
            return false;
        }
        C4618e c4618e = (C4618e) obj;
        return this.f17902a.equals(c4618e.f17902a) && this.f17903b.equals(c4618e.f17903b) && this.f17904c == c4618e.f17904c;
    }

    public final int hashCode() {
        return AbstractC10980c.m17928j(this.f17903b.f31616a, Float.floatToIntBits(this.f17902a.f31616a) * 31, 31) + this.f17904c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
        sb.append(this.f17902a);
        sb.append(", anchorAlignment=");
        sb.append(this.f17903b);
        sb.append(", offset=");
        return AbstractC5147m.m8446q(sb, this.f17904c, ')');
    }
}
