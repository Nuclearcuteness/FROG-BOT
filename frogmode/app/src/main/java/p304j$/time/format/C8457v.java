package p304j$.time.format;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import p304j$.time.C8426e;
import p304j$.time.LocalDate;
import p304j$.time.chrono.C8416r;
import p304j$.time.temporal.AbstractC8484i;
import p304j$.time.temporal.AbstractC8486k;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.EnumC8482g;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.util.Objects;

/* renamed from: j$.time.format.v */
/* loaded from: classes2.dex */
public final class C8457v {

    /* renamed from: h */
    public static final C8426e f36254h = new C8426e(6);

    /* renamed from: i */
    public static final HashMap f36255i;

    /* renamed from: a */
    public C8457v f36256a;

    /* renamed from: b */
    public final C8457v f36257b;

    /* renamed from: c */
    public final ArrayList f36258c;

    /* renamed from: d */
    public final boolean f36259d;

    /* renamed from: e */
    public int f36260e;

    /* renamed from: f */
    public char f36261f;

    /* renamed from: g */
    public int f36262g;

    static {
        HashMap hashMap = new HashMap();
        f36255i = hashMap;
        hashMap.put('G', EnumC8476a.ERA);
        hashMap.put('y', EnumC8476a.YEAR_OF_ERA);
        hashMap.put('u', EnumC8476a.YEAR);
        EnumC8482g enumC8482g = AbstractC8484i.f36321a;
        hashMap.put('Q', enumC8482g);
        hashMap.put('q', enumC8482g);
        EnumC8476a enumC8476a = EnumC8476a.MONTH_OF_YEAR;
        hashMap.put('M', enumC8476a);
        hashMap.put('L', enumC8476a);
        hashMap.put('D', EnumC8476a.DAY_OF_YEAR);
        hashMap.put('d', EnumC8476a.DAY_OF_MONTH);
        hashMap.put('F', EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        EnumC8476a enumC8476a2 = EnumC8476a.DAY_OF_WEEK;
        hashMap.put('E', enumC8476a2);
        hashMap.put('c', enumC8476a2);
        hashMap.put('e', enumC8476a2);
        hashMap.put('a', EnumC8476a.AMPM_OF_DAY);
        hashMap.put('H', EnumC8476a.HOUR_OF_DAY);
        hashMap.put('k', EnumC8476a.CLOCK_HOUR_OF_DAY);
        hashMap.put('K', EnumC8476a.HOUR_OF_AMPM);
        hashMap.put('h', EnumC8476a.CLOCK_HOUR_OF_AMPM);
        hashMap.put('m', EnumC8476a.MINUTE_OF_HOUR);
        hashMap.put('s', EnumC8476a.SECOND_OF_MINUTE);
        EnumC8476a enumC8476a3 = EnumC8476a.NANO_OF_SECOND;
        hashMap.put('S', enumC8476a3);
        hashMap.put('A', EnumC8476a.MILLI_OF_DAY);
        hashMap.put('n', enumC8476a3);
        hashMap.put('N', EnumC8476a.NANO_OF_DAY);
        hashMap.put('g', AbstractC8486k.f36329a);
    }

    public C8457v() {
        this.f36256a = this;
        this.f36258c = new ArrayList();
        this.f36262g = -1;
        this.f36257b = null;
        this.f36259d = false;
    }

    public C8457v(C8457v c8457v) {
        this.f36256a = this;
        this.f36258c = new ArrayList();
        this.f36262g = -1;
        this.f36257b = c8457v;
        this.f36259d = true;
    }

    /* renamed from: l */
    public final void m14322l(InterfaceC8490o interfaceC8490o) {
        m14321k(new C8445j(interfaceC8490o, 1, 19, EnumC8434G.NORMAL));
    }

    /* renamed from: m */
    public final void m14323m(InterfaceC8490o interfaceC8490o, int i8) {
        Objects.m14410a(interfaceC8490o, "field");
        if (i8 < 1 || i8 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i8);
        }
        m14321k(new C8445j(interfaceC8490o, i8, i8, EnumC8434G.NOT_NEGATIVE));
    }

