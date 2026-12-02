package p133P4;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlRequest;
import org.json.JSONArray;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p009B0.C0283N;
import p015B6.C0377o;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p018C0.C0430d;
import p026D.C0513u;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.C1012Z;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p066H4.C1447I;
import p066H4.C1453f;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p100L4.C2917m;
import p100L4.EnumC2795B;
import p100L4.EnumC2913l;
import p109M4.AbstractC3007C0;
import p109M4.C3057n0;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p150R4.C3819Q0;
import p150R4.C3906j3;
import p159S4.C4073G;
import p159S4.C4108S;
import p159S4.C4158j0;
import p159S4.EnumC4098O0;
import p184V4.C4949V;
import p184V4.C4977g;
import p184V4.C5000n1;
import p184V4.EnumC5007q;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5277K;
import p193W4.AbstractC5343e2;
import p193W4.C5274J;
import p193W4.C5325a0;
import p193W4.C5359i2;
import p193W4.C5379n2;
import p193W4.C5398s1;
import p193W4.C5402t1;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p219Z4.C5841y;
import p228a5.AbstractC5944M;
import p228a5.C5945M0;
import p228a5.C5963W;
import p228a5.C5973a1;
import p239b5.EnumC6395k;
import p244c1.C6457l;
import p244c1.InterfaceC6447b;
import p248c5.C6535S;
import p261e0.C6928a;
import p264e5.C6961I0;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;
import p271f3.AbstractC7166j;
import p273f5.C7269j;
import p273f5.C7283n1;
import p290h4.C7575f;
import p293h7.AbstractC7635F;
import p304j$.time.LocalDate;
import p340m7.C10207e;
import p342n0.InterfaceC10248g;
import p350o0.C10333c;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;
import p437y4.C12173T1;
import p442z0.AbstractC12295c;

