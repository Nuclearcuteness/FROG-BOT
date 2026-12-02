package p329l5;

import p041E6.C0900B;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4138c1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p210Y3.C5755l;
import p264e5.C6971Q;
import p293h7.InterfaceC7631D;

/* renamed from: l5.y */
/* loaded from: classes3.dex */
public final class C10041y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43093q;

    /* renamed from: r */
    public final /* synthetic */ C0966e f43094r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f43095s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f43096t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10041y(C0966e c0966e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43094r = c0966e;
        this.f43095s = interfaceC5122Z;
        this.f43096t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10041y) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10041y(this.f43094r, this.f43095s, this.f43096t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43093q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5755l m8581e0 = AbstractC5157r.m8581e0(new C6971Q(this.f43094r, 25, this.f43095s));
            C4138c1 c4138c1 = new C4138c1(2, this.f43096t);
            this.f43093q = 1;
            if (m8581e0.mo5838b(c4138c1, this) == enumC2975a) {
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
