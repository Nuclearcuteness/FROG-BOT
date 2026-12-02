package p300i5;

import java.util.Locale;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p311j5.AbstractC8939a;

/* renamed from: i5.O5 */
/* loaded from: classes3.dex */
public abstract class AbstractC7939O5 {

    /* renamed from: a */
    public static final Set f33140a = AbstractC1130L.m2244W("sub", "dub", "subbed", "dubbed", "raw", "default", "auto", "und");

    /* renamed from: b */
    public static final Object f33141b = AbstractC1125G.m2226e0(new C0911j("espanol", "Spanish"), new C0911j("espanol latino", "Spanish"), new C0911j("latino", "Spanish"), new C0911j("castellano", "Spanish"), new C0911j("sp", "Spanish"), new C0911j("esp", "Spanish"), new C0911j("la", "Spanish"), new C0911j("lat", "Spanish"), new C0911j("latam", "Spanish"), new C0911j("po", "Portuguese"), new C0911j("br", "Portuguese"), new C0911j("pob", "Portuguese"), new C0911j("ptb", "Portuguese"), new C0911j("jp", "Japanese"), new C0911j("kr", "Korean"), new C0911j("vn", "Vietnamese"), new C0911j("gr", "Greek"), new C0911j("cz", "Czech"), new C0911j("dk", "Danish"), new C0911j("ua", "Ukrainian"), new C0911j("se", "Swedish"), new C0911j("ger", "German"), new C0911j("fre", "French"), new C0911j("dut", "Dutch"), new C0911j("chi", "Chinese"), new C0911j("gre", "Greek"), new C0911j("cze", "Czech"), new C0911j("per", "Persian"), new C0911j("rum", "Romanian"), new C0911j("slo", "Slovak"), new C0911j("may", "Malay"), new C0911j("alb", "Albanian"), new C0911j("arm", "Armenian"), new C0911j("geo", "Georgian"), new C0911j("baq", "Basque"), new C0911j("mac", "Macedonian"), new C0911j("bur", "Burmese"), new C0911j("wel", "Welsh"), new C0911j("ice", "Icelandic"), new C0911j("fil", "Tagalog"), new C0911j("francais", "French"), new C0911j("deutsch", "German"), new C0911j("italiano", "Italian"), new C0911j("portugues", "Portuguese"), new C0911j("brazilian", "Portuguese"), new C0911j("brasil", "Portuguese"), new C0911j("nihongo", "Japanese"), new C0911j("jpn", "Japanese"), new C0911j("eng", "English"), new C0911j("filipino", "Tagalog"), new C0911j("bahasa", "Indonesian"), new C0911j("bahasa indonesia", "Indonesian"), new C0911j("farsi", "Persian"), new C0911j("cn", "Chinese"), new C0911j("zh", "Chinese"), new C0911j("mandarin", "Chinese"));

    /* renamed from: c */
    public static final C7047n f33142c = new C7047n("\\b(dub(bed)?|sub(bed|titles?|s)?|audio|uncut|multi|hd|fhd|sd|soft|hard|cc|forced|full)\\b", EnumC7048o.f28389n);

    /* renamed from: d */
    public static final C7047n f33143d = new C7047n("^([A-Za-z]{2,3})[-_][A-Za-z0-9]{2,4}$");

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static final String m13568a(String str) {
        String str2 = (String) f33141b.get(str);
        if (str2 != null) {
            return str2;
        }
        int length = str.length();
        if (2 > length || length >= 4) {
            return null;
        }
        String displayLanguage = Locale.forLanguageTag(str).getDisplayLanguage(Locale.US);
        AbstractC5444k.m9025e(displayLanguage);
        if (AbstractC7049p.m12354c1(displayLanguage) || displayLanguage.equalsIgnoreCase(str)) {
            return null;
        }
        return displayLanguage;
    }

    /* renamed from: b */
    public static final String m13569b(String str) {
        String obj = str != null ? AbstractC7049p.m12333E1(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() != 0) {
            C7045l m12323b = f33143d.m12323b(obj, 0);
            if (m12323b != null) {
                String str2 = (String) ((C1127I) m12323b.m12317a()).get(1);
                Locale locale = Locale.US;
                AbstractC5444k.m9027g(locale, "US");
                String lowerCase = str2.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                String m13568a = m13568a(lowerCase);
                if (m13568a != null) {
                    return m13568a;
                }
            }
            String obj2 = AbstractC7049p.m12333E1(AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(AbstractC8939a.m14907a("\\s+").m12327g(AbstractC8939a.m14907a("[\\[\\](){}_/|]").m12327g(f33142c.m12327g(obj, " "), " "), " ")).toString(), '-', 183, ',', '.')).toString();
            Locale locale2 = Locale.US;
            String m516q = AbstractC0203L.m516q(locale2, "US", obj2, locale2, "toLowerCase(...)");
            if (m516q.length() != 0 && !f33140a.contains(m516q)) {
                String m13568a2 = m13568a(m516q);
                return m13568a2 != null ? m13568a2 : AbstractC1147p.m2306R0(AbstractC7049p.m12369r1(obj2, new char[]{' '}, 0, 6), " ", null, null, 0, null, new C8103g2(29), 30);
            }
        }
        return null;
    }
}
