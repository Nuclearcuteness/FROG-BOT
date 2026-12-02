package p091K4;

import java.util.List;

/* renamed from: K4.U */
/* loaded from: classes3.dex */
public final class C2271U {

    /* renamed from: a */
    public final Object f8229a;

    /* renamed from: b */
    public final Object f8230b;

    public C2271U(List list, List list2) {
        this.f8229a = list;
        this.f8230b = list2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    public final List m4427a() {
        return this.f8229a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    public final List m4428b() {
        return this.f8230b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2271U)) {
            return false;
        }
        C2271U c2271u = (C2271U) obj;
        return this.f8229a.equals(c2271u.f8229a) && this.f8230b.equals(c2271u.f8230b);
    }

    public final int hashCode() {
        return this.f8230b.hashCode() + (this.f8229a.hashCode() * 31);
    }

    public final String toString() {
        return "ClockResult(streams=" + this.f8229a + ", subtitles=" + this.f8230b + ")";
    }
}
