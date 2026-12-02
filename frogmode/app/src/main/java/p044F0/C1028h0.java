package p044F0;

/* renamed from: F0.h0 */
/* loaded from: classes.dex */
public final class C1028h0 {

    /* renamed from: a */
    public final InterfaceC1034k0 f3674a;

    /* renamed from: b */
    public C0993F f3675b;

    /* renamed from: c */
    public final C1026g0 f3676c = new C1026g0(this, 2);

    /* renamed from: d */
    public final C1026g0 f3677d = new C1026g0(this, 0);

    /* renamed from: e */
    public final C1026g0 f3678e = new C1026g0(this, 1);

    public C1028h0(InterfaceC1034k0 interfaceC1034k0) {
        this.f3674a = interfaceC1034k0;
    }

    /* renamed from: a */
    public final C0993F m2130a() {
        C0993F c0993f = this.f3675b;
        if (c0993f != null) {
            return c0993f;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
