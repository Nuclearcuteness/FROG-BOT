package p091K4;

import android.net.Uri;
import com.anilili.data.model.EpisodeItem;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.chromium.net.UrlRequest;
import org.json.JSONArray;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.EnumC0909h;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1122D;
import p050F6.C1127I;
import p050F6.C1157z;
import p109M4.C3057n0;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p125O4.C3392h3;
import p125O4.C3467y0;
import p125O4.EnumC3380f1;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p193W4.C5379n2;
import p193W4.C5395r2;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p304j$.time.OffsetDateTime;
import p304j$.util.concurrent.ConcurrentHashMap;
import p320k5.C9007B3;
import p320k5.C9115N3;
import p320k5.C9132P2;
import p320k5.C9154R7;
import p320k5.C9331k3;
import p320k5.C9396r3;
import p320k5.EnumC9351m3;
import p361p2.C10577r;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: K4.A1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1995A1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f7203m;

    /* renamed from: n */
    public final /* synthetic */ String f7204n;

    public /* synthetic */ C1995A1(String str, int i8) {
        this.f7203m = i8;
        this.f7204n = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v204, types: [E6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        Object m7903z;
        String str;
        int i8;
        String str2;
        int i9;
        Integer m12394L0;
        Object m7903z2;
        Object m7903z3;
        String host;
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        JSONArray optJSONArray2;
        JSONObject optJSONObject2;
        EnumC9351m3 enumC9351m3;
        Object m7903z4;
        C9331k3 c9331k3;
        String str3;
        String optString;
        String str4;
        String str5;
        int i10;
        int i11 = 0;
        C0900B c0900b = C0900B.f3255a;
        String str6 = this.f7204n;
        switch (this.f7203m) {
            case 0:
                C1122D c1122d = (C1122D) obj;
                AbstractC5444k.m9028h(c1122d, "it");
                try {
                    m7903z = new URI((String) c1122d.f3916b);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                URI uri = (URI) (m7903z instanceof C0913l ? null : m7903z);
                if (uri == null) {
                    i8 = 80;
                } else {
                    String host2 = uri.getHost();
                    if (host2 == null) {
                        host2 = "";
                    }
                    String m12363l1 = AbstractC7049p.m12363l1(host2, "www.");
                    String path = uri.getPath();
                    str = path != null ? path : "";
                    i8 = AbstractC7049p.m12340O0(m12363l1, "abyssplayer", false) ? 0 : AbstractC7049p.m12340O0(m12363l1, "vidmoly", false) ? 1 : AbstractC7049p.m12340O0(m12363l1, "gdmirror", false) ? 2 : AbstractC7049p.m12340O0(m12363l1, "vidcloud", false) ? 3 : AbstractC7049p.m12340O0(m12363l1, "emturbovid", false) ? 4 : !m12363l1.equals(str6) ? 20 : AbstractC7049p.m12340O0(str, "/aaa/pixel/", true) ? 40 : AbstractC7049p.m12340O0(str, "/aaa/down/", true) ? 100 : 50;
                }
                return Integer.valueOf(i8);
            case 1:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                C7047n c7047n = AbstractC2017B9.f7277a;
                String m4164d = AbstractC2017B9.m4164d(c7045l.m12319c(), "data-id");
                if (AbstractC7049p.m12354c1(m4164d)) {
                    m4164d = null;
                }
                if (m4164d != null) {
                    if ((AbstractC7056w.m12391I0(AbstractC2017B9.m4164d(c7045l.m12319c(), "data-version"), "dub", true) ? "dub" : "sub").equals(str6)) {
                        String m4164d2 = AbstractC2017B9.m4164d(c7045l.m12319c(), "data-mirror");
                        if (AbstractC7049p.m12354c1(m4164d2)) {
                            m4164d2 = "AnimeGG";
                        }
                        return new C0911j(m4164d, m4164d2);
                    }
                }
                return null;
            case 2:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "it");
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                return AbstractC2017B9.m4161a(str6, (String) ((C1127I) c7045l2.m12317a()).get(1));
            case 3:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "it");
                return Boolean.valueOf(str6 == null || AbstractC7056w.m12391I0(str7, str6.concat("/"), false));
            case 4:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "it");
                return AbstractC5147m.m8448s(AbstractC0203L.m519t("\n        (function () {\n          if (typeof window.__paheJob === 'undefined' || window.__paheJob !== '", str8, "') {\n            window.__paheJob = '", str8, "';\n            window.__paheOut = '';\n            fetch("), AbstractC5147m.m8443n("\"", AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str6, "\\", "\\\\", false), "\"", "\\\"", false), "\n", "", false), "\""), ", { headers: { 'X-Requested-With': 'XMLHttpRequest' } })\n              .then(function (r) { return r.text().then(function (t) { return r.status + '~~' + t; }); })\n              .then(function (v) { window.__paheOut = v; })\n              .catch(function (e) { window.__paheOut = '0~~' + e; });\n            return '';\n          }\n          return window.__paheOut || '';\n        })()\n        ");
            case 5:
                Integer num = null;
                C7045l c7045l3 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l3, "paragraph");
                C7047n c7047n3 = AbstractC2017B9.f7277a;
                String m4174n = AbstractC2017B9.m4174n(c7045l3.m12319c());
                C7045l m12323b = C2048Dc.f7429f.m12323b(m4174n, 0);
                if (m12323b != null) {
                    String upperCase = m12323b.m12319c().toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    str2 = AbstractC7056w.m12388F0(upperCase, "P", "p", false);
                } else {
                    str2 = null;
                }
                if (str2 == null || (m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12364m1(str2, "p"))) == null) {
                    i9 = 1;
                    if (AbstractC7056w.m12384B0(str2, "4K", true)) {
                        num = 2160;
                    }
                } else {
                    num = m12394L0;
                    i9 = 1;
                }
                return AbstractC6904o.m12211x0(C7047n.m12321c(C2048Dc.f7424a, c7045l3.m12319c()), new C2657w(str6, str2, num, AbstractC12295c.m19506A(EnumC0909h.f3266o, new C2268T9(m4174n, i9))));
            case 6:
                C7045l c7045l4 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l4, "iframe");
                C7047n c7047n4 = AbstractC2017B9.f7277a;
                String m4164d3 = AbstractC2017B9.m4164d(c7045l4.m12319c(), "src");
                if (AbstractC7049p.m12354c1(m4164d3)) {
                    m4164d3 = AbstractC2017B9.m4164d(c7045l4.m12319c(), "data-src");
                }
                if (AbstractC7049p.m12354c1(m4164d3)) {
                    m4164d3 = null;
                }
                if (m4164d3 != null) {
                    String m4161a = AbstractC2017B9.m4161a(str6, m4164d3);
                    try {
                        m7903z2 = new URI(m4161a);
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = null;
                    }
                    URI uri2 = (URI) m7903z2;
                    if (uri2 != null) {
                        String host3 = uri2.getHost();
                        if (host3 == null) {
                            host3 = "";
                        }
                        String m12363l12 = AbstractC7049p.m12363l1(host3, "www.");
                        if ((!AbstractC7056w.m12384B0(uri2.getScheme(), "http", true) && !AbstractC7056w.m12384B0(uri2.getScheme(), "https", true)) || AbstractC7049p.m12354c1(m12363l12) || AbstractC7056w.m12384B0(m4161a, str6, true)) {
                            return null;
                        }
                        Set<String> set = C2048Dc.f7434k;
                        if (!(set instanceof Collection) || !set.isEmpty()) {
                            for (String str9 : set) {
                                if (!m12363l12.equals(str9)) {
                                    if (AbstractC7056w.m12383A0(m12363l12, "." + str9, false)) {
                                    }
                                }
                            }
                        }
                        return new C2020Bc(m4161a, "", null);
                    }
                }
                return null;
            case 7:
                C7045l c7045l5 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l5, "iframe");
                C7047n c7047n5 = AbstractC2017B9.f7277a;
                String m4164d4 = AbstractC2017B9.m4164d(c7045l5.m12319c(), "src");
                if (AbstractC7049p.m12354c1(m4164d4)) {
                    m4164d4 = AbstractC2017B9.m4164d(c7045l5.m12319c(), "data-src");
                }
                if (AbstractC7049p.m12354c1(m4164d4)) {
                    m4164d4 = null;
                }
                if (m4164d4 != null) {
                    String m4161a2 = AbstractC2017B9.m4161a(str6, m4164d4);
                    try {
                        m7903z3 = new URI(m4161a2);
                    } catch (Throwable th3) {
                        m7903z3 = AbstractC4759u.m7903z(th3);
                    }
                    if (m7903z3 instanceof C0913l) {
                        m7903z3 = null;
                    }
                    URI uri3 = (URI) m7903z3;
                    if (uri3 != null && ((AbstractC7056w.m12384B0(uri3.getScheme(), "http", true) || AbstractC7056w.m12384B0(uri3.getScheme(), "https", true)) && (host = uri3.getHost()) != null && !AbstractC7049p.m12354c1(host) && !AbstractC7056w.m12384B0(m4161a2, str6, true))) {
                        return m4161a2;
                    }
                }
                return null;
            case 8:
                EnumC3380f1 enumC3380f1 = (EnumC3380f1) obj;
                if (enumC3380f1 != EnumC3380f1.f12203m) {
                    C3057n0.f11008a.m5415e("Episode download resend found no other source id=" + str6 + " outcome=" + enumC3380f1);
                    C3467y0 c3467y0 = C3467y0.f12539a;
                    C3467y0.m6267v(str6);
                }
                return c0900b;
            case 9:
                String str10 = (String) obj;
                AbstractC5444k.m9028h(str10, "it");
                String m12374w1 = AbstractC7049p.m12374w1(str10, "://", "");
                if (m12374w1.length() != 0) {
                    String m12376y1 = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                    String m12373v1 = AbstractC7049p.m12373v1('@', m12376y1, m12376y1);
                    String m12376y12 = AbstractC7049p.m12376y1(':', m12373v1, m12373v1);
                    Locale locale = Locale.ROOT;
                    String lowerCase = m12376y12.toLowerCase(locale);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    String m12363l13 = AbstractC7049p.m12363l1(lowerCase, "www.");
                    String lowerCase2 = str6.toLowerCase(locale);
                    AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                    String m12363l14 = AbstractC7049p.m12363l1(lowerCase2, "www.");
                    if (m12363l13.length() > 0 && !m12363l13.equals(m12363l14)) {
                        return m12363l13;
                    }
                }
                return null;
            case 10:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "response");
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                if (abstractC12477K == null || !c12476j.m19739e() || c12476j.m19738b().f52658b || abstractC12477K.mo2382e() > 262144 || abstractC12477K.mo2384l().mo6574j(262145L)) {
                    return null;
                }
                byte[] mo6577o = abstractC12477K.mo2384l().mo6577o();
                String str11 = ((C12505z) c12476j.f52600m.f5254b).f52740i;
                return new C3392h3(str6, str11, mo6577o, new C10577r().mo1600X(Uri.parse(str11), new ByteArrayInputStream(mo6577o)));
            case 11:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$clearAndSetSemantics");
                AbstractC3234v.m5635f(c3223k, str6);
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, str6 + " episodes first");
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C3223k c3223k3 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k3, "$this$semantics");
                AbstractC3234v.m5635f(c3223k3, str6);
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C7045l c7045l6 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l6, "tag");
                C7047n c7047n6 = AbstractC2017B9.f7277a;
                String m4164d5 = AbstractC2017B9.m4164d(c7045l6.m12319c(), "data-src");
                if (AbstractC7049p.m12354c1(m4164d5)) {
                    m4164d5 = AbstractC2017B9.m4164d(c7045l6.m12319c(), "src");
                }
                C12505z m19796k = C5395r2.f21932b.m19796k(m4164d5);
                if (m19796k != null) {
                    if (!m19796k.f52741j || !AbstractC5444k.m9023c(m19796k.f52735d, "storage.zonatmo.org") || !AbstractC7056w.m12391I0(m19796k.m19787b(), str6, false) || m19796k.f52733b.length() != 0 || m19796k.f52734c.length() != 0) {
                        m19796k = null;
                    }
                    if (m19796k != null) {
                        return m19796k.f52740i;
                    }
                }
                return null;
            case AbstractC12295c.f51960e /* 15 */:
                C3223k c3223k4 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k4, "$this$semantics");
                AbstractC3234v.m5635f(c3223k4, "Sort by " + str6);
                return c0900b;
            case 16:
                C5379n2 c5379n2 = (C5379n2) obj;
                return Boolean.valueOf(AbstractC7049p.m12340O0(c5379n2.f21845b, str6, true) || AbstractC7049p.m12340O0(c5379n2.f21846c, str6, true));
            case 17:
                List list = (List) obj;
                AbstractC5444k.m9028h(list, "row");
                return AbstractC0203L.m515p(new StringBuilder(), str6, "_grid_", ((EpisodeItem) AbstractC1147p.m2299K0(list)).getPipeId());
            case 18:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "ep");
                return AbstractC0203L.m515p(new StringBuilder(), str6, "_ep_", episodeItem.getPipeId());
            case 19:
                C3223k c3223k5 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k5, "$this$semantics");
                AbstractC3234v.m5635f(c3223k5, str6);
                return c0900b;
            case 20:
                C3223k c3223k6 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k6, "$this$semantics");
                AbstractC3234v.m5635f(c3223k6, str6);
                return c0900b;
            case 21:
                C3223k c3223k7 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k7, "$this$semantics");
                AbstractC3234v.m5635f(c3223k7, str6);
                return c0900b;
            case 22:
                C3223k c3223k8 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k8, "$this$semantics");
                AbstractC3234v.m5635f(c3223k8, str6);
                return c0900b;
            case 23:
                C3223k c3223k9 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k9, "$this$semantics");
                AbstractC3234v.m5637h(c3223k9, str6);
                return c0900b;
            case 24:
                C3223k c3223k10 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k10, "$this$semantics");
                AbstractC3234v.m5635f(c3223k10, str6);
                return c0900b;
            case 25:
                C3223k c3223k11 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k11, "$this$semantics");
                AbstractC3234v.m5635f(c3223k11, str6);
                return c0900b;
            case 26:
                return Boolean.valueOf(AbstractC5444k.m9023c(((C9132P2) obj).f38354e, str6));
            case 27:
                C12476J c12476j2 = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j2, "response");
                if (!c12476j2.m19739e()) {
                    throw new IllegalStateException(("Live status HTTP " + c12476j2.f52603p).toString());
                }
                AbstractC12477K abstractC12477K2 = c12476j2.f52606s;
                String m19744m = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                str = m19744m != null ? m19744m : "";
                String str12 = this.f7204n;
                AbstractC5444k.m9028h(str12, "league");
                JSONArray optJSONArray3 = new JSONObject(str).optJSONArray("events");
                if (optJSONArray3 == null) {
                    return C1157z.f3959m;
                }
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                ArrayList arrayList = new ArrayList();
                C6433e it = m6345m0.iterator();
                while (it.f25940o) {
                    JSONObject optJSONObject3 = optJSONArray3.optJSONObject(it.mo2221a());
                    if (optJSONObject3 != null && (optJSONArray = optJSONObject3.optJSONArray("competitions")) != null && (optJSONObject = optJSONArray.optJSONObject(i11)) != null && (optJSONArray2 = optJSONObject.optJSONArray("competitors")) != null && optJSONArray2.length() == 2) {
                        C6434f m6345m02 = AbstractC3487a.m6345m0(i11, optJSONArray2.length());
                        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m6345m02, 10));
                        C6433e it2 = m6345m02.iterator();
                        while (it2.f25940o) {
                            JSONObject optJSONObject4 = optJSONArray2.optJSONObject(it2.mo2221a());
                            JSONObject optJSONObject5 = optJSONObject4 != null ? optJSONObject4.optJSONObject("team") : null;
                            List<String> m2345h0 = AbstractC1148q.m2345h0("displayName", "shortDisplayName", "location", "name", "abbreviation");
                            ArrayList arrayList3 = new ArrayList();
                            for (String str13 : m2345h0) {
                                if (optJSONObject5 != null && (optString = optJSONObject5.optString(str13)) != null) {
                                    if (AbstractC7049p.m12354c1(optString)) {
                                        optString = null;
                                    }
                                    if (optString != null) {
                                        ConcurrentHashMap concurrentHashMap = C9396r3.f39652a;
                                        str3 = C9396r3.m15624c(optString);
                                        if (str3 == null) {
                                            arrayList3.add(str3);
                                        }
                                    }
                                }
                                str3 = null;
                                if (str3 == null) {
                                }
                            }
                            arrayList2.add(AbstractC1147p.m2337w1(arrayList3));
                        }
                        if (!arrayList2.isEmpty()) {
                            int size = arrayList2.size();
                            int i12 = 0;
                            while (i12 < size) {
                                Object obj2 = arrayList2.get(i12);
                                i12++;
                                if (((Set) obj2).isEmpty()) {
                                }
                            }
                        }
                        JSONObject optJSONObject6 = optJSONObject.optJSONObject("status");
                        if (optJSONObject6 == null) {
                            optJSONObject6 = optJSONObject3.optJSONObject("status");
                        }
                        if (optJSONObject6 != null && (optJSONObject2 = optJSONObject6.optJSONObject("type")) != null) {
                            String optString2 = optJSONObject2.optString("name");
                            String optString3 = optJSONObject2.optString("shortDetail");
                            if (AbstractC7049p.m12354c1(optString3)) {
                                optString3 = optJSONObject2.optString("description");
                            }
                            String str14 = optString3;
                            if (optJSONObject2.optBoolean("completed") || AbstractC5444k.m9023c(optJSONObject2.optString("state"), "post")) {
                                enumC9351m3 = EnumC9351m3.f39396p;
                            } else {
                                AbstractC5444k.m9025e(optString2);
                                if (AbstractC7049p.m12340O0(optString2, "POSTPONED", false) || AbstractC7049p.m12340O0(optString2, "CANCELED", false) || AbstractC7049p.m12340O0(optString2, "CANCELLED", false)) {
                                    enumC9351m3 = EnumC9351m3.f39397q;
                                } else {
                                    if (!AbstractC7049p.m12340O0(optString2, "DELAY", false)) {
                                        AbstractC5444k.m9025e(str14);
                                        if (!AbstractC7056w.m12391I0(str14, "Delay", true)) {
                                            if (AbstractC5444k.m9023c(optJSONObject2.optString("state"), "in")) {
                                                enumC9351m3 = EnumC9351m3.f39393m;
                                            } else if (AbstractC5444k.m9023c(optJSONObject2.optString("state"), "pre")) {
                                                enumC9351m3 = EnumC9351m3.f39394n;
                                            }
                                        }
                                    }
                                    enumC9351m3 = EnumC9351m3.f39395o;
                                }
                            }
                            EnumC9351m3 enumC9351m32 = enumC9351m3;
                            try {
                                m7903z4 = Long.valueOf(OffsetDateTime.parse(optJSONObject3.optString("date")).toEpochSecond());
                            } catch (Throwable th4) {
                                m7903z4 = AbstractC4759u.m7903z(th4);
                            }
                            if (m7903z4 instanceof C0913l) {
                                m7903z4 = null;
                            }
                            Long l8 = (Long) m7903z4;
                            if (l8 != null) {
                                long longValue = l8.longValue();
                                String optString4 = optJSONObject3.optString("id");
                                String str15 = !AbstractC7049p.m12354c1(optString4) ? optString4 : null;
                                if (str15 != null) {
                                    AbstractC5444k.m9025e(str14);
                                    c9331k3 = new C9331k3(str15, str12, longValue, enumC9351m32, arrayList2, str14);
                                    if (c9331k3 == null) {
                                        arrayList.add(c9331k3);
                                    }
                                    i11 = 0;
                                }
                            }
                        }
                    }
                    c9331k3 = null;
                    if (c9331k3 == null) {
                    }
                    i11 = 0;
                }
                return arrayList;
            case 28:
                C7045l c7045l7 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l7, "match");
                String m12319c = c7045l7.m12319c();
                C7045l m12323b2 = C9115N3.f38270k.m12323b(m12319c, 0);
                if (m12323b2 != null && (str4 = (String) AbstractC1147p.m2302N0(2, m12323b2.m12317a())) != null) {
                    C9115N3 c9115n3 = C9115N3.f38260a;
                    String m15233b = C9115N3.m15233b(str6, C9115N3.m15240j(str4));
                    if (m15233b != null) {
                        try {
                            String host4 = new URI(m15233b).getHost();
                            if (host4 == null) {
                                host4 = "";
                            }
                            String lowerCase3 = host4.toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                            str5 = lowerCase3;
                        } catch (Throwable th5) {
                            str5 = AbstractC4759u.m7903z(th5);
                        }
                        String str16 = str5 instanceof C0913l ? "" : str5;
                        if (AbstractC7049p.m12340O0(str16, "api.cdnlivetv", false)) {
                            i10 = 130;
                        } else if (AbstractC7049p.m12340O0(str16, "wideiptv", false) || AbstractC7049p.m12340O0(str16, "bluetier", false)) {
                            i10 = 125;
                        } else if (AbstractC7049p.m12340O0(m12319c, "id=\"thatframe\"", true) || AbstractC7049p.m12340O0(m12319c, "id='thatframe'", true)) {
                            i10 = 110;
                        } else if (AbstractC7049p.m12340O0(m12319c, "class=\"video", true) || AbstractC7049p.m12340O0(m12319c, "class='video", true)) {
                            i10 = 100;
                        } else {
                            List list2 = C9115N3.f38266g;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    if (AbstractC7049p.m12340O0(str16, (CharSequence) it3.next(), false)) {
                                        i10 = 80;
                                    }
                                }
                            }
                            i10 = 1;
                        }
                        return new C9007B3(m15233b, i10);
                    }
                }
                return null;
            default:
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : (List) obj) {
                    if (!AbstractC5444k.m9023c(((C9154R7) obj3).f38483a.f38554a, str6)) {
                        arrayList4.add(obj3);
                    }
                }
                return arrayList4;
        }
    }
}
