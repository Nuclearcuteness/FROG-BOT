package p395t2;

import p225a2.C5889m;

/* renamed from: t2.A */
/* loaded from: classes3.dex */
public final class C10975A implements Comparable {

    /* renamed from: m */
    public final long f46614m;

    /* renamed from: n */
    public final C5889m f46615n;

    public C10975A(long j8, C5889m c5889m) {
        this.f46614m = j8;
        this.f46615n = c5889m;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f46614m, ((C10975A) obj).f46614m);
    }
}
