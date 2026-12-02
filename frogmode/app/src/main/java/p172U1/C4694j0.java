package p172U1;

import android.view.Surface;
import p129P.AbstractC3489c;

/* renamed from: U1.j0 */
/* loaded from: classes3.dex */
public final class C4694j0 {

    /* renamed from: a */
    public final Surface f18366a;

    /* renamed from: b */
    public final int f18367b;

    /* renamed from: c */
    public final int f18368c;

    /* renamed from: d */
    public final int f18369d;

    /* renamed from: e */
    public final boolean f18370e;

    public C4694j0(Surface surface, int i8, int i9, int i10, boolean z8) {
        AbstractC3489c.m6488y("orientationDegrees must be 0, 90, 180, or 270", i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270);
        this.f18366a = surface;
        this.f18367b = i8;
        this.f18368c = i9;
        this.f18369d = i10;
        this.f18370e = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4694j0)) {
            return false;
        }
        C4694j0 c4694j0 = (C4694j0) obj;
        return this.f18367b == c4694j0.f18367b && this.f18368c == c4694j0.f18368c && this.f18369d == c4694j0.f18369d && this.f18370e == c4694j0.f18370e && this.f18366a.equals(c4694j0.f18366a);
    }

    public final int hashCode() {
        return (((((((this.f18366a.hashCode() * 31) + this.f18367b) * 31) + this.f18368c) * 31) + this.f18369d) * 31) + (this.f18370e ? 1 : 0);
    }
}
