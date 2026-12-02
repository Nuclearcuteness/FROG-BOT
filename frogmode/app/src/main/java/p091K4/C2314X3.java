package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: K4.X3 */
/* loaded from: classes3.dex */
public final class C2314X3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8370q;

    /* renamed from: r */
    public /* synthetic */ int f8371r;

    /* renamed from: s */
    public final /* synthetic */ C2382c4 f8372s;

    /* renamed from: t */
    public final /* synthetic */ int f8373t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2314X3(C2382c4 c2382c4, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8372s = c2382c4;
        this.f8373t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2314X3) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2314X3 c2314x3 = new C2314X3(this.f8372s, this.f8373t, interfaceC2717d);
        c2314x3.f8371r = ((Number) obj).intValue();
        return c2314x3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8370q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        int i9 = this.f8371r;
        this.f8370q = 1;
        Object m13210B = AbstractC7635F.m13210B(AbstractC7655P.f31476b, new C2301W3(this.f8372s, this.f8373t, "dub", i9), this);
        return m13210B == enumC2975a ? enumC2975a : m13210B;
    }
}
