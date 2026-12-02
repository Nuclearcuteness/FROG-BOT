package p211Y4;

import com.anilili.data.model.AppNotification;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: Y4.l */
/* loaded from: classes3.dex */
public final class C5769l implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f22854m;

    /* renamed from: n */
    public final /* synthetic */ AppNotification f22855n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f22856o;

    public /* synthetic */ C5769l(AppNotification appNotification, InterfaceC5042c interfaceC5042c, int i8) {
        this.f22854m = i8;
        this.f22855n = appNotification;
        this.f22856o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f22854m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(-1633490746);
                    final AppNotification appNotification = this.f22855n;
                    boolean m8520g = c5155q.m8520g(appNotification);
                    final InterfaceC5042c interfaceC5042c = this.f22856o;
                    boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5042c);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g2 || m8497O == C5145l.f20694a) {
                        final int i8 = 0;
                        m8497O = new InterfaceC5040a() { // from class: Y4.k
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i8) {
                                    case 0:
                                        Integer mediaId = appNotification.getMediaId();
                                        if (mediaId != null) {
                                            interfaceC5042c.mo350c(mediaId);
                                        }
                                        break;
                                    default:
                                        Integer mediaId2 = appNotification.getMediaId();
                                        if (mediaId2 != null) {
                                            interfaceC5042c.mo350c(mediaId2);
                                        }
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC5773p.m9554b(appNotification, (InterfaceC5040a) m8497O, false, c5155q, 0, 4);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(-1633490746);
                    final AppNotification appNotification2 = this.f22855n;
                    boolean m8520g3 = c5155q2.m8520g(appNotification2);
                    final InterfaceC5042c interfaceC5042c2 = this.f22856o;
                    boolean m8520g4 = m8520g3 | c5155q2.m8520g(interfaceC5042c2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g4 || m8497O2 == C5145l.f20694a) {
                        final int i9 = 1;
                        m8497O2 = new InterfaceC5040a() { // from class: Y4.k
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i9) {
                                    case 0:
                                        Integer mediaId = appNotification2.getMediaId();
                                        if (mediaId != null) {
                                            interfaceC5042c2.mo350c(mediaId);
                                        }
                                        break;
                                    default:
                                        Integer mediaId2 = appNotification2.getMediaId();
                                        if (mediaId2 != null) {
                                            interfaceC5042c2.mo350c(mediaId2);
                                        }
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC5773p.m9554b(appNotification2, (InterfaceC5040a) m8497O2, true, c5155q2, 384, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
