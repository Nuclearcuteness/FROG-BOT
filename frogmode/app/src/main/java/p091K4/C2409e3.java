package p091K4;

import android.content.ClipData;
import android.content.Context;
import android.media.AudioManager;
import android.webkit.WebView;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.Media;
import com.anilili.playback.PlaybackService;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.chromium.net.UrlRequest;
import p005A4.AbstractC0165m;
import p017C.C0396I;
import p019C1.C0431a;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p043F.C0966e;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p070I0.C1554K;
import p070I0.C1606h;
import p070I0.InterfaceC1640s0;
import p085J7.AbstractC1965l;
import p109M4.C3057n0;
import p125O4.C3355a1;
import p125O4.C3374e0;
import p125O4.C3395i1;
import p125O4.C3467y0;
import p129P.AbstractC3488b;
import p137Q0.C3625f;
import p152R6.C3998j;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p228a5.AbstractC5944M;
import p228a5.C5973a1;
import p259d7.AbstractC6904o;
import p259d7.C6898i;
import p264e5.C6996i;
import p264e5.C6998j;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p273f5.C7267i0;
import p273f5.C7311x;
import p277g0.C7368u;
import p293h7.AbstractC7635F;
import p300i5.AbstractC8134j3;
import p320k5.C9032E1;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.EnumC9257d;
import p320k5.EnumC9348m0;
import p329l5.C10026w2;
import p329l5.C9661I0;
import p329l5.C9888h;
import p340m7.C10207e;
import p395t2.AbstractC10980c;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;
import p449z7.C12504y;

