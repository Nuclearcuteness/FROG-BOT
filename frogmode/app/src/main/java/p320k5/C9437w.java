package p320k5;

import java.io.Serializable;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.w */
/* loaded from: classes3.dex */
public final class C9437w extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39844q;

    /* renamed from: r */
    public final /* synthetic */ int f39845r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9437w(int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39845r = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9437w) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9437w(this.f39845r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39844q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9278f0 c9278f0 = C9278f0.f39110a;
        this.f39844q = 1;
        Serializable m15415I = C9278f0.m15415I(this.f39845r, 2, this);
        return m15415I == enumC2975a ? enumC2975a : m15415I;
    }
}
