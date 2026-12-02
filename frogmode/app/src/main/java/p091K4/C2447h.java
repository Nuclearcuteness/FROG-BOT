package p091K4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p059G6.C1329g;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6892c;
import p259d7.C6901l;
import p259d7.C6911v;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;

/* renamed from: K4.h */
/* loaded from: classes3.dex */
public final class C2447h {

    /* renamed from: a */
    public static final C2447h f8863a = new C2447h();

    /* renamed from: b */
    public static final C7047n f8864b = new C7047n("!==\\s*[\"']string[\"']\\s*\\?\\s*[\"'](\\d+)[\"']\\s*:\\s*[\"'][\"']");

    /* renamed from: c */
    public static final C7047n f8865c = new C7047n("function [A-Za-z0-9_$]+\\(\\)\\{return ([A-Za-z0-9_$]+)\\|\\|\"\"\\}");

    /* renamed from: d */
    public static final C7047n f8866d = new C7047n("function ([A-Za-z0-9_$]+)\\(\\)\\s*\\{\\s*(?:const|let|var)\\s+[A-Za-z0-9_$]+\\s*=\\s*\\[");

    /* renamed from: e */
    public static final C7047n f8867e = new C7047n("function ([A-Za-z0-9_$]+)\\(([A-Za-z0-9_$]+)(?:,[A-Za-z0-9_$]+)*\\)\\{return \\2=\\2-\\(?([-\\d+*\\s]+?)\\)?,([A-Za-z0-9_$]+)\\(\\)\\[\\2\\]\\}");

    /* renamed from: f */
    public static final C7047n f8868f = new C7047n("function ([A-Za-z0-9_$]+)\\(([A-Za-z0-9_$]+),([A-Za-z0-9_$]+)\\)\\{return ([A-Za-z0-9_$]+)\\(([A-Za-z0-9_$]+)(?:([-+][\\d+*\\s-]+)|-\\{[A-Za-z0-9_$]+:\\s*(-?\\d+)\\s*\\}\\.[A-Za-z0-9_$]+)?\\)\\}");

    /* renamed from: g */
    public static final C7047n f8869g = new C7047n("([A-Za-z0-9_$]+)\\(\\s*(-?\\d+)\\s*(?:,\\s*(-?\\d+)\\s*)?\\)");

    /* renamed from: h */
    public static final C7047n f8870h = new C7047n("=\\[((?:([A-Za-z0-9_$]+)\\(\\s*(-?\\d+)\\s*(?:,\\s*(-?\\d+)\\s*)?\\)(?:\\+([A-Za-z0-9_$]+)\\(\\s*(-?\\d+)\\s*(?:,\\s*(-?\\d+)\\s*)?\\)){0,7},){3}([A-Za-z0-9_$]+)\\(\\s*(-?\\d+)\\s*(?:,\\s*(-?\\d+)\\s*)?\\)(?:\\+([A-Za-z0-9_$]+)\\(\\s*(-?\\d+)\\s*(?:,\\s*(-?\\d+)\\s*)?\\)){0,7})]");

    /* renamed from: i */
    public static final C7047n f8871i = new C7047n("[A-Za-z0-9+/]{11}=");

    /* renamed from: j */
    public static final C7047n f8872j = new C7047n("const\\s+[A-Za-z0-9_$]+\\s*=\\s*(([A-Za-z0-9_$]+)\\(\\s*(-?\\d+)\\s*(?:,\\s*(-?\\d+)\\s*)?\\))\\s*,");

    /* renamed from: k */
    public static final C7047n f8873k = new C7047n("[{,]\\s*saltMul\\s*:");

    /* renamed from: l */
    public static final C7047n f8874l = new C7047n("-?\\d+(?:\\s*[-+*]\\s*-?\\d+)*");

    /* renamed from: m */
    public static final C7047n f8875m = new C7047n("[-+]*[^-+]+");