/* renamed from: K4.e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2409e3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f8721m;

    /* renamed from: n */
    public final /* synthetic */ Object f8722n;

    /* renamed from: o */
    public final /* synthetic */ Object f8723o;

    /* renamed from: p */
    public final /* synthetic */ Object f8724p;

    /* renamed from: q */
    public final /* synthetic */ Object f8725q;

    /* renamed from: r */
    public final /* synthetic */ Object f8726r;

    public /* synthetic */ C2409e3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i8) {
        this.f8721m = i8;
        this.f8722n = obj;
        this.f8723o = obj2;
        this.f8724p = obj3;
        this.f8725q = obj4;
        this.f8726r = obj5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:294:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0855  */
    /* JADX WARN: Type inference failed for: r3v35, types: [F6.z] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        String str;
        List m2324j1;
        Object m7903z;
        String str2;
        String str3;
        Object obj;
        String uuid;
        ArrayList arrayList;
        String m19048e;
        AbstractC11857n abstractC11857n;
        C2240R9 c2240r9;
        Long m19055l;
        Integer m19051h;
        C3625f c3625f;
        int i8 = 3;
        int i9 = 1;
        switch (this.f8721m) {
            case 0:
                C2243Rc c2243Rc = ((C2382c4) this.f8722n).f8608A;
                C2003A9 c2003a9 = (C2003A9) this.f8726r;
                String str4 = c2003a9.f7233c;
                c2243Rc.getClass();
                Media media = (Media) this.f8723o;
                AbstractC5444k.m9028h(media, "media");
                int id = media.getId();
                C2414e8 c2414e8 = (C2414e8) this.f8725q;
                int i10 = c2003a9.f7234d;
                if (c2414e8 != null && !c2243Rc.f8139f.containsKey(new C0911j(Integer.valueOf(id), Integer.valueOf(i10))) && (str2 = (String) c2414e8.f8752g.get(String.valueOf(i10))) != null) {
                    if (AbstractC7049p.m12354c1(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        str = AbstractC5147m.m8448s(new StringBuilder(), c2414e8.f8751f, str2);
                        if (str == null) {
                            return C2243Rc.m4403f(AbstractC4759u.m7871M(str));
                        }
                        List list = c2243Rc.m4404b(media, (C2665w7) this.f8724p).f8094b;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list) {
                            if (((C2202Oc) obj2).f8008a == i10) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            throw new IllegalStateException(AbstractC0165m.m414z("XFDM episode ", i10, " is not in the catalog"));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Throwable th = null;
                        for (C2202Oc c2202Oc : AbstractC1147p.m2326l1(arrayList2, 2)) {
                            try {
                                C7047n c7047n = AbstractC2216Pc.f8058a;
                                m7903z = AbstractC2216Pc.m4382d(c2243Rc.m4406d("https://dm1.xfdm.pro" + c2202Oc.f8010c));
                            } catch (Throwable th2) {
                                m7903z = AbstractC4759u.m7903z(th2);
                            }
                            Throwable m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                                th = m1988a;
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            String str5 = (String) m7903z;
                            if (str5 != null) {
                                arrayList3.add(str5);
                                if (!C2243Rc.m4402e(str5)) {
                                    if (!arrayList3.isEmpty() && th != null) {
                                        throw th;
                                    }
                                    m2324j1 = AbstractC1147p.m2324j1(arrayList3, new C1554K(20, c2243Rc));
                                    if (m2324j1.isEmpty()) {
                                        return C2243Rc.m4403f(m2324j1);
                                    }
                                    throw new IllegalStateException(AbstractC0165m.m414z("XFDM episode ", i10, " returned no video source"));
                                }
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                        }
                        m2324j1 = AbstractC1147p.m2324j1(arrayList3, new C1554K(20, c2243Rc));
                        if (m2324j1.isEmpty()) {
                        }
                    }
                }
                str = null;
                if (str == null) {
                }
                break;
            case 1:
                String str6 = (String) this.f8722n;
                if (AbstractC7049p.m12354c1(str6)) {
                    throw new IllegalStateException("HStream episode page set no session cookie");
                }
                C12473G m19748d = C12481b.m19748d(AbstractC5147m.m8448s(new StringBuilder("{\"episode_id\":\""), (String) this.f8723o, "\"}"), C2621t5.f9403f);
                C12472F c12472f = new C12472F();
                c12472f.m19719i("https://hstream.moe/player/api");
                c12472f.m19715e("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                c12472f.m19715e("Accept", "application/json");
                c12472f.m19715e("Cookie", str6);
                c12472f.m19715e("X-CSRF-TOKEN", (String) this.f8724p);
                c12472f.m19715e("X-Requested-With", "XMLHttpRequest");
                c12472f.m19715e("Referer", (String) this.f8725q);
                c12472f.m19715e("Origin", "https://hstream.moe");
                c12472f.m19717g("POST", m19748d);
                C12476J m2010f = ((C2621t5) this.f8726r).f9407a.m19710b(c12472f.m19712b()).m2010f();
                try {
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    if (m2010f.m19739e()) {
                        m2010f.close();
                        return m19744m;
                    }
                    throw new IllegalStateException(("HStream player API HTTP " + m2010f.f52603p).toString());
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        AbstractC3488b.m6408s(m2010f, th);
                    }
                }
            case 2:
                if (((C5973a1) ((InterfaceC5122Z) this.f8724p).getValue()) != null) {
                    ((InterfaceC5040a) this.f8722n).mo15a();
                } else {
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f8725q;
                    if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                        interfaceC5122Z.setValue(Boolean.FALSE);
                    } else {
                        InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f8726r;
                        WebView webView = (WebView) interfaceC5122Z2.getValue();
                        if (webView == null || !webView.canGoBack()) {
                            ((InterfaceC5040a) this.f8723o).mo15a();
                        } else {
                            WebView webView2 = (WebView) interfaceC5122Z2.getValue();
                            if (webView2 != null) {
                                webView2.goBack();
                            }
                        }
                    }
                }
                return C0900B.f3255a;
            case 3:
                Set set = AbstractC5944M.f23518a;
                WebView webView3 = (WebView) ((InterfaceC5122Z) this.f8723o).getValue();
                if (webView3 == null || !webView3.isAttachedToWindow()) {
                    webView3 = null;
                }
                C3057n0 c3057n0 = C3057n0.f11008a;
                String str7 = (String) this.f8722n;
                if (webView3 == null || (str3 = webView3.getUrl()) == null) {
                    str3 = str7;
                }
                C3057n0.m5402f(c3057n0, "auth", "oauth.retry", AbstractC1125G.m2226e0(new C0911j("host", AbstractC5944M.m9844e(str3)), new C0911j("recreateWebView", Boolean.valueOf(webView3 == null))), 8);
                ((InterfaceC5122Z) this.f8724p).setValue(Boolean.TRUE);
                ((InterfaceC5122Z) this.f8725q).setValue(null);
                if (webView3 == null) {
                    AbstractC10980c.m17936r((C5130d0) this.f8726r, 1);
                } else {
                    webView3.stopLoading();
                    webView3.loadUrl("about:blank");
                    webView3.postDelayed(new RunnableC2677x5(webView3, str7, 1), 180L);
                }
                return C0900B.f3255a;
            case 4:
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f8724p;
                List list2 = (List) interfaceC5122Z3.getValue();
                String str8 = (String) ((InterfaceC5122Z) this.f8725q).getValue();
                C6998j c6998j = (C6998j) this.f8722n;
                c6998j.getClass();
                AbstractC5444k.m9028h(list2, "current");
                AbstractC5444k.m9028h(str8, "name");
                DiscoverFilters discoverFilters = (DiscoverFilters) this.f8723o;
                AbstractC5444k.m9028h(discoverFilters, "filters");
                String m12332D1 = AbstractC7049p.m12332D1(32, AbstractC7049p.m12333E1(str8).toString());
                if (m12332D1.length() != 0) {
                    DiscoverFilters copy$default = DiscoverFilters.copy$default(discoverFilters, AbstractC7049p.m12333E1(discoverFilters.getQuery()).toString(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097150, null);
                    List list3 = list2;
                    Iterator it = list3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (AbstractC5444k.m9023c(((C6996i) obj).f28180c, copy$default)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    C6996i c6996i = (C6996i) obj;
                    if (c6996i == null || (uuid = c6996i.f28178a) == null) {
                        uuid = UUID.randomUUID().toString();
                        AbstractC5444k.m9027g(uuid, "toString(...)");
                    }
                    List m7871M = AbstractC4759u.m7871M(new C6996i(uuid, m12332D1, copy$default));
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : list3) {
                        if (!AbstractC5444k.m9023c(((C6996i) obj3).f28178a, c6996i != null ? c6996i.f28178a : null)) {
                            arrayList4.add(obj3);
                        }
                    }
                    list2 = AbstractC1147p.m2326l1(AbstractC1147p.m2317c1(m7871M, arrayList4), 8);
                    c6998j.m12284a(list2);
                }
                interfaceC5122Z3.setValue(list2);
                ((InterfaceC5122Z) this.f8726r).setValue(Boolean.FALSE);
                return C0900B.f3255a;
            case 5:
                ((InterfaceC5122Z) this.f8723o).setValue(Boolean.FALSE);
                InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) this.f8724p;
                interfaceC5122Z4.setValue(null);
                AbstractC7635F.m13243x((C10207e) this.f8722n, null, null, new C7311x((Context) this.f8725q, (InterfaceC5122Z) this.f8726r, interfaceC5122Z4, null), 3);
                return C0900B.f3255a;
            case 6:
                String str9 = (String) ((InterfaceC5122Z) this.f8723o).getValue();
                String str10 = (String) ((InterfaceC5122Z) this.f8724p).getValue();
                Integer m12394L0 = AbstractC7056w.m12394L0((String) ((InterfaceC5122Z) this.f8725q).getValue());
                Integer m12394L02 = AbstractC7056w.m12394L0((String) ((InterfaceC5122Z) this.f8726r).getValue());
                C2254S9 c2254s9 = (C2254S9) this.f8722n;
                c2254s9.getClass();
                AbstractC5444k.m9028h(str9, "query");
                AbstractC5444k.m9028h(str10, "languages");
                if (AbstractC7049p.m12354c1("")) {
                    throw new IllegalStateException("OpenSubtitles is not configured in this build. Add a free API consumer key first.");
                }
                if (AbstractC7049p.m12354c1(str9)) {
                    throw new IllegalArgumentException("Enter a title to search for.");
                }
                String m4103E = AbstractC1965l.m4103E(str10);
                if (AbstractC7049p.m12354c1(m4103E)) {
                    throw new IllegalArgumentException("Enter at least one language code.");
                }
                String concat = c2254s9.f8184c.concat("/subtitles");
                AbstractC5444k.m9028h(concat, "<this>");
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, concat);
                C12504y m19791f = c12504y.m19777d().m19791f();
                m19791f.m19776c("query", AbstractC7049p.m12333E1(str9).toString());
                m19791f.m19776c("languages", m4103E);
                m19791f.m19776c("order_by", "download_count");
                m19791f.m19776c("order_direction", "desc");
                if (m12394L0 != null) {
                    if (m12394L0.intValue() <= 0) {
                        m12394L0 = null;
                    }
                    if (m12394L0 != null) {
                        m19791f.m19776c("season_number", String.valueOf(m12394L0.intValue()));
                    }
                }
                if (m12394L02 != null) {
                    if (m12394L02.intValue() <= 0) {
                        m12394L02 = null;
                    }
                    if (m12394L02 != null) {
                        m19791f.m19776c("episode_number", String.valueOf(m12394L02.intValue()));
                    }
                }
                C12472F m4410d = c2254s9.m4410d(m19791f.m19777d().f52740i);
                m4410d.m19714d();
                AbstractC11857n abstractC11857n2 = (AbstractC11857n) c2254s9.m4407a(m4410d.m19712b()).get("data");
                C11849f m19052i = abstractC11857n2 != null ? AbstractC11858o.m19052i(abstractC11857n2) : null;
                ?? r3 = C1157z.f3959m;
                if (m19052i == null) {
                    m19052i = r3;
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator<AbstractC11857n> it2 = m19052i.iterator();
                while (it2.hasNext()) {
                    AbstractC11857n abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(it2.next()).get("attributes");
                    if (abstractC11857n3 != null) {
                        C11869z m19053j = AbstractC11858o.m19053j(abstractC11857n3);
                        AbstractC11857n abstractC11857n4 = (AbstractC11857n) m19053j.get("language");
                        String m19048e2 = abstractC11857n4 != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n4)) : null;
                        String str11 = m19048e2 == null ? "" : m19048e2;
                        AbstractC11857n abstractC11857n5 = (AbstractC11857n) m19053j.get("release");
                        if (abstractC11857n5 == null || (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n5))) == null) {
                            AbstractC11857n abstractC11857n6 = (AbstractC11857n) m19053j.get("feature_details");
                            m19048e = (abstractC11857n6 == null || (abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n6).get("title")) == null) ? null : AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n));
                            if (m19048e == null) {
                                m19048e = "OpenSubtitles";
                            }
                        }
                        String str12 = m19048e;
                        AbstractC11857n abstractC11857n7 = (AbstractC11857n) m19053j.get("download_count");
                        int intValue = (abstractC11857n7 == null || (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n7))) == null) ? 0 : m19051h.intValue();
                        AbstractC11857n abstractC11857n8 = (AbstractC11857n) m19053j.get("hearing_impaired");
                        boolean m9023c = abstractC11857n8 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n8)), Boolean.TRUE) : false;
                        AbstractC11857n abstractC11857n9 = (AbstractC11857n) m19053j.get("from_trusted");
                        boolean m9023c2 = abstractC11857n9 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n9)), Boolean.TRUE) : false;
                        AbstractC11857n abstractC11857n10 = (AbstractC11857n) m19053j.get("ai_translated");
                        boolean m9023c3 = abstractC11857n10 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n10)), Boolean.TRUE) : false;
                        AbstractC11857n abstractC11857n11 = (AbstractC11857n) m19053j.get("machine_translated");
                        boolean m9023c4 = abstractC11857n11 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n11)), Boolean.TRUE) : false;
                        AbstractC11857n abstractC11857n12 = (AbstractC11857n) m19053j.get("files");
                        C11849f m19052i2 = abstractC11857n12 != null ? AbstractC11858o.m19052i(abstractC11857n12) : null;
                        if (m19052i2 == null) {
                            m19052i2 = r3;
                        }
                        arrayList = new ArrayList();
                        Iterator<AbstractC11857n> it3 = m19052i2.iterator();
                        while (it3.hasNext()) {
                            C11869z m19053j2 = AbstractC11858o.m19053j(it3.next());
                            AbstractC11857n abstractC11857n13 = (AbstractC11857n) m19053j2.get("file_id");
                            if (abstractC11857n13 == null || (m19055l = AbstractC11858o.m19055l(AbstractC11858o.m19054k(abstractC11857n13))) == null) {
                                c2240r9 = null;
                            } else {
                                long longValue = m19055l.longValue();
                                AbstractC11857n abstractC11857n14 = (AbstractC11857n) m19053j2.get("file_name");
                                String m19048e3 = abstractC11857n14 != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n14)) : null;
                                c2240r9 = new C2240R9(longValue, str11, str12, m19048e3 == null ? "" : m19048e3, intValue, m9023c, m9023c2, m9023c3, m9023c4);
                            }
                            if (c2240r9 != null) {
                                arrayList.add(c2240r9);
                            }
                        }
                    } else {
                        arrayList = r3;
                    }
                    AbstractC1154w.m2361v0(arrayList5, arrayList);
                }
                return arrayList5;
            case 7:
                long currentTimeMillis = System.currentTimeMillis();
                float f8 = AbstractC8134j3.f34648a;
                ((C5132e0) this.f8724p).m8392g(currentTimeMillis);
                C5128c0 c5128c0 = (C5128c0) this.f8725q;
                float m8386f = c5128c0.m8386f();
                AudioManager audioManager = (AudioManager) this.f8722n;
                C5128c0 c5128c02 = (C5128c0) this.f8726r;
                if (m8386f > 0.001f) {
                    c5128c02.m8387g(c5128c0.m8386f());
                    AbstractC8134j3.m13768h(audioManager, 0.0f);
                    AbstractC8134j3.m13763c(c5128c0, 0.0f);
                } else {
                    float m8386f2 = c5128c02.m8386f();
                    if (m8386f2 < 0.1f) {
                        m8386f2 = 0.1f;
                    }
                    AbstractC8134j3.m13768h(audioManager, m8386f2);
                    AbstractC8134j3.m13763c(c5128c0, m8386f2);
                }
                ((InterfaceC5040a) this.f8723o).mo15a();
                return C0900B.f3255a;
            case 8:
                Context context = (Context) this.f8724p;
                C3374e0 c3374e0 = (C3374e0) this.f8722n;
                String str13 = (String) this.f8725q;
                if (c3374e0 != null) {
                    C3467y0.f12539a.m6277w(context, str13);
                }
                if (((C3395i1) this.f8723o) != null) {
                    C3355a1 c3355a1 = C3355a1.f12085a;
                    C3355a1.m5973c(context, str13);
                }
                ((InterfaceC5122Z) this.f8726r).setValue(Boolean.FALSE);
                return C0900B.f3255a;
            case 9:
                ((InterfaceC5122Z) this.f8723o).setValue(null);
                InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) this.f8724p;
                Boolean bool = Boolean.FALSE;
                interfaceC5122Z5.setValue(bool);
                ((InterfaceC5122Z) this.f8725q).setValue(bool);
                ((InterfaceC5042c) this.f8722n).mo350c(bool);
                AbstractC10980c.m17936r((C5130d0) this.f8726r, 1);
                return C0900B.f3255a;
            case 10:
                C0431a c0431a = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                ((InterfaceC5122Z) this.f8722n).setValue(null);
                Boolean bool2 = Boolean.FALSE;
                ((InterfaceC5122Z) this.f8723o).setValue(bool2);
                ((InterfaceC5122Z) this.f8724p).setValue(bool2);
                ((C5130d0) this.f8725q).m8390g(0);
                AbstractC10980c.m17936r((C5130d0) this.f8726r, 1);
                return C0900B.f3255a;
            case 11:
                ClipData primaryClip = ((C1606h) ((InterfaceC1640s0) this.f8722n)).f5636a.getPrimaryClip();
                if (primaryClip == null || primaryClip.getItemCount() <= 0) {
                    c3625f = null;
                } else {
                    ClipData.Item itemAt = primaryClip.getItemAt(0);
                    c3625f = AbstractC4002a.m7166h(itemAt != null ? itemAt.getText() : null);
                }
                String str14 = c3625f != null ? c3625f.f13147m : null;
                if (str14 == null) {
                    str14 = "";
                }
                AbstractC7635F.m13243x((C10207e) this.f8723o, null, null, new C10026w2((C9181U7) this.f8724p, str14, (InterfaceC5122Z) this.f8725q, (InterfaceC5122Z) this.f8726r, null), 3);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C9261d3 c9261d3 = (C9261d3) this.f8722n;
                C9203X2 c9203x2 = (C9203X2) this.f8723o;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f8724p;
                InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) this.f8725q;
                InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) this.f8726r;
                String str15 = c9203x2.f38788a;
                synchronized (c9261d3) {
                    try {
                        AbstractC5444k.m9028h(str15, "id");
                        Iterable iterable = (Iterable) c9261d3.f39035a.getValue();
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj4 : iterable) {
                            if (!AbstractC5444k.m9023c(((C9203X2) obj4).f38788a, str15)) {
                                arrayList6.add(obj4);
                            }
                        }
                        c9261d3.m15406c(arrayList6);
                    } finally {
                    }
                }
                Boolean bool3 = Boolean.FALSE;
                interfaceC5122Z6.setValue(bool3);
                interfaceC5122Z7.setValue(bool3);
                interfaceC5040a.mo15a();
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int m11735w = AbstractC6577C.m11735w((C0396I) this.f8723o, (C0396I) this.f8724p, (C0966e) this.f8725q, (InterfaceC5122Z) this.f8726r);
                Integer valueOf = Integer.valueOf(m11735w);
                if (((C7368u) this.f8722n).containsKey(Integer.valueOf(m11735w))) {
                    return valueOf;
                }
                return null;
            default:
                C9181U7 c9181u7 = (C9181U7) this.f8722n;
                return AbstractC6904o.m12199B0(new C3998j(AbstractC6904o.m12205r0(AbstractC6904o.m12211x0(new C6898i(AbstractC1147p.m2292D0(c9181u7.f38641c.f37998f.f30205n), false, new C9888h(i8, c9181u7)), new C9032E1((C9193W1) this.f8723o, i9)), new C7267i0((EnumC9348m0) this.f8724p, (EnumC9257d) this.f8725q, (String) this.f8726r, 29)), new C9661I0(12), 1));
        }
    }
}
