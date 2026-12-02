package p449z7;

import java.util.ArrayList;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1149r;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: z7.y */
/* loaded from: classes.dex */
public final class C12504y {

    /* renamed from: a */
    public String f52723a;

    /* renamed from: d */
    public String f52726d;

    /* renamed from: f */
    public final ArrayList f52728f;

    /* renamed from: g */
    public ArrayList f52729g;

    /* renamed from: h */
    public String f52730h;

    /* renamed from: b */
    public String f52724b = "";

    /* renamed from: c */
    public String f52725c = "";

    /* renamed from: e */
    public int f52727e = -1;

    public C12504y() {
        ArrayList arrayList = new ArrayList();
        this.f52728f = arrayList;
        arrayList.add("");
    }

    /* renamed from: a */
    public final void m19774a(String str) {
        AbstractC5444k.m9028h(str, "pathSegment");
        m19783j(str, 0, str.length(), false, false);
    }

    /* renamed from: b */
    public final void m19775b(String str) {
        AbstractC5444k.m9028h(str, "pathSegments");
        int i8 = 0;
        while (true) {
            int m936f = AbstractC0387c.m936f(i8, str.length(), str, "/\\");
            String str2 = str;
            m19783j(str2, i8, m936f, m936f < str.length(), false);
            i8 = m936f + 1;
            if (i8 > str2.length()) {
                return;
            } else {
                str = str2;
            }
        }
    }

    /* renamed from: c */
    public final void m19776c(String str, String str2) {
        AbstractC5444k.m9028h(str, "name");
        if (this.f52729g == null) {
            this.f52729g = new ArrayList();
        }
        ArrayList arrayList = this.f52729g;
        AbstractC5444k.m9025e(arrayList);
        arrayList.add(C12481b.m19747c(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false));
        ArrayList arrayList2 = this.f52729g;
        AbstractC5444k.m9025e(arrayList2);
        arrayList2.add(str2 != null ? C12481b.m19747c(0, 0, 219, str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false) : null);
    }

    /* renamed from: d */
    public final C12505z m19777d() {
        ArrayList arrayList;
        String str = this.f52723a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String m19750h = C12481b.m19750h(0, 0, 7, this.f52724b);
        String m19750h2 = C12481b.m19750h(0, 0, 7, this.f52725c);
        String str2 = this.f52726d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int m19778e = m19778e();
        ArrayList arrayList2 = this.f52728f;
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size = arrayList2.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList2.get(i8);
            i8++;
            arrayList3.add(C12481b.m19750h(0, 0, 7, (String) obj));
        }
        ArrayList arrayList4 = this.f52729g;
        if (arrayList4 != null) {
            ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
            int size2 = arrayList4.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList4.get(i9);
                i9++;
                String str3 = (String) obj2;
                arrayList5.add(str3 != null ? C12481b.m19750h(0, 0, 3, str3) : null);
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        String str4 = this.f52730h;
        return new C12505z(str, m19750h, m19750h2, str2, m19778e, arrayList3, arrayList, str4 != null ? C12481b.m19750h(0, 0, 7, str4) : null, toString());
    }

