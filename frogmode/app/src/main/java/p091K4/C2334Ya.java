package p091K4;

import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p050F6.C1157z;
import p070I0.C1554K;
import p100L4.C2792A;
import p129P.AbstractC3488b;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.C6901l;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p311j5.AbstractC8939a;

/* renamed from: K4.Ya */
/* loaded from: classes3.dex */
public final class C2334Ya {

    /* renamed from: a */
    public static final Object f8418a = AbstractC1125G.m2226e0(new C0911j("ara", "ar"), new C0911j("chi", "zh"), new C0911j("zho", "zh"), new C0911j("eng", "en"), new C0911j("fre", "fr"), new C0911j("fra", "fr"), new C0911j("ger", "de"), new C0911j("deu", "de"), new C0911j("ind", "id"), new C0911j("ita", "it"), new C0911j("may", "ms"), new C0911j("msa", "ms"), new C0911j("por", "pt"), new C0911j("rus", "ru"), new C0911j("spa", "es"), new C0911j("tha", "th"), new C0911j("vie", "vi"), new C0911j("jpn", "ja"));

    /* renamed from: b */
    public static final Object f8419b = AbstractC1125G.m2226e0(new C0911j("arabic", "ar"), new C0911j("chinese", "zh"), new C0911j("english", "en"), new C0911j("french", "fr"), new C0911j("german", "de"), new C0911j("indonesian", "id"), new C0911j("italian", "it"), new C0911j("malay", "ms"), new C0911j("portuguese", "pt"), new C0911j("russian", "ru"), new C0911j("spanish", "es"), new C0911j("thai", "th"), new C0911j("vietnamese", "vi"), new C0911j("japanese", "ja"));

    /* renamed from: a */
    public static final int m4473a(C2308Wa c2308Wa, String str) {
        String lowerCase = c2308Wa.f8358a.getLabel().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        int i8 = 0;
        int i9 = (AbstractC5444k.m9023c(c2308Wa.f8358a.getLanguage(), "en") || AbstractC7056w.m12391I0(lowerCase, "english", false)) ? 0 : 100;
        int i10 = c2308Wa.f8359b ? -5 : 0;
        boolean z8 = true;
        boolean z9 = AbstractC7049p.m12340O0(lowerCase, "forced", false) || AbstractC7049p.m12340O0(lowerCase, "signs", false) || AbstractC7049p.m12340O0(lowerCase, "songs", false) || AbstractC7049p.m12340O0(lowerCase, "episode name", false);
        if (!AbstractC7049p.m12340O0(lowerCase, "full", false) && !AbstractC7049p.m12340O0(lowerCase, "dialogue", false) && !AbstractC7049p.m12340O0(lowerCase, "cr", false) && !AbstractC7049p.m12340O0(lowerCase, "track", false)) {
            z8 = false;
        }
        if (AbstractC5444k.m9023c(str, "dub")) {
            if (!z9) {
                if (z8) {
                    i8 = 10;
                }
            }
            i8 = -10;
        } else {
            if (!z8) {
                if (z9) {
                    i8 = 20;
                }
            }
            i8 = -10;
        }
        return i9 + i10 + i8;
    }

