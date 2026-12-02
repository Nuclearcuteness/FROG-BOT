package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p449z7.C12468B;

/* renamed from: K4.d0 */
/* loaded from: classes3.dex */
public final class C2392d0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C2531n f8668q;

    /* renamed from: r */
    public final /* synthetic */ C2434g0 f8669r;

    /* renamed from: s */
    public final /* synthetic */ String f8670s;

    /* renamed from: t */
    public final /* synthetic */ String f8671t;

    /* renamed from: u */
    public final /* synthetic */ int f8672u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2392d0(C2531n c2531n, C2434g0 c2434g0, String str, String str2, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8668q = c2531n;
        this.f8669r = c2434g0;
        this.f8670s = str;
        this.f8671t = str2;
        this.f8672u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2392d0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2392d0(this.f8668q, this.f8669r, this.f8670s, this.f8671t, this.f8672u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        C2531n c2531n = this.f8668q;
        c3057n0.m5415e("AllAnime CAPTCHA retry start provider=".concat(c2531n.f9131b));
        C12468B c12468b = C2434g0.f8805j;
        String str = this.f8671t;
        int i8 = this.f8672u;
        C2434g0 c2434g0 = this.f8669r;
        C2323Y m4632f = c2434g0.m4632f(this.f8670s, str, i8, c2531n);
        c2434g0.f8811d.m4819b();
        c3057n0.m5415e("AllAnime CAPTCHA retry succeeded");
        return m4632f;
    }
}
