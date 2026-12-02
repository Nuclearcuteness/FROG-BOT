package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.u6 */
/* loaded from: classes3.dex */
public final class C2636u6 {
    public static final C2622t6 Companion = new C2622t6();

    /* renamed from: a */
    public final String f9458a;

    /* renamed from: b */
    public final String f9459b;

    public /* synthetic */ C2636u6(String str, int i8, String str2) {
        if ((i8 & 1) == 0) {
            this.f9458a = "";
        } else {
            this.f9458a = str;
        }
        if ((i8 & 2) == 0) {
            this.f9459b = "";
        } else {
            this.f9459b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2636u6)) {
            return false;
        }
        C2636u6 c2636u6 = (C2636u6) obj;
        return AbstractC5444k.m9023c(this.f9458a, c2636u6.f9458a) && AbstractC5444k.m9023c(this.f9459b, c2636u6.f9459b);
    }

    public final int hashCode() {
        return this.f9459b.hashCode() + (this.f9458a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Link(name=");
        sb.append(this.f9458a);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f9459b, ")");
    }
}