/* renamed from: P4.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3510a implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f12764m;

    /* renamed from: n */
    public final /* synthetic */ Object f12765n;

    /* renamed from: o */
    public final /* synthetic */ Object f12766o;

    /* renamed from: p */
    public final /* synthetic */ Object f12767p;

    public /* synthetic */ C3510a(InterfaceC5042c interfaceC5042c, Object obj, Enum r3, int i8) {
        this.f12764m = i8;
        this.f12767p = interfaceC5042c;
        this.f12766o = obj;
        this.f12765n = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27, types: [W.Z] */
    /* JADX WARN: Type inference failed for: r2v15, types: [F6.B] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.Collection, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long j8;
        int i8;
        ?? r22;
        int i9 = 2;
        int i10 = 28;
        int i11 = 3;
        int i12 = 0;
        ?? r52 = 1;
        ?? r53 = 1;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f12767p;
        Object obj3 = this.f12766o;
        Object obj4 = this.f12765n;
        switch (this.f12764m) {
            case 0:
                Context context = (Context) obj;
                AbstractC5444k.m9028h(context, "context");
                WebView webView = new WebView(context);
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj4;
                webView.setOnKeyListener(new ViewOnKeyListenerC3512c(0, interfaceC5122Z));
                webView.setBackgroundColor(Color.rgb(245, 245, 245));
                webView.setFocusable(true);
                webView.setFocusableInTouchMode(true);
                webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                webView.getSettings().setJavaScriptEnabled(true);
                webView.getSettings().setDomStorageEnabled(true);
                webView.getSettings().setAllowFileAccess(false);
                webView.getSettings().setAllowContentAccess(false);
                webView.getSettings().setSupportMultipleWindows(false);
                webView.getSettings().setMixedContentMode(1);
                webView.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
                webView.setWebChromeClient(new WebChromeClient());
                webView.setWebViewClient(new C3515f(interfaceC5122Z));
                webView.addJavascriptInterface(new C3516g(webView, new C0163k(new AtomicBoolean(false), 13, (InterfaceC5042c) obj2)), "AnililiCaptchaResult");
                AbstractC3007C0.m5299a(webView, "allanime-captcha");
                String str = (String) obj3;
                Uri parse = Uri.parse(str);
                if (!AbstractC5444k.m9023c(parse.getScheme(), "https") || !AbstractC5444k.m9023c(parse.getHost(), "api.mkissa.net")) {
                    C3057n0.f11008a.m5415e("AllAnime CAPTCHA rejected unexpected host");
                    break;
                } else {
                    webView.loadDataWithBaseURL("https://mkissa.to/", AbstractC7050q.m12378t0("\n        <!doctype html><html><head>\n        <meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">\n        <style>html,body,iframe{width:100%;height:100%;margin:0;border:0;background:#f5f5f5}</style>\n        </head><body><iframe src=\"" + AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str, "&", "&amp;", false), "\"", "&quot;", false), "<", "&lt;", false) + "\" title=\"MKissa security check\"></iframe>\n        <script>\n        window.addEventListener('message', function(event) {\n          if (event.origin !== 'https://api.mkissa.net') return;\n          var data = event.data;\n          if (!data || data.type !== 'sitea-captcha-ready' || !data.token) return;\n          window.AnililiCaptchaResult.onResult(JSON.stringify({token:data.token,provider:data.provider||'turnstile'}));\n        });\n        </script></body></html>\n    "), "text/html", "UTF-8", null);
                    break;
                }
            case 1:
                AbstractC5444k.m9028h((InterfaceC6447b) obj, "$this$offset");
                long j9 = ((C6457l) ((InterfaceC5122Z) obj4).getValue()).f25998a;
                long j10 = ((C6457l) ((InterfaceC5122Z) obj2).getValue()).f25998a;
                int i13 = (int) (j9 >> 32);
                if (i13 == 0 || (i8 = (int) (j9 & 4294967295L)) == 0) {
                    j8 = 0;
                } else {
                    float f8 = (r2.f10535g * i8) / 100.0f;
                    int i14 = (int) (j10 >> 32);
                    float f9 = ((r2.f10536h * i13) / 100.0f) - (i14 / 2.0f);
                    if (((C2917m) obj3).f10537i != EnumC2913l.f10507q) {
                        f8 = (i8 - ((int) (j10 & 4294967295L))) - f8;
                    }
                    int i15 = i13 - i14;
                    if (i15 < 0) {
                        i15 = 0;
                    }
                    j8 = AbstractC3489c.m6465j(AbstractC5779a.m9570M(AbstractC3487a.m6300D(f9, 0.0f, i15)), AbstractC5779a.m9570M(AbstractC3487a.m6300D(f8, 0.0f, i8 - ((int) (j10 & 4294967295L)) >= 0 ? r6 : 0)));
                }
                break;
            case 2:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                ArrayList arrayList = (ArrayList) obj3;
                interfaceC0425y.mo988c(arrayList.size(), new C0513u(new C3906j3(4), 19, arrayList), new C1012Z(7, arrayList, false), new C6928a(new C4158j0(arrayList, (EnumC4098O0) obj4, (InterfaceC5042c) obj2, r4), true, -632812321));
                break;
            case 3:
                if (((Boolean) obj).booleanValue()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : (List) obj3) {
                        EpisodeItem episodeItem = (EpisodeItem) obj5;
                        if (!((Boolean) ((InterfaceC5122Z) obj4).getValue()).booleanValue() || !episodeItem.getFiller()) {
                            arrayList2.add(obj5);
                        }
                    }
                    r22 = new LinkedHashSet();
                    int size = arrayList2.size();
                    while (i12 < size) {
                        Object obj6 = arrayList2.get(i12);
                        i12++;
                        r22.add(((EpisodeItem) obj6).getPipeId());
                    }
                } else {
                    r22 = C1120B.f3914m;
                }
                ((InterfaceC5122Z) obj2).setValue(r22);
                break;
            case 4:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                AbstractC1007U abstractC1007U = (AbstractC1007U) obj3;
                AbstractC1006T.m2110f(0, 0, abstractC1006T, abstractC1007U);
                AbstractC1007U abstractC1007U2 = (AbstractC1007U) obj4;
                AbstractC1006T.m2110f(0, abstractC1007U.f3639n, abstractC1006T, abstractC1007U2);
                AbstractC1006T.m2110f(0, abstractC1007U.f3639n + abstractC1007U2.f3639n, abstractC1006T, (AbstractC1007U) obj2);
                break;
            case 5:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C4977g c4977g = (C4977g) obj3;
                c4977g.getClass();
                EnumC5007q enumC5007q = (EnumC5007q) obj4;
                Set set = c4977g.f20054b;
                ((InterfaceC5042c) obj2).mo350c(C4977g.m8212a(c4977g, null, !booleanValue ? AbstractC1130L.m2243V(set, enumC5007q) : AbstractC1130L.m2240S(set, enumC5007q), 1));
                break;
            case 6:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyRow");
                String str2 = (String) obj3;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj2;
                AbstractC0203L.m501b(interfaceC0425y2, "all", new C6928a(new C4073G(str2, interfaceC5042c), true, 1257543647), 2);
                List list = C6961I0.f27900P;
                interfaceC0425y2.mo988c(list.size(), new C0513u(new C3906j3(16), i10, list), new C4108S(6, list, false), new C6928a(new C4949V(list, str2, interfaceC5042c, (C0377o) obj4, 0), true, -632812321));
                break;
            case 7:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "label");
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj4;
                interfaceC5122Z2.setValue(((Set) interfaceC5122Z2.getValue()).contains(str3) ? AbstractC1130L.m2240S((Set) interfaceC5122Z2.getValue(), str3) : ((Set) interfaceC5122Z2.getValue()).size() < ((List) ((InterfaceC5122Z) obj2).getValue()).size() - 1 ? AbstractC1130L.m2243V((Set) interfaceC5122Z2.getValue(), str3) : (Set) interfaceC5122Z2.getValue());
                Set set2 = (Set) interfaceC5122Z2.getValue();
                C5274J c5274j = (C5274J) obj3;
                c5274j.getClass();
                AbstractC5444k.m9028h(set2, "hidden");
                SharedPreferences.Editor edit = c5274j.f21300a.edit();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj7 : set2) {
                    if (AbstractC5277K.f21311a.contains((String) obj7)) {
                        arrayList3.add(obj7);
                    }
                }
                edit.putString("home_hidden", new JSONArray((Collection) arrayList3).toString()).apply();
                break;
            case 8:
                Integer num = (Integer) obj;
                AbstractC7635F.m13243x((C10207e) obj3, null, null, new C5402t1(num.intValue(), (C0396I) obj4, null), 3);
                ((InterfaceC5042c) obj2).mo350c(num);
                break;
            case 9:
                InterfaceC0425y interfaceC0425y3 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y3, "$this$LazyRow");
                List list2 = (List) obj3;
                interfaceC0425y3.mo988c(list2.size(), null, new C4108S(10, list2, false), new C6928a(new C4158j0(list2, (C5359i2) obj4, (InterfaceC5042c) obj2, (int) (r52 == true ? 1 : 0)), true, -632812321));
                break;
            case 10:
                Integer num2 = (Integer) obj;
                num2.intValue();
                C5379n2 c5379n2 = (C5379n2) ((C6961I0) obj3).f27924d.get(num2);
                if (c5379n2 != null) {
                    ((C5274J) obj4).m8800n(c5379n2);
                    int i16 = AbstractC5343e2.f21676c;
                    C5130d0 c5130d0 = (C5130d0) obj2;
                    AbstractC5343e2.m8830o(c5130d0, c5130d0.m8389f() + 1);
                    break;
                }
                break;
            case 11:
                InterfaceC0425y interfaceC0425y4 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y4, "$this$LazyColumn");
                List list3 = (List) ((InterfaceC5122Z) obj4).getValue();
                interfaceC0425y4.mo988c(list3.size(), new C5000n1(new C5325a0(27), 9, list3), new C4108S(18, list3, false), new C6928a(new C4158j0(list3, (C5841y) obj2, (String) obj3, i9), true, -632812321));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "value");
                C5973a1 c5973a1 = (C5973a1) obj3;
                String str5 = c5973a1.f23694a;
                C5973a1 c5973a12 = new C5973a1(str5, c5973a1.f23695b, c5973a1.f23696c, str4, c5973a1.f23698e);
                Set set3 = AbstractC5944M.f23518a;
                ((InterfaceC5122Z) obj4).setValue(c5973a12);
                WebView webView2 = (WebView) ((InterfaceC5122Z) obj2).getValue();
                if (webView2 != null) {
                    webView2.evaluateJavascript(AbstractC5944M.m9848i(str5, 28, str4), null);
                    break;
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                ((InterfaceC5122Z) obj4).setValue(null);
                ((C5945M0) obj3).m9852h(str6);
                AbstractC5944M.m9846g((Context) obj2, "AniList");
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                InterfaceC0425y interfaceC0425y5 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y5, "$this$LazyRow");
                List list4 = (List) obj3;
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj2;
                interfaceC0425y5.mo988c(list4.size(), interfaceC5042c2 != null ? new C5000n1(interfaceC5042c2, 10, list4) : null, new C4108S(19, list4, false), new C6928a(new C5398s1(list4, (C6928a) obj4, r53 == true ? 1 : 0), true, -632812321));
                break;
            case AbstractC12295c.f51960e /* 15 */:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "pin");
                C1447I c1447i = C1447I.f5064a;
                C1453f c1453f = (C1453f) obj3;
                AbstractC5444k.m9028h(c1453f, "profile");
                String str8 = c1453f.f5084g;
                if (str8 != null ? AbstractC5444k.m9023c(C1447I.m3143e(str7, AbstractC7049p.m12376y1(':', str8, "")), str8) : true) {
                    ((InterfaceC5040a) obj2).mo15a();
                    break;
                } else {
                    ((InterfaceC5122Z) obj4).setValue("Wrong PIN. Try again.");
                    break;
                }
            case 16:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "code");
                C1447I c1447i2 = C1447I.f5064a;
                String m12376y1 = AbstractC7049p.m12376y1(':', "7f4760418ed125a7dfc808e635a74521:7cde5cd3cd5a26c443de36fcfa4ba128dc76a106e2a7bca60ebbfb68a3ae14ba", "7f4760418ed125a7dfc808e635a74521:7cde5cd3cd5a26c443de36fcfa4ba128dc76a106e2a7bca60ebbfb68a3ae14ba");
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj4;
                if (str9.length() != 8 || !AbstractC5444k.m9023c(C1447I.m3143e(str9, m12376y1), "7f4760418ed125a7dfc808e635a74521:7cde5cd3cd5a26c443de36fcfa4ba128dc76a106e2a7bca60ebbfb68a3ae14ba")) {
                    interfaceC5122Z3.setValue("That isn't the master code.");
                    break;
                } else {
                    C3057n0.f11008a.m5415e("Profiles master code accepted id=" + ((C1453f) obj3).f5078a);
                    interfaceC5122Z3.setValue(null);
                    ((InterfaceC5122Z) obj2).setValue(EnumC6395k.f25822o);
                    break;
                }
            case 17:
                C7575f c7575f = (C7575f) obj;
                AbstractC5444k.m9028h(c7575f, "failure");
                C5130d0 c5130d02 = (C5130d0) obj4;
                C3057n0.f11008a.m5419t("Profile avatar load failed attempt=" + c5130d02.m8389f() + " url=" + ((String) obj3), c7575f.f31293b.f45878c);
                ((C5130d0) obj2).m8390g(c5130d02.m8389f());
                break;
            case 18:
                Media media = (Media) obj;
                AbstractC5444k.m9028h(media, "media");
                break;
            case 19:
                ((C0430d) obj3).m1030c();
                ((C6535S) obj4).f26398c = C10333c.m16534g(((C10333c) obj).f44133a) < ((float) ((int) (((C0283N) obj2).f927I & 4294967295L))) / 2.0f;
                break;
            case 20:
                InterfaceC0425y interfaceC0425y6 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y6, "$this$LazyRow");
                AbstractC0203L.m502c(interfaceC0425y6, 9, null, new C6928a(new C3819Q0((LocalDate) obj3, (LocalDate) obj4, (InterfaceC5042c) obj2, i9), true, 419653429), 6);
                break;
            case 21:
                DiscoverFilters discoverFilters = (DiscoverFilters) obj;
                AbstractC5444k.m9028h(discoverFilters, "it");
                ((C11885b) ((InterfaceC11884a) obj3)).m19065a(0);
                ((InterfaceC5042c) obj2).mo350c(discoverFilters);
                ((InterfaceC5040a) obj4).mo15a();
                break;
            case 22:
                C12173T1 c12173t1 = (C12173T1) obj;
                AbstractC5444k.m9028h(c12173t1, "suggestion");
                InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) obj3;
                if (interfaceC1599e1 != null) {
                    ((C1655x0) interfaceC1599e1).m3563a();
                }
                AbstractC7166j.m12510d((InterfaceC10248g) obj4);
                ((InterfaceC5042c) obj2).mo350c(c12173t1);
                break;
            case 23:
                InterfaceC0425y interfaceC0425y7 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y7, "$this$LazyRow");
                List m2326l1 = AbstractC1147p.m2326l1((List) obj3, 10);
                interfaceC0425y7.mo988c(m2326l1.size(), new C5000n1(new C5963W(i10), 20, m2326l1), new C4108S(28, m2326l1, false), new C6928a(new C4158j0(m2326l1, (InterfaceC5042c) obj2, obj4, i11), true, -632812321));
                break;
            case 24:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    AbstractC7635F.m13243x((C10207e) obj3, null, null, new C7269j(null, (InterfaceC5042c) obj2, (Context) obj4, uri), 3);
                    break;
                }
                break;
            case 25:
                InterfaceC0425y interfaceC0425y8 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y8, "<this>");
                interfaceC0425y8.mo986a(obj4, (String) obj3, (InterfaceC5045f) obj2);
                break;
            case 26:
                C7283n1 c7283n1 = (C7283n1) obj;
                AbstractC5444k.m9028h(c7283n1, "it");
                ((C5136g0) obj3).setValue(Boolean.FALSE);
                ((InterfaceC5122Z) obj4).setValue(c7283n1.f29685a);
                ((InterfaceC5122Z) obj2).setValue(c7283n1.f29687c);
                break;
            case 27:
                String str10 = (String) obj;
                AbstractC5444k.m9028h(str10, "it");
                ((C5136g0) obj2).setValue(null);
                ((C5945M0) obj3).m9852h(str10);
                AbstractC5944M.m9846g((Context) obj4, "AniList");
                break;
            case 28:
                String str11 = (String) obj3;
                Set set4 = (Set) obj4;
                ((InterfaceC5042c) obj2).mo350c(((Boolean) obj).booleanValue() ? AbstractC1130L.m2240S(set4, str11) : AbstractC1130L.m2243V(set4, str11));
                break;
            default:
                EnumC2795B enumC2795B = (EnumC2795B) obj4;
                Set set5 = (Set) obj3;
                ((InterfaceC5042c) obj2).mo350c(((Boolean) obj).booleanValue() ? AbstractC1130L.m2240S(set5, enumC2795B) : AbstractC1130L.m2243V(set5, enumC2795B));
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C3510a(InterfaceC5042c interfaceC5042c, Set set, String str) {
        this.f12764m = 28;
        this.f12767p = interfaceC5042c;
        this.f12765n = set;
        this.f12766o = str;
    }

    public /* synthetic */ C3510a(InterfaceC5122Z interfaceC5122Z, C5841y c5841y, String str) {
        this.f12764m = 11;
        this.f12765n = interfaceC5122Z;
        this.f12767p = c5841y;
        this.f12766o = str;
    }

    public /* synthetic */ C3510a(Object obj, Object obj2, Object obj3, int i8) {
        this.f12764m = i8;
        this.f12766o = obj;
        this.f12765n = obj2;
        this.f12767p = obj3;
    }

    public /* synthetic */ C3510a(Object obj, Object obj2, Object obj3, boolean z8, int i8) {
        this.f12764m = i8;
        this.f12766o = obj;
        this.f12767p = obj2;
        this.f12765n = obj3;
    }

    public /* synthetic */ C3510a(Object obj, String str, InterfaceC5045f interfaceC5045f) {
        this.f12764m = 25;
        this.f12765n = obj;
        this.f12766o = str;
        this.f12767p = interfaceC5045f;
    }
}
