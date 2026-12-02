package p150R4;

import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p015B6.C0374l;
import p017C.InterfaceC0425y;
import p039E4.AbstractC0855q;
import p039E4.C0853p;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p078J.C1883t;
import p109M4.AbstractC3007C0;
import p109M4.C3057n0;
import p129P.AbstractC3487a;
import p159S4.C4158j0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p193W4.C5399s2;
import p195W6.AbstractC5444k;
import p228a5.AbstractC5944M;
import p239b5.EnumC6351B0;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7277l1;
import p273f5.C7283n1;
import p290h4.C7575f;
import p290h4.C7576g;
import p290h4.C7577h;
import p300i5.AbstractC7979T1;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p320k5.EnumC9176U2;
import p329l5.AbstractC9761T2;
import p329l5.C9647G4;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: R4.d1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3874d1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14113m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f14114n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f14115o;

    public /* synthetic */ C3874d1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f14113m = i8;
        this.f14114n = interfaceC5122Z;
        this.f14115o = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f14115o;
        InterfaceC5122Z interfaceC5122Z2 = this.f14114n;
        switch (this.f14113m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                interfaceC5122Z2.setValue(AbstractC7049p.m12332D1(40, str));
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 1:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                interfaceC5122Z2.setValue(AbstractC7049p.m12332D1(40, str2));
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 2:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                interfaceC5122Z2.setValue(bool);
                if (!booleanValue) {
                    interfaceC5122Z.setValue(null);
                }
                return c0900b;
            case 3:
                LocalDate localDate = (LocalDate) obj;
                AbstractC5444k.m9028h(localDate, "it");
                String localDate2 = localDate.toString();
                AbstractC5444k.m9027g(localDate2, "toString(...)");
                interfaceC5122Z2.setValue(localDate2);
                String yearMonth = YearMonth.from(localDate).toString();
                AbstractC5444k.m9027g(yearMonth, "toString(...)");
                interfaceC5122Z.setValue(yearMonth);
                return c0900b;
            case 4:
                C5399s2 c5399s2 = (C5399s2) obj;
                AbstractC5444k.m9028h(c5399s2, "entry");
                int i8 = AbstractC5343e2.f21676c;
                interfaceC5122Z2.setValue(c5399s2);
                interfaceC5122Z.setValue(c5399s2.f21973a);
                return c0900b;
            case 5:
                C5399s2 c5399s22 = (C5399s2) obj;
                AbstractC5444k.m9028h(c5399s22, "entry");
                int i9 = AbstractC5343e2.f21676c;
                interfaceC5122Z2.setValue(c5399s22);
                interfaceC5122Z.setValue(c5399s22.f21973a);
                return c0900b;
            case 6:
                View view = (View) obj;
                AbstractC5444k.m9028h(view, "view");
                WebView webView = view instanceof WebView ? (WebView) view : null;
                if (webView != null) {
                    Set set = AbstractC5944M.f23518a;
                    if (((WebView) interfaceC5122Z2.getValue()) == webView) {
                        interfaceC5122Z2.setValue(null);
                    }
                    interfaceC5122Z.setValue(null);
                    AbstractC10303E.m16441E(AbstractC5147m.m8450u("LoginWebView release host=", webView.getWidth(), AbstractC5944M.m9844e(webView.getUrl()), " size=", "x"), webView.getHeight(), C3057n0.f11008a);
                    try {
                        CookieManager.getInstance().flush();
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                    }
                    webView.stopLoading();
                    webView.loadUrl("about:blank");
                    webView.clearHistory();
                    webView.removeAllViews();
                    AbstractC3007C0.m5300b(webView, "account-login");
                    webView.destroy();
                }
                return c0900b;
            case 7:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "name");
                String m1915d = C0853p.f3034a.m1915d(str3);
                if (m1915d == null) {
                    return null;
                }
                List m12369r1 = AbstractC7049p.m12369r1((String) interfaceC5122Z2.getValue(), new char[]{','}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : m12369r1) {
                    if (!AbstractC5444k.m9023c((String) obj2, AbstractC0855q.m1921b(m1915d))) {
                        arrayList.add(obj2);
                    }
                }
                interfaceC5122Z2.setValue(AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, null, 62));
                interfaceC5122Z.setValue(Boolean.FALSE);
                return m1915d;
            case 8:
                interfaceC5122Z2.setValue((String) obj);
                interfaceC5122Z.setValue(EnumC6351B0.f25661o);
                return c0900b;
            case 9:
                interfaceC5122Z2.setValue((String) obj);
                interfaceC5122Z.setValue(Boolean.FALSE);
                return c0900b;
            case 10:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                List list = AbstractC7277l1.f29576a;
                interfaceC5122Z2.setValue(str4);
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 11:
                C7283n1 c7283n1 = (C7283n1) obj;
                AbstractC5444k.m9028h(c7283n1, "it");
                String str5 = c7283n1.f29685a;
                List list2 = AbstractC7277l1.f29576a;
                interfaceC5122Z2.setValue(str5);
                interfaceC5122Z.setValue(c7283n1.f29687c);
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                Set set2 = AbstractC7979T1.f33363a;
                WebView webView2 = (WebView) interfaceC5122Z2.getValue();
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) interfaceC5122Z.getValue();
                if (interfaceC5042c != null) {
                    interfaceC5042c.mo350c(webView2 != null ? new C0374l(19, webView2) : null);
                }
                return new C1883t(8, interfaceC5122Z);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC5444k.m9028h((C7576g) obj, "it");
                Boolean bool2 = Boolean.FALSE;
                interfaceC5122Z2.setValue(bool2);
                interfaceC5122Z.setValue(bool2);
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC5444k.m9028h((C7577h) obj, "it");
                interfaceC5122Z2.setValue(Boolean.TRUE);
                interfaceC5122Z.setValue(Boolean.FALSE);
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5444k.m9028h((C7575f) obj, "it");
                interfaceC5122Z2.setValue(Boolean.FALSE);
                interfaceC5122Z.setValue(Boolean.TRUE);
                return c0900b;
            case 16:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                List list3 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue(str6);
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 17:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "it");
                List list4 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue(str7);
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 18:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "it");
                List list5 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue(str8);
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 19:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "it");
                List list6 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue(str9);
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 20:
                String str10 = (String) obj;
                AbstractC5444k.m9028h(str10, "it");
                List list7 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue(str10);
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 21:
                String str11 = (String) obj;
                AbstractC5444k.m9028h(str11, "it");
                List list8 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue(str11);
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 22:
                String str12 = (String) obj;
                AbstractC5444k.m9028h(str12, "it");
                List list9 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue(str12);
                interfaceC5122Z.setValue(null);
                return c0900b;
            case 23:
                String str13 = (String) obj;
                AbstractC5444k.m9028h(str13, "it");
                interfaceC5122Z2.setValue(Boolean.TRUE);
                interfaceC5122Z.setValue(str13);
                return c0900b;
            case 24:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                List m2332r1 = AbstractC1147p.m2332r1(EnumC9176U2.f38599q);
                interfaceC0425y.mo988c(m2332r1.size(), null, new C9647G4(12, m2332r1), new C6928a(new C4158j0(m2332r1, interfaceC5122Z2, interfaceC5122Z, 11), true, -632812321));
                return c0900b;
            default:
                ((InterfaceC5042c) interfaceC5122Z2.getValue()).mo350c(Float.valueOf(AbstractC3487a.m6300D(((Float) obj).floatValue(), 0.0f, 1.0f)));
                ((InterfaceC5042c) interfaceC5122Z.getValue()).mo350c(Boolean.FALSE);
                return Boolean.TRUE;
        }
    }
}
