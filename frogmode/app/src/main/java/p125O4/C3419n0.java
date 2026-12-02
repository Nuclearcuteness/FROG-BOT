package p125O4;

import p195W6.AbstractC5444k;

/* renamed from: O4.n0 */
/* loaded from: classes3.dex */
public final class C3419n0 {

    /* renamed from: a */
    public final EnumC3394i0 f12354a;

    /* renamed from: b */
    public final Float f12355b;

    public C3419n0() {
        this.f12354a = EnumC3394i0.f12267r;
        this.f12355b = null;
    }

    /* renamed from: a */
    public final EnumC3394i0 m6106a() {
        return this.f12354a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3419n0)) {
            return false;
        }
        C3419n0 c3419n0 = (C3419n0) obj;
        return this.f12354a == c3419n0.f12354a && AbstractC5444k.m9023c(this.f12355b, c3419n0.f12355b);
    }

    public final int hashCode() {
        int hashCode = this.f12354a.hashCode() * 31;
        Float f8 = this.f12355b;
        return hashCode + (f8 == null ? 0 : f8.hashCode());
    }

    public final String toString() {
        return "EpisodeDownloadUi(stage=" + this.f12354a + ", progress=" + this.f12355b + ")";
    }

    public C3419n0(EnumC3394i0 enumC3394i0, Float f8) {
        this.f12354a = enumC3394i0;
        this.f12355b = f8;
    }
}
