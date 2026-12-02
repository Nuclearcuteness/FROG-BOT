package p141Q4;

import java.util.List;
import p041E6.C0900B;
import p159S4.AbstractC4167m0;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p261e0.C6928a;

/* renamed from: Q4.P */
/* loaded from: classes.dex */
public final /* synthetic */ class C3675P implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13354m;

    /* renamed from: n */
    public final /* synthetic */ Object f13355n;

    public /* synthetic */ C3675P(Object obj, int i8, int i9) {
        this.f13354m = i9;
        this.f13355n = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f13354m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3676Q.m6837a((C6928a) this.f13355n, c5155q, AbstractC5157r.m8587h0(7));
                break;
            default:
                AbstractC4167m0.m7354k((List) this.f13355n, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
