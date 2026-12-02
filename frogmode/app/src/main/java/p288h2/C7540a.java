package p288h2;

import p003A2.C0039H;
import p172U1.AbstractC4706p0;
import p304j$.util.Objects;

/* renamed from: h2.a */
/* loaded from: classes3.dex */
public final class C7540a {

    /* renamed from: a */
    public final long f31029a;

    /* renamed from: b */
    public final AbstractC4706p0 f31030b;

    /* renamed from: c */
    public final int f31031c;

    /* renamed from: d */
    public final C0039H f31032d;

    /* renamed from: e */
    public final long f31033e;

    /* renamed from: f */
    public final AbstractC4706p0 f31034f;

    /* renamed from: g */
    public final int f31035g;

    /* renamed from: h */
    public final C0039H f31036h;

    /* renamed from: i */
    public final long f31037i;

    /* renamed from: j */
    public final long f31038j;

    public C7540a(long j8, AbstractC4706p0 abstractC4706p0, int i8, C0039H c0039h, long j9, AbstractC4706p0 abstractC4706p02, int i9, C0039H c0039h2, long j10, long j11) {
        this.f31029a = j8;
        this.f31030b = abstractC4706p0;
        this.f31031c = i8;
        this.f31032d = c0039h;
        this.f31033e = j9;
        this.f31034f = abstractC4706p02;
        this.f31035g = i9;
        this.f31036h = c0039h2;
        this.f31037i = j10;
        this.f31038j = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7540a.class == obj.getClass()) {
            C7540a c7540a = (C7540a) obj;
            if (this.f31029a == c7540a.f31029a && this.f31031c == c7540a.f31031c && this.f31033e == c7540a.f31033e && this.f31035g == c7540a.f31035g && this.f31037i == c7540a.f31037i && this.f31038j == c7540a.f31038j && Objects.equals(this.f31030b, c7540a.f31030b) && Objects.equals(this.f31032d, c7540a.f31032d) && Objects.equals(this.f31034f, c7540a.f31034f) && Objects.equals(this.f31036h, c7540a.f31036h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f31029a), this.f31030b, Integer.valueOf(this.f31031c), this.f31032d, Long.valueOf(this.f31033e), this.f31034f, Integer.valueOf(this.f31035g), this.f31036h, Long.valueOf(this.f31037i), Long.valueOf(this.f31038j));
    }
}
