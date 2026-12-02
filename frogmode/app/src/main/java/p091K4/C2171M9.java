package p091K4;

import com.anilili.data.model.ProviderData;
import com.anilili.data.model.SubtitleItem;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0917p;
import p050F6.AbstractC1145n;
import p050F6.C1127I;
import p100L4.EnumC2795B;
import p100L4.EnumC2884d2;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p423w7.C11852i;
import p442z0.AbstractC12295c;

/* renamed from: K4.M9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2171M9 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f7900m;

    public /* synthetic */ C2171M9(int i8) {
        this.f7900m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str;
        String obj2;
        C7045l m12323b;
        String str2;
        String obj3;
        String str3;
        Integer m12394L0;
        Object obj4;
        List<StackTraceElement> list;
        C0900B c0900b = C0900B.f3255a;
        String str4 = "";
        r8 = false;
        boolean z8 = false;
        r8 = false;
        boolean z9 = false;
        switch (this.f7900m) {
            case 0:
                C2157L9 c2157l9 = (C2157L9) obj;
                AbstractC5444k.m9028h(c2157l9, "it");
                return Boolean.valueOf(c2157l9.f7837d != null);
            case 1:
                AbstractC5444k.m9028h((List) obj, "it");
                return Boolean.valueOf(!r14.isEmpty());
            case 2:
                C0917p c0917p = (C0917p) obj;
                AbstractC5444k.m9028h(c0917p, "<destruct>");
                String str5 = (String) c0917p.f3280o;
                if (!AbstractC7049p.m12354c1(str5) && !AbstractC5444k.m9023c(str5, "jpn")) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case 3:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                String str6 = (String) ((C1127I) c7045l.m12317a()).get(1);
                String m4164d = AbstractC2017B9.m4164d(str6, "data-src");
                String str7 = AbstractC7049p.m12340O0(m4164d, "kwik", true) ? m4164d : null;
                if (str7 == null) {
                    return null;
                }
                String m4164d2 = AbstractC2017B9.m4164d(str6, "data-fansub");
                Integer m12394L02 = AbstractC7056w.m12394L0(AbstractC2017B9.m4164d(str6, "data-resolution"));
                String lowerCase = AbstractC2017B9.m4164d(str6, "data-audio").toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                return new C2584qa(str7, m4164d2, m12394L02, AbstractC7049p.m12354c1(lowerCase) ? "jpn" : lowerCase, AbstractC2017B9.m4164d(str6, "data-av1").equals("1"));
            case 4:
                ProviderData providerData = (ProviderData) obj;
                AbstractC5444k.m9028h(providerData, "it");
                return providerData.getName();
            case 5:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "match");
                C7047n c7047n = AbstractC2017B9.f7277a;
                return new C2144Ka(AbstractC2017B9.m4166f((String) ((C1127I) c7045l2.m12317a()).get(1)), AbstractC2017B9.m4174n((String) ((C1127I) c7045l2.m12317a()).get(2)));
            case 6:
                C7045l c7045l3 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l3, "item");
                String str8 = (String) ((C1127I) c7045l3.m12317a()).get(1);
                C7045l m12323b2 = C2158La.f7850l.m12323b(str8, 0);
                if (m12323b2 == null || (str = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null || (obj2 = AbstractC7049p.m12333E1(str).toString()) == null) {
                    return null;
                }
                if (AbstractC7049p.m12354c1(obj2)) {
                    obj2 = null;
                }
                if (obj2 == null || (m12323b = C2158La.f7851m.m12323b(str8, 0)) == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null || (obj3 = AbstractC7049p.m12333E1(AbstractC2017B9.m4166f(C2158La.f7852n.m12327g(str2, ""))).toString()) == null) {
                    return null;
                }
                if (AbstractC7049p.m12354c1(obj3)) {
                    obj3 = null;
                }
                if (obj3 != null) {
                    return new C2130Ja(obj2, obj3);
                }
                return null;
            case 7:
                C2130Ja c2130Ja = (C2130Ja) obj;
                AbstractC5444k.m9028h(c2130Ja, "it");
                return c2130Ja.f7713a;
            case 8:
                SubtitleItem subtitleItem = (SubtitleItem) obj;
                AbstractC5444k.m9028h(subtitleItem, "it");
                return Boolean.valueOf(AbstractC7049p.m12340O0(subtitleItem.getLabel(), "sign", true));
            case 9:
                SubtitleItem subtitleItem2 = (SubtitleItem) obj;
                AbstractC5444k.m9028h(subtitleItem2, "it");
                return Boolean.valueOf(AbstractC7049p.m12340O0(subtitleItem2.getLabel(), "(AI)", true));
            case 10:
                C7045l c7045l4 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l4, "match");
                String str9 = (String) ((C1127I) c7045l4.m12317a()).get(1);
                AbstractC3487a.m6356w(16);
                return String.valueOf((char) Integer.parseInt(str9, 16));
            case 11:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C2460hc c2460hc = (C2460hc) obj;
                AbstractC5444k.m9028h(c2460hc, "it");
                return String.valueOf(c2460hc.m4671b());
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C11852i c11852i2 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i2, "$this$Json");
                c11852i2.f50154c = true;
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C2020Bc c2020Bc = (C2020Bc) obj;
                AbstractC5444k.m9028h(c2020Bc, "it");
                return c2020Bc.f7315a;
            case AbstractC12295c.f51960e /* 15 */:
                C2020Bc c2020Bc2 = (C2020Bc) obj;
                AbstractC5444k.m9028h(c2020Bc2, "it");
                return c2020Bc2.f7315a;
            case 16:
                C7045l c7045l5 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l5, "span");
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                List m12328h = C2048Dc.f7430g.m12328h(AbstractC2017B9.m4164d(c7045l5.m12319c(), "class"), 0);
                if (!(m12328h instanceof Collection) || !m12328h.isEmpty()) {
                    Iterator it = m12328h.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (AbstractC7056w.m12384B0((String) it.next(), "server", true)) {
                                z8 = true;
                            }
                        }
                    }
                }
                C7047n c7047n3 = AbstractC2017B9.f7277a;
                String m4174n = AbstractC2017B9.m4174n(c7045l5.m12319c());
                if (!z8 || AbstractC7049p.m12354c1(m4174n)) {
                    return null;
                }
                return m4174n;
            case 17:
                C2020Bc c2020Bc3 = (C2020Bc) obj;
                AbstractC5444k.m9028h(c2020Bc3, "it");
                return c2020Bc3.f7315a;
            case 18:
                C7045l c7045l6 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l6, "paragraph");
                C7047n c7047n4 = AbstractC2017B9.f7277a;
                C7045l m12323b3 = C2048Dc.f7428e.m12323b(AbstractC2017B9.m4174n(c7045l6.m12319c()), 0);
                if (m12323b3 == null || (str3 = (String) ((C1127I) m12323b3.m12317a()).get(1)) == null || (m12394L0 = AbstractC7056w.m12394L0(str3)) == null) {
                    return null;
                }
                return new C2006Ac(c7045l6.m12318b().f25935m, c7045l6.m12318b().f25936n + 1, m12394L0.intValue());
            case 19:
                C2020Bc c2020Bc4 = (C2020Bc) obj;
                AbstractC5444k.m9028h(c2020Bc4, "it");
                C7047n c7047n5 = C2048Dc.f7424a;
                return Boolean.valueOf(C2048Dc.m4216b(c2020Bc4.f7315a));
            case 20:
                C2020Bc c2020Bc5 = (C2020Bc) obj;
                AbstractC5444k.m9028h(c2020Bc5, "it");
                C7047n c7047n6 = C2048Dc.f7424a;
                String str10 = c2020Bc5.f7315a;
                AbstractC5444k.m9028h(str10, "url");
                try {
                    String host = new URI(str10).getHost();
                    if (host != null) {
                        str4 = host;
                    }
                    obj4 = Boolean.valueOf(AbstractC7049p.m12340O0(str4, "gdmirrorbot", true));
                } catch (Throwable th) {
                    obj4 = AbstractC4759u.m7903z(th);
                }
                Boolean bool = Boolean.FALSE;
                boolean z10 = obj4 instanceof C0913l;
                Object obj5 = obj4;
                if (z10) {
                    obj5 = bool;
                }
                return (Boolean) obj5;
            case 21:
                C7045l c7045l7 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l7, "it");
                return Integer.valueOf(c7045l7.m12318b().f25935m);
            case 22:
                C2202Oc c2202Oc = (C2202Oc) obj;
                AbstractC5444k.m9028h(c2202Oc, "it");
                return Integer.valueOf(c2202Oc.f8008a);
            case 23:
                C2202Oc c2202Oc2 = (C2202Oc) obj;
                AbstractC5444k.m9028h(c2202Oc2, "it");
                return Integer.valueOf(c2202Oc2.f8009b);
            case 24:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "<destruct>");
                return Boolean.valueOf(((Number) entry.getKey()).intValue() > 0);
            case 25:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry2, "<destruct>");
                return ((Number) entry2.getKey()).intValue() + ":" + AbstractC3487a.m6303G(((Number) entry2.getValue()).longValue(), -30000L, 30000L);
            case 26:
                EnumC2795B enumC2795B = (EnumC2795B) obj;
                AbstractC5444k.m9028h(enumC2795B, "it");
                return enumC2795B.f9869m;
            case 27:
                EnumC2884d2 enumC2884d2 = (EnumC2884d2) obj;
                AbstractC5444k.m9028h(enumC2884d2, "it");
                return enumC2884d2.f10365m;
            case 28:
                return "    at " + ((StackTraceElement) obj);
            default:
                Map.Entry entry3 = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry3, "<destruct>");
                Thread thread = (Thread) entry3.getKey();
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) entry3.getValue();
                StringBuilder sb = new StringBuilder("\"");
                sb.append(thread.getName());
                sb.append("\" state=");
                sb.append(thread.getState());
                sb.append('\n');
                AbstractC5444k.m9025e(stackTraceElementArr);
                if (120 >= stackTraceElementArr.length) {
                    list = AbstractC1145n.m2288v0(stackTraceElementArr);
                } else {
                    ArrayList arrayList = new ArrayList(120);
                    int i8 = 0;
                    for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                        arrayList.add(stackTraceElement);
                        i8++;
                        if (i8 == 120) {
                            list = arrayList;
                        }
                    }
                    list = arrayList;
                }
                for (StackTraceElement stackTraceElement2 : list) {
                    sb.append("    at ");
                    sb.append(stackTraceElement2);
                    sb.append('\n');
                }
                return sb.toString();
        }
    }
}
