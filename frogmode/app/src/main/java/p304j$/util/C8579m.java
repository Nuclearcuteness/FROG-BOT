package p304j$.util;

/* renamed from: j$.util.m */
/* loaded from: classes2.dex */
public final class C8579m {

    /* renamed from: c */
    public static final C8579m f36561c = new C8579m();

    /* renamed from: a */
    public final boolean f36562a;

    /* renamed from: b */
    public final long f36563b;

    public C8579m() {
        this.f36562a = false;
        this.f36563b = 0L;
    }

    public C8579m(long j8) {
        this.f36562a = true;
        this.f36563b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8579m)) {
            return false;
        }
        C8579m c8579m = (C8579m) obj;
        boolean z8 = this.f36562a;
        return (z8 && c8579m.f36562a) ? this.f36563b == c8579m.f36563b : z8 == c8579m.f36562a;
    }

    public final int hashCode() {
        if (!this.f36562a) {
            return 0;
        }
        long j8 = this.f36563b;
        return (int) (j8 ^ (j8 >>> 32));
    }

    public final String toString() {
        if (this.f36562a) {
            return "OptionalLong[" + this.f36563b + "]";
        }
        return "OptionalLong.empty";
    }
}
