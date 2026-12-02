package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p222a.AbstractC5852a;
import p239b5.AbstractC6358I;
import p295i0.InterfaceC7738q;

/* renamed from: R4.d2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3875d2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14116m;

    /* renamed from: n */
    public final /* synthetic */ String f14117n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f14118o;

    public /* synthetic */ C3875d2(int i8, int i9, InterfaceC7738q interfaceC7738q, String str) {
        this.f14116m = i9;
        this.f14117n = str;
        this.f14118o = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14116m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3780G1.m7033m(this.f14117n, this.f14118o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 1:
                AbstractC5852a.m9674m(this.f14117n, this.f14118o, c5155q, AbstractC5157r.m8587h0(7));
                break;
            default:
                AbstractC6358I.m10966c(this.f14117n, this.f14118o, c5155q, AbstractC5157r.m8587h0(49));
                break;
        }
        return C0900B.f3255a;
    }
}
