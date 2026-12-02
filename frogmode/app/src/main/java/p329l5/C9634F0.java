package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0404d;
import p041E6.C0900B;
import p159S4.C4189t1;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9181U7;
import p442z0.AbstractC12295c;

/* renamed from: l5.F0 */
/* loaded from: classes3.dex */
public final class C9634F0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40643m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f40644n;

    /* renamed from: o */
    public final /* synthetic */ boolean f40645o;

    /* renamed from: p */
    public final /* synthetic */ List f40646p;

    public C9634F0(List list, C9181U7 c9181u7, boolean z8) {
        this.f40643m = 0;
        this.f40646p = list;
        this.f40644n = c9181u7;
        this.f40645o = z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40643m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C0253r0 m10190a = AbstractC6075a.m10190a(2, 16);
                    C0230g m577h = AbstractC0240l.m577h(8);
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 4, 0.0f, 10, 5);
                    c5155q.m8506Y(-1746271574);
                    List list = this.f40646p;
                    boolean m8524i = c5155q.m8524i(list);
                    C9181U7 c9181u7 = this.f40644n;
                    boolean m8520g = m8524i | c5155q.m8520g(c9181u7);
                    boolean z8 = this.f40645o;
                    boolean m8522h = m8520g | c5155q.m8522h(z8);
                    Object m8497O = c5155q.m8497O();
                    if (m8522h || m8497O == C5145l.f20694a) {
                        m8497O = new C4189t1(list, z8, c9181u7, 5);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC12295c.m19527d(m10201l, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24966, 234);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC9802X7.m16001n(this.f40644n, this.f40645o, this.f40646p, null, c5155q2, 3072);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC9802X7.m16001n(this.f40644n, this.f40645o, this.f40646p, "Creators", c5155q3, 3072);
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC9802X7.m16001n(this.f40644n, this.f40645o, this.f40646p, null, c5155q4, 3072);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C9634F0(C9181U7 c9181u7, boolean z8, List list, int i8) {
        this.f40643m = i8;
        this.f40644n = c9181u7;
        this.f40645o = z8;
        this.f40646p = list;
    }
}
