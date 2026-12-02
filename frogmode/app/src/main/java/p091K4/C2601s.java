package p091K4;

import com.anilili.data.model.SubtitleItem;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p026D.C0482E;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.C1122D;
import p050F6.C1127I;
import p100L4.C2792A;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p259d7.C6901l;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p300i5.AbstractC7972S3;
import p311j5.AbstractC8939a;
import p442z0.AbstractC12295c;

/* renamed from: K4.s */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2601s implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f9349m;

    public /* synthetic */ C2601s(int i8) {
        this.f9349m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C7045l m12323b;
        String str;
        C7045l m12323b2;
        String str2;
        Integer m12394L0;
        String str3;
        String str4;
        Object obj2;
        C7045l m12323b3;
        String str5;
        String str6;
        Object m7903z;
        String m4647b;
        C3591m m5105j;
        int i8 = 0;
        r12 = false;
        boolean z8 = false;
        switch (this.f9349m) {
            case 0:
                Throwable th = (Throwable) obj;
                AbstractC5444k.m9028h(th, "it");
                return th.getCause();
            case 1:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "it");
                return (String) ((C1127I) c7045l.m12317a()).get(1);
            case 2:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "match");
                String str7 = (String) ((C1127I) c7045l2.m12317a()).get(1);
                Integer m12394L02 = AbstractC7056w.m12394L0((String) ((C1127I) c7045l2.m12317a()).get(2));
                if (m12394L02 != null) {
                    int intValue = m12394L02.intValue();
                    Integer m12394L03 = AbstractC7056w.m12394L0((String) ((C1127I) c7045l2.m12317a()).get(3));
                    if (m12394L03 != null) {
                        int intValue2 = m12394L03.intValue();
                        List m12369r1 = AbstractC7049p.m12369r1((CharSequence) ((C1127I) c7045l2.m12317a()).get(4), new char[]{'|'}, 0, 6);
                        if (m12369r1.size() == intValue2) {
                            String m12326f = AbstractC2049E.f7439c.m12326f(new C0163k(m12369r1, 3, new C0482E(intValue, 2)), str7);
                            AbstractC5444k.m9028h(m12326f, "value");
                            StringBuilder sb = new StringBuilder(m12326f.length());
                            while (i8 < m12326f.length()) {
                                char charAt = m12326f.charAt(i8);
                                if (charAt != '\\' || i8 == AbstractC7049p.m12348W0(m12326f)) {
                                    sb.append(charAt);
                                    i8++;
                                } else {
                                    char charAt2 = m12326f.charAt(i8 + 1);
                                    if (charAt2 == '\"' || charAt2 == '\'' || charAt2 == '\\') {
                                        sb.append(charAt2);
                                    } else if (charAt2 == 'n') {
                                        sb.append('\n');
                                    } else if (charAt2 == 'r') {
                                        sb.append('\r');
                                    } else if (charAt2 != 't') {
                                        sb.append(charAt);
                                        sb.append(charAt2);
                                    } else {
                                        sb.append('\t');
                                    }
                                    i8 += 2;
                                }
                            }
                            return sb.toString();
                        }
                    }
                }
                return null;
            case 3:
                C7045l c7045l3 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l3, "it");
                return (String) ((C1127I) c7045l3.m12317a()).get(1);
            case 4:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            case 5:
                C7045l c7045l4 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l4, "match");
                EnumC7048o enumC7048o = EnumC7048o.f28389n;
                C7045l m12323b4 = AbstractC8939a.m14909c("<a\\b[^>]*>").m12323b(c7045l4.m12319c(), 0);
                if (m12323b4 == null || (m12323b = AbstractC8939a.m14909c("/anime/([^/?#]+)").m12323b(AbstractC2017B9.m4164d(m12323b4.m12319c(), "href"), 0)) == null || (str = (String) ((C1127I) m12323b.m12317a()).get(1)) == null || (m12323b2 = AbstractC8939a.m14907a("-(\\d+)$").m12323b(str, 0)) == null || (str2 = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null || (m12394L0 = AbstractC7056w.m12394L0(str2)) == null) {
                    return null;
                }
                int intValue3 = m12394L0.intValue();
                C7045l m12323b5 = AbstractC8939a.m14909c("<p\\b[^>]*class=[\"'][^\"']*\\btext-sm\\b[^\"']*[\"'][^>]*>([\\s\\S]*?)</p>").m12323b(c7045l4.m12319c(), 0);
                String m4174n = (m12323b5 == null || (str4 = (String) ((C1127I) m12323b5.m12317a()).get(1)) == null) ? null : AbstractC2017B9.m4174n(str4);
                str3 = m4174n != null ? m4174n : "";
                if (AbstractC7049p.m12354c1(str3)) {
                    str3 = AbstractC7056w.m12389G0(str, '-', ' ');
                }
                return new C2476j0(str, intValue3, str3);
            case 6:
                int intValue4 = ((Integer) obj).intValue();
                return AbstractC0203L.m510k(intValue4, intValue4, "p", ": media(page: ", ", perPage: 25) { nodes { id } }");
            case 7:
                return AbstractC0203L.m513n("$id", ((Integer) obj).intValue(), ": Int");
            case 8:
                int intValue5 = ((Integer) obj).intValue();
                return AbstractC0203L.m510k(intValue5, intValue5, "delete", ": DeleteMediaListEntry(id: $id", ") { deleted }");
            case 9:
                int intValue6 = ((Integer) obj).intValue();
                return AbstractC0203L.m510k(intValue6, intValue6, "$id", ": Int, $lists", ": [String]");
            case 10:
                C1122D c1122d = (C1122D) obj;
                int i9 = c1122d.f3915a;
                str3 = ((C2289V4) c1122d.f3916b).f8286c ? ", status: PLANNING, hiddenFromStatusLists: true" : "";
                StringBuilder m517r = AbstractC0203L.m517r(i9, i9, "set", ": SaveMediaListEntry(mediaId: $id", ", customLists: $lists");
                m517r.append(i9);
                m517r.append(str3);
                m517r.append(") { id }");
                return m517r.toString();
            case 11:
                return AbstractC0203L.m513n("$id", ((Integer) obj).intValue(), ": Int");
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int intValue7 = ((Integer) obj).intValue();
                return AbstractC0203L.m510k(intValue7, intValue7, "save", ": SaveMediaListEntry(mediaId: $id", ", status: PLANNING) { id status }");
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return AbstractC0203L.m513n("$id", ((Integer) obj).intValue(), ": Int");
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int intValue8 = ((Integer) obj).intValue();
                return AbstractC0203L.m510k(intValue8, intValue8, "show", ": SaveMediaListEntry(mediaId: $id", ", hiddenFromStatusLists: false) { id }");
            case AbstractC12295c.f51960e /* 15 */:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "<destruct>");
                return ", $" + ((String) entry.getKey()) + ": " + ((C0911j) entry.getValue()).f3268m;
            case 16:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "name");
                return ", " + str8 + ": $" + str8;
            case 17:
                C2631u1 c2631u1 = (C2631u1) obj;
                AbstractC5444k.m9028h(c2631u1, "it");
                return c2631u1.f9446a;
            case 18:
                C7045l c7045l5 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l5, "article");
                String str9 = (String) ((C1127I) c7045l5.m12317a()).get(1);
                C6901l c6901l = new C6901l(C7047n.m12321c(AbstractC2051E1.f7450e, str9));
                while (true) {
                    if (c6901l.hasNext()) {
                        obj2 = c6901l.next();
                        C7047n c7047n = AbstractC2017B9.f7277a;
                        List m12328h = AbstractC8939a.m14907a("\\s+").m12328h(AbstractC2017B9.m4164d(((C7045l) obj2).m12319c(), "class"), 0);
                        if (!(m12328h instanceof Collection) || !m12328h.isEmpty()) {
                            Iterator it = m12328h.iterator();
                            while (it.hasNext()) {
                                if (AbstractC7056w.m12384B0((String) it.next(), "lnk-blk", true)) {
                                }
                            }
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C7045l c7045l6 = (C7045l) obj2;
                if (c7045l6 != null) {
                    C7047n c7047n2 = AbstractC2017B9.f7277a;
                    String m4164d = AbstractC2017B9.m4164d(c7045l6.m12319c(), "href");
                    if (AbstractC7049p.m12354c1(m4164d)) {
                        m4164d = null;
                    }
                    if (m4164d != null && (m12323b3 = AbstractC2051E1.f7451f.m12323b(str9, 0)) != null && (str5 = (String) ((C1127I) m12323b3.m12317a()).get(1)) != null) {
                        String m4174n2 = AbstractC2017B9.m4174n(str5);
                        if (AbstractC7049p.m12354c1(m4174n2)) {
                            m4174n2 = null;
                        }
                        if (m4174n2 != null) {
                            return new C2023C1(m4164d, m4174n2);
                        }
                    }
                }
                return null;
            case 19:
                C2023C1 c2023c1 = (C2023C1) obj;
                AbstractC5444k.m9028h(c2023c1, "it");
                return c2023c1.f7337a;
            case 20:
                C1122D c1122d2 = (C1122D) obj;
                AbstractC5444k.m9028h(c1122d2, "it");
                return Integer.valueOf(c1122d2.f3915a);
            case 21:
                C7045l c7045l7 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l7, "iframe");
                C7047n c7047n3 = AbstractC2017B9.f7277a;
                String m4164d2 = AbstractC2017B9.m4164d(c7045l7.m12319c(), "src");
                if (AbstractC7049p.m12354c1(m4164d2)) {
                    m4164d2 = AbstractC2017B9.m4164d(c7045l7.m12319c(), "data-src");
                }
                String obj3 = AbstractC7049p.m12333E1(m4164d2).toString();
                if (obj3.length() <= 0) {
                    obj3 = null;
                }
                if (obj3 == null) {
                    return null;
                }
                return AbstractC2017B9.m4161a("https://animedekho.app", obj3);
            case 22:
                C7045l c7045l8 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l8, "tag");
                C7047n c7047n4 = AbstractC2017B9.f7277a;
                String obj4 = AbstractC7049p.m12333E1(AbstractC2017B9.m4164d(c7045l8.m12319c(), "src")).toString();
                if (AbstractC7049p.m12340O0(obj4, ".mp4", true)) {
                    return obj4;
                }
                return null;
            case 23:
                C7045l c7045l9 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l9, "it");
                return Integer.valueOf(c7045l9.m12318b().f25936n);
            case 24:
                C7045l c7045l10 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l10, "match");
                Object obj5 = ((C1127I) c7045l10.m12317a()).get(1);
                if (AbstractC7049p.m12354c1((String) obj5)) {
                    obj5 = null;
                }
                String str10 = (String) obj5;
                if (str10 != null) {
                    return new C0911j(str10, Integer.valueOf(c7045l10.m12318b().f25936n));
                }
                return null;
            case 25:
                C7045l c7045l11 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l11, "tag");
                C7047n c7047n5 = AbstractC2017B9.f7277a;
                String m4164d3 = AbstractC2017B9.m4164d(c7045l11.m12319c(), "class");
                EnumC7048o enumC7048o2 = EnumC7048o.f28389n;
                if (AbstractC8939a.m14909c("(?:^|\\s)server-items(?:\\s|$)").m12322a(m4164d3) && !AbstractC7049p.m12354c1(AbstractC2017B9.m4164d(c7045l11.m12319c(), "data-id"))) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 26:
                C7045l c7045l12 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l12, "match");
                String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC2017B9.m4166f((String) ((C1127I) c7045l12.m12317a()).get(1)), "\\u0026", "&", true), "\\/", "/", false);
                String m4166f = AbstractC2017B9.m4166f((String) ((C1127I) c7045l12.m12317a()).get(2));
                if (AbstractC7049p.m12354c1(m4166f)) {
                    m4166f = "Subtitle";
                }
                String str11 = m4166f;
                return new SubtitleItem(m12388F0, str11, AbstractC7972S3.m13573D(str11), (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null);
            case 27:
                C7045l c7045l13 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l13, "article");
                String str12 = (String) ((C1127I) c7045l13.m12317a()).get(1);
                C7045l m12323b6 = AbstractC2436g2.f8822b.m12323b(str12, 0);
                if (m12323b6 != null) {
                    C7047n c7047n6 = AbstractC2017B9.f7277a;
                    String m4164d4 = AbstractC2017B9.m4164d(m12323b6.m12319c(), "href");
                    if (!AbstractC7049p.m12340O0(m4164d4, "/anime/", false)) {
                        m4164d4 = null;
                    }
                    if (m4164d4 != null) {
                        String obj6 = AbstractC7049p.m12333E1(AbstractC2017B9.m4166f(AbstractC2017B9.m4164d(m12323b6.m12319c(), "title"))).toString();
                        if (AbstractC7049p.m12354c1(obj6)) {
                            obj6 = null;
                        }
                        if (obj6 != null) {
                            C7045l m12323b7 = AbstractC2436g2.f8823c.m12323b(str12, 0);
                            String obj7 = (m12323b7 == null || (str6 = (String) ((C1127I) m12323b7.m12317a()).get(1)) == null) ? null : AbstractC7049p.m12333E1(str6).toString();
                            return new C2422f2(m4164d4, obj6, obj7 != null ? obj7 : "");
                        }
                    }
                }
                return null;
            case 28:
                C2422f2 c2422f2 = (C2422f2) obj;
                AbstractC5444k.m9028h(c2422f2, "it");
                return c2422f2.f8774a;
            default:
                C7045l c7045l14 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l14, "option");
                String obj8 = AbstractC7049p.m12333E1((String) ((C1127I) c7045l14.m12317a()).get(1)).toString();
                if (obj8.length() < 16) {
                    obj8 = null;
                }
                if (obj8 != null) {
                    try {
                        C3591m c3591m = C3591m.f12992p;
                        m5105j = C2792A.m5105j(obj8);
                    } catch (Throwable th2) {
                        m7903z = AbstractC4759u.m7903z(th2);
                    }
                    if (m5105j == null) {
                        throw new IllegalArgumentException("Invalid Base64");
                    }
                    m7903z = new String(m5105j.mo6604r(), AbstractC7034a.f28352a);
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    String str13 = (String) m7903z;
                    if (str13 != null && (m4647b = AbstractC2436g2.m4647b(str13)) != null) {
                        C7047n c7047n7 = AbstractC2017B9.f7277a;
                        String obj9 = AbstractC7049p.m12333E1(AbstractC2017B9.m4174n((String) ((C1127I) c7045l14.m12317a()).get(2))).toString();
                        if (AbstractC7049p.m12354c1(obj9)) {
                            obj9 = AbstractC2436g2.m4646a(m4647b);
                        }
                        return new C2408e2(obj9, m4647b);
                    }
                }
                return null;
        }
    }
}