    /* renamed from: e */
    public final int m19778e() {
        int i8 = this.f52727e;
        if (i8 != -1) {
            return i8;
        }
        String str = this.f52723a;
        AbstractC5444k.m9025e(str);
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: f */
    public final void m19779f(String str) {
        AbstractC5444k.m9028h(str, "encodedPath");
        if (!AbstractC7056w.m12391I0(str, "/", false)) {
            throw new IllegalArgumentException("unexpected encodedPath: ".concat(str).toString());
        }
        m19784k(0, str.length(), str);
    }

    /* renamed from: g */
    public final void m19780g(String str) {
        this.f52729g = str != null ? C12481b.m19751i(C12481b.m19747c(0, 0, 211, str, " \"'<>#", true)) : null;
    }

    /* renamed from: h */
    public final void m19781h(String str) {
        AbstractC5444k.m9028h(str, "host");
        String m9580X = AbstractC5779a.m9580X(C12481b.m19750h(0, 0, 7, str));
        if (m9580X == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        this.f52726d = m9580X;
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0212, code lost:
    
        if (r3 < 65536) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        if (r14 == ':') goto L40;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19782i(C12505z c12505z, String str) {
        int i8;
        char c6;
        char c8;
        int m936f;
        char c9;
        int i9;
        int i10;
        int i11;
        int m936f2;
        char charAt;
        String str2 = str;
        AbstractC5444k.m9028h(str2, "input");
        byte[] bArr = AbstractC0387c.f1313a;
        int m945o = AbstractC0387c.m945o(0, str2.length(), str2);
        int m946p = AbstractC0387c.m946p(m945o, str2.length(), str2);
        int i12 = -1;
        if (m946p - m945o >= 2) {
            char charAt2 = str2.charAt(m945o);
            char c10 = 'a';
            if ((AbstractC5444k.m9029i(charAt2, 97) >= 0 && AbstractC5444k.m9029i(charAt2, 122) <= 0) || (AbstractC5444k.m9029i(charAt2, 65) >= 0 && AbstractC5444k.m9029i(charAt2, 90) <= 0)) {
                i8 = m945o + 1;
                while (true) {
                    if (i8 >= m946p) {
                        break;
                    }
                    char charAt3 = str2.charAt(i8);
                    if ((c10 <= charAt3 && charAt3 < '{') || (('A' <= charAt3 && charAt3 < '[') || (('0' <= charAt3 && charAt3 < ':') || charAt3 == '+' || charAt3 == '-' || charAt3 == '.'))) {
                        i8++;
                        c10 = 'a';
                    }
                }
            }
        }
        i8 = -1;
        if (i8 != -1) {
            if (AbstractC7056w.m12390H0(m945o, str2, "https:", true)) {
                this.f52723a = "https";
                m945o += 6;
            } else {
                if (!AbstractC7056w.m12390H0(m945o, str2, "http:", true)) {
                    StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String substring = str2.substring(0, i8);
                    AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb.append(substring);
                    sb.append('\'');
                    throw new IllegalArgumentException(sb.toString());
                }
                this.f52723a = "http";
                m945o += 5;
            }
        } else {
            if (c12505z == null) {
                throw new IllegalArgumentException(AbstractC5147m.m8427F("Expected URL scheme 'http' or 'https' but no scheme was found for ", str2.length() > 6 ? AbstractC7049p.m12332D1(6, str2).concat("...") : str2));
            }
            this.f52723a = c12505z.f52732a;
        }
        int i13 = m945o;
        int i14 = 0;
        while (true) {
            c6 = '/';
            c8 = '\\';
            if (i13 >= m946p || !((charAt = str2.charAt(i13)) == '\\' || charAt == '/')) {
                break;
            }
            i14++;
            i13++;
        }
        char c11 = '?';
        char c12 = '#';
        if (i14 < 2 && c12505z != null) {
            if (AbstractC5444k.m9023c(c12505z.f52732a, this.f52723a)) {
                this.f52724b = c12505z.m19790e();
                this.f52725c = c12505z.m19786a();
                this.f52726d = c12505z.f52735d;
                this.f52727e = c12505z.f52736e;
                ArrayList arrayList = this.f52728f;
                arrayList.clear();
                arrayList.addAll(c12505z.m19788c());
                if (m945o == m946p || str2.charAt(m945o) == '#') {
                    m19780g(c12505z.m19789d());
                }
                c9 = '?';
                m936f2 = AbstractC0387c.m936f(m945o, m946p, str2, "?#");
                m19784k(m945o, m936f2, str2);
                if (m936f2 < m946p && str2.charAt(m936f2) == c9) {
                    int m937g = AbstractC0387c.m937g(str2, '#', m936f2, m946p);
                    this.f52729g = C12481b.m19751i(C12481b.m19747c(m936f2 + 1, m937g, 208, str2, " \"'<>#", true));
                    m936f2 = m937g;
                }
                if (m936f2 < m946p || str2.charAt(m936f2) != '#') {
                }
                this.f52730h = C12481b.m19747c(m936f2 + 1, m946p, 176, str2, "", true);
                return;
            }
        }
        int i15 = m945o + i14;
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            m936f = AbstractC0387c.m936f(i15, m946p, str2, "@/\\?#");
            char charAt4 = m936f != m946p ? str2.charAt(m936f) : (char) 65535;
            if (charAt4 == 65535 || charAt4 == c12 || charAt4 == c6 || charAt4 == c8 || charAt4 == c11) {
                break;
            }
            if (charAt4 == '@') {
                if (z9) {
                    i11 = m936f;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.f52725c);
                    sb2.append("%40");
                    str2 = str;
                    sb2.append(C12481b.m19747c(i15, i11, 240, str2, " \"':;<=>@[]^`{}|/\\?#", true));
                    this.f52725c = sb2.toString();
                } else {
                    int m937g2 = AbstractC0387c.m937g(str2, ':', i15, m936f);
                    String m19747c = C12481b.m19747c(i15, m937g2, 240, str2, " \"':;<=>@[]^`{}|/\\?#", true);
                    if (z8) {
                        m19747c = AbstractC0203L.m515p(new StringBuilder(), this.f52724b, "%40", m19747c);
                    }
                    this.f52724b = m19747c;
                    if (m937g2 != m936f) {
                        int i16 = m937g2 + 1;
                        i11 = m936f;
                        this.f52725c = C12481b.m19747c(i16, i11, 240, str, " \"':;<=>@[]^`{}|/\\?#", true);
                        z9 = true;
                    } else {
                        i11 = m936f;
                    }
                    str2 = str;
                    z8 = true;
                }
                i15 = i11 + 1;
                c11 = '?';
                c12 = '#';
                c6 = '/';
                c8 = '\\';
            }
        }
        int i17 = i15;
        c9 = '?';
        int i18 = i17;
        while (true) {
            if (i18 >= m936f) {
                i9 = m936f;
                break;
            }
            char charAt5 = str2.charAt(i18);
            if (charAt5 == '[') {
                do {
                    i18++;
                    if (i18 >= m936f) {
                        break;
                    }
                } while (str2.charAt(i18) != ']');
            } else if (charAt5 == ':') {
                i9 = i18;
                break;
            }
            i18++;
        }
        int i19 = i9 + 1;
        if (i19 < m936f) {
            this.f52726d = AbstractC5779a.m9580X(C12481b.m19750h(i17, i9, 4, str2));
            try {
                i10 = Integer.parseInt(C12481b.m19747c(i19, m936f, 248, str2, "", false));
                if (1 <= i10) {
                }
            } catch (NumberFormatException unused) {
            }
            i10 = -1;
            this.f52727e = i10;
            if (i10 == -1) {
                StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                String substring2 = str2.substring(i19, m936f);
                AbstractC5444k.m9027g(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                sb3.append(substring2);
                sb3.append('\"');
                throw new IllegalArgumentException(sb3.toString().toString());
            }
        } else {
            this.f52726d = AbstractC5779a.m9580X(C12481b.m19750h(i17, i9, 4, str2));
            String str3 = this.f52723a;
            AbstractC5444k.m9025e(str3);
            if (str3.equals("http")) {
                i12 = 80;
            } else if (str3.equals("https")) {
                i12 = 443;
            }
            this.f52727e = i12;
        }
        if (this.f52726d == null) {
            StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
            String substring3 = str2.substring(i17, i9);
            AbstractC5444k.m9027g(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
            sb4.append(substring3);
            sb4.append('\"');
            throw new IllegalArgumentException(sb4.toString().toString());
        }
        m945o = m936f;
        m936f2 = AbstractC0387c.m936f(m945o, m946p, str2, "?#");
        m19784k(m945o, m936f2, str2);
        if (m936f2 < m946p) {
            int m937g3 = AbstractC0387c.m937g(str2, '#', m936f2, m946p);
            this.f52729g = C12481b.m19751i(C12481b.m19747c(m936f2 + 1, m937g3, 208, str2, " \"'<>#", true));
            m936f2 = m937g3;
        }
        if (m936f2 < m946p) {
        }
    }

    /* renamed from: j */
    public final void m19783j(String str, int i8, int i9, boolean z8, boolean z9) {
        String m19747c = C12481b.m19747c(i8, i9, 240, str, " \"<>^`{}|/\\?#", z9);
        if (m19747c.equals(".") || m19747c.equalsIgnoreCase("%2e")) {
            return;
        }
        boolean equals = m19747c.equals("..");
        ArrayList arrayList = this.f52728f;
        if (equals || m19747c.equalsIgnoreCase("%2e.") || m19747c.equalsIgnoreCase(".%2e") || m19747c.equalsIgnoreCase("%2e%2e")) {
            if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                arrayList.add("");
                return;
            } else {
                arrayList.set(arrayList.size() - 1, "");
                return;
            }
        }
        if (((CharSequence) AbstractC5147m.m8441l(1, arrayList)).length() == 0) {
            arrayList.set(arrayList.size() - 1, m19747c);
        } else {
            arrayList.add(m19747c);
        }
        if (z8) {
            arrayList.add("");
        }
    }

    /* renamed from: k */
    public final void m19784k(int i8, int i9, String str) {
        if (i8 == i9) {
            return;
        }
        char charAt = str.charAt(i8);
        ArrayList arrayList = this.f52728f;
        if (charAt == '/' || charAt == '\\') {
            arrayList.clear();
            arrayList.add("");
            i8++;
        } else {
            arrayList.set(arrayList.size() - 1, "");
        }
        int i10 = i8;
        while (i10 < i9) {
            int m936f = AbstractC0387c.m936f(i10, i9, str, "/\\");
            boolean z8 = m936f < i9;
            String str2 = str;
            m19783j(str2, i10, m936f, z8, true);
            if (z8) {
                i10 = m936f + 1;
                str = str2;
            } else {
                str = str2;
                i10 = m936f;
            }
        }
    }

    /* renamed from: l */
    public final void m19785l(String str) {
        if (str.equalsIgnoreCase("http")) {
            this.f52723a = "http";
        } else {
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            this.f52723a = "https";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        if (r1 != r3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f52723a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.f52724b.length() > 0 || this.f52725c.length() > 0) {
            sb.append(this.f52724b);
            if (this.f52725c.length() > 0) {
                sb.append(':');
                sb.append(this.f52725c);
            }
            sb.append('@');
        }
        String str2 = this.f52726d;
        if (str2 != null) {
            if (AbstractC7049p.m12341P0(str2, ':')) {
                sb.append('[');
                sb.append(this.f52726d);
                sb.append(']');
            } else {
                sb.append(this.f52726d);
            }
        }
        int i8 = -1;
        if (this.f52727e != -1 || this.f52723a != null) {
            int m19778e = m19778e();
            String str3 = this.f52723a;
            if (str3 != null) {
                if (str3.equals("http")) {
                    i8 = 80;
                } else if (str3.equals("https")) {
                    i8 = 443;
                }
            }
            sb.append(':');
            sb.append(m19778e);
        }
        ArrayList arrayList = this.f52728f;
        AbstractC5444k.m9028h(arrayList, "<this>");
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            sb.append('/');
            sb.append((String) arrayList.get(i9));
        }
        if (this.f52729g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.f52729g;
            AbstractC5444k.m9025e(arrayList2);
            C12481b.m19752j(arrayList2, sb);
        }
        if (this.f52730h != null) {
            sb.append('#');
            sb.append(this.f52730h);
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
