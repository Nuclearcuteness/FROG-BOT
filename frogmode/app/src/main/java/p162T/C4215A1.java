package p162T;

import p041E6.C0900B;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3223k;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6566e;
import p359p0.C10516Y;

/* renamed from: T.A1 */
/* loaded from: classes3.dex */
public final class C4215A1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f15798n;

    /* renamed from: o */
    public final /* synthetic */ boolean f15799o;

    /* renamed from: p */
    public final /* synthetic */ Object f15800p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4215A1(boolean z8, Object obj, int i8) {
        super(1);
        this.f15798n = i8;
        this.f15799o = z8;
        this.f15800p = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f15800p;
        boolean z8 = this.f15799o;
        switch (this.f15798n) {
            case 0:
                ((C10516Y) obj).m16921a(z8 ? 1.0f : ((Number) ((InterfaceC5040a) obj2).mo15a()).floatValue());
                break;
            default:
                C3223k c3223k = (C3223k) obj;
                if (!z8) {
                    AbstractC3234v.m5632c(c3223k);
                }
                C4281N2 c4281n2 = new C4281N2((C4312V2) obj2, 1);
                InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
                c3223k.m5610h(AbstractC3222j.f11602g, new C3213a(null, c4281n2));
                break;
        }
        return c0900b;
    }
}
