package p257d5;

import androidx.lifecycle.AbstractC6195S;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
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
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: d5.F */
/* loaded from: classes3.dex */
public final class C6860F extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C9528m0 f27449q;

    /* renamed from: r */
    public int f27450r;

    /* renamed from: s */
    public final /* synthetic */ boolean f27451s;

    /* renamed from: t */
    public final /* synthetic */ C6862H f27452t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6860F(boolean z8, C6862H c6862h, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27451s = z8;
        this.f27452t = c6862h;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6860F) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6860F(this.f27451s, this.f27452t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9528m0 c9528m0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f27450r;
        boolean z8 = this.f27451s;
        C6862H c6862h = this.f27452t;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (z8 && (c6862h.f27459c.getValue() instanceof C3531v)) {
                        Boolean bool = Boolean.TRUE;
                        C9528m0 c9528m02 = c6862h.f27461e;
                        c9528m02.getClass();
                        c9528m02.m15773k(null, bool);
                    } else {
                        C9528m0 c9528m03 = c6862h.f27459c;
                        C3530u c3530u = C3530u.f12819a;
                        c9528m03.getClass();
                        c9528m03.m15773k(null, c3530u);
                    }
                    C9528m0 c9528m04 = c6862h.f27459c;
                    C12221l1 c12221l1 = c6862h.f27458b;
                    LocalDate m12182e = c6862h.m12182e();
                    AbstractC5444k.m9027g(m12182e, "<get-selectedDate>(...)");
                    this.f27449q = c9528m04;
                    this.f27450r = 1;
                    Object m19414R = c12221l1.m19414R(m12182e, z8, this);
                    if (m19414R == enumC2975a) {
                        return enumC2975a;
                    }
                    c9528m0 = c9528m04;
                    obj = m19414R;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9528m0 = this.f27449q;
                    AbstractC4759u.m7881Y(obj);
                }
                C3531v c3531v = new C3531v(obj);
                c9528m0.getClass();
                c9528m0.m15773k(null, c3531v);
            } catch (Exception e3) {
                if (e3 instanceof CancellationException) {
                    throw e3;
                }
                C9528m0 c9528m05 = c6862h.f27459c;
                C3529t c3529t = new C3529t(AbstractC3656a.m6793R(e3, EnumC3170a.f11436w, new Object[0], AbstractC1125G.m2225d0(new C0911j("date", c6862h.m12182e().toString()))));
                c9528m05.getClass();
                c9528m05.m15773k(null, c3529t);
                Boolean bool2 = Boolean.FALSE;
                C9528m0 c9528m06 = c6862h.f27461e;
                c9528m06.getClass();
                c9528m06.m15773k(null, bool2);
            }
            LocalDate m12182e2 = c6862h.m12182e();
            AbstractC5444k.m9027g(m12182e2, "<get-selectedDate>(...)");
            if (m12182e2.equals(LocalDate.now(ZoneId.systemDefault()))) {
                C7636F0 c7636f0 = c6862h.f27471o;
                if (c7636f0 != null) {
                    c7636f0.mo13203c(null);
                }
                c6862h.f27471o = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c6862h), null, null, new C6859E(c6862h, m12182e2, z8, null), 3);
            }
            return C0900B.f3255a;
        } finally {
            C9528m0 c9528m07 = c6862h.f27461e;
            Boolean bool3 = Boolean.FALSE;
            c9528m07.getClass();
            c9528m07.m15773k(null, bool3);
        }
    }
}
