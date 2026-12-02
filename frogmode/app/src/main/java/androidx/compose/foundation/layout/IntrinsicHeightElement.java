package androidx.compose.foundation.layout;

import p008B.C0231g0;
import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p407v.AbstractC11375i;

/* loaded from: classes3.dex */
final class IntrinsicHeightElement extends AbstractC1368Y {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IntrinsicHeightElement ? (IntrinsicHeightElement) obj : null) != null;
    }

    public final int hashCode() {
        return (AbstractC11375i.m18602c(1) * 31) + 1231;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0231g0 c0231g0 = new C0231g0();
        c0231g0.f796z = 1;
        c0231g0.f795A = true;
        return c0231g0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0231g0 c0231g0 = (C0231g0) abstractC7737p;
        c0231g0.f796z = 1;
        c0231g0.f795A = true;
    }
}
