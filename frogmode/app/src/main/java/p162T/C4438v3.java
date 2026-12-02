package p162T;

import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1022e0;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC1030i0;
import p050F6.C1119A;
import p061H.C1341a;
import p121O0.AbstractC3225m;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.C5171y;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p244c1.C6450e;
import p261e0.C6928a;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p415w.C11633D0;

/* renamed from: T.v3 */
/* loaded from: classes3.dex */
public final class C4438v3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f17139n = 0;

    /* renamed from: o */
    public final /* synthetic */ float f17140o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f17141p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f17142q;

    /* renamed from: r */
    public final /* synthetic */ C6928a f17143r;

    /* renamed from: s */
    public final /* synthetic */ int f17144s;

    /* renamed from: t */
    public final /* synthetic */ Object f17145t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4438v3(float f8, C6928a c6928a, C6928a c6928a2, C4412q2 c4412q2, int i8, C6928a c6928a3) {
        super(2);
        this.f17140o = f8;
        this.f17141p = c6928a;
        this.f17142q = c6928a2;
        this.f17145t = c4412q2;
        this.f17144s = i8;
        this.f17143r = c6928a3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17139n) {
            case 0:
                InterfaceC1030i0 interfaceC1030i0 = (InterfaceC1030i0) obj;
                long j8 = ((C6446a) obj2).f25979a;
                int mo611N = interfaceC1030i0.mo611N(AbstractC4448x3.f17183a);
                int mo611N2 = interfaceC1030i0.mo611N(this.f17140o);
                List mo2131j0 = interfaceC1030i0.mo2131j0(EnumC4453y3.f17200m, this.f17141p);
                Integer num = 0;
                int size = mo2131j0.size();
                for (int i8 = 0; i8 < size; i8++) {
                    num = Integer.valueOf(Math.max(num.intValue(), ((InterfaceC0996I) mo2131j0.get(i8)).mo2101e(Integer.MAX_VALUE)));
                }
                int intValue = num.intValue();
                long m11054a = C6446a.m11054a(j8, mo611N, 0, intValue, intValue, 2);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int size2 = mo2131j0.size();
                int i9 = 0;
                while (i9 < size2) {
                    InterfaceC0996I interfaceC0996I = (InterfaceC0996I) mo2131j0.get(i9);
                    AbstractC1007U mo2100d = interfaceC0996I.mo2100d(m11054a);
                    float mo622i0 = interfaceC1030i0.mo622i0(Math.min(interfaceC0996I.mo2098U(mo2100d.f3639n), mo2100d.f3638m)) - (AbstractC4403o3.f16975b * 2);
                    arrayList.add(mo2100d);
                    arrayList2.add(new C6450e(mo622i0));
                    i9++;
                    mo2131j0 = mo2131j0;
                }
                Integer valueOf = Integer.valueOf(mo611N2 * 2);
                int size3 = arrayList.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    valueOf = Integer.valueOf(valueOf.intValue() + ((AbstractC1007U) arrayList.get(i10)).f3638m);
                }
                int intValue2 = valueOf.intValue();
                return interfaceC1030i0.mo1534l0(intValue2, intValue, C1119A.f3913m, new C4433u3(mo611N2, arrayList, interfaceC1030i0, this.f17142q, (C4412q2) this.f17145t, this.f17144s, arrayList2, j8, intValue2, intValue, this.f17143r));
            default:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    Object m8497O = c5155q.m8497O();
                    Object obj3 = C5145l.f20694a;
                    if (m8497O == obj3) {
                        m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                    }
                    C10207e c10207e = ((C5171y) m8497O).f20858m;
                    C11633D0 c11633d0 = (C11633D0) this.f17145t;
                    boolean m8520g = c5155q.m8520g(c11633d0) | c5155q.m8520g(c10207e);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g || m8497O2 == obj3) {
                        m8497O2 = new C4412q2(c11633d0, c10207e);
                        c5155q.m8525i0(m8497O2);
                    }
                    C4412q2 c4412q2 = (C4412q2) m8497O2;
                    InterfaceC7738q m16048O = AbstractC10102f.m16048O(AbstractC3225m.m5612a(AbstractC8970b.m15002C(AbstractC6079e.m10229t(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), C7723b.f31602p), c11633d0), false, C1341a.f4625n));
                    boolean m8514d = c5155q.m8514d(this.f17140o);
                    C6928a c6928a = this.f17141p;
                    boolean m8520g2 = m8514d | c5155q.m8520g(c6928a);
                    C6928a c6928a2 = this.f17142q;
                    boolean m8520g3 = m8520g2 | c5155q.m8520g(c6928a2) | c5155q.m8520g(this.f17143r) | c5155q.m8524i(c4412q2) | c5155q.m8516e(this.f17144s);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8520g3 || m8497O3 == obj3) {
                        Object c4438v3 = new C4438v3(this.f17140o, c6928a, c6928a2, c4412q2, this.f17144s, this.f17143r);
                        c5155q.m8525i0(c4438v3);
                        m8497O3 = c4438v3;
                    }
                    AbstractC1022e0.m2125c(m16048O, (InterfaceC5044e) m8497O3, c5155q, 0, 0);
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4438v3(C11633D0 c11633d0, float f8, C6928a c6928a, C6928a c6928a2, C6928a c6928a3, int i8) {
        super(2);
        this.f17145t = c11633d0;
        this.f17140o = f8;
        this.f17141p = c6928a;
        this.f17142q = c6928a2;
        this.f17143r = c6928a3;
        this.f17144s = i8;
    }
}
