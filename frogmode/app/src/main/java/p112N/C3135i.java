package p112N;

import androidx.compose.p231ui.draw.AbstractC6092a;
import p041E6.C0900B;
import p162T.C4231D2;
import p162T.C4266K2;
import p162T.C4312V2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: N.i */
/* loaded from: classes3.dex */
public final class C3135i extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ int f11234n = 1;

    /* renamed from: o */
    public final /* synthetic */ boolean f11235o;

    /* renamed from: p */
    public final /* synthetic */ Object f11236p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3135i(C4231D2 c4231d2, boolean z8) {
        super(3);
        this.f11235o = z8;
        this.f11236p = c4231d2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f11234n) {
            case 0:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q.m8506Y(-196777734);
                long j8 = ((C3125W) c5155q.m8530l(AbstractC3126X.f11199a)).f11197a;
                boolean m8518f = c5155q.m8518f(j8);
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f11236p;
                boolean m8520g = m8518f | c5155q.m8520g(interfaceC5040a);
                boolean z8 = this.f11235o;
                boolean m8522h = m8520g | c5155q.m8522h(z8);
                Object m8497O = c5155q.m8497O();
                if (m8522h || m8497O == C5145l.f20694a) {
                    m8497O = new C3134h(j8, interfaceC5040a, z8);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC7738q m10253b = AbstractC6092a.m10253b(interfaceC7738q, (InterfaceC5042c) m8497O);
                c5155q.m8536q(false);
                return m10253b;
            default:
                int intValue = ((Number) obj3).intValue();
                boolean z9 = this.f11235o;
                C4231D2 c4231d2 = (C4231D2) this.f11236p;
                C4266K2.f16088a.m7411b((C4312V2) obj, null, z9, c4231d2, null, null, 0.0f, 0.0f, (C5155q) obj2, (intValue & 14) | 100663296);
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3135i(InterfaceC5040a interfaceC5040a, boolean z8) {
        super(3);
        this.f11236p = interfaceC5040a;
        this.f11235o = z8;
    }
}
