package p329l5;

import com.anilili.data.model.StreamItem;
import p008B.C0253r0;
import p017C.C0404d;
import p041E6.C0900B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p273f5.C7267i0;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9153R6;
import p320k5.C9162S6;
import p320k5.C9181U7;
import p442z0.AbstractC12295c;

/* renamed from: l5.l0 */
/* loaded from: classes3.dex */
public final class C9925l0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f42388m = 1;

    /* renamed from: n */
    public final /* synthetic */ C9132P2 f42389n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f42390o;

    /* renamed from: p */
    public final /* synthetic */ StreamItem f42391p;

    public C9925l0(C9132P2 c9132p2, C9181U7 c9181u7, StreamItem streamItem) {
        this.f42389n = c9132p2;
        this.f42390o = c9181u7;
        this.f42391p = streamItem;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f42388m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C9132P2 c9132p2 = this.f42389n;
                    C9153R6 c9153r6 = C9162S6.Companion;
                    StreamItem streamItem = this.f42391p;
                    c9153r6.getClass();
                    AbstractC6463r.m11191k(this.f42390o, c9132p2, 1, c9132p2.f38352c, AbstractC4759u.m7871M(C9153R6.m15288c(streamItem)), 0L, null, c5155q, 384, 96);
                }
                break;
            default:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q, "pane");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c5155q2.m8520g(interfaceC7738q) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    float f8 = 16;
                    C0253r0 c0253r0 = new C0253r0(f8, f8, f8, f8);
                    c5155q2.m8506Y(-1746271574);
                    C9132P2 c9132p22 = this.f42389n;
                    boolean m8520g = c5155q2.m8520g(c9132p22);
                    C9181U7 c9181u7 = this.f42390o;
                    boolean m8520g2 = m8520g | c5155q2.m8520g(c9181u7);
                    StreamItem streamItem2 = this.f42391p;
                    boolean m8524i = m8520g2 | c5155q2.m8524i(streamItem2);
                    Object m8497O = c5155q2.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        m8497O = new C7267i0(c9132p22, c9181u7, streamItem2, 18);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19526c(interfaceC7738q, null, c0253r0, null, null, null, false, (InterfaceC5042c) m8497O, c5155q2, (intValue2 & 14) | 384, 250);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C9925l0(C9181U7 c9181u7, C9132P2 c9132p2, StreamItem streamItem) {
        this.f42390o = c9181u7;
        this.f42389n = c9132p2;
        this.f42391p = streamItem;
    }
}
