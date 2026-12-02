package p100L4;

import java.util.ArrayList;
import java.util.Iterator;
import p019C1.C0433c;
import p019C1.C0436f;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p266e7.AbstractC7055v;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11869z;

/* renamed from: L4.b0 */
/* loaded from: classes3.dex */
public final class C2874b0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10063q;

    /* renamed from: r */
    public final /* synthetic */ C11869z f10064r;

    /* renamed from: s */
    public final /* synthetic */ C5455v f10065s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2874b0(C11869z c11869z, C5455v c5455v, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10064r = c11869z;
        this.f10065s = c5455v;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2874b0 c2874b0 = (C2874b0) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2874b0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2874b0 c2874b0 = new C2874b0(this.f10064r, this.f10065s, interfaceC2717d);
        c2874b0.f10063q = obj;
        return c2874b0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5455v c5455v;
        C11869z c11869z;
        String mo19035a;
        Integer m19051h;
        Boolean m19047d;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c = (C0433c) this.f10063q;
        ArrayList arrayList = C2880c2.f10293n4;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            C0436f c0436f = (C0436f) obj2;
            c0433c.getClass();
            AbstractC5444k.m9028h(c0436f, "key");
            c0433c.m1032b();
            c0433c.m1034d(c0436f);
        }
        Iterator it = C2880c2.f10269j4.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            c5455v = this.f10065s;
            c11869z = this.f10064r;
            if (!hasNext) {
                break;
            }
            C0436f c0436f2 = (C0436f) it.next();
            C2880c2 c2880c2 = C2880c2.f10210a;
            AbstractC11841E m5157c = C2880c2.m5157c(c0436f2.f1541a, c11869z);
            if (m5157c != null && (m19047d = AbstractC11858o.m19047d(m5157c)) != null) {
                c0433c.getClass();
                c0433c.m1036f(c0436f2, m19047d);
                c5455v.f22111m++;
            }
        }
        for (C0436f c0436f3 : C2880c2.f10275k4) {
            C2880c2 c2880c22 = C2880c2.f10210a;
            AbstractC11841E m5157c2 = C2880c2.m5157c(c0436f3.f1541a, c11869z);
            if (m5157c2 != null && (m19051h = AbstractC11858o.m19051h(m5157c2)) != null) {
                Integer num = new Integer(m19051h.intValue());
                c0433c.getClass();
                c0433c.m1036f(c0436f3, num);
                c5455v.f22111m++;
            }
        }
        for (C0436f c0436f4 : C2880c2.f10281l4) {
            C2880c2 c2880c23 = C2880c2.f10210a;
            AbstractC11841E m5157c3 = C2880c2.m5157c(c0436f4.f1541a, c11869z);
            if (m5157c3 != null) {
                C11557A c11557a = AbstractC11858o.f50173a;
                Float m12382x0 = AbstractC7055v.m12382x0(m5157c3.mo19035a());
                if (m12382x0 != null) {
                    Float f8 = new Float(m12382x0.floatValue());
                    c0433c.getClass();
                    c0433c.m1036f(c0436f4, f8);
                    c5455v.f22111m++;
                }
            }
        }
        for (C0436f c0436f5 : C2880c2.f10287m4) {
            C2880c2 c2880c24 = C2880c2.f10210a;
            AbstractC11841E m5157c4 = C2880c2.m5157c(c0436f5.f1541a, c11869z);
            if (m5157c4 != null) {
                if (!m5157c4.mo19036h()) {
                    m5157c4 = null;
                }
                if (m5157c4 != null && (mo19035a = m5157c4.mo19035a()) != null) {
                    c0433c.getClass();
                    c0433c.m1036f(c0436f5, mo19035a);
                    c5455v.f22111m++;
                }
            }
        }
        return C0900B.f3255a;
    }
}
