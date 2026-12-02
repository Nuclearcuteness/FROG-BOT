package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.g4 */
/* loaded from: classes3.dex */
public final class C8105g4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34337q;

    /* renamed from: r */
    public final /* synthetic */ C3679c f34338r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f34339s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f34340t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8105g4(C3679c c3679c, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34338r = c3679c;
        this.f34339s = c5136g0;
        this.f34340t = c5136g02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8105g4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8105g4(this.f34338r, this.f34339s, this.f34340t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34337q;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f34339s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f34338r.m6847i() && AbstractC8276x5.m13848t(c5136g0) && AbstractC8276x5.m13843o(this.f34340t)) {
                this.f34337q = 1;
                if (AbstractC7635F.m13231l(4000L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        c5136g0.setValue(Boolean.FALSE);
        return c0900b;
    }
}
