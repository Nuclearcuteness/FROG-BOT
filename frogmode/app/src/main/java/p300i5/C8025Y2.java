package p300i5;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: i5.Y2 */
/* loaded from: classes3.dex */
public final class C8025Y2 {

    /* renamed from: a */
    public final String f33663a;

    /* renamed from: b */
    public final InterfaceC5040a f33664b;

    public C8025Y2(String str, InterfaceC5040a interfaceC5040a) {
        AbstractC5444k.m9028h(interfaceC5040a, "onSkip");
        this.f33663a = str;
        this.f33664b = interfaceC5040a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8025Y2)) {
            return false;
        }
        C8025Y2 c8025y2 = (C8025Y2) obj;
        return AbstractC5444k.m9023c(this.f33663a, c8025y2.f33663a) && AbstractC5444k.m9023c(this.f33664b, c8025y2.f33664b);
    }

    public final int hashCode() {
        return this.f33664b.hashCode() + (this.f33663a.hashCode() * 31);
    }

    public final String toString() {
        return "PlayerFillerSkip(target=" + this.f33663a + ", onSkip=" + this.f33664b + ")";
    }
}