    /* renamed from: b */
    public static C0911j m4474b(String str, String str2) {
        Double m12381w0;
        Double m12381w02;
        String quote = Pattern.quote(str2);
        AbstractC5444k.m9027g(quote, "quote(...)");
        String concat = quote.concat("\\s*:\\s*\\{\\s*start\\s*:\\s*([0-9.]+)\\s*,\\s*end\\s*:\\s*([0-9.]+)");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        AbstractC5444k.m9028h(concat, "pattern");
        Pattern compile = Pattern.compile(concat, C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        if (m6403k == null || (m12381w0 = AbstractC7055v.m12381w0((String) ((C1127I) m6403k.m12317a()).get(1))) == null || (m12381w02 = AbstractC7055v.m12381w0((String) ((C1127I) m6403k.m12317a()).get(2))) == null) {
            return null;
        }
        return new C0911j(m12381w0, m12381w02);
    }

    /* renamed from: c */
    public static C0911j m4475c(String str, String str2) {
        Object obj;
        Double m12381w0;
        Double m12381w02;
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        C6901l c6901l = new C6901l(C7047n.m12321c(AbstractC8939a.m14909c("\\{\\s*start\\s*:\\s*([0-9.]+)\\s*,\\s*end\\s*:\\s*([0-9.]+)\\s*,\\s*title\\s*:\\s*\"([^\"]+)\""), str));
        while (true) {
            if (!c6901l.hasNext()) {
                obj = null;
                break;
            }
            obj = c6901l.next();
            if (AbstractC7056w.m12384B0((String) ((C1127I) ((C7045l) obj).m12317a()).get(3), str2, true)) {
                break;
            }
        }
        C7045l c7045l = (C7045l) obj;
        if (c7045l == null || (m12381w0 = AbstractC7055v.m12381w0((String) ((C1127I) c7045l.m12317a()).get(1))) == null || (m12381w02 = AbstractC7055v.m12381w0((String) ((C1127I) c7045l.m12317a()).get(2))) == null) {
            return null;
        }
        return new C0911j(m12381w0, m12381w02);
    }

    /* renamed from: d */
    public static String m4476d(String str, String str2) {
        String str3;
        String quote = Pattern.quote(str2);
        AbstractC5444k.m9027g(quote, "quote(...)");
        String concat = quote.concat("\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"");
        AbstractC5444k.m9028h(concat, "pattern");
        Pattern compile = Pattern.compile(concat);
        AbstractC5444k.m9027g(compile, "compile(...)");
        AbstractC5444k.m9028h(str, "input");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        String m12388F0 = (m6403k == null || (str3 = (String) ((C1127I) m6403k.m12317a()).get(1)) == null) ? null : AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC8939a.m14907a("\\\\u([0-9a-fA-F]{4})").m12326f(new C2171M9(10), str3), "\\/", "/", false), "\\\"", "\"", false), "\\n", "\n", false), "\\r", "\r", false), "\\t", "\t", false), "\\\\", "\\", false);
        return m12388F0 == null ? "" : m12388F0;
    }

    /* renamed from: e */
    public static Integer m4477e(int i8, String str) {
        char c6;
        char charAt = str.charAt(i8);
        if (charAt != '[') {
            c6 = charAt == '{' ? '}' : ']';
            return null;
        }
        int i9 = 0;
        Character ch = null;
        while (i8 < str.length()) {
            char charAt2 = str.charAt(i8);
            if (ch != null) {
                if (charAt2 == '\\') {
                    i8++;
                } else if (charAt2 == ch.charValue()) {
                    ch = null;
                }
            } else if (charAt2 == '\"' || charAt2 == '\'' || charAt2 == '`') {
                ch = Character.valueOf(charAt2);
            } else if (charAt2 == charAt) {
                i9++;
            } else if (charAt2 == c6 && i9 - 1 == 0) {
                return Integer.valueOf(i8);
            }
            i8++;
        }
        return null;
    }

    /* renamed from: f */
    public static SkipTimes m4478f(String str) {
        C0911j m4474b = m4474b(str, "intro_chapter");
        if (m4474b == null) {
            m4474b = m4475c(str, "Intro");
        }
        C0911j m4474b2 = m4474b(str, "outro_chapter");
        if (m4474b2 == null && (m4474b2 = m4475c(str, "Outro")) == null) {
            m4474b2 = m4475c(str, "Credits");
        }
        if (m4474b == null && m4474b2 == null) {
            return null;
        }
        return new SkipTimes(m4474b != null ? (Double) m4474b.f3268m : null, m4474b != null ? (Double) m4474b.f3269n : null, m4474b2 != null ? (Double) m4474b2.f3268m : null, m4474b2 != null ? (Double) m4474b2.f3269n : null, (Double) null, (Double) null, (String) null, (String) null, (String) null, 496, (AbstractC5439f) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x012e, code lost:
    
        if (r3 != null) goto L55;
     */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.util.Map] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m4479g(String str, String str2) {
        String str3;
        C2308Wa c2308Wa;
        String str4;
        String str5;
        C6434f m12318b;
        int i8;
        Integer m4477e;
        int i9 = 1;
        AbstractC5444k.m9028h(str, "html");
        AbstractC5444k.m9028h(str2, "audio");
        String quote = Pattern.quote("subtitles");
        String m378A = AbstractC0165m.m378A(quote, "quote(...)", "\\b", quote, "\\s*:\\s*\\[");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        AbstractC5444k.m9028h(m378A, "pattern");
        Pattern compile = Pattern.compile(m378A, C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        if (m6403k == null || (m12318b = m6403k.m12318b()) == null || (m4477e = m4477e((i8 = m12318b.f25936n), str)) == null) {
            str3 = null;
        } else {
            str3 = str.substring(i8 + 1, m4477e.intValue());
            AbstractC5444k.m9027g(str3, "substring(...)");
        }
        if (str3 == null) {
            return C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        Character ch = null;
        int i10 = 0;
        while (i10 < str3.length()) {
            char charAt = str3.charAt(i10);
            if (ch == null) {
                if (charAt != '\"' && charAt != '\'' && charAt != '`') {
                    if (charAt == '{') {
                        Integer m4477e2 = m4477e(i10, str3);
                        if (m4477e2 == null) {
                            break;
                        }
                        int intValue = m4477e2.intValue();
                        String substring = str3.substring(i10 + 1, intValue);
                        AbstractC5444k.m9027g(substring, "substring(...)");
                        arrayList.add(substring);
                        i10 = intValue;
                    } else {
                        continue;
                    }
                } else {
                    ch = Character.valueOf(charAt);
                }
            } else if (charAt == '\\') {
                i10++;
            } else if (charAt == ch.charValue()) {
                ch = null;
            }
            i10++;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11 += i9;
            String str6 = (String) obj;
            String m4476d = m4476d(str6, "url");
            if (AbstractC7049p.m12354c1(m4476d)) {
                m4476d = null;
            }
            if (m4476d == null) {
                c2308Wa = null;
            } else {
                String m4476d2 = m4476d(str6, "language");
                if (AbstractC7049p.m12354c1(m4476d2)) {
                    m4476d2 = "Subtitle";
                }
                String m4166f = AbstractC2017B9.m4166f(m4476d);
                String m4166f2 = AbstractC2017B9.m4166f(m4476d2);
                EnumC7048o enumC7048o2 = EnumC7048o.f28389n;
                C7045l m12323b = AbstractC8939a.m14909c("_([a-z]{3})_\\d+\\.(?:ass|vtt|srt)").m12323b(m4476d, 0);
                if (m12323b != null && (str5 = (String) ((C1127I) m12323b.m12317a()).get(i9)) != null) {
                    String lowerCase = str5.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    str4 = (String) f8418a.get(lowerCase);
                }
                String lowerCase2 = AbstractC7049p.m12333E1(AbstractC7049p.m12376y1('(', m4476d2, m4476d2)).toString().toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                str4 = (String) f8419b.get(lowerCase2);
                if (str4 == null) {
                    str4 = "und";
                }
                SubtitleItem subtitleItem = new SubtitleItem(m4166f, m4166f2, str4, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null);
                String quote2 = Pattern.quote("default");
                AbstractC5444k.m9027g(quote2, "quote(...)");
                String concat = quote2.concat("\\s*:\\s*true\\b");
                AbstractC5444k.m9028h(concat, "pattern");
                Pattern compile2 = Pattern.compile(concat, C2792A.m5099a(2));
                AbstractC5444k.m9027g(compile2, "compile(...)");
                c2308Wa = new C2308Wa(subtitleItem, compile2.matcher(str6).find());
            }
            if (c2308Wa != null) {
                arrayList2.add(c2308Wa);
            }
            i9 = 1;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList2.get(i12);
            i12++;
            if (hashSet.add(((C2308Wa) obj2).f8358a.getUrl())) {
                arrayList3.add(obj2);
            }
        }
        List m2324j1 = AbstractC1147p.m2324j1(arrayList3, new C1554K(14, new C2321Xa(str2, 0)));
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
        Iterator it = m2324j1.iterator();
        while (it.hasNext()) {
            arrayList4.add(((C2308Wa) it.next()).f8358a);
        }
        return AbstractC1147p.m2332r1(arrayList4);
    }
}
