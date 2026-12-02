package p193W4;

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
import p293h7.InterfaceC7631D;

/* renamed from: W4.X1 */
/* loaded from: classes3.dex */
public final class C5317X1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21505q;

    /* renamed from: r */
    public /* synthetic */ Object f21506r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21507s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f21508t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f21509u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f21510v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5317X1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21507s = interfaceC5122Z;
        this.f21508t = interfaceC5122Z2;
        this.f21509u = interfaceC5122Z3;
        this.f21510v = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5317X1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5317X1 c5317x1 = new C5317X1(this.f21507s, this.f21508t, this.f21509u, this.f21510v, interfaceC2717d);
        c5317x1.f21506r = obj;
        return c5317x1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21505q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f21510v;
        InterfaceC5122Z interfaceC5122Z2 = this.f21508t;
        InterfaceC5122Z interfaceC5122Z3 = this.f21507s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C1157z c1157z = C1157z.f3959m;
                int i9 = AbstractC5343e2.f21676c;
                interfaceC5122Z3.setValue(c1157z);
                interfaceC5122Z2.setValue(null);
                C5359i2 c5359i2 = (C5359i2) this.f21509u.getValue();
                if (c5359i2 == null || AbstractC5444k.m9023c(c5359i2.f21757c, "web")) {
                    return c0900b;
                }
                AbstractC5343e2.m8829n(interfaceC5122Z, true);
                C5257D0 c5257d0 = C5257D0.f21180a;
                this.f21505q = 1;
                obj = C5257D0.m8762j(c5359i2, this);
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
            int i10 = AbstractC5343e2.f21676c;
            interfaceC5122Z3.setValue((List) m7903z);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            String message = m1988a.getMessage();
            if (message == null) {
                message = "Chapters unavailable";
            }
            int i11 = AbstractC5343e2.f21676c;
            interfaceC5122Z2.setValue(message);
        }
        AbstractC5343e2.m8829n(interfaceC5122Z, false);
        return c0900b;
    }
}
