package p178U7;

import java.net.URL;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p169T7.AbstractC4587d;
import p304j$.util.stream.Collector;
import p403u3.C11272S;

/* renamed from: U7.i */
/* loaded from: classes3.dex */
public abstract class AbstractC4814i {

    /* renamed from: a */
    public static final String[] f19073a = {"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* renamed from: b */
    public static final Pattern f19074b = Pattern.compile("^/(?>(?>\\.\\.?/)+)");

    /* renamed from: c */
    public static final Pattern f19075c = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+-.]*:");

    /* renamed from: d */
    public static final Pattern f19076d = Pattern.compile("[\\x00-\\x1f]*");

    /* renamed from: e */
    public static final C11272S f19077e = new C11272S((Supplier) new C4807b(1));

    /* renamed from: a */
    public static void m7968a(C4813h c4813h, C4813h c4813h2) {
        String m7967b = c4813h2.m7967b();
        AbstractC4587d.m7631I(c4813h.f19070a);
        c4813h.f19070a.append((Object) m7967b);
    }

    /* renamed from: b */
    public static void m7969b(String str, StringBuilder sb, boolean z8) {
        int length = str.length();
        int i8 = 0;
        boolean z9 = false;
        boolean z10 = false;
        while (i8 < length) {
            int codePointAt = str.codePointAt(i8);
            if (codePointAt == 32 || codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13 || codePointAt == 160) {
                if ((!z8 || z9) && !z10) {
                    sb.append(' ');
                    z10 = true;
                }
            } else if (codePointAt != 8203 && codePointAt != 173) {
                sb.appendCodePoint(codePointAt);
                z9 = true;
                z10 = false;
            }
            i8 += Character.charCount(codePointAt);
        }
    }

    /* renamed from: c */
    public static StringBuilder m7970c() {
        return (StringBuilder) f19077e.m18496A();
    }

    /* renamed from: d */
    public static boolean m7971d(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m7972e(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    /* renamed from: f */
    public static boolean m7973f(char c6) {
        if (c6 < 'a' || c6 > 'z') {
            return c6 >= 'A' && c6 <= 'Z';
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m7974g(String str) {
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            for (int i8 = 0; i8 < length; i8++) {
                if (!m7977j(str.codePointAt(i8))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m7975h(char c6) {
        return c6 >= '0' && c6 <= '9';
    }

    /* renamed from: i */
    public static boolean m7976i(char c6) {
        if (m7975h(c6)) {
            return true;
        }
        if (c6 < 'a' || c6 > 'f') {
            return c6 >= 'A' && c6 <= 'F';
        }
        return true;
    }

    /* renamed from: j */
    public static boolean m7977j(int i8) {
        return i8 == 32 || i8 == 9 || i8 == 10 || i8 == 12 || i8 == 13;
    }

    /* renamed from: k */
    public static String m7978k(String str, List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return "";
        }
        String obj = it.next().toString();
        if (!it.hasNext()) {
            return obj;
        }
        StringBuilder m7970c = m7970c();
        AbstractC4587d.m7631I(m7970c);
        m7970c.append((Object) obj);
        while (it.hasNext()) {
            Object next = it.next();
            m7970c.append(str);
            m7970c.append(next);
        }
        return m7980m(m7970c);
    }

    /* renamed from: l */
    public static Collector m7979l(final String str) {
        return Collector.CC.m14488of(new Supplier() { // from class: U7.d
            @Override // java.util.function.Supplier
            public final Object get() {
                return new C4813h(str);
            }
        }, new C4810e(), new C4811f(), new C4812g(0), new Collector.Characteristics[0]);
    }

    /* renamed from: m */
    public static String m7980m(StringBuilder sb) {
        AbstractC4587d.m7631I(sb);
        String sb2 = sb.toString();
        if (sb.length() <= 8192) {
            sb.delete(0, sb.length());
            f19077e.m18508O(sb);
        }
        return sb2;
    }

    /* renamed from: n */
    public static URL m7981n(URL url, String str) {
        String replaceAll = f19076d.matcher(str).replaceAll("");
        if (replaceAll.startsWith("?")) {
            replaceAll = url.getPath() + replaceAll;
        }
        URL url2 = new URL(url, replaceAll);
        String replaceFirst = f19074b.matcher(url2.getFile()).replaceFirst("/");
        if (url2.getRef() != null) {
            StringBuilder m518s = AbstractC0203L.m518s(replaceFirst, "#");
            m518s.append(url2.getRef());
            replaceFirst = m518s.toString();
        }
        return new URL(url2.getProtocol(), url2.getHost(), url2.getPort(), replaceFirst);
    }
}
