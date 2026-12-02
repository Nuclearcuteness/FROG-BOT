package p193W4;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4233E;
import p162T.AbstractC4362g2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p244c1.C6457l;
import p264e5.AbstractC6990f;
import p295i0.C7735n;
import p329l5.AbstractC9854d2;
import p350o0.C10333c;

/* renamed from: W4.L */
/* loaded from: classes3.dex */
public final class C5280L implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f21325m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f21326n;

    public /* synthetic */ C5280L(int i8, InterfaceC5040a interfaceC5040a) {
        this.f21325m = i8;
        this.f21326n = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f21325m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4362g2.m7470e(this.f21326n, null, false, null, null, null, AbstractC5384p.f21896a, c5155q, 805306368, 510);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                    AbstractC4362g2.m7466a(this.f21326n, AbstractC3692p.m6856a(AbstractC6079e.m10216g(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 50), m6858c, AbstractC1523g.m3265a(), 0.0f, c5155q2, 6, 4), false, AbstractC1523g.m3266b(10), m6858c.m6860b(AbstractC4233E.m7386a(c5155q2)), null, null, null, AbstractC6990f.f28155q, c5155q2, 805306368, 484);
                }
                break;
            case 2:
                long j8 = ((C10333c) obj).f44133a;
                long j9 = ((C6457l) obj2).f25998a;
                this.f21326n.mo15a();
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4362g2.m7470e(this.f21326n, null, false, null, null, null, AbstractC9854d2.f41949d, c5155q3, 805306368, 510);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
