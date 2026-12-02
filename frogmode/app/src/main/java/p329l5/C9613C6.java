package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9037E6;
import p320k5.C9028D6;
import p320k5.C9181U7;
import p320k5.C9462y6;
import p423w7.C11862s;

/* renamed from: l5.C6 */
/* loaded from: classes3.dex */
public final class C9613C6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40516q;

    /* renamed from: r */
    public final /* synthetic */ Context f40517r;

    /* renamed from: s */
    public final /* synthetic */ C9462y6 f40518s;

    /* renamed from: t */
    public final /* synthetic */ C9181U7 f40519t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9613C6(Context context, C9462y6 c9462y6, C9181U7 c9181u7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40517r = context;
        this.f40518s = c9462y6;
        this.f40519t = c9181u7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9613C6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9613C6(this.f40517r, this.f40518s, this.f40519t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40516q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11862s c11862s = AbstractC9037E6.f37813a;
            this.f40516q = 1;
            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9028D6(null, this.f40517r, this.f40518s), this);
            if (m13216H != enumC2975a) {
                m13216H = c0900b;
            }
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f40519t.m15305b();
        return c0900b;
    }
}
