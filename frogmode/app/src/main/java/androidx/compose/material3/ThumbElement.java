package androidx.compose.material3;

import p000A.C0013n;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p162T.C4257I3;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p407v.AbstractC11365d;

/* loaded from: classes3.dex */
final class ThumbElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0013n f24483m;

    /* renamed from: n */
    public final boolean f24484n;

    public ThumbElement(C0013n c0013n, boolean z8) {
        this.f24483m = c0013n;
        this.f24484n = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return AbstractC5444k.m9023c(this.f24483m, thumbElement.f24483m) && this.f24484n == thumbElement.f24484n;
    }

    public final int hashCode() {
        return (this.f24483m.hashCode() * 31) + (this.f24484n ? 1231 : 1237);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C4257I3 c4257i3 = new C4257I3();
        c4257i3.f16031z = this.f24483m;
        c4257i3.f16025A = this.f24484n;
        c4257i3.f16029E = Float.NaN;
        c4257i3.f16030F = Float.NaN;
        return c4257i3;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C4257I3 c4257i3 = (C4257I3) abstractC7737p;
        c4257i3.f16031z = this.f24483m;
        boolean z8 = c4257i3.f16025A;
        boolean z9 = this.f24484n;
        if (z8 != z9) {
            AbstractC1382g.m3010k(c4257i3);
        }
        c4257i3.f16025A = z9;
        if (c4257i3.f16028D == null && !Float.isNaN(c4257i3.f16030F)) {
            c4257i3.f16028D = AbstractC11365d.m18570a(c4257i3.f16030F);
        }
        if (c4257i3.f16027C != null || Float.isNaN(c4257i3.f16029E)) {
            return;
        }
        c4257i3.f16027C = AbstractC11365d.m18570a(c4257i3.f16029E);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f24483m + ", checked=" + this.f24484n + ')';
    }
}
