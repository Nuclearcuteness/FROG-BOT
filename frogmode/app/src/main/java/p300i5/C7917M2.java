package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p261e0.C6928a;
import p295i0.C7735n;

/* renamed from: i5.M2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7917M2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f32859m;

    /* renamed from: n */
    public final /* synthetic */ float f32860n;

    /* renamed from: o */
    public final /* synthetic */ int f32861o;

    /* renamed from: p */
    public final /* synthetic */ Object f32862p;

    public /* synthetic */ C7917M2(float f8, C6928a c6928a, int i8, int i9) {
        this.f32859m = 0;
        this.f32860n = f8;
        this.f32862p = c6928a;
        this.f32861o = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        Integer num = (Integer) obj2;
        switch (this.f32859m) {
            case 0:
                num.getClass();
                int m8587h0 = AbstractC5157r.m8587h0(49);
                AbstractC7998V2.m13684f(this.f32860n, (C6928a) this.f32862p, c5155q, m8587h0, this.f32861o);
                break;
            case 1:
                num.getClass();
                AbstractC7998V2.m13681c(this.f32860n, (C7735n) this.f32862p, c5155q, AbstractC5157r.m8587h0(this.f32861o | 1));
                break;
            default:
                num.intValue();
                AbstractC7937O3.m13565o(this.f32860n, (InterfaceC5042c) this.f32862p, c5155q, AbstractC5157r.m8587h0(this.f32861o | 1));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7917M2(float f8, Object obj, int i8, int i9) {
        this.f32859m = i9;
        this.f32860n = f8;
        this.f32862p = obj;
        this.f32861o = i8;
    }
}
