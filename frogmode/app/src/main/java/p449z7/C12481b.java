package p449z7;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import p016B7.AbstractC0387c;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p136P7.C3588j;
import p195W6.AbstractC5444k;
import p241b7.C6432d;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: z7.b */
/* loaded from: classes.dex */
public final class C12481b implements InterfaceC12495p {

    /* renamed from: m */
    public static final C12481b f52634m = new C12481b();

    /* renamed from: a */
    public static final C12492m m19746a(C12481b c12481b, String str) {
        C12492m c12492m = new C12492m(str);
        C12492m.f52675d.put(str, c12492m);
        return c12492m;
    }

    /* renamed from: c */
    public static String m19747c(int i8, int i9, int i10, String str, String str2, boolean z8) {
        int i11 = (i10 & 1) != 0 ? 0 : i8;
        int length = (i10 & 2) != 0 ? str.length() : i9;
        boolean z9 = (i10 & 8) != 0 ? false : z8;
        boolean z10 = (i10 & 16) == 0;
        boolean z11 = (i10 & 32) == 0;
        boolean z12 = (i10 & 64) == 0;
        AbstractC5444k.m9028h(str, "<this>");
        int i12 = i11;
        while (i12 < length) {
            int codePointAt = str.codePointAt(i12);
            int i13 = 32;
            int i14 = 128;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z12) || AbstractC7049p.m12341P0(str2, (char) codePointAt) || ((codePointAt == 37 && (!z9 || (z10 && !m19749f(i12, length, str)))) || (codePointAt == 43 && z11)))) {
                C3588j c3588j = new C3588j();
                c3588j.m6665e0(i11, i12, str);
                C3588j c3588j2 = null;
                while (i12 < length) {
                    int codePointAt2 = str.codePointAt(i12);
                    if (!z9 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z11) {
                            c3588j.m6666f0(z9 ? "+" : "%2B");
                        } else if (codePointAt2 < i13 || codePointAt2 == 127 || ((codePointAt2 >= i14 && !z12) || AbstractC7049p.m12341P0(str2, (char) codePointAt2) || (codePointAt2 == 37 && (!z9 || (z10 && !m19749f(i12, length, str)))))) {
                            if (c3588j2 == null) {
                                c3588j2 = new C3588j();
                            }
                            c3588j2.m6667g0(codePointAt2);
                            while (!c3588j2.m6668i()) {
                                byte m6674z = c3588j2.m6674z();
                                c3588j.m6657Z(37);
                                char[] cArr = C12505z.f52731k;
                                c3588j.m6657Z(cArr[((m6674z & 255) >> 4) & 15]);
                                c3588j.m6657Z(cArr[m6674z & 15]);
                            }
                        } else {
                            c3588j.m6667g0(codePointAt2);
                        }
                    }
                    i12 += Character.charCount(codePointAt2);
                    i13 = 32;
                    i14 = 128;
                }
                return c3588j.mo6583v();
            }
            i12 += Character.charCount(codePointAt);
        }
        String substring = str.substring(i11, length);
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: d */
    public static C12473G m19748d(String str, C12468B c12468b) {
        AbstractC5444k.m9028h(str, "<this>");
        Charset charset = AbstractC7034a.f28352a;
        if (c12468b != null) {
            Pattern pattern = C12468B.f52508d;
            Charset m19704a = c12468b.m19704a(null);
            if (m19704a == null) {
                String str2 = c12468b + "; charset=utf-8";
                AbstractC5444k.m9028h(str2, "<this>");
                try {
                    c12468b = AbstractC12474H.m19727g(str2);
                } catch (IllegalArgumentException unused) {
                    c12468b = null;
                }
            } else {
                charset = m19704a;
            }
        }
        byte[] bytes = str.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        AbstractC0387c.m933c(bytes.length, 0, length);
        return new C12473G(c12468b, length, bytes);
    }

    /* renamed from: f */
    public static boolean m19749f(int i8, int i9, String str) {
        int i10 = i8 + 2;
        return i10 < i9 && str.charAt(i8) == '%' && AbstractC0387c.m949s(str.charAt(i8 + 1)) != -1 && AbstractC0387c.m949s(str.charAt(i10)) != -1;
    }

    /* renamed from: h */
    public static String m19750h(int i8, int i9, int i10, String str) {
        int i11;
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        boolean z8 = (i10 & 4) == 0;
        AbstractC5444k.m9028h(str, "<this>");
        int i12 = i8;
        while (i12 < i9) {
            char charAt = str.charAt(i12);
            if (charAt == '%' || (charAt == '+' && z8)) {
                C3588j c3588j = new C3588j();
                c3588j.m6665e0(i8, i12, str);
                while (i12 < i9) {
                    int codePointAt = str.codePointAt(i12);
                    if (codePointAt != 37 || (i11 = i12 + 2) >= i9) {
                        if (codePointAt == 43 && z8) {
                            c3588j.m6657Z(32);
                            i12++;
                        }
                        c3588j.m6667g0(codePointAt);
                        i12 += Character.charCount(codePointAt);
                    } else {
                        int m949s = AbstractC0387c.m949s(str.charAt(i12 + 1));
                        int m949s2 = AbstractC0387c.m949s(str.charAt(i11));
                        if (m949s != -1 && m949s2 != -1) {
                            c3588j.m6657Z((m949s << 4) + m949s2);
                            i12 = Character.charCount(codePointAt) + i11;
                        }
                        c3588j.m6667g0(codePointAt);
                        i12 += Character.charCount(codePointAt);
                    }
                }
                return c3588j.mo6583v();
            }
            i12++;
        }
        String substring = str.substring(i8, i9);
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: i */
    public static ArrayList m19751i(String str) {
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        while (i8 <= str.length()) {
            int m12351Z0 = AbstractC7049p.m12351Z0(str, '&', i8, 4);
            if (m12351Z0 == -1) {
                m12351Z0 = str.length();
            }
            int m12351Z02 = AbstractC7049p.m12351Z0(str, '=', i8, 4);
            if (m12351Z02 == -1 || m12351Z02 > m12351Z0) {
                String substring = str.substring(i8, m12351Z0);
                AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring);
                arrayList.add(null);
            } else {
                String substring2 = str.substring(i8, m12351Z02);
                AbstractC5444k.m9027g(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring2);
                String substring3 = str.substring(m12351Z02 + 1, m12351Z0);
                AbstractC5444k.m9027g(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring3);
            }
            i8 = m12351Z0 + 1;
        }
        return arrayList;
    }

    /* renamed from: j */
    public static void m19752j(ArrayList arrayList, StringBuilder sb) {
        AbstractC5444k.m9028h(arrayList, "<this>");
        C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, arrayList.size()));
        int i8 = m6331f0.f25935m;
        int i9 = m6331f0.f25936n;
        int i10 = m6331f0.f25937o;
        if ((i10 <= 0 || i8 > i9) && (i10 >= 0 || i9 > i8)) {
            return;
        }
        while (true) {
            String str = (String) arrayList.get(i8);
            String str2 = (String) arrayList.get(i8 + 1);
            if (i8 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i8 == i9) {
                return;
            } else {
                i8 += i10;
            }
        }
    }

    @Override // p449z7.InterfaceC12495p
    /* renamed from: b */
    public List mo8657b(C12505z c12505z) {
        AbstractC5444k.m9028h(c12505z, "url");
        return C1157z.f3959m;
    }

    /* renamed from: e */
    public synchronized C12492m m19753e(String str) {
        C12492m c12492m;
        String str2;
        try {
            AbstractC5444k.m9028h(str, "javaName");
            LinkedHashMap linkedHashMap = C12492m.f52675d;
            c12492m = (C12492m) linkedHashMap.get(str);
            if (c12492m == null) {
                if (AbstractC7056w.m12391I0(str, "TLS_", false)) {
                    String substring = str.substring(4);
                    AbstractC5444k.m9027g(substring, "this as java.lang.String).substring(startIndex)");
                    str2 = "SSL_".concat(substring);
                } else if (AbstractC7056w.m12391I0(str, "SSL_", false)) {
                    String substring2 = str.substring(4);
                    AbstractC5444k.m9027g(substring2, "this as java.lang.String).substring(startIndex)");
                    str2 = "TLS_".concat(substring2);
                } else {
                    str2 = str;
                }
                c12492m = (C12492m) linkedHashMap.get(str2);
                if (c12492m == null) {
                    c12492m = new C12492m(str);
                }
                linkedHashMap.put(str, c12492m);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c12492m;
    }

    @Override // p449z7.InterfaceC12495p
    /* renamed from: g */
    public void mo8659g(C12505z c12505z, List list) {
        AbstractC5444k.m9028h(c12505z, "url");
    }
}
