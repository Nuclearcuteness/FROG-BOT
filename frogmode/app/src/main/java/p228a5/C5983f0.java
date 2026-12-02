package p228a5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p300i5.AbstractC7937O3;
import p408v0.C11428g;

/* renamed from: a5.f0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5983f0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23744m;

    /* renamed from: n */
    public final /* synthetic */ C11428g f23745n;

    public /* synthetic */ C5983f0(C11428g c11428g, int i8, int i9) {
        this.f23744m = i9;
        this.f23745n = c11428g;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f23744m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC5927D0.m9813c(this.f23745n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC7937O3.m13560j(this.f23745n, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
