package p449z7;

import java.io.IOException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p043F.C0964c;
import p050F6.C1120B;
import p050F6.C1157z;
import p100L4.C2792A;
import p136P7.C3567C;
import p136P7.C3569E;
import p136P7.C3588j;
import p136P7.C3591m;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: z7.H */
/* loaded from: classes.dex */
public abstract class AbstractC12474H {
    /* renamed from: a */
    public static void m19723a(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(AbstractC0387c.m940j("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i8), str).toString());
            }
        }
    }

    /* renamed from: b */
    public static void m19724b(String str, String str2) {
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(AbstractC0387c.m940j("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i8), str2));
                sb.append(AbstractC0387c.m948r(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: e */
    public static EnumC12479M m19725e(String str) {
        AbstractC5444k.m9028h(str, "javaName");
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return EnumC12479M.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return EnumC12479M.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return EnumC12479M.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return EnumC12479M.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return EnumC12479M.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C12502w m19726f(SSLSession sSLSession) {
        List list;
        Certificate[] localCertificates;
        Certificate[] peerCertificates;
        List list2 = C1157z.f3959m;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        C12492m m19753e = C12492m.f52673b.m19753e(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        EnumC12479M m19725e = m19725e(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        if (peerCertificates != null) {
            list = AbstractC0387c.m943m(Arrays.copyOf(peerCertificates, peerCertificates.length));
            localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                list2 = AbstractC0387c.m943m(Arrays.copyOf(localCertificates, localCertificates.length));
            }
            return new C12502w(m19725e, m19753e, list2, new C0964c(1, list));
        }
        list = list2;
        localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
        }
        return new C12502w(m19725e, m19753e, list2, new C0964c(1, list));
    }

    /* renamed from: g */
    public static C12468B m19727g(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        Matcher matcher = C12468B.f52508d.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(AbstractC0203L.m508i('\"', "No subtype found for: \"", str).toString());
        }
        String group = matcher.group(1);
        AbstractC5444k.m9027g(group, "typeSubtype.group(1)");
        Locale locale = Locale.US;
        String m516q = AbstractC0203L.m516q(locale, "US", group, locale, "this as java.lang.String).toLowerCase(locale)");
        String group2 = matcher.group(2);
        AbstractC5444k.m9027g(group2, "typeSubtype.group(2)");
        AbstractC5444k.m9027g(group2.toLowerCase(locale), "this as java.lang.String).toLowerCase(locale)");
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = C12468B.f52509e.matcher(str);
        int end = matcher.end();
        while (end < str.length()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                String substring = str.substring(end);
                AbstractC5444k.m9027g(substring, "this as java.lang.String).substring(startIndex)");
                sb.append(substring);
                sb.append("\" for: \"");
                throw new IllegalArgumentException(AbstractC5147m.m8447r(sb, str, '\"').toString());
            }
            String group3 = matcher2.group(1);
            if (group3 == null) {
                end = matcher2.end();
            } else {
                String group4 = matcher2.group(2);
                if (group4 == null) {
                    group4 = matcher2.group(3);
                } else if (AbstractC7056w.m12391I0(group4, "'", false) && AbstractC7056w.m12383A0(group4, "'", false) && group4.length() > 2) {
                    group4 = group4.substring(1, group4.length() - 1);
                    AbstractC5444k.m9027g(group4, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                arrayList.add(group3);
                arrayList.add(group4);
                end = matcher2.end();
            }
        }
        return new C12468B(str, m516q, (String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: h */
    public static EnumC12471E m19728h(String str) {
        if (str.equals("http/1.0")) {
            return EnumC12471E.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return EnumC12471E.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return EnumC12471E.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return EnumC12471E.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return EnumC12471E.SPDY_3;
        }
        if (str.equals("quic")) {
            return EnumC12471E.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    /* renamed from: i */
    public static String m19729i(C12505z c12505z) {
        AbstractC5444k.m9028h(c12505z, "url");
        C3591m c3591m = C3591m.f12992p;
        return C2792A.m5107l(c12505z.f52740i).mo6593d("MD5").mo6595f();
    }

    /* renamed from: j */
    public static C12503x m19730j(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            String str = strArr2[i9];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i9] = AbstractC7049p.m12333E1(str).toString();
        }
        int m9606z = AbstractC5779a.m9606z(0, strArr2.length - 1, 2);
        if (m9606z >= 0) {
            while (true) {
                String str2 = strArr2[i8];
                String str3 = strArr2[i8 + 1];
                m19723a(str2);
                m19724b(str3, str2);
                if (i8 == m9606z) {
                    break;
                }
                i8 += 2;
            }
        }
        return new C12503x(strArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C12487h m19731k(C12503x c12503x) {
        int i8;
        int i9;
        String str;
        int length;
        C12503x c12503x2 = c12503x;
        AbstractC5444k.m9028h(c12503x2, "headers");
        int size = c12503x2.size();
        boolean z8 = true;
        int i10 = 0;
        boolean z9 = true;
        String str2 = null;
        boolean z10 = false;
        boolean z11 = false;
        int i11 = -1;
        int i12 = -1;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        int i13 = -1;
        int i14 = -1;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        while (i10 < size) {
            String m19769h = c12503x2.m19769h(i10);
            String m19772l = c12503x2.m19772l(i10);
            if (AbstractC7056w.m12384B0(m19769h, "Cache-Control", z8)) {
                if (str2 == null) {
                    str2 = m19772l;
                    i8 = 0;
                    while (i8 < m19772l.length()) {
                        int length2 = m19772l.length();
                        int i15 = i8;
                        while (true) {
                            if (i15 >= length2) {
                                i9 = size;
                                i15 = m19772l.length();
                                break;
                            }
                            i9 = size;
                            if (AbstractC7049p.m12341P0("=,;", m19772l.charAt(i15))) {
                                break;
                            }
                            i15++;
                            size = i9;
                        }
                        String substring = m19772l.substring(i8, i15);
                        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        String obj = AbstractC7049p.m12333E1(substring).toString();
                        if (i15 == m19772l.length() || m19772l.charAt(i15) == ',' || m19772l.charAt(i15) == ';') {
                            i8 = i15 + 1;
                            str = null;
                        } else {
                            int i16 = i15 + 1;
                            byte[] bArr = AbstractC0387c.f1313a;
                            int length3 = m19772l.length();
                            while (true) {
                                if (i16 >= length3) {
                                    i16 = m19772l.length();
                                    break;
                                }
                                char charAt = m19772l.charAt(i16);
                                int i17 = length3;
                                if (charAt != ' ' && charAt != '\t') {
                                    break;
                                }
                                i16++;
                                length3 = i17;
                            }
                            if (i16 >= m19772l.length() || m19772l.charAt(i16) != '\"') {
                                int length4 = m19772l.length();
                                int i18 = i16;
                                while (true) {
                                    if (i18 >= length4) {
                                        length = m19772l.length();
                                        break;
                                    }
                                    int i19 = length4;
                                    int i20 = i18;
                                    if (AbstractC7049p.m12341P0(",;", m19772l.charAt(i18))) {
                                        length = i20;
                                        break;
                                    }
                                    i18 = i20 + 1;
                                    length4 = i19;
                                }
                                String substring2 = m19772l.substring(i16, length);
                                AbstractC5444k.m9027g(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                String obj2 = AbstractC7049p.m12333E1(substring2).toString();
                                i8 = length;
                                str = obj2;
                            } else {
                                int i21 = i16 + 1;
                                int m12351Z0 = AbstractC7049p.m12351Z0(m19772l, '\"', i21, 4);
                                str = m19772l.substring(i21, m12351Z0);
                                AbstractC5444k.m9027g(str, "this as java.lang.String…ing(startIndex, endIndex)");
                                i8 = m12351Z0 + 1;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(obj)) {
                            size = i9;
                            z10 = true;
                        } else if ("no-store".equalsIgnoreCase(obj)) {
                            size = i9;
                            z11 = true;
                        } else {
                            if ("max-age".equalsIgnoreCase(obj)) {
                                i11 = AbstractC0387c.m956z(-1, str);
                            } else if ("s-maxage".equalsIgnoreCase(obj)) {
                                i12 = AbstractC0387c.m956z(-1, str);
                            } else if ("private".equalsIgnoreCase(obj)) {
                                size = i9;
                                z12 = true;
                            } else if ("public".equalsIgnoreCase(obj)) {
                                size = i9;
                                z13 = true;
                            } else if ("must-revalidate".equalsIgnoreCase(obj)) {
                                size = i9;
                                z14 = true;
                            } else if ("max-stale".equalsIgnoreCase(obj)) {
                                i13 = AbstractC0387c.m956z(Integer.MAX_VALUE, str);
                            } else if ("min-fresh".equalsIgnoreCase(obj)) {
                                i14 = AbstractC0387c.m956z(-1, str);
                            } else if ("only-if-cached".equalsIgnoreCase(obj)) {
                                size = i9;
                                z15 = true;
                            } else if ("no-transform".equalsIgnoreCase(obj)) {
                                size = i9;
                                z16 = true;
                            } else if ("immutable".equalsIgnoreCase(obj)) {
                                size = i9;
                                z17 = true;
                            }
                            size = i9;
                        }
                    }
                    i10++;
                    c12503x2 = c12503x;
                    size = size;
                    z8 = true;
                }
            } else if (!AbstractC7056w.m12384B0(m19769h, "Pragma", z8)) {
                i10++;
                c12503x2 = c12503x;
                size = size;
                z8 = true;
            }
            z9 = false;
            i8 = 0;
            while (i8 < m19772l.length()) {
            }
            i10++;
            c12503x2 = c12503x;
            size = size;
            z8 = true;
        }
        return new C12487h(z10, z11, i11, i12, z12, z13, z14, i13, i14, z15, z16, z17, !z9 ? null : str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        if (r5 == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002e, code lost:
    
        p129P.AbstractC3487a.m6356w(16);
        r0 = java.lang.Integer.toString(r9, 16);
        p195W6.AbstractC5444k.m9027g(r0, "toString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0047, code lost:
    
        throw new java.lang.NumberFormatException("Expected a digit or '-' but was 0x".concat(r0));
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m19732l(C3569E c3569e) {
        C3588j c3588j;
        try {
            c3569e.m6564E(1L);
            long j8 = 0;
            while (true) {
                long j9 = j8 + 1;
                boolean mo6574j = c3569e.mo6574j(j9);
                c3588j = c3569e.f12942n;
                if (!mo6574j) {
                    break;
                }
                byte m6669l = c3588j.m6669l(j8);
                if ((m6669l < 48 || m6669l > 57) && (j8 != 0 || m6669l != 45)) {
                    break;
                }
                j8 = j9;
            }
            long m6642E = c3588j.m6642E();
            String m6562B = c3569e.m6562B(Long.MAX_VALUE);
            if (m6642E >= 0 && m6642E <= 2147483647L && m6562B.length() <= 0) {
                return (int) m6642E;
            }
            throw new IOException("expected an int but was \"" + m6642E + m6562B + '\"');
        } catch (NumberFormatException e3) {
            throw new IOException(e3.getMessage());
        }
    }

    /* renamed from: m */
    public static Set m19733m(C12503x c12503x) {
        int size = c12503x.size();
        TreeSet treeSet = null;
        for (int i8 = 0; i8 < size; i8++) {
            if ("Vary".equalsIgnoreCase(c12503x.m19769h(i8))) {
                String m19772l = c12503x.m19772l(i8);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    AbstractC5444k.m9027g(comparator, "CASE_INSENSITIVE_ORDER");
                    treeSet = new TreeSet(comparator);
                }
                Iterator it = AbstractC7049p.m12369r1(m19772l, new char[]{','}, 0, 6).iterator();
                while (it.hasNext()) {
                    treeSet.add(AbstractC7049p.m12333E1((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? C1120B.f3914m : treeSet;
    }

    /* renamed from: c */
    public abstract long mo19720c();

    /* renamed from: d */
    public abstract C12468B mo19721d();

    /* renamed from: n */
    public abstract void mo19722n(C3567C c3567c);
}
