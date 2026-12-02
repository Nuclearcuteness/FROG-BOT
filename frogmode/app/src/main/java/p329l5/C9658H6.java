package p329l5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C9216Y6;
import p320k5.C9235a7;

/* renamed from: l5.H6 */
/* loaded from: classes3.dex */
public final class C9658H6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f40761q;

    /* renamed from: r */
    public int f40762r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40763s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9658H6(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40763s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9658H6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9658H6(this.f40763s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40762r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9235a7 c9235a7 = C9235a7.f38924a;
            InterfaceC5122Z interfaceC5122Z2 = this.f40763s;
            this.f40761q = interfaceC5122Z2;
            this.f40762r = 1;
            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9216Y6(2, null), this);
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
            interfaceC5122Z = interfaceC5122Z2;
            obj = m13216H;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5122Z = this.f40761q;
            AbstractC4759u.m7881Y(obj);
        }
        interfaceC5122Z.setValue((List) obj);
        return C0900B.f3255a;
    }
}
