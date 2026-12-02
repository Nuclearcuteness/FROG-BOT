package p005A4;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.accessibility.AccessibilityManager;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.io.File;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlRequest;
import p004A3.C0145s;
import p008B.AbstractC0203L;
import p015B6.C0364b;
import p015B6.C0368f;
import p026D.C0482E;
import p039E4.AbstractC0855q;
import p039E4.C0827c;
import p039E4.C0837h;
import p039E4.C0853p;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p066H4.C1457j;
import p066H4.C1466s;
import p078J.C1883t;
import p091K4.AbstractC2017B9;
import p091K4.AbstractC2209P5;
import p091K4.C1995A1;
import p091K4.C2020Bc;
import p091K4.C2048Dc;
import p091K4.C2062Ec;
import p091K4.C2177N1;
import p091K4.C2382c4;
import p091K4.C2501kb;
import p091K4.C2531n;
import p091K4.C2590r2;
import p109M4.C3057n0;
import p125O4.AbstractC3272F1;
import p125O4.C3312P1;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p140Q3.AbstractC3656a;
import p141Q4.C3678b;
import p141Q4.C3679c;
import p150R4.AbstractC3780G1;
import p159S4.C4148g;
import p167T4.C4538M;
import p167T4.C4556c0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p193W4.C5257D0;
import p193W4.C5274J;
import p193W4.C5363j2;
import p193W4.C5379n2;
import p193W4.C5411w;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p219Z4.C5841y;
import p222a.AbstractC5852a;
import p228a5.C5945M0;
import p248c5.C6535S;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p322k7.C9528m0;
import p342n0.EnumC10262u;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.C10516Y;
import p359p0.C10532h;
import p377r0.InterfaceC10742d;
import p395t2.AbstractC10980c;
import p407v.C11363c;
import p423w7.C11869z;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: A4.k */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0163k implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f584m;

    /* renamed from: n */
    public final /* synthetic */ Object f585n;

    /* renamed from: o */
    public final /* synthetic */ Object f586o;

    public /* synthetic */ C0163k(int i8, Object obj, String str) {
        this.f584m = i8;
        this.f586o = str;
        this.f585n = obj;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str;
        C11869z m6806m;
        Integer m6803j;
        Object obj2;
        Object m7903z;
        C12476J m2010f;
        C7045l m12323b;
        int i8;
        int m12351Z0;
        String m5841b;
        String m1923d;
        C4538M c4538m;
        Object obj3;
        Object obj4;
        int i9 = 3;
        boolean z8 = false;
        r5 = false;
        boolean z9 = false;
        int i10 = 0;
        switch (this.f584m) {
            case 0:
                return new File((File) this.f585n, ((String) this.f586o) + "-" + ((Integer) obj).intValue() + ".json");
            case 1:
                C0364b c0364b = (C0364b) obj;
                AbstractC5444k.m9028h(c0364b, "area");
                InterfaceC5042c interfaceC5042c = ((C0368f) this.f585n).f1276T;
                if (interfaceC5042c != null) {
                    z8 = ((Boolean) interfaceC5042c.mo350c(c0364b)).booleanValue();
                } else {
                    Float f8 = (Float) this.f586o;
                    if (f8 == null || c0364b.f1248c.m8386f() < f8.floatValue()) {
                        z8 = true;
                    }
                }
                return Boolean.valueOf(z8);
            case 2:
                long longValue = ((Long) obj).longValue();
                C9528m0 c9528m0 = ((C1466s) this.f585n).f5117r;
                float f9 = longValue;
                long longValue2 = ((Long) this.f586o).longValue();
                if (longValue2 < 1) {
                    longValue2 = 1;
                }
                C1457j c1457j = new C1457j(Float.valueOf(f9 / longValue2));
                c9528m0.getClass();
                c9528m0.m15773k(null, c1457j);
                return C0900B.f3255a;
            case 3:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "token");
                String m12319c = c7045l.m12319c();
                C0482E c0482e = (C0482E) this.f586o;
                int i11 = c0482e.f1710n;
                if (2 > i11 || i11 >= 37) {
                    String obj5 = new StringBuilder((CharSequence) m12319c).reverse().toString();
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    while (i12 < obj5.length()) {
                        char charAt = obj5.charAt(i12);
                        int i15 = i14 + 1;
                        i13 += (int) (Math.pow(i11, i14) * (((Integer) ((LinkedHashMap) c0482e.f1711o).get(Character.valueOf(charAt))) != null ? r7.intValue() : 0));
                        i12++;
                        i14 = i15;
                    }
                    i10 = i13;
                } else {
                    Integer m12393K0 = AbstractC7056w.m12393K0(i11, m12319c);
                    if (m12393K0 != null) {
                        i10 = m12393K0.intValue();
                    }
                }
                String str2 = (String) AbstractC1147p.m2302N0(i10, (List) this.f585n);
                if (str2 == null) {
                    str2 = "";
                }
                return str2.length() == 0 ? c7045l.m12319c() : str2;
            case 4:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "match");
                String m12319c2 = c7045l2.m12319c();
                if (!AbstractC2017B9.m4164d(m12319c2, "kind").equalsIgnoreCase("subtitles")) {
                    return null;
                }
                String m4164d = AbstractC2017B9.m4164d(m12319c2, "src");
                if (AbstractC7049p.m12354c1(m4164d)) {
                    m4164d = null;
                }
                if (m4164d == null) {
                    return null;
                }
                String m4164d2 = AbstractC2017B9.m4164d(m12319c2, "label");
                if (AbstractC7049p.m12354c1(m4164d2)) {
                    m4164d2 = "Subtitle";
                }
                String str3 = m4164d2;
                String m4161a = AbstractC2017B9.m4161a((String) this.f586o, m4164d);
                String m4164d3 = AbstractC2017B9.m4164d(m12319c2, "srclang");
                if (AbstractC7049p.m12354c1(m4164d3)) {
                    ((C2382c4) this.f585n).getClass();
                    m4164d3 = C2382c4.m4528H(str3);
                }
                return new SubtitleItem(m4161a, str3, m4164d3, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null);
            case 5:
                C7045l c7045l3 = (C7045l) obj;
                int i16 = c7045l3.m12318b().f25935m - 3000;
                if (i16 < 0) {
                    i16 = 0;
                }
                String substring = ((String) this.f586o).substring(i16, c7045l3.m12318b().f25935m);
                AbstractC5444k.m9027g(substring, "substring(...)");
                C7045l c7045l4 = (C7045l) AbstractC6904o.m12209v0(C7047n.m12321c((C7047n) this.f585n, substring));
                return new C2590r2((String) ((C1127I) c7045l3.m12317a()).get(1), (c7045l4 == null || (str = (String) ((C1127I) c7045l4.m12317a()).get(1)) == null) ? AbstractC7056w.m12389G0((String) ((C1127I) c7045l3.m12317a()).get(1), '-', ' ') : AbstractC7056w.m12388F0(str, "\\'", "'", false));
            case 6:
                AbstractC5444k.m9028h((C11869z) obj, "it");
                C11869z c11869z = (C11869z) this.f585n;
                String m6807n = AbstractC3656a.m6807n("fileId", c11869z);
                if (m6807n == null) {
                    m6807n = "";
                }
                String m6807n2 = AbstractC3656a.m6807n("ticket", c11869z);
                String str4 = m6807n2 != null ? m6807n2 : "";
                if (m6807n.length() == 0 || str4.length() == 0) {
                    return null;
                }
                Double m6802i = AbstractC3656a.m6802i("wait_time", c11869z);
                Thread.sleep(((long) ((m6802i != null ? m6802i.doubleValue() : 5.0d) * 1000)) + 500);
                String m515p = AbstractC0203L.m515p(new StringBuilder("https://api.streamtape.com/file/dl?file="), m6807n, "&ticket=", str4);
                C2501kb c2501kb = (C2501kb) this.f586o;
                C11869z m4729i = c2501kb.m4729i(m515p);
                if (m4729i == null || (m6803j = AbstractC3656a.m6803j("status", m4729i)) == null || m6803j.intValue() != 200) {
                    Thread.sleep(2000L);
                    m4729i = c2501kb.m4729i(m515p);
                }
                if (m4729i == null || (m6806m = AbstractC3656a.m6806m("result", m4729i)) == null) {
                    return null;
                }
                return AbstractC3656a.m6807n("url", m6806m);
            case 7:
                C2020Bc c2020Bc = (C2020Bc) obj;
                AbstractC5444k.m9028h(c2020Bc, "it");
                C2062Ec c2062Ec = (C2062Ec) this.f586o;
                ((C2177N1) this.f585n).getClass();
                return C2177N1.m4329l(c2020Bc, c2062Ec.f7493b);
            case 8:
                String str5 = "";
                C2020Bc c2020Bc2 = (C2020Bc) obj;
                AbstractC5444k.m9028h(c2020Bc2, "link");
                C7047n c7047n = C2048Dc.f7424a;
                String str6 = (String) this.f586o;
                String str7 = c2020Bc2.f7315a;
                AbstractC5444k.m9028h(str7, "url");
                try {
                    URI uri = new URI(str7);
                    URI uri2 = new URI(str6);
                    String host = uri.getHost();
                    if (host == null) {
                        host = "";
                    }
                    String host2 = uri2.getHost();
                    if (host2 == null) {
                        host2 = "";
                    }
                    if (host.equalsIgnoreCase(host2)) {
                        String path = uri.getPath();
                        if (path == null) {
                            path = "";
                        }
                        if (AbstractC7056w.m12391I0(path, "/embed/", true)) {
                            z9 = true;
                        }
                    }
                    obj2 = Boolean.valueOf(z9);
                } catch (Throwable th) {
                    obj2 = AbstractC4759u.m7903z(th);
                }
                Boolean bool = Boolean.FALSE;
                boolean z10 = obj2 instanceof C0913l;
                Object obj6 = obj2;
                if (z10) {
                    obj6 = bool;
                }
                if (!((Boolean) obj6).booleanValue()) {
                    return null;
                }
                C2177N1 c2177n1 = (C2177N1) this.f585n;
                c2177n1.getClass();
                try {
                    C12472F c12472f = new C12472F();
                    c12472f.m19719i(str7);
                    c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                    c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*");
                    c12472f.m19715e("Referer", str6);
                    c12472f.m19714d();
                    m2010f = c2177n1.f7919a.m19710b(c12472f.m19712b()).m2010f();
                } catch (Throwable th2) {
                    m7903z = AbstractC4759u.m7903z(th2);
                }
                try {
                    if (!m2010f.m19739e()) {
                        throw new IllegalStateException(("ToonHub embed HTTP " + m2010f.f52603p).toString());
                    }
                    String str8 = ((C12505z) m2010f.f52600m.f5254b).f52740i;
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m != null) {
                        str5 = m19744m;
                    }
                    String str9 = (String) AbstractC6904o.m12206s0(AbstractC6904o.m12211x0(C7047n.m12321c(C2048Dc.f7425b, str5), new C1995A1(str8, 7)));
                    if (str9 == null) {
                        throw new IllegalStateException("ToonHub embed has no player iframe");
                    }
                    m7903z = C2177N1.m4329l(C2020Bc.m4177a(c2020Bc2, str9, null, 6), str8);
                    m2010f.close();
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        C3057n0.f11008a.m5419t("ToonHub player unwrap failed server=".concat(c2020Bc2.f7316b), m1988a);
                    }
                    return (StreamItem) (m7903z instanceof C0913l ? null : m7903z);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC3488b.m6408s(m2010f, th3);
                        throw th4;
                    }
                }
            case 9:
                String str10 = (String) obj;
                AbstractC5444k.m9028h(str10, "line");
                ((C5455v) this.f585n).f22111m++;
                ArrayDeque arrayDeque = (ArrayDeque) this.f586o;
                if (arrayDeque.size() == 160) {
                    arrayDeque.removeFirst();
                }
                arrayDeque.addLast(str10);
                return C0900B.f3255a;
            case 10:
                int intValue = ((Integer) obj).intValue();
                String str11 = (String) this.f586o;
                String str12 = (String) this.f585n;
                if (intValue == 0) {
                    return AbstractC5147m.m8428G(str11, ".", str12);
                }
                return str11 + "." + str12 + "." + intValue;
            case 11:
                String str13 = (String) obj;
                String m17932n = AbstractC10980c.m17932n(str13, "line", str13);
                if (m17932n.length() == 0) {
                    return str13;
                }
                boolean m12391I0 = AbstractC7056w.m12391I0(m17932n, "#", false);
                C3312P1 c3312p1 = (C3312P1) this.f586o;
                C12505z c12505z = (C12505z) this.f585n;
                if (!m12391I0) {
                    String m5841b2 = AbstractC3272F1.m5841b(m17932n, c12505z, c3312p1);
                    return m5841b2 == null ? str13 : AbstractC7056w.m12388F0(str13, m17932n, m5841b2, false);
                }
                if (!AbstractC3272F1.f11802a.contains(AbstractC7049p.m12376y1(':', m17932n, m17932n)) || (m12323b = AbstractC3272F1.f11804c.m12323b(str13, 0)) == null || (m12351Z0 = AbstractC7049p.m12351Z0(str13, '\"', (i8 = m12323b.m12318b().f25936n + 1), 4)) < 0) {
                    return str13;
                }
                String substring2 = str13.substring(i8, m12351Z0);
                AbstractC5444k.m9027g(substring2, "substring(...)");
                if (AbstractC7049p.m12354c1(substring2) || (m5841b = AbstractC3272F1.m5841b(substring2, c12505z, c3312p1)) == null) {
                    return str13;
                }
                String substring3 = str13.substring(0, i8);
                AbstractC5444k.m9027g(substring3, "substring(...)");
                String substring4 = str13.substring(m12351Z0);
                AbstractC5444k.m9027g(substring4, "substring(...)");
                return AbstractC5147m.m8428G(substring3, m5841b, substring4);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C7045l c7045l5 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l5, "match");
                String str14 = (String) ((C1127I) c7045l5.m12317a()).get(1);
                return ((Set) this.f585n).contains(str14) ? AbstractC5147m.m8448s(new StringBuilder("\\r"), (String) this.f586o, str14) : c7045l5.m12319c();
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C2531n c2531n = (C2531n) obj;
                AbstractC5444k.m9028h(c2531n, "solution");
                if (((AtomicBoolean) this.f585n).compareAndSet(false, true)) {
                    ((InterfaceC5042c) this.f586o).mo350c(c2531n);
                }
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                final AccessibilityManager accessibilityManager = (AccessibilityManager) this.f585n;
                if (accessibilityManager == null) {
                    return new C3678b();
                }
                final InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f586o;
                AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: Q4.a
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z11) {
                        interfaceC5122Z.setValue(Boolean.valueOf(AbstractC5852a.m9654Q(accessibilityManager)));
                    }
                };
                accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
                interfaceC5122Z.setValue(Boolean.valueOf(AbstractC5852a.m9654Q(accessibilityManager)));
                return new C0145s(accessibilityManager, i9, accessibilityStateChangeListener);
            case AbstractC12295c.f51960e /* 15 */:
                String str15 = (String) obj;
                AbstractC5444k.m9028h(str15, "name");
                C0854p0 c0854p0 = (C0854p0) this.f585n;
                AbstractC5444k.m9028h(c0854p0, "entry");
                C0853p c0853p = C0853p.f3034a;
                String m1915d = c0853p.m1915d(str15);
                if (m1915d == null) {
                    m1915d = null;
                } else {
                    c0853p.m1918n(m1915d, c0854p0, true);
                }
                if (m1915d == null) {
                    return null;
                }
                AbstractC3780G1.m7015c((InterfaceC5122Z) this.f586o, false);
                return m1915d;
            case 16:
                ((Boolean) obj).booleanValue();
                ((InterfaceC5042c) this.f585n).mo350c((C0827c) this.f586o);
                return C0900B.f3255a;
            case 17:
                C0827c c0827c = (C0827c) this.f585n;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f586o;
                String str16 = (String) obj;
                AbstractC5444k.m9028h(str16, "name");
                C0853p c0853p2 = C0853p.f3034a;
                String str17 = c0827c.f2971a;
                synchronized (c0853p2) {
                    try {
                        AbstractC5444k.m9028h(str17, "from");
                        C0827c m1910i = C0853p.m1910i(str17);
                        if (m1910i != null) {
                            m1923d = AbstractC0855q.m1923d(str16);
                            if (m1923d != null) {
                                if (!m1923d.equals(m1910i.f2971a)) {
                                    if (AbstractC0855q.m1921b(m1923d).equals(AbstractC0855q.m1921b(m1910i.f2971a)) || C0853p.m1910i(m1923d) == null) {
                                        C0837h m1895c = C0853p.f3043j.m1896d(m1910i.f2971a).m1895c(m1923d);
                                        Iterator it = m1910i.f2972b.iterator();
                                        while (it.hasNext()) {
                                            int i17 = ((C0854p0) it.next()).f3045a;
                                            C7047n c7047n2 = AbstractC2209P5.f8035a;
                                            if (i17 >= 0) {
                                                m1895c = m1895c.m1894a(i17, m1923d);
                                            }
                                        }
                                        Iterable<C0827c> iterable = (Iterable) C0853p.f3039f.getValue();
                                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                                        for (C0827c c0827c2 : iterable) {
                                            if (c0827c2 == m1910i) {
                                                c0827c2 = C0827c.m1883a(c0827c2, m1923d, null, 6);
                                            }
                                            arrayList.add(c0827c2);
                                        }
                                        C0853p.m1914o(arrayList, m1895c);
                                        C3057n0.f11008a.m5415e("Custom list renamed titles=" + m1910i.f2972b.size());
                                    }
                                }
                            }
                        }
                        m1923d = null;
                    } finally {
                    }
                }
                if (m1923d == null) {
                    return null;
                }
                interfaceC5040a.mo15a();
                return m1923d;
            case 18:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((InterfaceC5044e) this.f585n).mo3i((EpisodeItem) this.f586o, bool2);
                return C0900B.f3255a;
            case 19:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "episode");
                C4148g c4148g = (C4148g) this.f586o;
                ((InterfaceC5046g) this.f585n).mo358l(Integer.valueOf(c4148g.f15387h), "auto", c4148g.f15382c.getApi(), episodeItem.getDisplayNumber());
                return C0900B.f3255a;
            case 20:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                Boolean valueOf = Boolean.valueOf(enumC10262u.m16368b() || enumC10262u.m16367a());
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f586o;
                interfaceC5122Z2.setValue(valueOf);
                if (((Boolean) interfaceC5122Z2.getValue()).booleanValue() && (c4538m = (C4538M) this.f585n) != null) {
                    c4538m.f17558c.mo15a();
                }
                return C0900B.f3255a;
            case 21:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                C4556c0 c4556c0 = (C4556c0) this.f585n;
                C10532h c10532h = c4556c0.f17670a;
                long j8 = c4556c0.f17671b;
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f586o;
                AbstractC10303E.m16452f(interfaceC10742d, c10532h, 0L, AbstractC3489c.m6465j((int) (((int) (j8 >> 32)) - C10333c.m16533f(((C10333c) interfaceC5122Z3.getValue()).f44133a)), (int) (((int) (j8 & 4294967295L)) - C10333c.m16534g(((C10333c) interfaceC5122Z3.getValue()).f44133a))), c4556c0.f17672c, 0.0f, null, 1, 486);
                return C0900B.f3255a;
            case 22:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                if (((C3679c) this.f585n).m6847i()) {
                    ((InterfaceC5042c) this.f586o).mo350c(Boolean.valueOf(enumC10262u2.m16368b()));
                }
                return C0900B.f3255a;
            case 23:
                C5363j2 c5363j2 = (C5363j2) this.f585n;
                C7045l c7045l6 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l6, "row");
                try {
                    obj3 = new URI(c5363j2.f21768c).resolve((String) ((C1127I) c7045l6.m12317a()).get(1)).toString();
                } catch (Throwable th5) {
                    obj3 = AbstractC4759u.m7903z(th5);
                }
                boolean z11 = obj3 instanceof C0913l;
                Object obj7 = obj3;
                if (z11) {
                    obj7 = null;
                }
                String str18 = (String) obj7;
                if (str18 == null) {
                    return null;
                }
                try {
                    obj4 = new URI(str18);
                } catch (Throwable th6) {
                    obj4 = AbstractC4759u.m7903z(th6);
                }
                boolean z12 = obj4 instanceof C0913l;
                Object obj8 = obj4;
                if (z12) {
                    obj8 = null;
                }
                URI uri3 = (URI) obj8;
                if (uri3 == null) {
                    return null;
                }
                C5257D0 c5257d0 = C5257D0.f21180a;
                String m8764l = C5257D0.m8764l((String) ((C1127I) c7045l6.m12317a()).get(2));
                if (!AbstractC5444k.m9023c(uri3.getScheme(), "https") || !AbstractC5444k.m9023c(uri3.getHost(), (String) this.f586o)) {
                    return null;
                }
                String path2 = uri3.getPath();
                AbstractC5444k.m9027g(path2, "getPath(...)");
                if (!AbstractC7049p.m12340O0(path2, "/manga/", false)) {
                    String path3 = uri3.getPath();
                    AbstractC5444k.m9027g(path3, "getPath(...)");
                    if (!AbstractC7049p.m12340O0(path3, "/series/", false)) {
                        return null;
                    }
                }
                if (AbstractC7049p.m12354c1(m8764l)) {
                    return null;
                }
                return new C0911j(m8764l, str18);
            case 24:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue = bool3.booleanValue();
                ((InterfaceC5122Z) this.f586o).setValue(bool3);
                ((SharedPreferences) this.f585n).edit().putBoolean("calendar", booleanValue).apply();
                return C0900B.f3255a;
            case 25:
                ((C5274J) this.f585n).m8799m((C5411w) this.f586o, ((Integer) obj).intValue());
                return C0900B.f3255a;
            case 26:
                C5379n2 c5379n2 = (C5379n2) obj;
                AbstractC5444k.m9028h(c5379n2, "it");
                ((C5274J) this.f585n).m8800n(c5379n2);
                int i18 = AbstractC5343e2.f21676c;
                C5130d0 c5130d0 = (C5130d0) this.f586o;
                AbstractC5343e2.m8830o(c5130d0, c5130d0.m8389f() + 1);
                return C0900B.f3255a;
            case 27:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                C5841y c5841y = (C5841y) this.f585n;
                c5841y.m9624i((Context) this.f586o);
                return new C1883t(i9, c5841y);
            case 28:
                String str19 = (String) obj;
                AbstractC5444k.m9028h(str19, "it");
                ((InterfaceC5122Z) this.f586o).setValue(null);
                ((C5945M0) this.f585n).m9853i(str19);
                return C0900B.f3255a;
            default:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                float abs = (Math.abs(((C6535S) this.f585n).m11477a()) * 0.060000002f) + 0.94f;
                c10516y.m16930l(abs);
                c10516y.m16931m(abs);
                c10516y.m16921a(((Number) ((C11363c) this.f586o).m18567d()).floatValue());
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C0163k(Object obj, int i8, Object obj2) {
        this.f584m = i8;
        this.f585n = obj;
        this.f586o = obj2;
    }
}
