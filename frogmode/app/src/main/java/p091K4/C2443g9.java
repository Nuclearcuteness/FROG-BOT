package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.g9 */
/* loaded from: classes3.dex */
public final class C2443g9 {

    /* renamed from: a */
    public final int f8850a;

    /* renamed from: b */
    public final String f8851b;

    /* renamed from: c */
    public final int f8852c;

    /* renamed from: d */
    public final int f8853d;

    /* renamed from: e */
    public final C2568p8 f8854e;

    /* renamed from: f */
    public final C2568p8 f8855f;

    public /* synthetic */ C2443g9(int i8, int i9, int i10, String str) {
        this(i8, str, i9, i10, null, null);
    }

    /* renamed from: a */
    public final C2568p8 m4650a() {
        return this.f8855f;
    }

    /* renamed from: b */
    public final int m4651b() {
        return this.f8852c;
    }

    /* renamed from: c */
    public final int m4652c() {
        return this.f8853d;
    }

    /* renamed from: d */
    public final C2568p8 m4653d() {
        return this.f8854e;
    }

    /* renamed from: e */
    public final String m4654e() {
        return this.f8851b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2443g9)) {
            return false;
        }
        C2443g9 c2443g9 = (C2443g9) obj;
        return this.f8850a == c2443g9.f8850a && AbstractC5444k.m9023c(this.f8851b, c2443g9.f8851b) && this.f8852c == c2443g9.f8852c && this.f8853d == c2443g9.f8853d && AbstractC5444k.m9023c(this.f8854e, c2443g9.f8854e) && AbstractC5444k.m9023c(this.f8855f, c2443g9.f8855f);
    }

    public final int hashCode() {
        int m503d = (((AbstractC0203L.m503d(this.f8850a * 31, 31, this.f8851b) + this.f8852c) * 31) + this.f8853d) * 31;
        C2568p8 c2568p8 = this.f8854e;
        int hashCode = (m503d + (c2568p8 == null ? 0 : c2568p8.hashCode())) * 31;
        C2568p8 c2568p82 = this.f8855f;
        return hashCode + (c2568p82 != null ? c2568p82.hashCode() : 0);
    }

    public final String toString() {
        return "MediaListProgressSnapshot(id=" + this.f8850a + ", status=" + this.f8851b + ", progress=" + this.f8852c + ", repeat=" + this.f8853d + ", startedAt=" + this.f8854e + ", completedAt=" + this.f8855f + ")";
    }

    public C2443g9(int i8, String str, int i9, int i10, C2568p8 c2568p8, C2568p8 c2568p82) {
        this.f8850a = i8;
        this.f8851b = str;
        this.f8852c = i9;
        this.f8853d = i10;
        this.f8854e = c2568p8;
        this.f8855f = c2568p82;
    }
}
