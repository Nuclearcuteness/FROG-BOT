package p039E4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p414v7.AbstractC11572P;

/* renamed from: E4.p0 */
/* loaded from: classes.dex */
public final class C0854p0 {
    public static final C0852o0 Companion = new C0852o0();

    /* renamed from: a */
    public final int f3045a;

    /* renamed from: b */
    public final String f3046b;

    /* renamed from: c */
    public final String f3047c;

    /* renamed from: d */
    public final String f3048d;

    /* renamed from: e */
    public final Integer f3049e;

    /* renamed from: f */
    public final long f3050f;

    public /* synthetic */ C0854p0(int i8, int i9, String str, String str2, String str3, Integer num, long j8) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C0850n0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3045a = i9;
        this.f3046b = str;
        this.f3047c = str2;
        if ((i8 & 8) == 0) {
            this.f3048d = null;
        } else {
            this.f3048d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f3049e = null;
        } else {
            this.f3049e = num;
        }
        if ((i8 & 32) == 0) {
            this.f3050f = 0L;
        } else {
            this.f3050f = j8;
        }
    }

    /* renamed from: a */
    public static C0854p0 m1919a(C0854p0 c0854p0, long j8) {
        int i8 = c0854p0.f3045a;
        String str = c0854p0.f3046b;
        String str2 = c0854p0.f3047c;
        String str3 = c0854p0.f3048d;
        Integer num = c0854p0.f3049e;
        c0854p0.getClass();
        AbstractC5444k.m9028h(str, "title");
        return new C0854p0(i8, str, str2, str3, num, j8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0854p0)) {
            return false;
        }
        C0854p0 c0854p0 = (C0854p0) obj;
        return this.f3045a == c0854p0.f3045a && AbstractC5444k.m9023c(this.f3046b, c0854p0.f3046b) && AbstractC5444k.m9023c(this.f3047c, c0854p0.f3047c) && AbstractC5444k.m9023c(this.f3048d, c0854p0.f3048d) && AbstractC5444k.m9023c(this.f3049e, c0854p0.f3049e) && this.f3050f == c0854p0.f3050f;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f3045a * 31, 31, this.f3046b);
        String str = this.f3047c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3048d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f3049e;
        return AbstractC7166j.m12518l(this.f3050f) + ((hashCode2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchlistEntry(anilistId=");
        sb.append(this.f3045a);
        sb.append(", title=");
        sb.append(this.f3046b);
        sb.append(", cover=");
        sb.append(this.f3047c);
        sb.append(", format=");
        sb.append(this.f3048d);
        sb.append(", averageScore=");
        sb.append(this.f3049e);
        sb.append(", addedAt=");
        return AbstractC4069E1.m7230p(this.f3050f, ")", sb);
    }

    public /* synthetic */ C0854p0(int i8, int i9, Integer num, String str, String str2, String str3) {
        this(i8, str, str2, (i9 & 8) != 0 ? null : str3, (i9 & 16) != 0 ? null : num, 0L);
    }

    public C0854p0(int i8, String str, String str2, String str3, Integer num, long j8) {
        AbstractC5444k.m9028h(str, "title");
        this.f3045a = i8;
        this.f3046b = str;
        this.f3047c = str2;
        this.f3048d = str3;
        this.f3049e = num;
        this.f3050f = j8;
    }
}
