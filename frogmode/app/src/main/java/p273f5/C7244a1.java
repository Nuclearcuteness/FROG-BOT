package p273f5;

import java.util.List;
import p031D4.C0612a;
import p031D4.C0624m;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;

/* renamed from: f5.a1 */
/* loaded from: classes3.dex */
public final class C7244a1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29450q;

    /* renamed from: r */
    public final /* synthetic */ String f29451r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f29452s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f29453t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29454u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7244a1(String str, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29451r = str;
        this.f29452s = c5136g0;
        this.f29453t = c5136g02;
        this.f29454u = c5136g03;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7244a1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7244a1(this.f29451r, this.f29452s, this.f29453t, this.f29454u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m1480d;
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29450q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0624m c0624m = C0624m.f2214a;
            this.f29450q = 1;
            m1480d = c0624m.m1480d(this.f29451r, this);
            if (m1480d == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m1480d = ((C0914m) obj).f3271m;
        }
        if (!(m1480d instanceof C0913l)) {
            C2880c2 c2880c2 = C2880c2.f10210a;
            C2880c2.m5159d0(C2880c2.f10183U2, true, C2880c2.f10325u0);
            String str2 = ((C0612a) m1480d).f2176c;
            if (AbstractC7049p.m12354c1(str2) || str2.equals("Connected")) {
                str2 = null;
            }
            if (str2 == null || (str = "Discord connected as ".concat(str2)) == null) {
                str = "Discord connected";
            }
            List list = AbstractC7277l1.f29576a;
            this.f29452s.setValue(str);
        }
        Throwable m1988a = C0914m.m1988a(m1480d);
        if (m1988a != null) {
            String message = m1988a.getMessage();
            if (message == null) {
                message = "Discord sign-in failed.";
            }
            List list2 = AbstractC7277l1.f29576a;
            this.f29453t.setValue(message);
        }
        List list3 = AbstractC7277l1.f29576a;
        this.f29454u.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
