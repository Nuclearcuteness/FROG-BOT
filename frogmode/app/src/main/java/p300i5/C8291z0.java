package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.z0 */
/* loaded from: classes3.dex */
public final class C8291z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f35809q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f35810r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f35811s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f35812t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f35813u;

    /* renamed from: v */
    public final /* synthetic */ C5132e0 f35814v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8291z0(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g0, C5136g0 c5136g02, C5132e0 c5132e0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35809q = z8;
        this.f35810r = interfaceC5122Z;
        this.f35811s = interfaceC5122Z2;
        this.f35812t = c5136g0;
        this.f35813u = c5136g02;
        this.f35814v = c5132e0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8291z0 c8291z0 = (C8291z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8291z0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8291z0(this.f35809q, this.f35810r, this.f35811s, this.f35812t, this.f35813u, this.f35814v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        WebView webView = (WebView) this.f35810r.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (webView != null && !this.f35809q && ((Boolean) this.f35811s.getValue()).booleanValue()) {
            C5136g0 c5136g0 = this.f35812t;
            if (AbstractC7979T1.m13640t(c5136g0)) {
                C5136g0 c5136g02 = this.f35813u;
                if (!((Boolean) c5136g02.getValue()).booleanValue()) {
                    c5136g02.setValue(Boolean.TRUE);
                    C3057n0.f11008a.m5415e("EmbedWebView held back provider autoplay positionMs=" + this.f35814v.m8391f());
                    AbstractC7979T1.m13615D(webView, "pause", null, AbstractC7979T1.f33369g, 4);
                    c5136g0.setValue(Boolean.FALSE);
                }
            }
        }
        return c0900b;
    }
}
