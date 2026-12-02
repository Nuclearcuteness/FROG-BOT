package p187V7;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p041E6.C0899A;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p178U7.C4807b;
import p178U7.C4808c;
import p407v.AbstractC11375i;

/* renamed from: V7.n */
/* loaded from: classes3.dex */
public abstract class AbstractC5062n {

    /* renamed from: a */
    public static final char[] f20489a = {',', ';'};

    /* renamed from: b */
    public static final HashMap f20490b = new HashMap();

    /* renamed from: c */
    public static final ArrayList f20491c = new ArrayList(106);

    /* renamed from: d */
    public static final C4808c f20492d = new C4808c(new C4807b(2), 1);

    /* renamed from: e */
    public static final ThreadLocal f20493e = new ThreadLocal();

    /* renamed from: a */
    public static void m8275a(C4806a c4806a, EnumC5061m enumC5061m, int i8) {
        String str;
        int binarySearch = Arrays.binarySearch(enumC5061m.f20487o, i8);
        if (binarySearch >= 0) {
            String[] strArr = enumC5061m.f20488p;
            if (binarySearch < strArr.length - 1) {
                int i9 = binarySearch + 1;
                if (enumC5061m.f20487o[i9] == i8) {
                    str = strArr[i9];
                }
            }
            str = strArr[binarySearch];
        } else {
            str = "";
        }
        if ("".equals(str)) {
            c4806a.m7965b("&#x").m7965b(Integer.toHexString(i8)).m7964a(';');
        } else {
            c4806a.m7964a('&').m7965b(str).m7964a(';');
        }
    }

    /* renamed from: b */
    public static boolean m8276b(int i8, char c6, CharsetEncoder charsetEncoder) {
        int m18602c = AbstractC11375i.m18602c(i8);
        if (m18602c != 0) {
            if (m18602c != 1) {
                return charsetEncoder.canEncode(c6);
            }
            if (c6 >= 55296 && c6 < 57344) {
                return false;
            }
        } else if (c6 >= 128) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static void m8277c(C4806a c4806a, String str, C5055g c5055g, int i8) {
        EnumC5061m enumC5061m = c5055g.f20464m;
        Charset charset = c5055g.f20465n;
        String name = charset.name();
        int i9 = name.equals("US-ASCII") ? 1 : name.startsWith("UTF-") ? 2 : 3;
        ThreadLocal threadLocal = f20493e;
        CharsetEncoder charsetEncoder = (CharsetEncoder) threadLocal.get();
        if (charsetEncoder == null || !charsetEncoder.charset().equals(charset)) {
            charsetEncoder = charset.newEncoder();
            threadLocal.set(charsetEncoder);
        }
        int length = str.length();
        int i10 = 0;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        while (i10 < length) {
            int codePointAt = str.codePointAt(i10);
            if ((i8 & 4) != 0) {
                if (AbstractC4814i.m7977j(codePointAt)) {
                    if (((i8 & 8) == 0 || z9) && !z10) {
                        if ((i8 & 16) != 0) {
                            z8 = true;
                        } else {
                            c4806a.m7964a(' ');
                            z10 = true;
                        }
                        i10 += Character.charCount(codePointAt);
                    }
                    i10 += Character.charCount(codePointAt);
                } else {
                    if (z8) {
                        c4806a.m7964a(' ');
                        z8 = false;
                    }
                    z9 = true;
                    z10 = false;
                }
            }
            EnumC5061m enumC5061m2 = EnumC5061m.f20481q;
            if (enumC5061m2 != enumC5061m || codePointAt == 9 || codePointAt == 10 || codePointAt == 13 || ((codePointAt >= 32 && codePointAt <= 55295) || ((codePointAt >= 57344 && codePointAt <= 65533) || (codePointAt >= 65536 && codePointAt <= 1114111)))) {
                char c6 = (char) codePointAt;
                if (codePointAt >= 65536) {
                    if (m8276b(i9, c6, charsetEncoder)) {
                        char[] cArr = (char[]) f20492d.get();
                        int chars = Character.toChars(codePointAt, cArr, 0);
                        switch (c4806a.f19063a) {
                            case 0:
                                try {
                                    c4806a.f19064b.append((CharSequence) new String(cArr, 0, chars));
                                    break;
                                } catch (IOException e3) {
                                    throw new C0899A(e3);
                                }
                            default:
                                c4806a.f19064b.append(cArr, 0, chars);
                                break;
                        }
                    } else {
                        m8275a(c4806a, enumC5061m, codePointAt);
                    }
                    i10 += Character.charCount(codePointAt);
                } else if (c6 == '\t' || c6 == '\n' || c6 == '\r') {
                    c4806a.m7964a(c6);
                } else if (c6 != '\"') {
                    if (c6 == '<') {
                        c4806a.m7965b("&lt;");
                    } else if (c6 == '>') {
                        c4806a.m7965b("&gt;");
                    } else if (c6 != 160) {
                        if (c6 == '&') {
                            c4806a.m7965b("&amp;");
                        } else if (c6 != '\'') {
                            if (c6 < ' ' || !m8276b(i9, c6, charsetEncoder)) {
                                m8275a(c4806a, enumC5061m, codePointAt);
                            } else {
                                c4806a.m7964a(c6);
                            }
                        } else if ((i8 & 2) == 0 || (i8 & 1) == 0) {
                            c4806a.m7964a('\'');
                        } else if (enumC5061m == enumC5061m2) {
                            c4806a.m7965b("&#x27;");
                        } else {
                            c4806a.m7965b("&apos;");
                        }
                    } else if (enumC5061m != enumC5061m2) {
                        c4806a.m7965b("&nbsp;");
                    } else {
                        c4806a.m7965b("&#xa0;");
                    }
                } else if ((i8 & 2) != 0) {
                    c4806a.m7965b("&quot;");
                } else {
                    c4806a.m7964a(c6);
                }
            }
            i10 += Character.charCount(codePointAt);
        }
    }
}
