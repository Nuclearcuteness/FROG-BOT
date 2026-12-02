package p125O4;

import p195W6.AbstractC5444k;

/* renamed from: O4.e2 */
/* loaded from: classes3.dex */
public final class C3376e2 {

    /* renamed from: a */
    public final int f12192a;

    /* renamed from: b */
    public final int f12193b;

    /* renamed from: c */
    public final int f12194c;

    /* renamed from: d */
    public final int f12195d;

    /* renamed from: e */
    public final Integer f12196e;

    public /* synthetic */ C3376e2(int i8, int i9, int i10) {
        this(i8, i9, 500, i10, null);
    }

    /* renamed from: a */
    public final int m6067a() {
        return this.f12193b;
    }

    /* renamed from: b */
    public final Integer m6068b() {
        return this.f12196e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3376e2)) {
            return false;
        }
        C3376e2 c3376e2 = (C3376e2) obj;
        return this.f12192a == c3376e2.f12192a && this.f12193b == c3376e2.f12193b && this.f12194c == c3376e2.f12194c && this.f12195d == c3376e2.f12195d && AbstractC5444k.m9023c(this.f12196e, c3376e2.f12196e);
    }

    public final int hashCode() {
        int i8 = ((((((this.f12192a * 31) + this.f12193b) * 31) + this.f12194c) * 31) + this.f12195d) * 31;
        Integer num = this.f12196e;
        return i8 + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "PlaybackBufferPolicy(minimumMs=" + this.f12192a + ", maximumMs=" + this.f12193b + ", playbackMs=" + this.f12194c + ", rebufferMs=" + this.f12195d + ", targetBufferBytes=" + this.f12196e + ")";
    }

    public C3376e2(int i8, int i9, int i10, int i11, Integer num) {
        this.f12192a = i8;
        this.f12193b = i9;
        this.f12194c = i10;
        this.f12195d = i11;
        this.f12196e = num;
    }
}
