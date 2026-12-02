package p291h5;

import p015B6.C0374l;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;

/* renamed from: h5.l */
/* loaded from: classes3.dex */
public final class C7607l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31391q;

    /* renamed from: r */
    public final /* synthetic */ EnumC7597b f31392r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7607l(EnumC7597b enumC7597b, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31392r = enumC7597b;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7607l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7607l(this.f31392r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31391q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C5755l m8581e0 = AbstractC5157r.m8581e0(new C0374l(18, this.f31392r));
        C7606k c7606k = new C7606k(2, null);
        this.f31391q = 1;
        Object m15757k = AbstractC9502Z.m15757k(m8581e0, c7606k, this);
        return m15757k == enumC2975a ? enumC2975a : m15757k;
    }
}
