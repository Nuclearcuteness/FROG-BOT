package p184V4;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4067E;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;

/* renamed from: V4.D1 */
/* loaded from: classes3.dex */
public final class C4910D1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19673q;

    /* renamed from: r */
    public final /* synthetic */ C0396I f19674r;

    /* renamed from: s */
    public final /* synthetic */ List f19675s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f19676t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4910D1(C0396I c0396i, List list, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19674r = c0396i;
        this.f19675s = list;
        this.f19676t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4910D1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4910D1(this.f19674r, this.f19675s, this.f19676t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19673q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(AbstractC5157r.m8581e0(new C4067E(this.f19674r, 3)));
            C1862i0 c1862i0 = new C1862i0(this.f19675s, 6, this.f19676t);
            this.f19673q = 1;
            if (m15754h.mo5838b(c1862i0, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
