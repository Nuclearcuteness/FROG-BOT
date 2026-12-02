package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p449z7.C12470D;

/* renamed from: k5.D3 */
/* loaded from: classes3.dex */
public final class C9025D3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37766q;

    /* renamed from: r */
    public final /* synthetic */ C9186V3 f37767r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9025D3(C9186V3 c9186v3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37767r = c9186v3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9025D3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9025D3(this.f37767r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37766q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        if (AbstractC10102f.f43269a == null) {
            throw new IllegalStateException("Media engine is not initialized");
        }
        C12470D c12470d = (C12470D) C9115N3.f38264e.getValue();
        this.f37766q = 1;
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9034E3(this.f37767r, c12470d, null), this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}
