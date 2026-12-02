package p193W4;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: W4.W1 */
/* loaded from: classes3.dex */
public final class C5314W1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21495q;

    /* renamed from: r */
    public /* synthetic */ Object f21496r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21497s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f21498t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f21499u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f21500v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f21501w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f21502x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f21503y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f21504z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5314W1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21497s = interfaceC5122Z;
        this.f21498t = interfaceC5122Z2;
        this.f21499u = interfaceC5122Z3;
        this.f21500v = interfaceC5122Z4;
        this.f21501w = interfaceC5122Z5;
        this.f21502x = interfaceC5122Z6;
        this.f21503y = interfaceC5122Z7;
        this.f21504z = interfaceC5122Z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5314W1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5314W1 c5314w1 = new C5314W1(this.f21497s, this.f21498t, this.f21499u, this.f21500v, this.f21501w, this.f21502x, this.f21503y, this.f21504z, interfaceC2717d);
        c5314w1.f21496r = obj;
        return c5314w1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21495q;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = null;
        InterfaceC5122Z interfaceC5122Z = this.f21504z;
        InterfaceC5122Z interfaceC5122Z2 = this.f21500v;
        InterfaceC5122Z interfaceC5122Z3 = this.f21498t;
        InterfaceC5122Z interfaceC5122Z4 = this.f21497s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                int i9 = AbstractC5343e2.f21676c;
                interfaceC5122Z4.setValue(null);
                C1157z c1157z = C1157z.f3959m;
                interfaceC5122Z3.setValue(c1157z);
                this.f21499u.setValue(c1157z);
                interfaceC5122Z2.setValue(null);
                C5379n2 c5379n2 = (C5379n2) this.f21501w.getValue();
                if (c5379n2 == null) {
                    return c0900b;
                }
                InterfaceC5122Z interfaceC5122Z5 = this.f21502x;
                C5399s2 c5399s2 = (C5399s2) interfaceC5122Z5.getValue();
                if (c5399s2 == null || c5399s2.f21973a.f21844a != c5379n2.f21844a) {
                    c5399s2 = null;
                }
                if (c5399s2 != null) {
                    C5359i2 c5359i2 = c5399s2.f21974b;
                    interfaceC5122Z3.setValue(AbstractC4759u.m7871M(c5359i2));
                    interfaceC5122Z4.setValue(c5359i2);
                    this.f21503y.setValue(c5399s2.f21975c);
                    interfaceC5122Z5.setValue(null);
                    return c0900b;
                }
                AbstractC5343e2.m8829n(interfaceC5122Z, true);
                C5257D0 c5257d0 = C5257D0.f21180a;
                this.f21495q = 1;
                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5254C0(c5379n2, new C5418y0(2, null), null), this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (List) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            List list = (List) m7903z;
            int i10 = AbstractC5343e2.f21676c;
            interfaceC5122Z3.setValue(list);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!AbstractC5444k.m9023c(((C5359i2) next).f21757c, "web")) {
                    obj2 = next;
                    break;
                }
            }
            interfaceC5122Z4.setValue((C5359i2) obj2);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            String message = m1988a.getMessage();
            int i11 = AbstractC5343e2.f21676c;
            interfaceC5122Z2.setValue(message);
        }
        AbstractC5343e2.m8829n(interfaceC5122Z, false);
        return c0900b;
    }
}
