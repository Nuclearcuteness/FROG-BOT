package androidx.compose.p231ui.semantics;

import p062H0.AbstractC1368Y;
import p121O0.C3215c;
import p121O0.C3223k;
import p121O0.InterfaceC3224l;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
public final class AppendedSemanticsElement extends AbstractC1368Y implements InterfaceC3224l {

    /* renamed from: m */
    public final boolean f24554m;

    /* renamed from: n */
    public final InterfaceC5042c f24555n;

    public AppendedSemanticsElement(InterfaceC5042c interfaceC5042c, boolean z8) {
        this.f24554m = z8;
        this.f24555n = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f24554m == appendedSemanticsElement.f24554m && AbstractC5444k.m9023c(this.f24555n, appendedSemanticsElement.f24555n);
    }

    public final int hashCode() {
        return this.f24555n.hashCode() + (AbstractC10980c.m17930l(this.f24554m) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C3215c(this.f24554m, false, this.f24555n);
    }

    @Override // p121O0.InterfaceC3224l
    /* renamed from: n */
    public final C3223k mo5611n() {
        C3223k c3223k = new C3223k();
        c3223k.f11623n = this.f24554m;
        this.f24555n.mo350c(c3223k);
        return c3223k;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C3215c c3215c = (C3215c) abstractC7737p;
        c3215c.f11584z = this.f24554m;
        c3215c.f11583B = this.f24555n;
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f24554m + ", properties=" + this.f24555n + ')';
    }
}
