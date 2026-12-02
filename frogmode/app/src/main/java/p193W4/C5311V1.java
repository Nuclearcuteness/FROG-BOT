package p193W4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: W4.V1 */
/* loaded from: classes3.dex */
public final class C5311V1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f21489q;

    /* renamed from: r */
    public int f21490r;

    /* renamed from: s */
    public final /* synthetic */ C5274J f21491s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f21492t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f21493u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f21494v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5311V1(C5274J c5274j, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21491s = c5274j;
        this.f21492t = interfaceC5122Z;
        this.f21493u = interfaceC5122Z2;
        this.f21494v = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5311V1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5311V1(this.f21491s, this.f21492t, this.f21493u, this.f21494v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21490r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z2 = this.f21493u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i9 = AbstractC5343e2.f21676c;
            if (((EnumC5375m2) this.f21492t.getValue()) != EnumC5375m2.f21816r) {
                return c0900b;
            }
            interfaceC5122Z2.setValue(Boolean.TRUE);
            C5274J c5274j = this.f21491s;
            List m8797k = c5274j.m8797k();
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m8797k, 10));
            Iterator it = m8797k.iterator();
            while (it.hasNext()) {
                arrayList.add(new Integer(((C5379n2) it.next()).f21844a));
            }
            Set m2337w1 = AbstractC1147p.m2337w1(arrayList);
            List m8792f = c5274j.m8792f();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : m8792f) {
                if (m2337w1.contains(new Integer(((C5399s2) obj2).f21973a.f21844a))) {
                    arrayList2.add(obj2);
                }
            }
            C5308U1 c5308u1 = new C5308U1(AbstractC1147p.m2326l1(arrayList2, 8), null);
            InterfaceC5122Z interfaceC5122Z3 = this.f21494v;
            this.f21489q = interfaceC5122Z3;
            this.f21490r = 1;
            Object m13230k = AbstractC7635F.m13230k(c5308u1, this);
            if (m13230k == enumC2975a) {
                return enumC2975a;
            }
            interfaceC5122Z = interfaceC5122Z3;
            obj = m13230k;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5122Z = this.f21489q;
            AbstractC4759u.m7881Y(obj);
        }
        int i10 = AbstractC5343e2.f21676c;
        interfaceC5122Z.setValue((List) obj);
        interfaceC5122Z2.setValue(Boolean.FALSE);
        return c0900b;
    }
}
