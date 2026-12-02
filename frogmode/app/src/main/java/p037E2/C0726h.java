package p037E2;

/* renamed from: E2.h */
/* loaded from: classes3.dex */
public final class C0726h {

    /* renamed from: a */
    public final int f2548a;

    /* renamed from: b */
    public final int f2549b;

    /* renamed from: c */
    public final int f2550c;

    /* renamed from: d */
    public final int f2551d;

    public C0726h(int i8, int i9, int i10, int i11) {
        this.f2548a = i8;
        this.f2549b = i9;
        this.f2550c = i10;
        this.f2551d = i11;
    }

    /* renamed from: a */
    public final boolean m1589a(int i8) {
        if (i8 == 1) {
            if (this.f2548a - this.f2549b <= 1) {
                return false;
            }
        } else if (this.f2550c - this.f2551d <= 1) {
            return false;
        }
        return true;
    }
}
