package p109M4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;

/* renamed from: M4.x0 */
/* loaded from: classes3.dex */
public final class C3077x0 {

    /* renamed from: a */
    public int f11068a = 0;

    /* renamed from: b */
    public int f11069b = 0;

    /* renamed from: c */
    public long f11070c = 0;

    /* renamed from: d */
    public long f11071d = 0;

    /* renamed from: e */
    public long f11072e = 0;

    /* renamed from: f */
    public long f11073f = 0;

    /* renamed from: g */
    public long f11074g = 0;

    /* renamed from: a */
    public final int m5434a() {
        return this.f11068a;
    }

    /* renamed from: b */
    public final long m5435b() {
        return this.f11070c;
    }

    /* renamed from: c */
    public final int m5436c() {
        return this.f11069b;
    }

    /* renamed from: d */
    public final long m5437d() {
        return this.f11072e;
    }

    /* renamed from: e */
    public final long m5438e() {
        return this.f11073f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3077x0)) {
            return false;
        }
        C3077x0 c3077x0 = (C3077x0) obj;
        return this.f11068a == c3077x0.f11068a && this.f11069b == c3077x0.f11069b && this.f11070c == c3077x0.f11070c && this.f11071d == c3077x0.f11071d && this.f11072e == c3077x0.f11072e && this.f11073f == c3077x0.f11073f && this.f11074g == c3077x0.f11074g;
    }

    /* renamed from: f */
    public final long m5439f() {
        return this.f11074g;
    }

    /* renamed from: g */
    public final long m5440g() {
        return this.f11071d;
    }

    /* renamed from: h */
    public final void m5441h(int i8) {
        this.f11068a = i8;
    }

    public final int hashCode() {
        int i8 = ((this.f11068a * 31) + this.f11069b) * 31;
        long j8 = this.f11070c;
        int i9 = (i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f11071d;
        int i10 = (i9 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f11072e;
        int i11 = (i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f11073f;
        int i12 = (i11 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f11074g;
        return i12 + ((int) (j12 ^ (j12 >>> 32)));
    }

    /* renamed from: i */
    public final void m5442i(long j8) {
        this.f11070c = j8;
    }

    /* renamed from: j */
    public final void m5443j(int i8) {
        this.f11069b = i8;
    }

    /* renamed from: k */
    public final void m5444k(long j8) {
        this.f11072e = j8;
    }

    /* renamed from: l */
    public final void m5445l(long j8) {
        this.f11073f = j8;
    }

    /* renamed from: m */
    public final void m5446m(long j8) {
        this.f11074g = j8;
    }

    /* renamed from: n */
    public final void m5447n(long j8) {
        this.f11071d = j8;
    }

    public final String toString() {
        int i8 = this.f11068a;
        int i9 = this.f11069b;
        long j8 = this.f11070c;
        long j9 = this.f11071d;
        long j10 = this.f11072e;
        long j11 = this.f11073f;
        long j12 = this.f11074g;
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "State(activeDemands=", ", attachedViews=", ", activeSinceMs=");
        m517r.append(j8);
        m517r.append(", requestCount=");
        m517r.append(j9);
        m517r.append(", lastActiveMs=");
        m517r.append(j10);
        m517r.append(", maxActiveMs=");
        m517r.append(j11);
        m517r.append(", rendererGoneCount=");
        return AbstractC4069E1.m7230p(j12, ")", m517r);
    }
}
