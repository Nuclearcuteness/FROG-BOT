package p437y4;

import p041E6.C0900B;
import p091K4.C2519m1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: y4.L */
/* loaded from: classes3.dex */
public final class C12148L extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51245q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51246r;

    /* renamed from: s */
    public final /* synthetic */ int f51247s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12148L(C12221l1 c12221l1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51246r = c12221l1;
        this.f51247s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12148L) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12148L(this.f51246r, this.f51247s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51245q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2519m1 c2519m1 = this.f51246r.f51598k;
        this.f51245q = 1;
        Object m4748d = c2519m1.m4748d(this.f51247s, this);
        return m4748d == enumC2975a ? enumC2975a : m4748d;
    }
}
