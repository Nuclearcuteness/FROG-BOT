package p300i5;

import android.webkit.WebView;
import p041E6.C0900B;
import p041E6.C0907f;
import p078J.C1879r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3305N2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.C5136g0;
import p195W6.C5457x;
import p293h7.InterfaceC7631D;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: i5.x0 */
/* loaded from: classes3.dex */
public final class C8271x0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35644q;

    /* renamed from: r */
    public final /* synthetic */ C5457x f35645r;

    /* renamed from: s */
    public final /* synthetic */ WebView f35646s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f35647t;

    /* renamed from: u */
    public final /* synthetic */ C5128c0 f35648u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8271x0(C5457x c5457x, WebView webView, C5136g0 c5136g0, C5128c0 c5128c0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35645r = c5457x;
        this.f35646s = webView;
        this.f35647t = c5136g0;
        this.f35648u = c5128c0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C8271x0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8271x0(this.f35645r, this.f35646s, this.f35647t, this.f35648u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35644q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            throw new C0907f();
        }
        AbstractC4759u.m7881Y(obj);
        C9497U c9497u = AbstractC3305N2.f11888g;
        C1879r c1879r = new C1879r(this.f35645r, this.f35646s, this.f35647t, this.f35648u, 2);
        this.f35644q = 1;
        ((C9528m0) c9497u.f40064m).mo5838b(c1879r, this);
        return enumC2975a;
    }
}
