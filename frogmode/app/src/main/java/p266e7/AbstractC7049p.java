package p266e7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1149r;
import p050F6.C1155x;
import p091K4.C2698yc;
import p129P.AbstractC3487a;
import p150R4.C3797K2;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6432d;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6906q;
import p349o.AbstractC10303E;

/* renamed from: e7.p */
/* loaded from: classes.dex */
public abstract class AbstractC7049p extends AbstractC7056w {
    /* renamed from: B1 */
    public static String m12330B1(char c6, String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "missingDelimiterValue");
        int m12357f1 = m12357f1(str, c6, 0, 6);
        if (m12357f1 == -1) {
            return str2;
        }
        String substring = str.substring(0, m12357f1);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: C1 */
    public static String m12331C1(String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str, "missingDelimiterValue");
        int m12356e1 = m12356e1(0, 6, str, str2);
        if (m12356e1 == -1) {
            return str;
        }
        String substring = str.substring(0, m12356e1);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: D1 */
    public static String m12332D1(int i8, String str) {
        AbstractC5444k.m9028h(str, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested character count ", i8, " is less than zero.").toString());
        }
        int length = str.length();
        if (i8 > length) {
            i8 = length;
        }
        String substring = str.substring(0, i8);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: E1 */
    public static CharSequence m12333E1(CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i8 = 0;
        boolean z8 = false;
        while (i8 <= length) {
            boolean m6315U = AbstractC3487a.m6315U(charSequence.charAt(!z8 ? i8 : length));
            if (z8) {
                if (!m6315U) {
                    break;
                }
                length--;
            } else if (m6315U) {
                i8++;
            } else {
                z8 = true;
            }
        }
        return charSequence.subSequence(i8, length + 1);
    }

    /* renamed from: F1 */
    public static String m12334F1(String str, char... cArr) {
        AbstractC5444k.m9028h(str, "<this>");
        int length = str.length() - 1;
        int i8 = 0;
        boolean z8 = false;
        while (i8 <= length) {
            boolean m2260T = AbstractC1145n.m2260T(cArr, str.charAt(!z8 ? i8 : length));
            if (z8) {
                if (!m2260T) {
                    break;
                }
                length--;
            } else if (m2260T) {
                i8++;
            } else {
                z8 = true;
            }
        }
        return str.subSequence(i8, length + 1).toString();
    }

    /* renamed from: G1 */
    public static CharSequence m12335G1(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i8 = length - 1;
            if (!AbstractC3487a.m6315U(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i8 < 0) {
                return "";
            }
            length = i8;
        }
    }

    /* renamed from: H1 */
    public static String m12336H1(String str, char... cArr) {
        CharSequence charSequence;
        AbstractC5444k.m9028h(str, "<this>");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i8 = length - 1;
                if (!AbstractC1145n.m2260T(cArr, str.charAt(length))) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i8 < 0) {
                    break;
                }
                length = i8;
            }
            return charSequence.toString();
        }
        charSequence = "";
        return charSequence.toString();
    }

    /* renamed from: I1 */
    public static CharSequence m12337I1(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            if (!AbstractC3487a.m6315U(str.charAt(i8))) {
                return str.subSequence(i8, str.length());
            }
        }
        return "";
    }

    /* renamed from: J1 */
    public static String m12338J1(String str, char... cArr) {
        CharSequence charSequence;
        AbstractC5444k.m9028h(str, "<this>");
        int length = str.length();
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                charSequence = "";
                break;
            }
            if (!AbstractC1145n.m2260T(cArr, str.charAt(i8))) {
                charSequence = str.subSequence(i8, str.length());
                break;
            }
            i8++;
        }
        return charSequence.toString();
    }

    /* renamed from: N0 */
    public static ArrayList m12339N0(int i8, String str) {
        AbstractC5444k.m9028h(str, "<this>");
        C7057x c7057x = new C7057x(0);
        AbstractC4759u.m7900v(i8, i8);
        int length = str.length();
        int i9 = 0;
        ArrayList arrayList = new ArrayList((length / i8) + (length % i8 == 0 ? 0 : 1));
        while (i9 >= 0 && i9 < length) {
            int i10 = i9 + i8;
            arrayList.add(c7057x.mo350c(str.subSequence(i9, (i10 < 0 || i10 > length) ? length : i10)));
            i9 = i10;
        }
        return arrayList;
    }

    /* renamed from: O0 */
    public static boolean m12340O0(CharSequence charSequence, CharSequence charSequence2, boolean z8) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        AbstractC5444k.m9028h(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (m12352a1(charSequence, (String) charSequence2, 0, z8, 2) >= 0) {
                return true;
            }
        } else if (m12350Y0(charSequence, charSequence2, 0, charSequence.length(), z8, false) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: P0 */
    public static boolean m12341P0(CharSequence charSequence, char c6) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        return m12351Z0(charSequence, c6, 0, 2) >= 0;
    }

    /* renamed from: R0 */
    public static String m12343R0(int i8, String str) {
        AbstractC5444k.m9028h(str, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested character count ", i8, " is less than zero.").toString());
        }
        int length = str.length();
        if (i8 > length) {
            i8 = length;
        }
        String substring = str.substring(i8);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: S0 */
    public static String m12344S0(int i8, String str) {
        AbstractC5444k.m9028h(str, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested character count ", i8, " is less than zero.").toString());
        }
        int length = str.length() - i8;
        if (length < 0) {
            length = 0;
        }
        return m12332D1(length, str);
    }

    /* renamed from: T0 */
    public static boolean m12345T0(CharSequence charSequence, String str) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        return charSequence instanceof String ? AbstractC7056w.m12383A0((String) charSequence, str, false) : m12362k1(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    /* renamed from: U0 */
    public static boolean m12346U0(String str, char c6) {
        return str.length() > 0 && AbstractC3487a.m6307L(str.charAt(m12348W0(str)), c6, false);
    }

    /* renamed from: V0 */
    public static char m12347V0(String str) {
        if (str.length() != 0) {
            return str.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* renamed from: W0 */
    public static int m12348W0(CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* renamed from: X0 */
    public static int m12349X0(CharSequence charSequence, String str, int i8, boolean z8) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        AbstractC5444k.m9028h(str, "string");
        return (z8 || !(charSequence instanceof String)) ? m12350Y0(charSequence, str, i8, charSequence.length(), z8, false) : ((String) charSequence).indexOf(str, i8);
    }

    /* renamed from: Y0 */
    public static final int m12350Y0(CharSequence charSequence, CharSequence charSequence2, int i8, int i9, boolean z8, boolean z9) {
        C6432d c6432d;
        if (z9) {
            int m12348W0 = m12348W0(charSequence);
            if (i8 > m12348W0) {
                i8 = m12348W0;
            }
            if (i9 < 0) {
                i9 = 0;
            }
            c6432d = new C6432d(i8, i9, -1);
        } else {
            if (i8 < 0) {
                i8 = 0;
            }
            int length = charSequence.length();
            if (i9 > length) {
                i9 = length;
            }
            c6432d = new C6434f(i8, i9, 1);
        }
        boolean z10 = charSequence instanceof String;
        int i10 = c6432d.f25937o;
        int i11 = c6432d.f25936n;
        int i12 = c6432d.f25935m;
        if (!z10 || !(charSequence2 instanceof String)) {
            boolean z11 = z8;
            if ((i10 > 0 && i12 <= i11) || (i10 < 0 && i11 <= i12)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z12 = z11;
                    z11 = z12;
                    if (!m12362k1(charSequence4, 0, charSequence3, i12, charSequence2.length(), z12)) {
                        if (i12 == i11) {
                            break;
                        }
                        i12 += i10;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    } else {
                        return i12;
                    }
                }
            }
        } else if ((i10 > 0 && i12 <= i11) || (i10 < 0 && i11 <= i12)) {
            int i13 = i12;
            while (true) {
                String str = (String) charSequence2;
                boolean z13 = z8;
                if (!AbstractC7056w.m12386D0(0, i13, str.length(), str, (String) charSequence, z13)) {
                    if (i13 == i11) {
                        break;
                    }
                    i13 += i10;
                    z8 = z13;
                } else {
                    return i13;
                }
            }
        }
        return -1;
    }

    /* renamed from: Z0 */
    public static int m12351Z0(CharSequence charSequence, char c6, int i8, int i9) {
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        AbstractC5444k.m9028h(charSequence, "<this>");
        return !(charSequence instanceof String) ? m12353b1(charSequence, new char[]{c6}, i8, false) : ((String) charSequence).indexOf(c6, i8);
    }

    /* renamed from: a1 */
    public static /* synthetic */ int m12352a1(CharSequence charSequence, String str, int i8, boolean z8, int i9) {
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        if ((i9 & 4) != 0) {
            z8 = false;
        }
        return m12349X0(charSequence, str, i8, z8);
    }

    /* renamed from: b1 */
    public static final int m12353b1(CharSequence charSequence, char[] cArr, int i8, boolean z8) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        if (!z8 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC1145n.m2284r0(cArr), i8);
        }
        if (i8 < 0) {
            i8 = 0;
        }
        int m12348W0 = m12348W0(charSequence);
        if (i8 > m12348W0) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i8);
            for (char c6 : cArr) {
                if (AbstractC3487a.m6307L(c6, charAt, z8)) {
                    return i8;
                }
            }
            if (i8 == m12348W0) {
                return -1;
            }
            i8++;
        }
    }

    /* renamed from: c1 */
    public static boolean m12354c1(CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        for (int i8 = 0; i8 < charSequence.length(); i8++) {
            if (!AbstractC3487a.m6315U(charSequence.charAt(i8))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d1 */
    public static char m12355d1(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(m12348W0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* renamed from: e1 */
    public static int m12356e1(int i8, int i9, String str, String str2) {
        if ((i9 & 2) != 0) {
            i8 = m12348W0(str);
        }
        int i10 = i8;
        boolean z8 = (i9 & 4) == 0;
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "string");
        return !z8 ? str.lastIndexOf(str2, i10) : m12350Y0(str, str2, i10, 0, z8, true);
    }

    /* renamed from: f1 */
    public static int m12357f1(CharSequence charSequence, char c6, int i8, int i9) {
        if ((i9 & 2) != 0) {
            i8 = m12348W0(charSequence);
        }
        AbstractC5444k.m9028h(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c6, i8);
        }
        char[] cArr = {c6};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(AbstractC1145n.m2284r0(cArr), i8);
        }
        int m12348W0 = m12348W0(charSequence);
        if (i8 > m12348W0) {
            i8 = m12348W0;
        }
        while (-1 < i8) {
            if (AbstractC3487a.m6307L(cArr[0], charSequence.charAt(i8), false)) {
                return i8;
            }
            i8--;
        }
        return -1;
    }

    /* renamed from: g1 */
    public static C1155x m12358g1(CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        return new C1155x(3, charSequence);
    }

    /* renamed from: h1 */
    public static List m12359h1(CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        return AbstractC6904o.m12199B0(m12358g1(charSequence));
    }

    /* renamed from: i1 */
    public static String m12360i1(String str) {
        CharSequence charSequence;
        AbstractC5444k.m9028h(str, "<this>");
        if (3 <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(3);
            sb.append((CharSequence) str);
            int length = 3 - str.length();
            int i8 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i8 == length) {
                        break;
                    }
                    i8++;
                }
            }
            charSequence = sb;
        }
        return charSequence.toString();
    }

    /* renamed from: j1 */
    public static String m12361j1(int i8, String str) {
        CharSequence charSequence;
        AbstractC5444k.m9028h(str, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Desired length ", i8, " is less than zero."));
        }
        if (i8 <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i8);
            int length = i8 - str.length();
            int i9 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                }
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }

    /* renamed from: k1 */
    public static final boolean m12362k1(CharSequence charSequence, int i8, CharSequence charSequence2, int i9, int i10, boolean z8) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        AbstractC5444k.m9028h(charSequence2, "other");
        if (i9 < 0 || i8 < 0 || i8 > charSequence.length() - i10 || i9 > charSequence2.length() - i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!AbstractC3487a.m6307L(charSequence.charAt(i8 + i11), charSequence2.charAt(i9 + i11), z8)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l1 */
    public static String m12363l1(String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "prefix");
        if (!m12372u1(str, str2)) {
            return str;
        }
        String substring = str.substring(str2.length());
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: m1 */
    public static String m12364m1(String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        if (!m12345T0(str, str2)) {
            return str;
        }
        String substring = str.substring(0, str.length() - str2.length());
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: n1 */
    public static String m12365n1(String str) {
        if (str.length() < 2 || !m12372u1(str, "\"") || !m12345T0(str, "\"")) {
            return str;
        }
        String substring = str.substring(1, str.length() - 1);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: o1 */
    public static StringBuilder m12366o1(CharSequence charSequence, int i8, int i9, CharSequence charSequence2) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        AbstractC5444k.m9028h(charSequence2, "replacement");
        if (i9 < i8) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m510k(i9, i8, "End index (", ") is less than start index (", ")."));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i8);
        sb.append(charSequence2);
        sb.append(charSequence, i9, charSequence.length());
        return sb;
    }

    /* renamed from: p1 */
    public static final void m12367p1(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Limit must be non-negative, but was ").toString());
        }
    }

    /* renamed from: q1 */
    public static final List m12368q1(String str, CharSequence charSequence, int i8) {
        m12367p1(i8);
        int m12349X0 = m12349X0(charSequence, str, 0, false);
        if (m12349X0 == -1 || i8 == 1) {
            return AbstractC4759u.m7871M(charSequence.toString());
        }
        boolean z8 = i8 > 0;
        int i9 = 10;
        if (z8 && i8 <= 10) {
            i9 = i8;
        }
        ArrayList arrayList = new ArrayList(i9);
        int i10 = 0;
        do {
            arrayList.add(charSequence.subSequence(i10, m12349X0).toString());
            i10 = str.length() + m12349X0;
            if (z8 && arrayList.size() == i8 - 1) {
                break;
            }
            m12349X0 = m12349X0(charSequence, str, i10, false);
        } while (m12349X0 != -1);
        arrayList.add(charSequence.subSequence(i10, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: r1 */
    public static List m12369r1(CharSequence charSequence, char[] cArr, int i8, int i9) {
        if ((i9 & 4) != 0) {
            i8 = 0;
        }
        AbstractC5444k.m9028h(charSequence, "<this>");
        if (cArr.length == 1) {
            return m12368q1(String.valueOf(cArr[0]), charSequence, i8);
        }
        m12367p1(i8);
        C6906q c6906q = new C6906q(0, new C7036c(charSequence, i8, new C3797K2(7, cArr)));
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c6906q, 10));
        Iterator it = c6906q.iterator();
        while (true) {
            C7035b c7035b = (C7035b) it;
            if (!c7035b.hasNext()) {
                return arrayList;
            }
            C6434f c6434f = (C6434f) c7035b.next();
            AbstractC5444k.m9028h(c6434f, "range");
            arrayList.add(charSequence.subSequence(c6434f.f25935m, c6434f.f25936n + 1).toString());
        }
    }

    /* renamed from: s1 */
    public static List m12370s1(CharSequence charSequence, String[] strArr, int i8, int i9) {
        if ((i9 & 4) != 0) {
            i8 = 0;
        }
        AbstractC5444k.m9028h(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m12368q1(str, charSequence, i8);
            }
        }
        m12367p1(i8);
        C6906q c6906q = new C6906q(0, new C7036c(charSequence, i8, new C2698yc(1, AbstractC1145n.m2259S(strArr))));
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c6906q, 10));
        Iterator it = c6906q.iterator();
        while (true) {
            C7035b c7035b = (C7035b) it;
            if (!c7035b.hasNext()) {
                return arrayList;
            }
            C6434f c6434f = (C6434f) c7035b.next();
            AbstractC5444k.m9028h(c6434f, "range");
            arrayList.add(charSequence.subSequence(c6434f.f25935m, c6434f.f25936n + 1).toString());
        }
    }

    /* renamed from: t1 */
    public static boolean m12371t1(String str, char c6) {
        AbstractC5444k.m9028h(str, "<this>");
        return str.length() > 0 && AbstractC3487a.m6307L(str.charAt(0), c6, false);
    }

    /* renamed from: u1 */
    public static boolean m12372u1(String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "prefix");
        return AbstractC7056w.m12391I0(str, str2, false);
    }

    /* renamed from: v1 */
    public static String m12373v1(char c6, String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "missingDelimiterValue");
        int m12351Z0 = m12351Z0(str, c6, 0, 6);
        if (m12351Z0 == -1) {
            return str2;
        }
        String substring = str.substring(m12351Z0 + 1, str.length());
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: w1 */
    public static String m12374w1(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "delimiter");
        AbstractC5444k.m9028h(str3, "missingDelimiterValue");
        int m12352a1 = m12352a1(str, str2, 0, false, 6);
        if (m12352a1 == -1) {
            return str3;
        }
        String substring = str.substring(str2.length() + m12352a1, str.length());
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: x1 */
    public static String m12375x1(char c6, String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "missingDelimiterValue");
        int m12357f1 = m12357f1(str, c6, 0, 6);
        if (m12357f1 == -1) {
            return str2;
        }
        String substring = str.substring(m12357f1 + 1, str.length());
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: y1 */
    public static String m12376y1(char c6, String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "missingDelimiterValue");
        int m12351Z0 = m12351Z0(str, c6, 0, 6);
        if (m12351Z0 == -1) {
            return str2;
        }
        String substring = str.substring(0, m12351Z0);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    /* renamed from: z1 */
    public static String m12377z1(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str3, "missingDelimiterValue");
        int m12352a1 = m12352a1(str, str2, 0, false, 6);
        if (m12352a1 == -1) {
            return str3;
        }
        String substring = str.substring(0, m12352a1);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }
}
