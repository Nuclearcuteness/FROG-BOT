package p193W4;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;

/* renamed from: W4.Y1 */
/* loaded from: classes3.dex */
public final class C5320Y1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f21530q;

    /* renamed from: r */
    public final /* synthetic */ C5379n2 f21531r;

    /* renamed from: s */
    public final /* synthetic */ C5359i2 f21532s;

    /* renamed from: t */
    public final /* synthetic */ C5411w f21533t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5320Y1(Context context, C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21530q = context;
        this.f21531r = c5379n2;
        this.f21532s = c5359i2;
        this.f21533t = c5411w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5320Y1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5320Y1(this.f21530q, this.f21531r, this.f21532s, this.f21533t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12470D c12470d = C5268H.f21283a;
        C5359i2 c5359i2 = this.f21532s;
        C5411w c5411w = this.f21533t;
        return C5268H.m8782e(this.f21530q, this.f21531r, c5359i2, c5411w);
    }
}