    /* renamed from: a */
    public static int m4655a(String str) {
        C6911v m12210w0 = AbstractC6904o.m12210w0(C7047n.m12321c(f8875m, AbstractC7056w.m12388F0(str, " ", "", false)), C2433g.f8804t);
        Iterator it = m12210w0.f27721a.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            String str2 = (String) m12210w0.f27722b.mo350c(it.next());
            int i9 = 1;
            while (true) {
                if (!AbstractC7049p.m12371t1(str2, '+') && !AbstractC7049p.m12371t1(str2, '-')) {
                    break;
                }
                if (AbstractC7049p.m12371t1(str2, '-')) {
                    i9 = -i9;
                }
                str2 = str2.substring(1);
                AbstractC5444k.m9027g(str2, "substring(...)");
            }
            Iterator it2 = AbstractC7049p.m12369r1(str2, new char[]{'*'}, 0, 6).iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                Integer m12394L0 = AbstractC7056w.m12394L0((String) it2.next());
                if (m12394L0 == null) {
                    return 0;
                }
                i10 *= m12394L0.intValue();
            }
            i8 += i9 * i10;
        }
        return i8;
    }

    /* renamed from: c */
    public static String m4656c(String str, int i8, C1329g c1329g, LinkedHashMap linkedHashMap, C1329g c1329g2) {
        C2391d c2391d;
        C2405e c2405e;
        List list;
        Integer num;
        C7045l m12324d = f8869g.m12324d(str);
        if (m12324d != null && (c2391d = (C2391d) c1329g2.get(((C1127I) m12324d.m12317a()).get(1))) != null && (c2405e = (C2405e) linkedHashMap.get(c2391d.f8665a)) != null && (list = (List) c1329g.get(c2405e.f8711a)) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null && (num = (Integer) AbstractC1147p.m2302N0(c2391d.f8666b, AbstractC1145n.m2276j0(new Integer[]{AbstractC7056w.m12394L0((String) ((C1127I) m12324d.m12317a()).get(2)), AbstractC7056w.m12394L0((String) ((C1127I) m12324d.m12317a()).get(3))}))) != null) {
                return (String) list.get((list.size() + ((((num.intValue() + c2391d.f8667c) - c2405e.f8712b) + i8) % list.size())) % list.size());
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final Integer m4657d(String str, LinkedHashMap linkedHashMap) {
        String str2 = (String) linkedHashMap.get(str);
        if (str2 != null) {
            if (!f8874l.m12325e(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                return Integer.valueOf(m4655a(str2));
            }
        }
        return null;
    }

    /* renamed from: e */
    public static ArrayList m4658e(String str, char c6) {
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        Character ch = null;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < str.length()) {
            char charAt = str.charAt(i9);
            if (ch != null) {
                if (charAt == '\\') {
                    i9++;
                } else if (charAt == ch.charValue()) {
                    ch = null;
                }
            } else if (charAt == '\"' || charAt == '\'') {
                ch = Character.valueOf(charAt);
            } else if (charAt == '(' || charAt == '[' || charAt == '{') {
                i11++;
            } else if (charAt == ')' || charAt == ']' || charAt == '}') {
                i11--;
            } else if (charAt == c6 && i11 == 0) {
                String substring = str.substring(i10, i9);
                AbstractC5444k.m9027g(substring, "substring(...)");
                arrayList.add(AbstractC7049p.m12333E1(substring).toString());
                i10 = i9 + 1;
            }
            i9++;
        }
        String substring2 = str.substring(i10);
        AbstractC5444k.m9027g(substring2, "substring(...)");
        arrayList.add(AbstractC7049p.m12333E1(substring2).toString());
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* renamed from: f */
    public static String m4659f(String str, int i8, C1329g c1329g, LinkedHashMap linkedHashMap, C1329g c1329g2) {
        String m4656c;
        StringBuilder sb = new StringBuilder();
        ArrayList m4658e = m4658e(str, '+');
        int size = m4658e.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = m4658e.get(i9);
            i9++;
            String str2 = (String) obj;
            if (str2.length() >= 2 && ((AbstractC7049p.m12347V0(str2) == '\"' || AbstractC7049p.m12347V0(str2) == '\'') && AbstractC7049p.m12355d1(str2) == AbstractC7049p.m12347V0(str2))) {
                m4656c = str2.substring(1, str2.length() - 1);
                AbstractC5444k.m9027g(m4656c, "substring(...)");
            } else if (!f8869g.m12325e(str2) || (m4656c = m4656c(str2, i8, c1329g, linkedHashMap, c1329g2)) == null) {
                return null;
            }
            sb.append(m4656c);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x03f5, code lost:
    
        if (p091K4.C2447h.f8871i.m12325e(r0) != false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0432, code lost:
    
        if (r0 == null) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04df, code lost:
    
        if (p266e7.AbstractC7049p.m12346U0(r4, ']') != false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x05d3, code lost:
    
        if (r4.equals("false") == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x05dc, code lost:
    
        if (r4.equals("true") == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x05f2, code lost:
    
        r36 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x05fe, code lost:
    
        if (r4 == null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x05e5, code lost:
    
        if (r4.equals("!1") == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x05ee, code lost:
    
        if (r4.equals("!0") == false) goto L220;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x060c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0629 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0247  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2419f m4660b(String str) {
        int i8;
        char c6;
        int i9;
        String str2;
        C7045l m12323b;
        String substring;
        C6901l c6901l;
        String str3;
        String str4;
        String str5;
        C2391d c2391d;
        String str6;
        C6433e it;
        C2419f c2419f;
        String str7;
        String str8;
        String str9;
        String str10;
        C6433e c6433e;
        C2189O c2189o;
        ArrayList arrayList;
        Integer m4657d;
        Integer m4657d2;
        C2419f c2419f2;
        String str11;
        C7045l m12323b2;
        String str12;
        int i10;
        Object obj;
        Object obj2;
        String str13 = str;
        C1329g c1329g = new C1329g();
        C6901l c6901l2 = new C6901l(C7047n.m12321c(f8866d, str13));
        while (true) {
            i8 = 1;
            c6 = '\\';
            if (!c6901l2.hasNext()) {
                break;
            }
            C7045l c7045l = (C7045l) c6901l2.next();
            int i11 = c7045l.m12318b().f25936n;
            ArrayList arrayList2 = new ArrayList();
            int i12 = i11 + 1;
            while (true) {
                if (i12 >= str13.length()) {
                    obj = null;
                    break;
                }
                char charAt = str13.charAt(i12);
                if (charAt != ' ') {
                    if (charAt == '\"' || charAt == '\'') {
                        StringBuilder sb = new StringBuilder();
                        int i13 = i12 + 1;
                        while (i13 < str13.length() && str13.charAt(i13) != charAt) {
                            if (str13.charAt(i13) == '\\') {
                                int i14 = i13 + 1;
                                obj = null;
                                if (i14 >= str13.length()) {
                                    break;
                                }
                                sb.append(str13.charAt(i14));
                                i13 += 2;
                            } else {
                                sb.append(str13.charAt(i13));
                                i13++;
                            }
                        }
                        obj = null;
                        if (i13 >= str13.length()) {
                            break;
                        }
                        i12 = i13 + 1;
                        arrayList2.add(sb.toString());
                    } else if (charAt != ',') {
                        obj2 = charAt != ']' ? null : arrayList2;
                    }
                }
                i12++;
            }
            obj2 = obj;
            if (obj2 != null) {
                c1329g.put(((C1127I) c7045l.m12317a()).get(1), obj2);
            }
        }
        C1329g m2804c = c1329g.m2804c();
        C6892c m12321c = C7047n.m12321c(f8867e, str13);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C6901l c6901l3 = new C6901l(m12321c);
        while (true) {
            i9 = 4;
            if (!c6901l3.hasNext()) {
                break;
            }
            C7045l c7045l2 = (C7045l) c6901l3.next();
            linkedHashMap.put(((C1127I) c7045l2.m12317a()).get(1), new C2405e((String) ((C1127I) c7045l2.m12317a()).get(4), m4655a((String) ((C1127I) c7045l2.m12317a()).get(3))));
        }
        C1329g c1329g2 = new C1329g();
        for (String str14 : linkedHashMap.keySet()) {
            c1329g2.put(str14, new C2391d(0, 0, str14));
        }
        C6901l c6901l4 = new C6901l(C7047n.m12321c(f8868f, str13));
        while (c6901l4.hasNext()) {
            C7045l c7045l3 = (C7045l) c6901l4.next();
            String str15 = (String) ((C1127I) c7045l3.m12317a()).get(4);
            if (linkedHashMap.containsKey(str15)) {
                String str16 = (String) ((C1127I) c7045l3.m12317a()).get(6);
                String str17 = (String) ((C1127I) c7045l3.m12317a()).get(7);
                Object obj3 = ((C1127I) c7045l3.m12317a()).get(1);
                int i15 = !AbstractC5444k.m9023c(((C1127I) c7045l3.m12317a()).get(5), ((C1127I) c7045l3.m12317a()).get(2)) ? 1 : 0;
                if (str16.length() > 0) {
                    i10 = m4655a(str16);
                } else if (str17.length() > 0) {
                    Integer m12394L0 = AbstractC7056w.m12394L0(str17);
                    if (m12394L0 != null) {
                        i10 = -m12394L0.intValue();
                    }
                } else {
                    i10 = 0;
                }
                c1329g2.put(obj3, new C2391d(i15, i10, str15));
            }
        }
        C1329g m2804c2 = c1329g2.m2804c();
        C7045l m12323b3 = f8864b.m12323b(str13, 0);
        String str18 = m12323b3 != null ? (String) ((C1127I) m12323b3.m12317a()).get(1) : null;
        C7045l m12323b4 = f8865c.m12323b(str13, 0);
        if (m12323b4 != null && (str12 = (String) ((C1127I) m12323b4.m12317a()).get(1)) != null) {
            String quote = Pattern.quote(str12);
            String m378A = AbstractC0165m.m378A(quote, "quote(...)", "(?<![A-Za-z0-9_$])", quote, "\\s*=\\s*(([A-Za-z0-9_$]+)\\(\\s*(-?\\d+)\\s*(?:,\\s*(-?\\d+)\\s*)?\\))");
            AbstractC5444k.m9028h(m378A, "pattern");
            Pattern compile = Pattern.compile(m378A);
            AbstractC5444k.m9027g(compile, "compile(...)");
            Matcher matcher = compile.matcher(str13);
            AbstractC5444k.m9027g(matcher, "matcher(...)");
            C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str13);
            if (m6403k != null) {
                str2 = (String) ((C1127I) m6403k.m12317a()).get(1);
                m12323b = f8873k.m12323b(str13, 0);
                if (m12323b != null) {
                    int m12357f1 = AbstractC7049p.m12357f1(str13, '{', m12323b.m12318b().f25935m, 4);
                    Integer valueOf = Integer.valueOf(m12357f1);
                    if (m12357f1 < 0) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        int intValue = valueOf.intValue();
                        int i16 = intValue;
                        Character ch = null;
                        int i17 = 0;
                        while (i16 < str13.length()) {
                            char charAt2 = str13.charAt(i16);
                            if (ch == null) {
                                if (charAt2 == '\"' || charAt2 == '\'') {
                                    ch = Character.valueOf(charAt2);
                                } else if (charAt2 != '{' && charAt2 != '[' && charAt2 != '(') {
                                    if ((charAt2 == '}' || charAt2 == ']' || charAt2 == ')') && i17 - 1 == 0) {
                                        substring = str13.substring(intValue + 1, i16);
                                        AbstractC5444k.m9027g(substring, "substring(...)");
                                        break;
                                    }
                                } else {
                                    i17++;
                                }
                            } else if (charAt2 == c6) {
                                i16++;
                            } else if (charAt2 == ch.charValue()) {
                                ch = null;
                            }
                            i16++;
                            c6 = '\\';
                        }
                    }
                }
                substring = null;
                c6901l = new C6901l(C7047n.m12321c(f8870h, str13));
                while (c6901l.hasNext()) {
                    C7045l c7045l4 = (C7045l) c6901l.next();
                    ArrayList m4658e = m4658e((String) ((C1127I) c7045l4.m12317a()).get(i8), ',');
                    if (m4658e.size() == i9) {
                        CharSequence charSequence = (CharSequence) AbstractC1147p.m2299K0(m4658e);
                        C7047n c7047n = f8869g;
                        C7045l m12323b5 = c7047n.m12323b(charSequence, 0);
                        if (m12323b5 != null && (c2391d = (C2391d) m2804c2.get(((C1127I) m12323b5.m12317a()).get(i8))) != null) {
                            C2405e c2405e = (C2405e) linkedHashMap.get(c2391d.f8665a);
                            List list = (List) m2804c.get(c2405e != null ? c2405e.f8711a : null);
                            if (list != null) {
                                int i18 = c7045l4.m12318b().f25935m;
                                int m12356e1 = AbstractC7049p.m12356e1(i18, i9, str13, "const ");
                                Integer valueOf2 = Integer.valueOf(m12356e1);
                                if (m12356e1 < 0) {
                                    valueOf2 = null;
                                }
                                if (valueOf2 != null) {
                                    int intValue2 = valueOf2.intValue();
                                    String substring2 = str13.substring(intValue2, i18);
                                    AbstractC5444k.m9027g(substring2, "substring(...)");
                                    if (!AbstractC7049p.m12341P0(substring2, ';') && (m12323b2 = f8872j.m12323b(str13, intValue2)) != null) {
                                        if (m12323b2.m12318b().f25935m != intValue2) {
                                            m12323b2 = null;
                                        }
                                        if (m12323b2 != null) {
                                            str6 = (String) ((C1127I) m12323b2.m12317a()).get(i8);
                                            C6434f m2343f0 = AbstractC1148q.m2343f0(list);
                                            ArrayList arrayList3 = new ArrayList();
                                            it = m2343f0.iterator();
                                            while (it.f25940o) {
                                                int mo2221a = it.mo2221a();
                                                ArrayList arrayList4 = new ArrayList();
                                                int size = m4658e.size();
                                                String str19 = str18;
                                                int i19 = 0;
                                                while (i19 < size) {
                                                    Object obj4 = m4658e.get(i19);
                                                    int i20 = i19 + 1;
                                                    int i21 = size;
                                                    List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n, (String) obj4), new C2377c(mo2221a, m2804c, linkedHashMap, m2804c2)));
                                                    if (!m12199B0.isEmpty()) {
                                                        List list2 = m12199B0;
                                                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                            Iterator it2 = list2.iterator();
                                                            while (it2.hasNext()) {
                                                                if (((String) it2.next()) == null) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        str11 = AbstractC1147p.m2306R0(list2, "", null, null, 0, null, null, 62);
                                                    }
                                                    str11 = null;
                                                    if (str11 != null) {
                                                        arrayList4.add(str11);
                                                    }
                                                    i19 = i20;
                                                    size = i21;
                                                }
                                                if (arrayList4.size() != 4) {
                                                    arrayList4 = null;
                                                }
                                                if (arrayList4 != null) {
                                                    if (str19 == null) {
                                                        str7 = str2 != null ? m4656c(str2, mo2221a, m2804c, linkedHashMap, m2804c2) : null;
                                                        if (str7 == null) {
                                                            str7 = str6 != null ? m4656c(str6, mo2221a, m2804c, linkedHashMap, m2804c2) : null;
                                                        }
                                                    } else {
                                                        str7 = str19;
                                                    }
                                                    str8 = str2;
                                                    if (!AbstractC7049p.m12354c1(str7)) {
                                                        for (int i22 = 0; i22 < str7.length(); i22++) {
                                                            if (Character.isDigit(str7.charAt(i22))) {
                                                            }
                                                        }
                                                        if (substring == null) {
                                                            C2189O.Companion.getClass();
                                                            c2189o = C2189O.f7969k;
                                                            str9 = substring;
                                                            str10 = str6;
                                                            c6433e = it;
                                                        } else {
                                                            ArrayList m4658e2 = m4658e(substring, ',');
                                                            int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m4658e2, 10));
                                                            str9 = substring;
                                                            if (m2224c0 < 16) {
                                                                m2224c0 = 16;
                                                            }
                                                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
                                                            int size2 = m4658e2.size();
                                                            str10 = str6;
                                                            for (int i23 = 0; i23 < size2; i23++) {
                                                                int i24 = size2;
                                                                String str20 = (String) m4658e2.get(i23);
                                                                linkedHashMap2.put(AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(':', str20, str20)).toString(), AbstractC7049p.m12333E1(AbstractC7049p.m12373v1(':', str20, "")).toString());
                                                                m4658e2 = m4658e2;
                                                                size2 = i24;
                                                                it = it;
                                                            }
                                                            c6433e = it;
                                                            String str21 = (String) linkedHashMap2.get("parts");
                                                            if (str21 != null) {
                                                                if (!AbstractC7049p.m12371t1(str21, '[')) {
                                                                }
                                                                str21 = null;
                                                                if (str21 != null) {
                                                                    String substring3 = str21.substring(1, str21.length() - 1);
                                                                    AbstractC5444k.m9027g(substring3, "substring(...)");
                                                                    ArrayList m4658e3 = m4658e(substring3, ',');
                                                                    ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(m4658e3, 10));
                                                                    int size3 = m4658e3.size();
                                                                    int i25 = 0;
                                                                    while (true) {
                                                                        if (i25 < size3) {
                                                                            Object obj5 = m4658e3.get(i25);
                                                                            i25++;
                                                                            ArrayList arrayList6 = m4658e3;
                                                                            String m4659f = m4659f((String) obj5, mo2221a, m2804c, linkedHashMap, m2804c2);
                                                                            if (m4659f == null) {
                                                                                break;
                                                                            }
                                                                            arrayList5.add(m4659f);
                                                                            m4658e3 = arrayList6;
                                                                        } else {
                                                                            if (!arrayList5.isEmpty()) {
                                                                                C2189O.Companion.getClass();
                                                                                if (C2189O.f7968j.containsAll(arrayList5)) {
                                                                                    arrayList = arrayList5;
                                                                                    if (arrayList != null && (m4657d = m4657d("saltMul", linkedHashMap2)) != null) {
                                                                                        int intValue3 = m4657d.intValue();
                                                                                        m4657d2 = m4657d("saltAdd", linkedHashMap2);
                                                                                        if (m4657d2 != null) {
                                                                                            int intValue4 = m4657d2.intValue();
                                                                                            Integer m4657d3 = m4657d("fragMul", linkedHashMap2);
                                                                                            if (m4657d3 != null) {
                                                                                                int intValue5 = m4657d3.intValue();
                                                                                                Integer m4657d4 = m4657d("fragAdd", linkedHashMap2);
                                                                                                if (m4657d4 != null) {
                                                                                                    int intValue6 = m4657d4.intValue();
                                                                                                    String str22 = (String) linkedHashMap2.get("bootPrefix");
                                                                                                    String m4659f2 = str22 != null ? m4659f(str22, mo2221a, m2804c, linkedHashMap, m2804c2) : null;
                                                                                                    if (m4659f2 != null) {
                                                                                                        String str23 = m4659f2.length() > 0 ? m4659f2 : null;
                                                                                                        if (str23 != null) {
                                                                                                            String str24 = (String) linkedHashMap2.get("join");
                                                                                                            String m4659f3 = str24 != null ? m4659f(str24, mo2221a, m2804c, linkedHashMap, m2804c2) : null;
                                                                                                            if (m4659f3 != null) {
                                                                                                                String str25 = (String) linkedHashMap2.get("omitEmptyLane");
                                                                                                                if (str25 != null) {
                                                                                                                    int hashCode = str25.hashCode();
                                                                                                                    if (hashCode != 1071) {
                                                                                                                        if (hashCode != 1072) {
                                                                                                                            if (hashCode != 3569038) {
                                                                                                                                if (hashCode == 97196323) {
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (c2419f2 == null) {
                                                                                                                        arrayList3.add(c2419f2);
                                                                                                                    }
                                                                                                                    str18 = str19;
                                                                                                                    str2 = str8;
                                                                                                                    substring = str9;
                                                                                                                    str6 = str10;
                                                                                                                    it = c6433e;
                                                                                                                }
                                                                                                                boolean z8 = false;
                                                                                                                c2189o = new C2189O(intValue3, intValue4, intValue5, intValue6, str23, m4659f3, arrayList, z8);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            arrayList = null;
                                                                            if (arrayList != null) {
                                                                                int intValue32 = m4657d.intValue();
                                                                                m4657d2 = m4657d("saltAdd", linkedHashMap2);
                                                                                if (m4657d2 != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c2189o = null;
                                                        }
                                                        c2419f2 = new C2419f(str7, arrayList4, c2189o);
                                                        if (c2419f2 == null) {
                                                        }
                                                        str18 = str19;
                                                        str2 = str8;
                                                        substring = str9;
                                                        str6 = str10;
                                                        it = c6433e;
                                                    }
                                                    str9 = substring;
                                                    str10 = str6;
                                                    c6433e = it;
                                                    c2419f2 = null;
                                                    if (c2419f2 == null) {
                                                    }
                                                    str18 = str19;
                                                    str2 = str8;
                                                    substring = str9;
                                                    str6 = str10;
                                                    it = c6433e;
                                                }
                                                str8 = str2;
                                                str9 = substring;
                                                str10 = str6;
                                                c6433e = it;
                                                c2419f2 = null;
                                                if (c2419f2 == null) {
                                                }
                                                str18 = str19;
                                                str2 = str8;
                                                substring = str9;
                                                str6 = str10;
                                                it = c6433e;
                                            }
                                            str3 = str18;
                                            str4 = str2;
                                            str5 = substring;
                                            c2419f = (C2419f) AbstractC1147p.m2322h1(arrayList3);
                                            if (c2419f != null) {
                                                return c2419f;
                                            }
                                            str13 = str;
                                            str18 = str3;
                                            str2 = str4;
                                            substring = str5;
                                            i8 = 1;
                                            i9 = 4;
                                        }
                                    }
                                }
                                str6 = null;
                                C6434f m2343f02 = AbstractC1148q.m2343f0(list);
                                ArrayList arrayList32 = new ArrayList();
                                it = m2343f02.iterator();
                                while (it.f25940o) {
                                }
                                str3 = str18;
                                str4 = str2;
                                str5 = substring;
                                c2419f = (C2419f) AbstractC1147p.m2322h1(arrayList32);
                                if (c2419f != null) {
                                }
                                str13 = str;
                                str18 = str3;
                                str2 = str4;
                                substring = str5;
                                i8 = 1;
                                i9 = 4;
                            }
                        }
                        str3 = str18;
                        str4 = str2;
                        str5 = substring;
                        str13 = str;
                        str18 = str3;
                        str2 = str4;
                        substring = str5;
                        i8 = 1;
                        i9 = 4;
                    } else {
                        str13 = str;
                    }
                }
                return null;
            }
        }
        str2 = null;
        m12323b = f8873k.m12323b(str13, 0);
        if (m12323b != null) {
        }
        substring = null;
        c6901l = new C6901l(C7047n.m12321c(f8870h, str13));
        while (c6901l.hasNext()) {
        }
        return null;
    }
}
