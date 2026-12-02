package p022C4;

import p271f3.AbstractC7166j;
import p395t2.AbstractC10980c;

/* renamed from: C4.b */
/* loaded from: classes.dex */
public final class C0462b {

    /* renamed from: a */
    public final boolean f1618a;

    /* renamed from: b */
    public final boolean f1619b;

    /* renamed from: c */
    public final boolean f1620c;

    /* renamed from: d */
    public final boolean f1621d;

    /* renamed from: e */
    public final boolean f1622e;

    public /* synthetic */ C0462b(boolean z8, boolean z9, boolean z10, boolean z11, int i8) {
        this((i8 & 1) != 0 ? false : z8, (i8 & 2) != 0 ? false : z9, (i8 & 4) != 0 ? false : z10, false, (i8 & 16) != 0 ? true : z11);
    }

    /* renamed from: a */
    public static C0462b m1163a(C0462b c0462b, boolean z8) {
        boolean z9 = c0462b.f1618a;
        boolean z10 = c0462b.f1619b;
        boolean z11 = c0462b.f1620c;
        boolean z12 = c0462b.f1622e;
        c0462b.getClass();
        return new C0462b(z9, z10, z11, z8, z12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0462b)) {
            return false;
        }
        C0462b c0462b = (C0462b) obj;
        return this.f1618a == c0462b.f1618a && this.f1619b == c0462b.f1619b && this.f1620c == c0462b.f1620c && this.f1621d == c0462b.f1621d && this.f1622e == c0462b.f1622e;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f1622e) + ((AbstractC10980c.m17930l(this.f1621d) + ((AbstractC10980c.m17930l(this.f1620c) + ((AbstractC10980c.m17930l(this.f1619b) + (AbstractC10980c.m17930l(this.f1618a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TelevisionSignals(hasLeanbackFeature=");
        sb.append(this.f1618a);
        sb.append(", hasTelevisionFeature=");
        sb.append(this.f1619b);
        sb.append(", systemUiModeIsTelevision=");
        sb.append(this.f1620c);
        sb.append(", launchedFromLeanbackLauncher=");
        sb.append(this.f1621d);
        sb.append(", hasTouchscreen=");
        return AbstractC7166j.m12520n(")", sb, this.f1622e);
    }

    public C0462b(boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        this.f1618a = z8;
        this.f1619b = z9;
        this.f1620c = z10;
        this.f1621d = z11;
        this.f1622e = z12;
    }
}
