package androidx.compose.foundation.layout;

import p008B.C0237j0;
import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p407v.AbstractC11375i;

/* loaded from: classes3.dex */
final class IntrinsicWidthElement extends AbstractC1368Y {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null) != null;
    }

    public final int hashCode() {
        return (AbstractC11375i.m18602c(2) * 31) + 1231;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0237j0 c0237j0 = new C0237j0();
        c0237j0.f803z = 2;
        c0237j0.f802A = true;
        return c0237j0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0237j0 c0237j0 = (C0237j0) abstractC7737p;
        c0237j0.f803z = 2;
        c0237j0.f802A = true;
    }
}
