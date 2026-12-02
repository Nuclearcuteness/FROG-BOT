package p066H4;

import java.net.Socket;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: H4.o */
/* loaded from: classes3.dex */
public final class C1462o extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f5104q;

    /* renamed from: r */
    public final /* synthetic */ C1466s f5105r;

    /* renamed from: s */
    public final /* synthetic */ Socket f5106s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462o(C1466s c1466s, InterfaceC2717d interfaceC2717d, Socket socket) {
        super(2, interfaceC2717d);
        this.f5105r = c1466s;
        this.f5106s = socket;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1462o) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1462o(this.f5105r, interfaceC2717d, this.f5106s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5104q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        Socket socket = this.f5106s;
        AbstractC5444k.m9025e(socket);
        this.f5104q = 1;
        C1466s c1466s = this.f5105r;
        c1466s.getClass();
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C1460m(c1466s, null, socket), this);
        if (m13216H != enumC2975a) {
            m13216H = c0900b;
        }
        return m13216H == enumC2975a ? enumC2975a : c0900b;
    }
}
