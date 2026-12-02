package p162T;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0200J0;
import p008B.AbstractC0240l;
import p008B.C0222c;
import p008B.C0224d;
import p008B.C0241l0;
import p041E6.C0900B;
import p137Q0.C3617M;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;

/* renamed from: T.o */
/* loaded from: classes.dex */
public final class C4399o extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C0241l0 f16946n;

    /* renamed from: o */
    public final /* synthetic */ float f16947o;

    /* renamed from: p */
    public final /* synthetic */ C4262J3 f16948p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f16949q;

    /* renamed from: r */
    public final /* synthetic */ C3617M f16950r;

    /* renamed from: s */
    public final /* synthetic */ C6928a f16951s;

    /* renamed from: t */
    public final /* synthetic */ C6928a f16952t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4399o(C0241l0 c0241l0, float f8, C4262J3 c4262j3, C6928a c6928a, C3617M c3617m, C6928a c6928a2, C6928a c6928a3) {
        super(2);
        this.f16946n = c0241l0;
        this.f16947o = f8;
        this.f16948p = c4262j3;
        this.f16949q = c6928a;
        this.f16950r = c3617m;
        this.f16951s = c6928a2;
        this.f16952t = c6928a3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC10102f.m16048O(AbstractC0200J0.m493a(C7735n.f31624m, this.f16946n)), 0.0f, this.f16947o, 1);
            boolean m8520g = c5155q.m8520g(null);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C4394n();
                c5155q.m8525i0(m8497O);
            }
            C4394n c4394n = (C4394n) m8497O;
            C4262J3 c4262j3 = this.f16948p;
            C0224d c0224d = AbstractC0240l.f810e;
            C0222c c0222c = AbstractC0240l.f806a;
            C6928a c6928a = this.f16952t;
            AbstractC4434v.m7514c(m10218i, c4394n, c4262j3.f16055c, c4262j3.f16056d, c4262j3.f16057e, this.f16949q, this.f16950r, c0224d, c0222c, this.f16951s, c6928a, c5155q, 113246208, 3126);
        }
        return C0900B.f3255a;
    }
}