    /* renamed from: n */
    public final void m14324n(InterfaceC8490o interfaceC8490o, int i8, int i9, EnumC8434G enumC8434G) {
        if (i8 == i9 && enumC8434G == EnumC8434G.NOT_NEGATIVE) {
            m14323m(interfaceC8490o, i9);
            return;
        }
        Objects.m14410a(interfaceC8490o, "field");
        Objects.m14410a(enumC8434G, "signStyle");
        if (i8 < 1 || i8 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i8);
        }
        if (i9 < 1 || i9 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i9);
        }
        if (i9 < i8) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i9 + " < " + i8);
        }
        m14321k(new C8445j(interfaceC8490o, i8, i9, enumC8434G));
    }

    /* renamed from: k */
    public final void m14321k(C8445j c8445j) {
        C8445j mo14291d;
        C8457v c8457v = this.f36256a;
        int i8 = c8457v.f36262g;
        if (i8 >= 0) {
            C8445j c8445j2 = (C8445j) c8457v.f36258c.get(i8);
            int i9 = c8445j.f36213b;
            int i10 = c8445j.f36214c;
            if (i9 == i10) {
                if (c8445j.f36215d == EnumC8434G.NOT_NEGATIVE) {
                    mo14291d = c8445j2.mo14292e(i10);
                    m14313c(c8445j.mo14291d());
                    this.f36256a.f36262g = i8;
                    this.f36256a.f36258c.set(i8, mo14291d);
                    return;
                }
            }
            mo14291d = c8445j2.mo14291d();
            this.f36256a.f36262g = m14313c(c8445j);
            this.f36256a.f36258c.set(i8, mo14291d);
            return;
        }
        c8457v.f36262g = m14313c(c8445j);
    }

    /* renamed from: b */
    public final void m14312b(EnumC8476a enumC8476a, int i8, int i9, boolean z8) {
        if (i8 == i9 && !z8) {
            m14321k(new C8441f(enumC8476a, i8, i9, z8));
        } else {
            m14313c(new C8441f(enumC8476a, i8, i9, z8));
        }
    }

    /* renamed from: j */
    public final void m14320j(InterfaceC8490o interfaceC8490o, TextStyle textStyle) {
        Objects.m14410a(interfaceC8490o, "field");
        Objects.m14410a(textStyle, "textStyle");
        m14313c(new C8453r(interfaceC8490o, textStyle, C8430C.f36169c));
    }

    /* renamed from: i */
    public final void m14319i(EnumC8476a enumC8476a, HashMap hashMap) {
        Objects.m14410a(enumC8476a, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(hashMap);
        TextStyle textStyle = TextStyle.FULL;
        m14313c(new C8453r(enumC8476a, textStyle, new C8436a(new C8429B(Collections.singletonMap(textStyle, linkedHashMap)))));
    }

    /* renamed from: g */
    public final void m14317g(String str, String str2) {
        m14313c(new C8446k(str, str2));
    }

    /* renamed from: f */
    public final void m14316f(TextStyle textStyle) {
        Objects.m14410a(textStyle, "style");
        if (textStyle != TextStyle.FULL && textStyle != TextStyle.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        m14313c(new C8443h(textStyle, 0));
    }

    /* renamed from: d */
    public final void m14314d(char c6) {
        m14313c(new C8438c(c6));
    }

    /* renamed from: e */
    public final void m14315e(String str) {
        Objects.m14410a(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            m14313c(new C8438c(str.charAt(0)));
        } else {
            m14313c(new C8443h(str, 1));
        }
    }

    /* renamed from: a */
    public final void m14311a(DateTimeFormatter dateTimeFormatter) {
        Objects.m14410a(dateTimeFormatter, "formatter");
        m14313c(dateTimeFormatter.m14279c());
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x048c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0264  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14318h(String str) {
        int i8;
        int i9;
        char c6;
        boolean z8;
        int i10;
        int i11;
        Objects.m14410a(str, "pattern");
        int i12 = 0;
        while (i12 < str.length()) {
            char charAt = str.charAt(i12);
            if ((charAt >= 'A' && charAt <= 'Z') || (charAt >= 'a' && charAt <= 'z')) {
                int i13 = i12 + 1;
                while (i13 < str.length() && str.charAt(i13) == charAt) {
                    i13++;
                }
                int i14 = i13 - i12;
                if (charAt == 'p') {
                    if (i13 >= str.length() || (((charAt = str.charAt(i13)) < 'A' || charAt > 'Z') && (charAt < 'a' || charAt > 'z'))) {
                        i10 = i13;
                        i11 = i14;
                        i14 = 0;
                    } else {
                        i10 = i13 + 1;
                        while (i10 < str.length() && str.charAt(i10) == charAt) {
                            i10++;
                        }
                        i11 = i10 - i13;
                    }
                    if (i14 == 0) {
                        throw new IllegalArgumentException("Pad letter 'p' must be followed by valid pad pattern: ".concat(str));
                    }
                    if (i14 < 1) {
                        throw new IllegalArgumentException("The pad width must be at least one but was " + i14);
                    }
                    C8457v c8457v = this.f36256a;
                    c8457v.f36260e = i14;
                    c8457v.f36261f = ' ';
                    c8457v.f36262g = -1;
                    i14 = i11;
                    i8 = i10;
                } else {
                    i8 = i13;
                }
                InterfaceC8490o interfaceC8490o = (InterfaceC8490o) f36255i.get(Character.valueOf(charAt));
                if (interfaceC8490o != null) {
                    if (charAt != 'A') {
                        if (charAt != 'Q') {
                            if (charAt == 'S') {
                                int i15 = i14;
                                m14312b(EnumC8476a.NANO_OF_SECOND, i15, i15, false);
                            } else if (charAt != 'a') {
                                if (charAt != 'k') {
                                    if (charAt != 'q') {
                                        if (charAt != 's') {
                                            if (charAt == 'u' || charAt == 'y') {
                                                int i16 = i14;
                                                if (i16 == 2) {
                                                    LocalDate localDate = C8451p.f36236h;
                                                    Objects.m14410a(localDate, "baseDate");
                                                    m14321k(new C8451p(interfaceC8490o, 2, 2, localDate, 0));
                                                } else if (i16 < 4) {
                                                    m14324n(interfaceC8490o, i16, 19, EnumC8434G.NORMAL);
                                                } else {
                                                    m14324n(interfaceC8490o, i16, 19, EnumC8434G.EXCEEDS_PAD);
                                                }
                                            } else if (charAt == 'g') {
                                                m14324n(interfaceC8490o, i14, 19, EnumC8434G.NORMAL);
                                            } else if (charAt != 'h' && charAt != 'm') {
                                                if (charAt != 'n') {
                                                    switch (charAt) {
                                                        case 'D':
                                                            int i17 = i14;
                                                            char c8 = charAt;
                                                            if (i17 == 1) {
                                                                m14322l(interfaceC8490o);
                                                                break;
                                                            } else {
                                                                if (i17 != 2 && i17 != 3) {
                                                                    throw new IllegalArgumentException("Too many pattern letters: " + c8);
                                                                }
                                                                m14324n(interfaceC8490o, i17, 3, EnumC8434G.NOT_NEGATIVE);
                                                                break;
                                                            }
                                                        case 'E':
                                                            break;
                                                        case 'F':
                                                            char c9 = charAt;
                                                            if (i14 != 1) {
                                                                throw new IllegalArgumentException("Too many pattern letters: " + c9);
                                                            }
                                                            m14322l(interfaceC8490o);
                                                            break;
                                                        case 'G':
                                                            int i18 = i14;
                                                            char c10 = charAt;
                                                            if (i18 != 1 && i18 != 2 && i18 != 3) {
                                                                if (i18 == 4) {
                                                                    m14320j(interfaceC8490o, TextStyle.FULL);
                                                                    break;
                                                                } else {
                                                                    if (i18 != 5) {
                                                                        throw new IllegalArgumentException("Too many pattern letters: " + c10);
                                                                    }
                                                                    m14320j(interfaceC8490o, TextStyle.NARROW);
                                                                    break;
                                                                }
                                                            } else {
                                                                m14320j(interfaceC8490o, TextStyle.SHORT);
                                                                break;
                                                            }
                                                        case 'H':
                                                            break;
                                                        default:
                                                            switch (charAt) {
                                                                case 'K':
                                                                    break;
                                                                case 'L':
                                                                    break;
                                                                case 'M':
                                                                    break;
                                                                case 'N':
                                                                    break;
                                                                default:
                                                                    switch (charAt) {
                                                                        case 'c':
                                                                            if (i14 != 1) {
                                                                                i9 = i14;
                                                                                c6 = charAt;
                                                                                if (i9 == 2) {
                                                                                    throw new IllegalArgumentException("Invalid pattern \"cc\"");
                                                                                }
                                                                                z8 = true;
                                                                                if (i9 == 1 && i9 != 2) {
                                                                                    if (i9 == 3) {
                                                                                        m14320j(interfaceC8490o, z8 ? TextStyle.SHORT_STANDALONE : TextStyle.SHORT);
                                                                                        break;
                                                                                    } else if (i9 == 4) {
                                                                                        m14320j(interfaceC8490o, z8 ? TextStyle.FULL_STANDALONE : TextStyle.FULL);
                                                                                        break;
                                                                                    } else {
                                                                                        if (i9 != 5) {
                                                                                            throw new IllegalArgumentException("Too many pattern letters: " + c6);
                                                                                        }
                                                                                        m14320j(interfaceC8490o, z8 ? TextStyle.NARROW_STANDALONE : TextStyle.NARROW);
                                                                                        break;
                                                                                    }
                                                                                } else if (c6 != 'e') {
                                                                                    int i19 = i9;
                                                                                    if (c6 != 'E') {
                                                                                        if (i19 != 1) {
                                                                                            m14323m(interfaceC8490o, 2);
                                                                                            break;
                                                                                        } else {
                                                                                            m14322l(interfaceC8490o);
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        m14320j(interfaceC8490o, TextStyle.SHORT);
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    m14321k(new C8454s(c6, i9, i9, i9, 0));
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                m14321k(new C8454s(charAt, i14, i14, i14, 0));
                                                                                break;
                                                                            }
                                                                        case 'd':
                                                                            break;
                                                                        case 'e':
                                                                            break;
                                                                        default:
                                                                            if (i14 != 1) {
                                                                                m14323m(interfaceC8490o, i14);
                                                                                break;
                                                                            } else {
                                                                                m14322l(interfaceC8490o);
                                                                                break;
                                                                            }
                                                                    }
                                                            }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i9 = i14;
                                    c6 = charAt;
                                    z8 = true;
                                    if (i9 == 1) {
                                    }
                                    if (c6 != 'e') {
                                    }
                                }
                                int i20 = i14;
                                char c11 = charAt;
                                if (i20 == 1) {
                                    m14322l(interfaceC8490o);
                                } else {
                                    if (i20 != 2) {
                                        throw new IllegalArgumentException("Too many pattern letters: " + c11);
                                    }
                                    m14323m(interfaceC8490o, i20);
                                }
                            } else {
                                char c12 = charAt;
                                if (i14 != 1) {
                                    throw new IllegalArgumentException("Too many pattern letters: " + c12);
                                }
                                m14320j(interfaceC8490o, TextStyle.SHORT);
                            }
                        }
                        i9 = i14;
                        c6 = charAt;
                        z8 = false;
                        if (i9 == 1) {
                        }
                        if (c6 != 'e') {
                        }
                    }
                    m14324n(interfaceC8490o, i14, 19, EnumC8434G.NOT_NEGATIVE);
                } else {
                    char c13 = charAt;
                    if (c13 == 'z') {
                        if (i14 > 4) {
                            throw new IllegalArgumentException("Too many pattern letters: " + c13);
                        }
                        if (i14 == 4) {
                            m14313c(new C8456u(TextStyle.FULL, false));
                        } else {
                            m14313c(new C8456u(TextStyle.SHORT, false));
                        }
                    } else if (c13 == 'V') {
                        if (i14 != 2) {
                            throw new IllegalArgumentException("Pattern letter count must be 2: " + c13);
                        }
                        m14313c(new C8455t(AbstractC8491p.f36332a, "ZoneId()"));
                    } else if (c13 != 'v') {
                        String str2 = "+0000";
                        if (c13 == 'Z') {
                            if (i14 < 4) {
                                m14317g("+HHMM", "+0000");
                            } else if (i14 == 4) {
                                m14316f(TextStyle.FULL);
                            } else {
                                if (i14 != 5) {
                                    throw new IllegalArgumentException("Too many pattern letters: " + c13);
                                }
                                m14317g("+HH:MM:ss", "Z");
                            }
                        } else if (c13 == 'O') {
                            if (i14 == 1) {
                                m14316f(TextStyle.SHORT);
                            } else {
                                if (i14 != 4) {
                                    throw new IllegalArgumentException("Pattern letter count must be 1 or 4: " + c13);
                                }
                                m14316f(TextStyle.FULL);
                            }
                        } else if (c13 == 'X') {
                            if (i14 > 5) {
                                throw new IllegalArgumentException("Too many pattern letters: " + c13);
                            }
                            m14317g(C8446k.f36217d[i14 + (i14 == 1 ? 0 : 1)], "Z");
                        } else if (c13 == 'x') {
                            if (i14 > 5) {
                                throw new IllegalArgumentException("Too many pattern letters: " + c13);
                            }
                            if (i14 == 1) {
                                str2 = "+00";
                            } else if (i14 % 2 != 0) {
                                str2 = "+00:00";
                            }
                            m14317g(C8446k.f36217d[i14 + (i14 == 1 ? 0 : 1)], str2);
                        } else if (c13 != 'W') {
                            int i21 = i14;
                            if (c13 == 'w') {
                                if (i21 > 2) {
                                    throw new IllegalArgumentException("Too many pattern letters: " + c13);
                                }
                                m14321k(new C8454s(c13, i21, i21, 2, 0));
                            } else {
                                if (c13 != 'Y') {
                                    throw new IllegalArgumentException("Unknown pattern letter: " + c13);
                                }
                                if (i21 == 2) {
                                    m14321k(new C8454s(c13, i21, i21, 2, 0));
                                } else {
                                    m14321k(new C8454s(c13, i21, i21, 19, 0));
                                }
                            }
                        } else {
                            if (i14 > 1) {
                                throw new IllegalArgumentException("Too many pattern letters: " + c13);
                            }
                            m14321k(new C8454s(c13, i14, i14, i14, 0));
                        }
                    } else if (i14 == 1) {
                        m14313c(new C8456u(TextStyle.SHORT, true));
                    } else {
                        if (i14 != 4) {
                            throw new IllegalArgumentException("Wrong number of  pattern letters: " + c13);
                        }
                        m14313c(new C8456u(TextStyle.FULL, true));
                    }
                }
                i12 = i8 - 1;
            } else if (charAt == '\'') {
                int i22 = i12 + 1;
                int i23 = i22;
                while (i23 < str.length()) {
                    if (str.charAt(i23) == '\'') {
                        int i24 = i23 + 1;
                        if (i24 < str.length() && str.charAt(i24) == '\'') {
                            i23 = i24;
                        }
                        if (i23 < str.length()) {
                            throw new IllegalArgumentException("Pattern ends with an incomplete string literal: ".concat(str));
                        }
                        String substring = str.substring(i22, i23);
                        if (substring.isEmpty()) {
                            m14314d('\'');
                        } else {
                            m14315e(substring.replace("''", "'"));
                        }
                        i12 = i23;
                    }
                    i23++;
                }
                if (i23 < str.length()) {
                }
            } else if (charAt == '[') {
                m14326p();
            } else if (charAt == ']') {
                if (this.f36256a.f36257b == null) {
                    throw new IllegalArgumentException("Pattern invalid as it contains ] without previous [");
                }
                m14325o();
            } else {
                if (charAt == '{' || charAt == '}' || charAt == '#') {
                    throw new IllegalArgumentException("Pattern includes reserved character: '" + charAt + "'");
                }
                m14314d(charAt);
            }
            i12++;
        }
    }

    /* renamed from: p */
    public final void m14326p() {
        C8457v c8457v = this.f36256a;
        c8457v.f36262g = -1;
        this.f36256a = new C8457v(c8457v);
    }

    /* renamed from: o */
    public final void m14325o() {
        C8457v c8457v = this.f36256a;
        if (c8457v.f36257b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (c8457v.f36258c.size() > 0) {
            C8457v c8457v2 = this.f36256a;
            C8439d c8439d = new C8439d(c8457v2.f36258c, c8457v2.f36259d);
            this.f36256a = this.f36256a.f36257b;
            m14313c(c8439d);
            return;
        }
        this.f36256a = this.f36256a.f36257b;
    }

    /* renamed from: c */
    public final int m14313c(InterfaceC8440e interfaceC8440e) {
        Objects.m14410a(interfaceC8440e, "pp");
        C8457v c8457v = this.f36256a;
        int i8 = c8457v.f36260e;
        if (i8 > 0) {
            C8447l c8447l = new C8447l(interfaceC8440e, i8, c8457v.f36261f);
            c8457v.f36260e = 0;
            c8457v.f36261f = (char) 0;
            interfaceC8440e = c8447l;
        }
        c8457v.f36258c.add(interfaceC8440e);
        this.f36256a.f36262g = -1;
        return r5.f36258c.size() - 1;
    }

    /* renamed from: q */
    public final DateTimeFormatter m14327q(EnumC8433F enumC8433F, C8416r c8416r) {
        return m14328r(Locale.getDefault(), enumC8433F, c8416r);
    }

    /* renamed from: r */
    public final DateTimeFormatter m14328r(Locale locale, EnumC8433F enumC8433F, C8416r c8416r) {
        Objects.m14410a(locale, "locale");
        while (this.f36256a.f36257b != null) {
            m14325o();
        }
        return new DateTimeFormatter(new C8439d(this.f36258c, false), locale, C8431D.f36170a, enumC8433F, c8416r, null);
    }
}
