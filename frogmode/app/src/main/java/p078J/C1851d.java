package p078J;

import androidx.compose.p231ui.draw.AbstractC6092a;
import p041E6.C0900B;
import p112N.AbstractC3126X;
import p112N.C3125W;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: J.d */
/* loaded from: classes3.dex */
public final class C1851d extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: o */
    public static final C1851d f6612o = new C1851d(3, 0);

    /* renamed from: p */
    public static final C1851d f6613p = new C1851d(3, 1);

    /* renamed from: n */
    public final /* synthetic */ int f6614n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1851d(int i8, int i9) {
        super(i8);
        this.f6614n = i9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f6614n) {
            case 0:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q.m8506Y(-2126899193);
                long j8 = ((C3125W) c5155q.m8530l(AbstractC3126X.f11199a)).f11197a;
                C7735n c7735n = C7735n.f31624m;
                boolean m8518f = c5155q.m8518f(j8);
                Object m8497O = c5155q.m8497O();
                if (m8518f || m8497O == C5145l.f20694a) {
                    m8497O = new C1849c(0, j8);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC7738q mo483j = interfaceC7738q.mo483j(AbstractC6092a.m10253b(c7735n, (InterfaceC5042c) m8497O));
                c5155q.m8536q(false);
                return mo483j;
            default:
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= c5155q2.m8524i(interfaceC5044e) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    interfaceC5044e.mo3i(c5155q2, Integer.valueOf(intValue & 14));
                }
                return C0900B.f3255a;
        }
    }
}
