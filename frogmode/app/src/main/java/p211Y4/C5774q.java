package p211Y4;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.C1119A;
import p082J4.AbstractC1918l;
import p091K4.C2134K0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: Y4.q */
/* loaded from: classes3.dex */
public final class C5774q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22872q;

    /* renamed from: r */
    public final /* synthetic */ C5775r f22873r;

    /* renamed from: s */
    public final /* synthetic */ boolean f22874s;

    /* renamed from: t */
    public final /* synthetic */ boolean f22875t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5774q(C5775r c5775r, boolean z8, boolean z9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22873r = c5775r;
        this.f22874s = z8;
        this.f22875t = z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5774q) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5774q(this.f22873r, this.f22874s, this.f22875t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22872q;
        boolean z8 = this.f22874s;
        C5775r c5775r = this.f22873r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                if (!(c5775r.f22877c.getValue() instanceof C3531v)) {
                    C3530u c3530u = C3530u.f12819a;
                    C9528m0 c9528m0 = c5775r.f22877c;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c3530u);
                }
                C12221l1 c12221l1 = c5775r.f22876b;
                this.f22872q = 1;
                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2134K0(c12221l1.f51588a, z8, null), this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            C0911j c0911j = (C0911j) obj;
            List list = (List) c0911j.f3268m;
            int intValue = ((Number) c0911j.f3269n).intValue();
            C9528m0 c9528m02 = c5775r.f22877c;
            C9528m0 c9528m03 = c5775r.f22879e;
            C3531v c3531v = new C3531v(list);
            c9528m02.getClass();
            c9528m02.m15773k(null, c3531v);
            if (z8) {
                intValue = 0;
            }
            Integer num = new Integer(intValue);
            c9528m03.getClass();
            c9528m03.m15773k(null, num);
            if (this.f22875t) {
                Integer num2 = new Integer(0);
                c9528m03.getClass();
                c9528m03.m15773k(null, num2);
            }
            C9528m0 c9528m04 = AbstractC1918l.f6936a;
            int intValue2 = ((Number) c9528m03.getValue()).intValue();
            if (intValue2 < 0) {
                intValue2 = 0;
            }
            Integer valueOf = Integer.valueOf(intValue2);
            C9528m0 c9528m05 = AbstractC1918l.f6936a;
            c9528m05.getClass();
            c9528m05.m15773k(null, valueOf);
        } catch (Exception e3) {
            if (e3 instanceof CancellationException) {
                throw e3;
            }
            C9528m0 c9528m06 = c5775r.f22877c;
            C3529t c3529t = new C3529t(AbstractC3656a.m6793R(e3, EnumC3170a.f11438x, new Object[0], C1119A.f3913m));
            c9528m06.getClass();
            c9528m06.m15773k(null, c3529t);
        }
        return C0900B.f3255a;
    }
}
