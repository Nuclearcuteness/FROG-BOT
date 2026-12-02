package p117N4;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p078J.C1799C0;
import p109M4.AbstractC3007C0;
import p109M4.C3057n0;
import p125O4.AbstractC3252A1;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3365c1;
import p125O4.C3374e0;
import p125O4.C3429p0;
import p125O4.EnumC3360b1;
import p129P.AbstractC3487a;
import p172U1.C4708q0;
import p172U1.C4720w0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p190W1.C5214b;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p342n0.InterfaceC10251j;
import p395t2.AbstractC10980c;
import p423w7.C11852i;
import p442z0.AbstractC12295c;
import p449z7.C12476J;

/* renamed from: N4.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3173d implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f11453m;

    public /* synthetic */ C3173d(int i8) {
        this.f11453m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String m8428G;
        C0900B c0900b = C0900B.f3255a;
        r7 = false;
        boolean z8 = false;
        r7 = false;
        boolean z9 = false;
        switch (this.f11453m) {
            case 0:
                Throwable th = (Throwable) obj;
                AbstractC5444k.m9028h(th, "it");
                return th.getCause();
            case 1:
                Throwable th2 = (Throwable) obj;
                AbstractC5444k.m9028h(th2, "current");
                Throwable cause = th2.getCause();
                if (cause == null || cause == th2) {
                    return null;
                }
                return cause;
            case 2:
                Throwable th3 = (Throwable) obj;
                AbstractC5444k.m9028h(th3, "current");
                Throwable cause2 = th3.getCause();
                if (cause2 == null || cause2 == th3) {
                    return null;
                }
                return cause2;
            case 3:
                Throwable th4 = (Throwable) obj;
                AbstractC5444k.m9028h(th4, "error");
                String simpleName = th4.getClass().getSimpleName();
                if (AbstractC7049p.m12354c1(simpleName)) {
                    simpleName = th4.getClass().getName();
                }
                String message = th4.getMessage();
                if (message == null) {
                    return simpleName;
                }
                String str = AbstractC7049p.m12354c1(message) ? null : message;
                return (str == null || (m8428G = AbstractC5147m.m8428G(simpleName, ": ", str)) == null) ? simpleName : m8428G;
            case 4:
                Throwable th5 = (Throwable) obj;
                AbstractC5444k.m9028h(th5, "current");
                Throwable cause3 = th5.getCause();
                if (cause3 == null || cause3 == th5) {
                    return null;
                }
                return cause3;
            case 5:
                C4708q0 c4708q0 = (C4708q0) obj;
                AbstractC5444k.m9028h(c4708q0, "it");
                return Boolean.valueOf(c4708q0.f18451c == 2);
            case 6:
                C4708q0 c4708q02 = (C4708q0) obj;
                AbstractC5444k.m9028h(c4708q02, "group");
                return AbstractC6904o.m12210w0(AbstractC1147p.m2292D0(AbstractC3487a.m6345m0(0, c4708q02.f18449a)), new C0158f(15, c4708q02));
            case 7:
                int intValue = ((Integer) obj).intValue();
                if (intValue != -1 && intValue > 0) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case 8:
                return Boolean.valueOf(((C4720w0) obj).f18698b.f18451c == 2);
            case 9:
                C4720w0 c4720w0 = (C4720w0) obj;
                return AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(AbstractC3487a.m6345m0(0, c4720w0.f18697a)), new C1799C0(1, c4720w0, C4720w0.class, "isTrackSelected", "isTrackSelected(I)Z", 0, 9)), new C3429p0(c4720w0, r7 ? 1 : 0));
            case 10:
                return Boolean.valueOf(((Integer) obj).intValue() != -1);
            case 11:
                C3374e0 c3374e0 = (C3374e0) obj;
                AbstractC5444k.m9028h(c3374e0, "it");
                C3365c1 c3365c1 = (C3365c1) ((Map) C3355a1.f12088d.getValue()).get(c3374e0.f12175a);
                return Boolean.valueOf((c3365c1 != null ? c3365c1.f12130b : null) != EnumC3360b1.f12108n);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                Throwable th6 = (Throwable) obj;
                AbstractC5444k.m9028h(th6, "it");
                return th6.getCause();
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                byte[] bArr = (byte[]) obj;
                AbstractC5444k.m9028h(bArr, "it");
                return bArr.length == 0 ? "empty" : String.valueOf(bArr[0] & 31);
            case AbstractC12295c.f51960e /* 15 */:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return c0900b;
            case 16:
                C12476J c12476j = (C12476J) obj;
                if (c12476j.m19739e()) {
                    return AbstractC3252A1.m5762b(C12476J.m19737c("Content-Type", c12476j), c12476j.m19741l(4096L).m19743c());
                }
                return null;
            case 17:
                String str2 = (String) obj;
                return AbstractC10980c.m17932n(str2, "it", str2);
            case 18:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            case 19:
                ((Integer) obj).getClass();
                return c0900b;
            case 20:
                C3356a2 c3356a2 = (C3356a2) obj;
                AbstractC5444k.m9028h(c3356a2, "it");
                return Double.valueOf(AbstractC12295c.m19541r(c3356a2.m5990b().m6078f()));
            case 21:
                C3356a2 c3356a22 = (C3356a2) obj;
                AbstractC5444k.m9028h(c3356a22, "it");
                return c3356a22.m5990b().m6077e();
            case 22:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                if (str3.length() > 0 && !AbstractC7056w.m12391I0(str3, "#", false)) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 23:
                C5214b c5214b = (C5214b) obj;
                AbstractC5444k.m9028h(c5214b, "it");
                return AbstractC7049p.m12333E1(String.valueOf(c5214b.f21001a)).toString();
            case 24:
                C5214b c5214b2 = (C5214b) obj;
                AbstractC5444k.m9028h(c5214b2, "it");
                return AbstractC7049p.m12333E1(String.valueOf(c5214b2.f21001a)).toString();
            case 25:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                int i8 = ((CharSequence) ((C1127I) c7045l.m12317a()).get(1)).length() > 0 ? 1 : 0;
                String str4 = (String) ((C1127I) c7045l.m12317a()).get(2);
                Locale locale = Locale.ROOT;
                return "{\\" + AbstractC0203L.m516q(locale, "ROOT", str4, locale, "toLowerCase(...)") + (i8 ^ 1) + "}";
            case 26:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3055d(true);
                return c0900b;
            case 27:
                WebView webView = (WebView) obj;
                AbstractC5444k.m9028h(webView, "view");
                C3057n0.f11008a.m5415e("AllAnime CAPTCHA WebView release");
                webView.stopLoading();
                webView.removeJavascriptInterface("AnililiCaptchaResult");
                webView.setWebChromeClient(null);
                webView.setWebViewClient(new WebViewClient());
                webView.getSettings().setJavaScriptEnabled(false);
                webView.clearHistory();
                AbstractC3007C0.m5300b(webView, "allanime-captcha");
                webView.destroy();
                return c0900b;
            case 28:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                return "'" + str5 + "'";
            default:
                InterfaceC10251j interfaceC10251j2 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j2, "$this$focusProperties");
                interfaceC10251j2.mo3055d(true);
                return c0900b;
        }
    }
}
