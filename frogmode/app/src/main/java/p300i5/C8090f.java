package p300i5;

import p100L4.EnumC2913l;
import p195W6.AbstractC5444k;

/* renamed from: i5.f */
/* loaded from: classes3.dex */
public final class C8090f {

    /* renamed from: a */
    public final int f34212a;

    /* renamed from: b */
    public final int f34213b;

    /* renamed from: c */
    public final EnumC2913l f34214c;

    public C8090f(int i8, int i9, EnumC2913l enumC2913l) {
        AbstractC5444k.m9028h(enumC2913l, "position");
        this.f34212a = i8;
        this.f34213b = i9;
        this.f34214c = enumC2913l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8090f)) {
            return false;
        }
        C8090f c8090f = (C8090f) obj;
        return this.f34212a == c8090f.f34212a && this.f34213b == c8090f.f34213b && this.f34214c == c8090f.f34214c;
    }

    public final int hashCode() {
        return this.f34214c.hashCode() + (((this.f34212a * 31) + this.f34213b) * 31);
    }

    public final String toString() {
        return "CaptionEdgeInset(percent=" + this.f34212a + ", sidePercent=" + this.f34213b + ", position=" + this.f34214c + ")";
    }
}
