package p146R0;

/* renamed from: R0.m */
/* loaded from: classes3.dex */
public final class C3735m {

    /* renamed from: a */
    public final int f13531a;

    /* renamed from: b */
    public final int f13532b;

    /* renamed from: c */
    public final boolean f13533c;

    public C3735m(int i8, int i9, boolean z8) {
        this.f13531a = i8;
        this.f13532b = i9;
        this.f13533c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3735m)) {
            return false;
        }
        C3735m c3735m = (C3735m) obj;
        return this.f13531a == c3735m.f13531a && this.f13532b == c3735m.f13532b && this.f13533c == c3735m.f13533c;
    }

    public final int hashCode() {
        return (((this.f13531a * 31) + this.f13532b) * 31) + (this.f13533c ? 1231 : 1237);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f13531a + ", end=" + this.f13532b + ", isRtl=" + this.f13533c + ')';
    }
}
