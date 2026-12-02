package p180V0;

import p189W0.C5179E;

/* renamed from: V0.w */
/* loaded from: classes3.dex */
public final class C4874w extends AbstractC4860i {

    /* renamed from: p */
    public final C5179E f19481p;

    public C4874w(C5179E c5179e) {
        this.f19481p = c5179e;
    }

    /* renamed from: a */
    public final C5179E m8034a() {
        return this.f19481p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4874w) {
            return this.f19481p.equals(((C4874w) obj).f19481p);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19481p.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.f19481p + ')';
    }
}
