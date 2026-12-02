package p170U;

import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: U.q */
/* loaded from: classes3.dex */
public final class C4630q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17944q;

    /* renamed from: r */
    public /* synthetic */ Object f17945r;

    /* renamed from: s */
    public final /* synthetic */ C4620g f17946s;

    /* renamed from: t */
    public final /* synthetic */ C4632s f17947t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4630q(C4620g c4620g, C4632s c4632s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17946s = c4620g;
        this.f17947t = c4632s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4630q) mo4m((InterfaceC2717d) obj2, (C0911j) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4630q c4630q = new C4630q(this.f17946s, this.f17947t, interfaceC2717d);
        c4630q.f17945r = obj;
        return c4630q;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17944q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0911j c0911j = (C0911j) this.f17945r;
            C4590B c4590b = (C4590B) c0911j.f3268m;
            C4631r c4631r = this.f17947t.f17962n;
            this.f17944q = 1;
            if (this.f17946s.mo358l(c4631r, c4590b, c0911j.f3269n, this) == enumC2975a) {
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
