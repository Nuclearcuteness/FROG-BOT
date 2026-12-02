package p329l5;

import com.google.android.gms.internal.cast.AbstractC6569A;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p320k5.C9402s0;

/* renamed from: l5.r2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9981r2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42695m;

    /* renamed from: n */
    public final /* synthetic */ C9402s0 f42696n;

    public /* synthetic */ C9981r2(int i8, int i9, C9402s0 c9402s0) {
        this.f42695m = i9;
        this.f42696n = c9402s0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f42695m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC9761T2.m15926o(this.f42696n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 1:
                AbstractC6577C.m11724l(this.f42696n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 2:
                AbstractC6569A.m11669t(this.f42696n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC6569A.m11663n(this.f42696n, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
