package p291h5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;

/* renamed from: h5.f */
/* loaded from: classes3.dex */
public final class C7601f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31376q;

    /* renamed from: r */
    public /* synthetic */ Object f31377r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f31378s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7601f(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31378s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7601f) mo4m((InterfaceC2717d) obj2, (EnumC7597b) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7601f c7601f = new C7601f(this.f31378s, interfaceC2717d);
        c7601f.f31377r = obj;
        return c7601f;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31376q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            EnumC7597b enumC7597b = (EnumC7597b) this.f31377r;
            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f31378s.getValue();
            this.f31376q = 1;
            if (interfaceC5044e.mo3i(enumC7597b, this) == enumC2975a) {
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
