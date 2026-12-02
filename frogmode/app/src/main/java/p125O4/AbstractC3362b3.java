package p125O4;

import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7042i;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p311j5.AbstractC8939a;

/* renamed from: O4.b3 */
/* loaded from: classes3.dex */
public abstract class AbstractC3362b3 {

    /* renamed from: a */
    public static final List f12114a = AbstractC1148q.m2345h0("Name", "Fontname", "Fontsize", "PrimaryColour", "SecondaryColour", "OutlineColour", "BackColour", "Bold", "Italic", "Underline", "StrikeOut", "ScaleX", "ScaleY", "Spacing", "Angle", "BorderStyle", "Outline", "Shadow", "Alignment", "MarginL", "MarginR", "MarginV", "Encoding");

    /* renamed from: b */
    public static final Object f12115b = AbstractC1125G.m2226e0(new C0911j("name", "Default"), new C0911j("fontname", "Arial"), new C0911j("fontsize", "20"), new C0911j("primarycolour", "&H00FFFFFF"), new C0911j("secondarycolour", "&H000000FF"), new C0911j("outlinecolour", "&H00000000"), new C0911j("backcolour", "&H00000000"), new C0911j("bold", "0"), new C0911j("italic", "0"), new C0911j("underline", "0"), new C0911j("strikeout", "0"), new C0911j("scalex", "100"), new C0911j("scaley", "100"), new C0911j("spacing", "0"), new C0911j("angle", "0"), new C0911j("borderstyle", "1"), new C0911j("outline", "2"), new C0911j("shadow", "0"), new C0911j("alignment", "2"), new C0911j("marginl", "10"), new C0911j("marginr", "10"), new C0911j("marginv", "10"), new C0911j("encoding", "1"));

    /* renamed from: c */
    public static final List f12116c = AbstractC1148q.m2345h0("Layer", "Start", "End", "Style", "Name", "MarginL", "MarginR", "MarginV", "Effect", "Text");

    /* renamed from: d */
    public static final Set f12117d = AbstractC1130L.m2244W("scripttype", "playresx", "playresy");

    /* renamed from: e */
    public static final C7047n f12118e = AbstractC8939a.m14907a("\\n[ \\t]*\\n");

    /* renamed from: f */
    public static final C7047n f12119f = AbstractC8939a.m14907a("\\s+");

    /* renamed from: g */
    public static final C7047n f12120g = AbstractC8939a.m14907a("\\\\r([^\\\\}]+)");

    /* renamed from: h */
    public static final C7047n f12121h = AbstractC8939a.m14907a("\\\\(pos|move|org)\\(([^)]*)\\)");

    /* renamed from: i */
    public static final C7047n f12122i;

    /* renamed from: j */
    public static final C7047n f12123j;

    /* renamed from: k */
    public static final C7047n f12124k;

