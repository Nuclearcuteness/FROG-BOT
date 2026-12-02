package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p359p0.C10516Y;
import p407v.C11335G;

/* renamed from: R4.S1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3827S1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13901m;

    /* renamed from: n */
    public final /* synthetic */ C11335G f13902n;

    public /* synthetic */ C3827S1(C11335G c11335g, int i8) {
        this.f13901m = i8;
        this.f13902n = c11335g;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C10516Y c10516y = (C10516Y) obj;
        switch (this.f13901m) {
            case 0:
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                C11335G c11335g = this.f13902n;
                c10516y.m16921a((((Number) c11335g.f48090p.getValue()).floatValue() * 0.26f) + 0.74f);
                c10516y.m16930l(((1.0f - ((Number) c11335g.f48090p.getValue()).floatValue()) * 0.045f) + 1.0f);
                c10516y.m16931m(c10516y.f44645n);
                break;
            case 1:
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16929k(((Number) this.f13902n.f48090p.getValue()).floatValue());
                break;
            default:
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16929k(((Number) this.f13902n.f48090p.getValue()).floatValue());
                break;
        }
        return C0900B.f3255a;
    }
}
