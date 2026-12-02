package p150R4;

import p039E4.C0814Q;
import p039E4.C0844k0;
import p039E4.C0854p0;
import p041E6.C0900B;
import p159S4.C4077H0;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p395t2.AbstractC10980c;

/* renamed from: R4.t3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3956t3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14514m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f14515n;

    /* renamed from: o */
    public final /* synthetic */ int f14516o;

    /* renamed from: p */
    public final /* synthetic */ Object f14517p;

    /* renamed from: q */
    public final /* synthetic */ Object f14518q;

    public /* synthetic */ C3956t3(int i8, C0854p0 c0854p0, Integer num, boolean z8) {
        this.f14516o = i8;
        this.f14517p = c0854p0;
        this.f14518q = num;
        this.f14515n = z8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f14514m) {
            case 0:
                C0814Q c0814q = C0814Q.f2940a;
                C0854p0 c0854p0 = (C0854p0) this.f14517p;
                c0814q.m1878i(new C0844k0(this.f14516o, c0854p0.f3046b, c0854p0.f3047c, c0854p0.f3048d, c0854p0.f3049e, (Integer) this.f14518q), !this.f14515n);
                break;
            default:
                if (this.f14515n) {
                    AbstractC10980c.m17936r((C5130d0) this.f14518q, 1);
                } else {
                    ((C4077H0) this.f14517p).m7248l(this.f14516o, true);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3956t3(boolean z8, C4077H0 c4077h0, int i8, C5130d0 c5130d0) {
        this.f14515n = z8;
        this.f14517p = c4077h0;
        this.f14516o = i8;
        this.f14518q = c5130d0;
    }
}
