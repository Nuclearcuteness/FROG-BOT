package p162T;

import p069I.C1522f;
import p195W6.AbstractC5444k;

/* renamed from: T.w2 */
/* loaded from: classes.dex */
public final class C4442w2 {

    /* renamed from: a */
    public final C1522f f17154a;

    /* renamed from: b */
    public final C1522f f17155b;

    /* renamed from: c */
    public final C1522f f17156c;

    /* renamed from: d */
    public final C1522f f17157d;

    /* renamed from: e */
    public final C1522f f17158e;

    public C4442w2() {
        C1522f c1522f = AbstractC4437v2.f17134a;
        C1522f c1522f2 = AbstractC4437v2.f17135b;
        C1522f c1522f3 = AbstractC4437v2.f17136c;
        C1522f c1522f4 = AbstractC4437v2.f17137d;
        C1522f c1522f5 = AbstractC4437v2.f17138e;
        this.f17154a = c1522f;
        this.f17155b = c1522f2;
        this.f17156c = c1522f3;
        this.f17157d = c1522f4;
        this.f17158e = c1522f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4442w2)) {
            return false;
        }
        C4442w2 c4442w2 = (C4442w2) obj;
        return AbstractC5444k.m9023c(this.f17154a, c4442w2.f17154a) && AbstractC5444k.m9023c(this.f17155b, c4442w2.f17155b) && AbstractC5444k.m9023c(this.f17156c, c4442w2.f17156c) && AbstractC5444k.m9023c(this.f17157d, c4442w2.f17157d) && AbstractC5444k.m9023c(this.f17158e, c4442w2.f17158e);
    }

    public final int hashCode() {
        return this.f17158e.hashCode() + ((this.f17157d.hashCode() + ((this.f17156c.hashCode() + ((this.f17155b.hashCode() + (this.f17154a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f17154a + ", small=" + this.f17155b + ", medium=" + this.f17156c + ", large=" + this.f17157d + ", extraLarge=" + this.f17158e + ')';
    }
}
