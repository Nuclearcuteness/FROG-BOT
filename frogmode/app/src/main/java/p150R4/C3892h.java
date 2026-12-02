package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C3892h implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14205m = 1;

    /* renamed from: n */
    public final /* synthetic */ int f14206n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f14207o;

    public /* synthetic */ C3892h(int i8, InterfaceC7738q interfaceC7738q, int i9) {
        this.f14206n = i8;
        this.f14207o = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14205m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3902j.m7092d(AbstractC5157r.m8587h0(1), this.f14206n, c5155q, this.f14207o);
                break;
            default:
                AbstractC3902j.m7095g(this.f14206n, AbstractC5157r.m8587h0(1), c5155q, this.f14207o);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3892h(InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14207o = interfaceC7738q;
        this.f14206n = i9;
    }
}
