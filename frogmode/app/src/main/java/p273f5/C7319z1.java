package p273f5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.C0183B;
import p017C.C0404d;
import p041E6.C0900B;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p295i0.C7735n;
import p320k5.C9180U6;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p359p0.C10548x;

/* renamed from: f5.z1 */
/* loaded from: classes3.dex */
public final class C7319z1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f30073m;

    /* renamed from: n */
    public final /* synthetic */ int f30074n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f30075o;

    /* renamed from: p */
    public final /* synthetic */ Object f30076p;

    public /* synthetic */ C7319z1(int i8, Object obj, InterfaceC5122Z interfaceC5122Z, int i9) {
        this.f30073m = i9;
        this.f30074n = i8;
        this.f30076p = obj;
        this.f30075o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str;
        switch (this.f30073m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(-1746271574);
                    int i8 = this.f30074n;
                    boolean m8516e = c5155q.m8516e(i8);
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f30076p;
                    boolean m8520g = m8516e | c5155q.m8520g(interfaceC5040a);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C7313x1(i8, interfaceC5040a, this.f30075o, 1);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4582z.m7606e(null, null, null, "Done", (InterfaceC5040a) m8497O, false, null, null, c5155q, 3072, 231);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    if (AbstractC7049p.m12354c1((String) this.f30075o.getValue())) {
                        int i9 = this.f30074n;
                        str = i9 == 0 ? "Nothing started yet." : i9 == 1 ? "Tap Save on a title to keep it here." : i9 == 3 ? "Your recently opened titles will appear here once you start playing or reading." : "Nothing finished yet.";
                    } else {
                        str = "No matches in this list.";
                    }
                    C3617M m6723a = C3617M.m6723a(AbstractC9820Z7.f41706e, 0L, AbstractC3488b.m6368I(16), null, null, 0L, null, null, 0, 0L, null, 16777213);
                    C9180U6 c9180u6 = (C9180U6) this.f30076p;
                    AbstractC4237E3.m7395b(str, AbstractC6075a.m10197h(AbstractC9778V1.m15964z(AbstractC6079e.m10214e(AbstractC6075a.m10198i(C7735n.f31624m, 16, 6), 1.0f), c9180u6, 12, C10548x.f44720h, c9180u6.f38629j, false, false, 224), 18), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, m6723a, c5155q2, 0, 0, 65528);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