    /* renamed from: l */
    public static final C7047n f12125l;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f12122i = AbstractC8939a.m14909c("<(/?)([ibu])>");
        f12123j = AbstractC8939a.m14907a("<[^>]*>");
        f12124k = AbstractC8939a.m14907a("\\{\\\\[^}]*\\}");
        f12125l = AbstractC8939a.m14907a("\\{\\\\an[789]\\}");
    }

    /* renamed from: a */
    public static final Integer m5997a(String str, ArrayList arrayList) {
        Object obj;
        String str2;
        String obj2;
        Integer m12394L0;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i8);
            i8++;
            if (AbstractC7056w.m12384B0((String) ((C0911j) obj).f3268m, str, true)) {
                break;
            }
        }
        C0911j c0911j = (C0911j) obj;
        if (c0911j == null || (str2 = (String) c0911j.f3269n) == null || (obj2 = AbstractC7049p.m12333E1(str2).toString()) == null || (m12394L0 = AbstractC7056w.m12394L0(obj2)) == null || m12394L0.intValue() <= 0) {
            return null;
        }
        return m12394L0;
    }

    /* renamed from: b */
    public static final LinkedHashMap m5998b(String str, ArrayList arrayList) {
        int i8 = 0;
        ArrayList m2339y1 = AbstractC1147p.m2339y1(arrayList, AbstractC7049p.m12369r1(str, new char[]{','}, arrayList.size(), 2));
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2339y1, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        int size = m2339y1.size();
        while (i8 < size) {
            Object obj = m2339y1.get(i8);
            i8++;
            C0911j c0911j = (C0911j) obj;
            String str2 = (String) c0911j.f3268m;
            String str3 = (String) c0911j.f3269n;
            if (!AbstractC5444k.m9023c(str2, "text")) {
                str3 = AbstractC7049p.m12333E1(str3).toString();
            }
            linkedHashMap.put(str2, str3);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (r3 == null) goto L12;
     */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.Map] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m5999c(Map map, String str, C0911j c0911j) {
        List<String> list = f12114a;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        for (String str2 : list) {
            Locale locale = Locale.ROOT;
            String m516q = AbstractC0203L.m516q(locale, "ROOT", str2, locale, "toLowerCase(...)");
            String str3 = (String) map.get(m516q);
            if (str3 != null) {
                if (str3.length() <= 0) {
                    str3 = null;
                }
            }
            str3 = (String) AbstractC1125G.m2222a0(m516q, f12115b);
            if (m516q.equals("name")) {
                str3 = AbstractC5147m.m8442m(str, str3);
            } else if (c0911j != null) {
                if (m516q.equals("fontsize") || m516q.equals("marginv")) {
                    str3 = m6007k(((Number) c0911j.f3269n).doubleValue(), str3);
                } else if (m516q.equals("marginl") || m516q.equals("marginr")) {
                    str3 = m6007k(((Number) c0911j.f3268m).doubleValue(), str3);
                }
            }
            arrayList.add(str3);
        }
        return AbstractC5147m.m8427F("Style: ", AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, null, 62));
    }

    /* renamed from: d */
    public static final String m6000d(long j8) {
        if (j8 < 0) {
            j8 = 0;
        }
        long j9 = j8 / 10;
        long j10 = 60;
        long j11 = 100;
        return String.format(Locale.ROOT, "%d:%02d:%02d.%02d", Arrays.copyOf(new Object[]{Long.valueOf(j9 / 360000), Long.valueOf((j9 / 6000) % j10), Long.valueOf((j9 / j11) % j10), Long.valueOf(j9 % j11)}, 4));
    }

    /* renamed from: e */
    public static final ArrayList m6001e(String str) {
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12369r1, 10));
        Iterator it = m12369r1.iterator();
        while (it.hasNext()) {
            String obj = AbstractC7049p.m12333E1((String) it.next()).toString();
            Locale locale = Locale.ROOT;
            arrayList.add(AbstractC0203L.m516q(locale, "ROOT", obj, locale, "toLowerCase(...)"));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static final String m6002f(double d8) {
        double m9571N = AbstractC5779a.m9571N(d8 * 100) / 100.0d;
        long j8 = (long) m9571N;
        return m9571N == ((double) j8) ? String.valueOf(j8) : String.valueOf(m9571N);
    }

    /* renamed from: g */
    public static final boolean m6003g(String str) {
        AbstractC5444k.m9028h(str, "label");
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", str, locale, "toLowerCase(...)");
        return AbstractC7049p.m12340O0(m516q, "signs", false) || AbstractC7049p.m12340O0(m516q, "songs", false) || AbstractC7049p.m12340O0(m516q, "forced", false);
    }

    /* renamed from: h */
    public static final String m6004h(String str) {
        Object m7903z;
        String obj = AbstractC7049p.m12333E1(str).toString();
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", obj, locale, "toLowerCase(...)");
        if (m516q.length() == 0 || m516q.equals("und")) {
            return null;
        }
        if (m516q.length() != 2) {
            return m516q;
        }
        try {
            m7903z = Locale.forLanguageTag(m516q).getISO3Language();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        String str2 = (String) m7903z;
        if (str2 == null) {
            return m516q;
        }
        String str3 = str2.length() != 0 ? str2 : null;
        return str3 == null ? m516q : str3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0139, code lost:
    
        if (r9.equals("[v4+ styles]") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0143, code lost:
    
        r6 = java.util.Locale.ROOT;
        r6 = p008B.AbstractC0203L.m516q(r6, "ROOT", r15, r6, "toLowerCase(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x014d, code lost:
    
        if (r6.equals("format") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014f, code lost:
    
        r11 = m6001e(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x015c, code lost:
    
        if (r6.equals("style") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015e, code lost:
    
        r3 = m5998b(r3, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0166, code lost:
    
        if (r9.equals("[v4 styles]") == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0168, code lost:
    
        r0 = p050F6.AbstractC1125G.m2235n0(r3);
        r6 = (java.lang.String) r3.get("tertiarycolour");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0174, code lost:
    
        if (r6 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0176, code lost:
    
        r0.put("outlinecolour", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x017b, code lost:
    
        r3 = (java.lang.String) r3.get("alignment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0183, code lost:
    
        if (r3 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0185, code lost:
    
        r3 = p266e7.AbstractC7056w.m12394L0(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0189, code lost:
    
        if (r3 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x018b, code lost:
    
        r3 = r3.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x018f, code lost:
    
        if (5 > r3) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0193, code lost:
    
        if (r3 >= 8) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0195, code lost:
    
        r3 = r3 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a1, code lost:
    
        r0.put("alignment", java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019a, code lost:
    
        if (9 > r3) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x019e, code lost:
    
        if (r3 >= 12) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a0, code lost:
    
        r3 = r3 - 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a8, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01a9, code lost:
    
        r7.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0140, code lost:
    
        if (r9.equals("[v4 styles]") == false) goto L45;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC3344X2 m6005i(String str) {
        String str2;
        String obj;
        String obj2;
        C0911j c0911j;
        String m12389G0 = AbstractC7056w.m12389G0(AbstractC7056w.m12388F0(AbstractC7049p.m12363l1(str, "\ufeff"), "\r\n", "\n", false), '\r', '\n');
        Iterator it = AbstractC7049p.m12358g1(m12389G0).iterator();
        do {
            C7042i c7042i = (C7042i) it;
            str2 = "";
            if (!c7042i.hasNext()) {
                boolean m12391I0 = AbstractC7056w.m12391I0(AbstractC7049p.m12337I1(m12389G0).toString(), "WEBVTT", false);
                boolean z8 = !m12391I0;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = f12118e.m12328h(m12389G0, 0).iterator();
                while (it2.hasNext()) {
                    List m12359h1 = AbstractC7049p.m12359h1((String) it2.next());
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m12359h1, 10));
                    Iterator it3 = m12359h1.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(AbstractC7049p.m12335G1((String) it3.next()).toString());
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList3.size();
                    boolean z9 = false;
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj3 = arrayList3.get(i8);
                        i8++;
                        if (z9) {
                            arrayList4.add(obj3);
                        } else if (!AbstractC7049p.m12354c1((String) obj3)) {
                            arrayList4.add(obj3);
                            z9 = true;
                        }
                    }
                    String str3 = (String) AbstractC1147p.m2301M0(arrayList4);
                    if (str3 != null) {
                        if (m12391I0) {
                            if (!AbstractC7056w.m12391I0(str3, "WEBVTT", false) && !AbstractC7056w.m12391I0(str3, "NOTE", false)) {
                                if (AbstractC7056w.m12391I0(str3, "STYLE", false) || AbstractC7056w.m12391I0(str3, "REGION", false)) {
                                    arrayList2.add(AbstractC1147p.m2306R0(arrayList4, "\n", null, null, 0, null, null, 62));
                                }
                            }
                        }
                        int size2 = arrayList4.size();
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size2) {
                                i9 = -1;
                                break;
                            }
                            Object obj4 = arrayList4.get(i10);
                            i10++;
                            if (AbstractC7049p.m12340O0((String) obj4, "-->", false)) {
                                break;
                            }
                            i9++;
                        }
                        if (i9 >= 0) {
                            List m12370s1 = AbstractC7049p.m12370s1((CharSequence) arrayList4.get(i9), new String[]{"-->"}, 2, 2);
                            String str4 = (String) m12370s1.get(0);
                            String str5 = (String) m12370s1.get(1);
                            Long m5783N = AbstractC3265D2.m5783N(str4);
                            if (m5783N != null) {
                                long longValue = m5783N.longValue();
                                List m12328h = f12119f.m12328h(AbstractC7049p.m12333E1(str5).toString(), 2);
                                Long m5783N2 = AbstractC3265D2.m5783N((String) m12328h.get(0));
                                if (m5783N2 != null) {
                                    long longValue2 = m5783N2.longValue();
                                    String m12334F1 = AbstractC7049p.m12334F1(AbstractC1147p.m2306R0(AbstractC1147p.m2296H0(arrayList4, i9 + 1), "\n", null, null, 0, null, null, 62), '\n');
                                    if (!AbstractC7049p.m12354c1(m12334F1)) {
                                        if (m12391I0) {
                                            String str6 = (String) AbstractC1147p.m2302N0(1, m12328h);
                                            if (str6 == null) {
                                                str6 = "";
                                            }
                                            obj = AbstractC7049p.m12333E1(str6).toString();
                                        } else {
                                            obj = "";
                                        }
                                        arrayList.add(new C3372d3(longValue, longValue2, obj, m12334F1, z8));
                                    }
                                }
                            }
                        }
                    }
                }
                return new C3377e3(arrayList, arrayList2, z8);
            }
            obj2 = AbstractC7049p.m12333E1((String) c7042i.next()).toString();
            if (AbstractC7056w.m12384B0(obj2, "[Events]", true)) {
                break;
            }
        } while (!AbstractC7056w.m12384B0(obj2, "[Script Info]", true));
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        List<String> list = f12114a;
        ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        for (String str7 : list) {
            Locale locale = Locale.ROOT;
            arrayList8.add(AbstractC0203L.m516q(locale, "ROOT", str7, locale, "toLowerCase(...)"));
        }
        List<String> list2 = f12116c;
        ArrayList arrayList9 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        for (String str8 : list2) {
            Locale locale2 = Locale.ROOT;
            arrayList9.add(AbstractC0203L.m516q(locale2, "ROOT", str8, locale2, "toLowerCase(...)"));
        }
        Iterator it4 = AbstractC7049p.m12358g1(m12389G0).iterator();
        while (true) {
            C7042i c7042i2 = (C7042i) it4;
            if (!c7042i2.hasNext()) {
                Integer m5997a = m5997a("PlayResX", arrayList5);
                Integer m5997a2 = m5997a("PlayResY", arrayList5);
                if (m5997a != null && m5997a2 != null) {
                    c0911j = new C0911j(m5997a, m5997a2);
                } else if (m5997a != null) {
                    c0911j = new C0911j(m5997a, Integer.valueOf(m5997a.intValue() != 1280 ? (m5997a.intValue() * 3) / 4 : 1024));
                } else if (m5997a2 != null) {
                    c0911j = new C0911j(Integer.valueOf(m5997a2.intValue() != 1024 ? (m5997a2.intValue() * 4) / 3 : 1280), m5997a2);
                } else {
                    c0911j = null;
                }
                return new C3358b(arrayList5, c0911j, arrayList6, arrayList7);
            }
            String obj5 = AbstractC7049p.m12333E1((String) c7042i2.next()).toString();
            if (obj5.length() != 0 && !AbstractC7056w.m12391I0(obj5, ";", false)) {
                if (!AbstractC7056w.m12391I0(obj5, "[", false) || !AbstractC7056w.m12383A0(obj5, "]", false)) {
                    int m12351Z0 = AbstractC7049p.m12351Z0(obj5, ':', 0, 6);
                    if (m12351Z0 >= 0) {
                        String substring = obj5.substring(0, m12351Z0);
                        AbstractC5444k.m9027g(substring, "substring(...)");
                        String obj6 = AbstractC7049p.m12333E1(substring).toString();
                        String substring2 = obj5.substring(m12351Z0 + 1);
                        AbstractC5444k.m9027g(substring2, "substring(...)");
                        String obj7 = AbstractC7049p.m12337I1(substring2).toString();
                        switch (str2.hashCode()) {
                            case -1694550615:
                                if (str2.equals("[events]")) {
                                    Locale locale3 = Locale.ROOT;
                                    String m516q = AbstractC0203L.m516q(locale3, "ROOT", obj6, locale3, "toLowerCase(...)");
                                    if (m516q.equals("format")) {
                                        arrayList9 = m6001e(obj7);
                                        break;
                                    } else if (m516q.equals("dialogue")) {
                                        LinkedHashMap m5998b = m5998b(obj7, arrayList9);
                                        LinkedHashMap linkedHashMap = (m5998b.containsKey("start") && m5998b.containsKey("end") && m5998b.containsKey("text")) ? m5998b : null;
                                        if (linkedHashMap != null) {
                                            arrayList7.add(linkedHashMap);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 302277045:
                                if (str2.equals("[script info]")) {
                                    arrayList5.add(new C0911j(obj6, AbstractC7049p.m12333E1(obj7).toString()));
                                    break;
                                }
                                break;
                            case 829184692:
                                break;
                            case 1884941517:
                                break;
                        }
                    }
                } else {
                    Locale locale4 = Locale.ROOT;
                    str2 = AbstractC0203L.m516q(locale4, "ROOT", obj5, locale4, "toLowerCase(...)");
                }
            }
        }
    }

    /* renamed from: j */
    public static final boolean m6006j(String str, String str2) {
        String m6004h;
        String m6004h2 = m6004h(str);
        if (m6004h2 == null || (m6004h = m6004h(str2)) == null) {
            return true;
        }
        return m6004h2.equals(m6004h);
    }

    /* renamed from: k */
    public static final String m6007k(double d8, String str) {
        String m6002f;
        Double m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(str).toString());
        return (m12381w0 == null || (m6002f = m6002f(m12381w0.doubleValue() * d8)) == null) ? str : m6002f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x013d, code lost:
    
        if (r13 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a0, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0140, code lost:
    
        if (r6 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x014a, code lost:
    
        if (m6003g(r6.getLabel()) == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0158, code lost:
    
        if (m6006j(r6.getLanguage(), r13.getLanguage()) == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x015c, code lost:
    
        if (r3 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x015f, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0160, code lost:
    
        if (r6 != null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x018c, code lost:
    
        return new p125O4.C3281H2(r6, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015b, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0162, code lost:
    
        r15 = r14.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0166, code lost:
    
        if (r2 >= r15) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0168, code lost:
    
        r0 = r14.get(r2);
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x017d, code lost:
    
        if (m6006j(((com.anilili.data.model.SubtitleItem) r0).getLanguage(), r13.getLanguage()) == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0181, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0184, code lost:
    
        if (r6 != null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0180, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0131 A[EDGE_INSN: B:100:0x0131->B:101:0x0131 BREAK  A[LOOP:6: B:92:0x0107->B:106:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[LOOP:6: B:92:0x0107->B:106:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C3281H2 m6008l(String str, List list, boolean z8) {
        Object obj;
        Object obj2;
        SubtitleItem subtitleItem;
        boolean z9;
        boolean z10;
        boolean z11;
        AbstractC5444k.m9028h(list, "subtitles");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            int i8 = 0;
            boolean z12 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            SubtitleItem subtitleItem2 = (SubtitleItem) next;
            if (!AbstractC7049p.m12354c1(subtitleItem2.getUrl())) {
                String m6248g = AbstractC3452u1.m6248g(subtitleItem2.getUrl(), subtitleItem2.getMimeType());
                i8 = m6248g == null ? 1 : !m6248g.equals("application/ttml+xml") ? 1 : 0;
            }
            if (i8 != 0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj3 = arrayList.get(i9);
            i9++;
            if (m6003g(((SubtitleItem) obj3).getLabel())) {
                arrayList2.add(obj3);
            }
        }
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i10);
                i10++;
                if (AbstractC5444k.m9023c(((SubtitleItem) obj).getLabel(), str)) {
                    break;
                }
            }
            SubtitleItem subtitleItem3 = (SubtitleItem) obj;
            if (subtitleItem3 != null) {
                subtitleItem = !m6003g(subtitleItem3.getLabel()) ? subtitleItem3 : null;
            }
            ArrayList arrayList3 = new ArrayList();
            int size3 = arrayList.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj4 = arrayList.get(i11);
                i11++;
                SubtitleItem subtitleItem4 = (SubtitleItem) obj4;
                if (!m6003g(subtitleItem4.getLabel()) && (subtitleItem3 == null || m6006j(subtitleItem4.getLanguage(), subtitleItem3.getLanguage()))) {
                    if (!arrayList2.isEmpty()) {
                        int size4 = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            Object obj5 = arrayList2.get(i12);
                            i12++;
                            if (m6006j(((SubtitleItem) obj5).getLanguage(), subtitleItem4.getLanguage())) {
                                z11 = true;
                                break;
                            }
                        }
                    }
                    z11 = false;
                    if (z11) {
                        z10 = true;
                        if (!z10) {
                            arrayList3.add(obj4);
                        }
                    }
                }
                z10 = false;
                if (!z10) {
                }
            }
            int size5 = arrayList3.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size5) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList3.get(i13);
                i13++;
                SubtitleItem subtitleItem5 = (SubtitleItem) obj2;
                if (z8) {
                    String label = subtitleItem5.getLabel();
                    Locale locale = Locale.ROOT;
                    if (AbstractC7049p.m12340O0(AbstractC0203L.m516q(locale, "ROOT", label, locale, "toLowerCase(...)"), "dub", false)) {
                        z9 = true;
                        if (!z9) {
                            break;
                        }
                    }
                }
                z9 = false;
                if (!z9) {
                }
            }
            SubtitleItem subtitleItem6 = (SubtitleItem) obj2;
            subtitleItem = subtitleItem6 == null ? (SubtitleItem) AbstractC1147p.m2301M0(arrayList3) : subtitleItem6;
        }
        return null;
    }

    /* renamed from: m */
    public static final String m6009m(long j8) {
        if (j8 < 0) {
            j8 = 0;
        }
        long j9 = 60;
        long j10 = 1000;
        return String.format(Locale.ROOT, "%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(j8 / 3600000), Long.valueOf((j8 / 60000) % j9), Long.valueOf((j8 / j10) % j9), Long.valueOf(j8 % j10)}, 4));
    }
}
