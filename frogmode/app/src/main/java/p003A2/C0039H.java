package p003A2;

/* renamed from: A2.H */
/* loaded from: classes3.dex */
public final class C0039H {

    /* renamed from: a */
    public final Object f77a;

    /* renamed from: b */
    public final int f78b;

    /* renamed from: c */
    public final int f79c;

    /* renamed from: d */
    public final long f80d;

    /* renamed from: e */
    public final int f81e;

    public C0039H(Object obj) {
        this(-1L, obj);
    }

    /* renamed from: a */
    public final C0039H m84a(Object obj) {
        if (this.f77a.equals(obj)) {
            return this;
        }
        return new C0039H(obj, this.f78b, this.f79c, this.f80d, this.f81e);
    }

    /* renamed from: b */
    public final boolean m85b() {
        return this.f78b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0039H)) {
            return false;
        }
        C0039H c0039h = (C0039H) obj;
        return this.f77a.equals(c0039h.f77a) && this.f78b == c0039h.f78b && this.f79c == c0039h.f79c && this.f80d == c0039h.f80d && this.f81e == c0039h.f81e;
    }

    public final int hashCode() {
        return ((((((((this.f77a.hashCode() + 527) * 31) + this.f78b) * 31) + this.f79c) * 31) + ((int) this.f80d)) * 31) + this.f81e;
    }

    public C0039H(long j8, Object obj) {
        this(obj, -1, -1, j8, -1);
    }

    public C0039H(Object obj, long j8, int i8) {
        this(obj, -1, -1, j8, i8);
    }

    public C0039H(Object obj, int i8, int i9, long j8, int i10) {
        this.f77a = obj;
        this.f78b = i8;
        this.f79c = i9;
        this.f80d = j8;
        this.f81e = i10;
    }
}
