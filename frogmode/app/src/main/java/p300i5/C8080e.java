package p300i5;

/* renamed from: i5.e */
/* loaded from: classes3.dex */
public final class C8080e {

    /* renamed from: a */
    public final boolean f34155a;

    /* renamed from: b */
    public final boolean f34156b;

    public C8080e(boolean z8, boolean z9) {
        this.f34155a = z8;
        this.f34156b = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8080e)) {
            return false;
        }
        C8080e c8080e = (C8080e) obj;
        return this.f34155a == c8080e.f34155a && this.f34156b == c8080e.f34156b;
    }

    public final int hashCode() {
        return ((this.f34155a ? 1231 : 1237) * 31) + (this.f34156b ? 1231 : 1237);
    }

    public final String toString() {
        return "CaptionDefaults(subtitlesByDefault=" + this.f34155a + ", subtitlesWithDub=" + this.f34156b + ")";
    }
}
