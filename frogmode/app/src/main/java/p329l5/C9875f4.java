package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5268H;
import p193W4.C5359i2;
import p193W4.C5411w;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9256c8;
import p449z7.C12470D;

/* renamed from: l5.f4 */
/* loaded from: classes3.dex */
public final class C9875f4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f42063q;

    /* renamed from: r */
    public final /* synthetic */ C9132P2 f42064r;

    /* renamed from: s */
    public final /* synthetic */ C5359i2 f42065s;

    /* renamed from: t */
    public final /* synthetic */ C5411w f42066t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9875f4(Context context, C9132P2 c9132p2, C5359i2 c5359i2, C5411w c5411w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42063q = context;
        this.f42064r = c9132p2;
        this.f42065s = c5359i2;
        this.f42066t = c5411w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9875f4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9875f4(this.f42063q, this.f42064r, this.f42065s, this.f42066t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12470D c12470d = C5268H.f21283a;
        C9256c8 c9256c8 = C9256c8.f39014a;
        return C5268H.m8782e(this.f42063q, C9256c8.m15400j(this.f42064r), this.f42065s, this.f42066t);
    }
}
