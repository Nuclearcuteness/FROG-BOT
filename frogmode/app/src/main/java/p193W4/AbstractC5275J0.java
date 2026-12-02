package p193W4;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p100L4.C2792A;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.ZonedDateTime;
import p304j$.time.format.DateTimeFormatter;

/* renamed from: W4.J0 */
/* loaded from: classes3.dex */
public abstract class AbstractC5275J0 {

    /* renamed from: a */
    public static final ZoneId f21304a;

    /* renamed from: b */
    public static final DateTimeFormatter f21305b;

    /* renamed from: c */
    public static final C7047n f21306c;

    static {
        ZoneId m14178of = ZoneId.m14178of("America/Los_Angeles");
        AbstractC5444k.m9027g(m14178of, "of(...)");
        f21304a = m14178of;
        f21305b = DateTimeFormatter.ofPattern("MMMM d, uuuu", Locale.ENGLISH);
        f21306c = new C7047n("<a\\b([^>]*?)>(.*?)</a>", AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p));
    }

    /* renamed from: a */
    public static final String m8801a(String str, String str2) {
        String quote = Pattern.quote(str2);
        String m378A = AbstractC0165m.m378A(quote, "quote(...)", "\\b", quote, "\\s*=\\s*['\"]([^'\"]+)['\"]");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        AbstractC5444k.m9028h(m378A, "pattern");
        Pattern compile = Pattern.compile(m378A, C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        AbstractC5444k.m9028h(str, "input");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        if (m6403k != null) {
            return (String) ((C1127I) m6403k.m12317a()).get(1);
        }
        return null;
    }

    /* renamed from: b */
    public static final ZoneId m8802b() {
        return f21304a;
    }

    /* renamed from: c */
    public static final ArrayList m8803c(C5387p2 c5387p2, String str, Instant instant) {
        LocalDate localDate;
        String str2;
        if (!AbstractC7049p.m12340O0(str, "chpt_rows", false) && !AbstractC7049p.m12340O0(str, "o_chapter-container", false)) {
            throw new IllegalArgumentException("Publisher chapter format changed");
        }
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12198A0(AbstractC6904o.m12211x0(C7047n.m12321c(f21306c, str), new C0158f(29, c5387p2)), 3));
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        Pattern compile = Pattern.compile("New chapter coming[^!<]*(?:!|$)", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        String m8806f = m8806f(str);
        AbstractC5444k.m9028h(m8806f, "input");
        Matcher matcher = compile.matcher(m8806f);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, m8806f);
        C5318Y c5318y = null;
        String m12319c = m6403k != null ? m6403k.m12319c() : null;
        if (m12319c != null) {
            Pattern compile2 = Pattern.compile("(?:in\\s+)?(\\d+)\\s+(day|hour|minute|week)s?", C2792A.m5099a(2));
            AbstractC5444k.m9027g(compile2, "compile(...)");
            Matcher matcher2 = compile2.matcher(m12319c);
            AbstractC5444k.m9027g(matcher2, "matcher(...)");
            C7045l m6403k2 = AbstractC3488b.m6403k(matcher2, 0, m12319c);
            Long m12395M0 = (m6403k2 == null || (str2 = (String) ((C1127I) m6403k2.m12317a()).get(1)) == null) ? null : AbstractC7056w.m12395M0(str2);
            String str3 = m6403k2 != null ? (String) ((C1127I) m6403k2.m12317a()).get(2) : null;
            if (str3 == null) {
                str3 = "";
            }
            ZonedDateTime atZone = instant.atZone(f21304a);
            if (AbstractC7049p.m12340O0(m12319c, "tomorrow", true)) {
                localDate = atZone.mo14199c().plusDays(1L);
            } else if (AbstractC7049p.m12340O0(m12319c, "today", true)) {
                localDate = atZone.mo14199c();
            } else {
                if (m12395M0 != null) {
                    C6434f c6434f = new C6434f(0, 365, 1);
                    long longValue = m12395M0.longValue();
                    Integer valueOf = (-2147483648L > longValue || longValue >= 2147483648L) ? null : Integer.valueOf((int) longValue);
                    if (valueOf != null ? c6434f.m11008h(valueOf.intValue()) : false) {
                        localDate = str3.equalsIgnoreCase("day") ? atZone.mo14199c().plusDays(m12395M0.longValue()) : str3.equalsIgnoreCase("week") ? atZone.mo14199c().plusWeeks(m12395M0.longValue()) : str3.equalsIgnoreCase("hour") ? atZone.plusHours(m12395M0.longValue()).mo14199c() : atZone.plusMinutes(m12395M0.longValue()).mo14199c();
                    }
                }
                localDate = null;
            }
            if (localDate != null) {
                String m8872a = c5387p2.m8872a();
                String localDate2 = localDate.toString();
                AbstractC5444k.m9027g(localDate2, "toString(...)");
                c5318y = new C5318Y(c5387p2.f21901a, c5387p2.f21903c, c5387p2.f21902b, m8872a, localDate2, "Next chapter", true, m12319c, (Long) null, (String) null, 768);
            }
        }
        return AbstractC1147p.m2317c1(AbstractC1148q.m2347j0(c5318y), m12199B0);
    }

    /* renamed from: d */
    public static final List m8804d(List list, LinkedHashMap linkedHashMap, long j8, boolean z8) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C5387p2 c5387p2 = (C5387p2) obj;
            if (!z8) {
                Long l8 = (Long) linkedHashMap.get(c5387p2.f21902b);
                long longValue = j8 - (l8 != null ? l8.longValue() : 0L);
                if (0 <= longValue && longValue < 3600000) {
                }
            }
            arrayList.add(obj);
        }
        return AbstractC1147p.m2324j1(arrayList, new C5272I0(linkedHashMap, 0));
    }

    /* renamed from: e */
    public static final long m8805e(long j8, String str) {
        Long l8;
        Object m7903z;
        Long l9;
        String obj;
        long j9 = 0;
        if (str == null || (obj = AbstractC7049p.m12333E1(str).toString()) == null || (l8 = AbstractC7056w.m12395M0(obj)) == null || l8.longValue() < 0) {
            l8 = null;
        }
        if (str != null) {
            try {
                m7903z = Long.valueOf(ZonedDateTime.parse(str, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            l9 = (Long) m7903z;
        } else {
            l9 = null;
        }
        long j10 = 60000 + j8;
        if (l8 != null) {
            long j11 = 1000;
            Long l10 = l8.longValue() <= (Long.MAX_VALUE - j8) / j11 ? l8 : null;
            if (l10 != null) {
                j9 = (l10.longValue() * j11) + j8;
                return Math.max(j10, j9);
            }
        }
        if (l9 != null) {
            j9 = l9.longValue();
        }
        return Math.max(j10, j9);
    }

    /* renamed from: f */
    public static final String m8806f(String str) {
        AbstractC5444k.m9028h(str, "value");
        Pattern compile = Pattern.compile("<[^>]*>");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(str).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(replaceAll, "&amp;", "&", false), "&quot;", "\"", false), "&#39;", "'", false), "&#039;", "'", false), "&apos;", "'", false), "&nbsp;", " ", false), "&rsquo;", "’", false);
        Pattern compile2 = Pattern.compile("\\s+");
        AbstractC5444k.m9027g(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(m12388F0).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        return AbstractC7049p.m12333E1(replaceAll2).toString();
    }

    /* renamed from: g */
    public static final String m8807g(String str) {
        AbstractC5444k.m9028h(str, "value");
        String normalize = Normalizer.normalize(str, Normalizer.Form.NFKD);
        AbstractC5444k.m9027g(normalize, "normalize(...)");
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", normalize, locale, "toLowerCase(...)");
        Pattern compile = Pattern.compile("[^a-z0-9]");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(m516q).replaceAll("");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        return replaceAll;
    }
}
