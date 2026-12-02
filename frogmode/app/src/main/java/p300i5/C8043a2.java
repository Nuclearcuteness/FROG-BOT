package p300i5;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p359p0.AbstractC10513V;
import p359p0.C10516Y;

/* renamed from: i5.a2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8043a2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f33832m;

    /* renamed from: n */
    public final /* synthetic */ float f33833n;

    public /* synthetic */ C8043a2(int i8, float f8) {
        this.f33832m = i8;
        this.f33833n = f8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f33832m) {
            case 0:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                float f8 = this.f33833n;
                if (f8 >= 0.999f) {
                    AbstractC3234v.m5640k(c3223k, "Watched");
                } else if (f8 > 0.01f) {
                    AbstractC3234v.m5640k(c3223k, ((int) (f8 * 100)) + " percent watched");
                }
                break;
            default:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$placeWithLayer");
                float f9 = this.f33833n;
                c10516y.m16930l(f9);
                c10516y.m16931m(f9);
                c10516y.m16935r(AbstractC10513V.m16900j(0.0f, 0.0f));
                break;
        }
        return C0900B.f3255a;
    }
}
