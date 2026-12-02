package p361p2;

import p172U1.C4701n;

/* renamed from: p2.j */
/* loaded from: classes3.dex */
public abstract class AbstractC10569j implements Comparable {

    /* renamed from: m */
    public final String f44809m;

    /* renamed from: n */
    public final C10568i f44810n;

    /* renamed from: o */
    public final long f44811o;

    /* renamed from: p */
    public final int f44812p;

    /* renamed from: q */
    public final long f44813q;

    /* renamed from: r */
    public final C4701n f44814r;

    /* renamed from: s */
    public final String f44815s;

    /* renamed from: t */
    public final String f44816t;

    /* renamed from: u */
    public final long f44817u;

    /* renamed from: v */
    public final long f44818v;

    /* renamed from: w */
    public final boolean f44819w;

    public AbstractC10569j(String str, C10568i c10568i, long j8, int i8, long j9, C4701n c4701n, String str2, String str3, long j10, long j11, boolean z8) {
        this.f44809m = str;
        this.f44810n = c10568i;
        this.f44811o = j8;
        this.f44812p = i8;
        this.f44813q = j9;
        this.f44814r = c4701n;
        this.f44815s = str2;
        this.f44816t = str3;
        this.f44817u = j10;
        this.f44818v = j11;
        this.f44819w = z8;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l8 = (Long) obj;
        long longValue = l8.longValue();
        long j8 = this.f44813q;
        if (j8 > longValue) {
            return 1;
        }
        return j8 < l8.longValue() ? -1 : 0;
    }
}
