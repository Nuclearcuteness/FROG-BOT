package p300i5;

import p271f3.AbstractC7166j;

/* renamed from: i5.K5 */
/* loaded from: classes3.dex */
public final class C7900K5 {

    /* renamed from: d */
    public static final C7900K5 f32688d = new C7900K5(false, false, false);

    /* renamed from: a */
    public final boolean f32689a;

    /* renamed from: b */
    public final boolean f32690b;

    /* renamed from: c */
    public final boolean f32691c;

    public C7900K5(boolean z8, boolean z9, boolean z10) {
        this.f32689a = z8;
        this.f32690b = z9;
        this.f32691c = z10;
    }

    /* renamed from: a */
    public final boolean m13528a() {
        return this.f32691c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7900K5)) {
            return false;
        }
        C7900K5 c7900k5 = (C7900K5) obj;
        return this.f32689a == c7900k5.f32689a && this.f32690b == c7900k5.f32690b && this.f32691c == c7900k5.f32691c;
    }

    public final int hashCode() {
        return ((((this.f32689a ? 1231 : 1237) * 31) + (this.f32690b ? 1231 : 1237)) * 31) + (this.f32691c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SkipWindows(recap=");
        sb.append(this.f32689a);
        sb.append(", intro=");
        sb.append(this.f32690b);
        sb.append(", creditsOutro=");
        return AbstractC7166j.m12520n(")", sb, this.f32691c);
    }
}
