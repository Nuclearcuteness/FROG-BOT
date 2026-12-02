package p188W;

import java.util.Iterator;
import p204X6.InterfaceC5668a;

/* renamed from: W.T0 */
/* loaded from: classes3.dex */
public final class C5111T0 implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final C5080D0 f20644m;

    /* renamed from: n */
    public final int f20645n;

    /* renamed from: o */
    public final C5129d f20646o;

    public C5111T0(C5080D0 c5080d0, int i8, AbstractC5097M abstractC5097M, C5129d c5129d) {
        this.f20644m = c5080d0;
        this.f20645n = i8;
        this.f20646o = c5129d;
        abstractC5097M.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C5095L(this.f20644m, this.f20645n, null, this.f20646o);
    }
}
