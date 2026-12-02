package p271f3;

/* renamed from: f3.g */
/* loaded from: classes3.dex */
public final class C7163g implements Comparable {

    /* renamed from: m */
    public final long f28831m;

    /* renamed from: n */
    public final byte[] f28832n;

    public C7163g(long j8, byte[] bArr) {
        this.f28831m = j8;
        this.f28832n = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f28831m, ((C7163g) obj).f28831m);
    }
}
