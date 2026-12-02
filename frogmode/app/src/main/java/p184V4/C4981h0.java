package p184V4;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p342n0.C10257p;

/* renamed from: V4.h0 */
/* loaded from: classes3.dex */
public final class C4981h0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f20070m;

    /* renamed from: n */
    public final /* synthetic */ List f20071n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f20072o;

    /* renamed from: p */
    public final /* synthetic */ float f20073p;

    /* renamed from: q */
    public final /* synthetic */ C10257p f20074q;

    public C4981h0(boolean z8, List list, InterfaceC5042c interfaceC5042c, float f8, C10257p c10257p) {
        this.f20070m = z8;
        this.f20071n = list;
        this.f20072o = interfaceC5042c;
        this.f20073p = f8;
        this.f20074q = c10257p;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC5040a interfaceC5040a;
        C0404d c0404d = (C0404d) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c0404d, "$this$item");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c0404d) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-404448136);
            if (this.f20070m) {
                c5155q.m8506Y(-1633490746);
                boolean z8 = (intValue & 14) == 4;
                Object m8497O = c5155q.m8497O();
                if (z8 || m8497O == C5145l.f20694a) {
                    m8497O = new C4978g0(c0404d, this.f20074q, 0);
                    c5155q.m8525i0(m8497O);
                }
                interfaceC5040a = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
            } else {
                interfaceC5040a = null;
            }
            InterfaceC5040a interfaceC5040a2 = interfaceC5040a;
            c5155q.m8536q(false);
            AbstractC4912E0.m8170g(this.f20071n, this.f20072o, interfaceC5040a2, this.f20073p, false, null, c5155q, 0, 48);
        }
        return C0900B.f3255a;
    }
}
