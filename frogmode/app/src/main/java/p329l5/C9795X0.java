package p329l5;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.ArrayList;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0911j;
import p125O4.C3384g0;
import p125O4.C3389h0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p248c5.AbstractC6537b;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p408v0.C11428g;

/* renamed from: l5.X0 */
/* loaded from: classes3.dex */
public final class C9795X0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f41560n;

    /* renamed from: o */
    public final /* synthetic */ ArrayList f41561o;

    /* renamed from: p */
    public final /* synthetic */ C9181U7 f41562p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9795X0(int i8, ArrayList arrayList, C9181U7 c9181u7) {
        super(4);
        this.f41560n = i8;
        this.f41561o = arrayList;
        this.f41562p = c9181u7;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        int i9;
        C0900B c0900b = C0900B.f3255a;
        ArrayList arrayList = this.f41561o;
        switch (this.f41560n) {
            case 0:
                Object obj5 = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = (c5155q.m8520g(obj5) ? 4 : 2) | intValue2;
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) != 146 || !c5155q.m8487E()) {
                    C9132P2 c9132p2 = (C9132P2) arrayList.get(intValue);
                    c5155q.m8506Y(188845572);
                    C11428g m11640S = AbstractC6569A.m11640S(c9132p2);
                    String str = c9132p2.f38352c;
                    c5155q.m8506Y(-1633490746);
                    C9181U7 c9181u7 = this.f41562p;
                    boolean m8520g = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p2);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C9714O(c9181u7, c9132p2, 3);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15952n(str, m11640S, (InterfaceC5040a) m8497O, null, false, false, c5155q, 24576, 40);
                    c5155q.m8536q(false);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C0404d c0404d = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i9 = (c5155q2.m8520g(c0404d) ? 4 : 2) | intValue4;
                } else {
                    i9 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i9 & 147) != 146 || !c5155q2.m8487E()) {
                    C0911j c0911j = (C0911j) arrayList.get(intValue3);
                    c5155q2.m8506Y(392440398);
                    C3389h0 c3389h0 = (C3389h0) c0911j.f3269n;
                    C9936m2 c9936m2 = new C9936m2("Preparing", null);
                    C3384g0 c3384g0 = C3389h0.Companion;
                    AbstractC6537b.m11500e(this.f41562p, c3389h0, c9936m2, null, null, null, c5155q2, 3136, 48);
                    c5155q2.m8536q(false);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
