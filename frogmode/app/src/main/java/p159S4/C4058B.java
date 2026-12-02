package p159S4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p329l5.AbstractC9761T2;

/* renamed from: S4.B */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4058B implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14851m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f14852n;

    /* renamed from: o */
    public final /* synthetic */ int f14853o;

    /* renamed from: p */
    public final /* synthetic */ int f14854p;

    /* renamed from: q */
    public final /* synthetic */ Object f14855q;

    public /* synthetic */ C4058B(int i8, int i9, String str, boolean z8) {
        this.f14855q = str;
        this.f14852n = z8;
        this.f14853o = i8;
        this.f14854p = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14851m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f14852n;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f14855q;
                AbstractC4167m0.m7353j(this.f14853o, this.f14854p, z8, interfaceC5040a, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14853o | 1);
                AbstractC9761T2.m15915d((String) this.f14855q, this.f14852n, (C5155q) obj, m8587h02, this.f14854p);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4058B(int i8, int i9, boolean z8, InterfaceC5040a interfaceC5040a, int i10) {
        this.f14853o = i8;
        this.f14854p = i9;
        this.f14852n = z8;
        this.f14855q = interfaceC5040a;
    }
}
