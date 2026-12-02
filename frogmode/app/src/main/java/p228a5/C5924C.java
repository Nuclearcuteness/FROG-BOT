package p228a5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: a5.C */
/* loaded from: classes3.dex */
public final class C5924C extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23386q;

    /* renamed from: r */
    public final /* synthetic */ String f23387r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f23388s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f23389t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f23390u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5924C(String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23387r = str;
        this.f23388s = interfaceC5122Z;
        this.f23389t = interfaceC5122Z2;
        this.f23390u = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5924C) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5924C(this.f23387r, this.f23388s, this.f23389t, this.f23390u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        String str2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23386q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f23388s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Set set = AbstractC5944M.f23518a;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                this.f23386q = 1;
                if (AbstractC7635F.m13231l(45000L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        Set set2 = AbstractC5944M.f23518a;
        if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
            WebView webView = (WebView) this.f23389t.getValue();
            if (webView == null || !webView.isAttachedToWindow()) {
                webView = null;
            }
            C3057n0 c3057n0 = C3057n0.f11008a;
            if (webView == null || (str = webView.getUrl()) == null) {
                str = this.f23387r;
            }
            C0911j c0911j = new C0911j("host", AbstractC5944M.m9844e(str));
            C0911j c0911j2 = new C0911j("hasWebView", Boolean.valueOf(webView != null));
            C0911j c0911j3 = new C0911j("attached", Boolean.valueOf(webView != null && webView.isAttachedToWindow()));
            C0911j c0911j4 = new C0911j("progress", new Integer(webView != null ? webView.getProgress() : 0));
            if (webView == null || (str2 = webView.getTitle()) == null) {
                str2 = "none";
            }
            C3057n0.m5402f(c3057n0, "auth", "oauth.load_timeout", AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, c0911j4, new C0911j("title", str2)), 8);
            interfaceC5122Z.setValue(Boolean.FALSE);
            this.f23390u.setValue(webView == null ? EnumC6018x.f23936r : EnumC6018x.f23933o);
        }
        return c0900b;
    }
}
