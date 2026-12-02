package p320k5;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5257D0;
import p193W4.C5359i2;
import p193W4.C5405u0;
import p193W4.C5411w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: k5.D4 */
/* loaded from: classes3.dex */
public final class C9026D4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37768q;

    /* renamed from: r */
    public final /* synthetic */ Context f37769r;

    /* renamed from: s */
    public final /* synthetic */ C5359i2 f37770s;

    /* renamed from: t */
    public final /* synthetic */ List f37771t;

    /* renamed from: u */
    public final /* synthetic */ C5411w f37772u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9026D4(Context context, C5359i2 c5359i2, List list, C5411w c5411w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37769r = context;
        this.f37770s = c5359i2;
        this.f37771t = list;
        this.f37772u = c5411w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9026D4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9026D4(this.f37769r, this.f37770s, this.f37771t, this.f37772u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37768q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C5257D0 c5257d0 = C5257D0.f21180a;
        C5411w c5411w = this.f37772u;
        String str = c5411w != null ? c5411w.f22018b : null;
        this.f37768q = 1;
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5405u0(this.f37771t, str, this.f37770s, 0, this.f37769r, null), this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}
