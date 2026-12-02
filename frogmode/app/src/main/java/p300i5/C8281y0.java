package p300i5;

import android.webkit.WebView;
import java.util.Set;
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
import p188W.InterfaceC5122Z;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p322k7.C9496T;

/* renamed from: i5.y0 */
/* loaded from: classes3.dex */
public final class C8281y0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35710q;

    /* renamed from: r */
    public /* synthetic */ Object f35711r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f35712s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f35713t;

    /* renamed from: u */
    public final /* synthetic */ C5128c0 f35714u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35715v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f35716w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8281y0(InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35712s = interfaceC5122Z;
        this.f35713t = c5136g0;
        this.f35714u = c5128c0;
        this.f35715v = interfaceC5122Z2;
        this.f35716w = c5136g02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8281y0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f35715v;
        C8281y0 c8281y0 = new C8281y0(this.f35712s, this.f35713t, this.f35714u, interfaceC5122Z, this.f35716w, interfaceC2717d);
        c8281y0.f35711r = obj;
        return c8281y0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35710q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f35711r;
            Set set = AbstractC7979T1.f33363a;
            WebView webView = (WebView) this.f35712s.getValue();
            if (webView == null) {
                return C0900B.f3255a;
            }
            AbstractC7635F.m13243x(interfaceC7631D, null, null, new C8271x0(new C5457x(), webView, this.f35713t, this.f35714u, null), 3);
            C9496T c9496t = AbstractC3305N2.f11890i;
            C1879r c1879r = new C1879r(webView, this.f35713t, this.f35715v, this.f35716w, 3);
            this.f35710q = 1;
            if (c9496t.f40063m.mo5838b(c1879r, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        throw new C0907f();
    }
}
