package p248c5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3952t;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p432y.AbstractC12018j1;

/* renamed from: c5.F */
/* loaded from: classes3.dex */
public final class C6523F extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26340q;

    /* renamed from: r */
    public /* synthetic */ Object f26341r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f26342s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6523F(InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26342s = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6523F) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6523F c6523f = new C6523F(this.f26342s, interfaceC2717d);
        c6523f.f26341r = obj;
        return c6523f;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f26340q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f26341r;
            C3952t c3952t = new C3952t(4, this.f26342s);
            this.f26340q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c3952t, this, 7) == enumC2975a) {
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
