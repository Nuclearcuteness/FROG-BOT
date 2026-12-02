package p202X4;

import java.util.ArrayList;
import p050F6.AbstractC1154w;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7047n;

/* renamed from: X4.b */
/* loaded from: classes3.dex */
public final class C5656b {
    /* renamed from: a */
    public static InterfaceC5659e m9453a(String str) {
        String obj;
        String obj2 = AbstractC7049p.m12333E1(str).toString();
        int m12351Z0 = AbstractC7049p.m12351Z0(obj2, ':', 0, 6);
        if (m12351Z0 <= 0) {
            return m9454b(obj2, "not a link");
        }
        String substring = obj2.substring(0, m12351Z0);
        AbstractC5444k.m9027g(substring, "substring(...)");
        if (!substring.equalsIgnoreCase("anilili")) {
            return m9454b(obj2, "not an anilili:// link");
        }
        String substring2 = obj2.substring(m12351Z0 + 1);
        AbstractC5444k.m9027g(substring2, "substring(...)");
        String m12376y1 = AbstractC7049p.m12376y1('#', substring2, substring2);
        String m12373v1 = AbstractC7049p.m12373v1('?', m12376y1, "");
        String m12376y12 = AbstractC7049p.m12376y1('?', m12376y1, m12376y1);
        ArrayList arrayList = new ArrayList();
        if (AbstractC7056w.m12391I0(m12376y12, "//", false)) {
            int m12351Z02 = AbstractC7049p.m12351Z0(m12376y12, '/', 2, 4);
            if (m12351Z02 < 0) {
                m12351Z02 = m12376y12.length();
            }
            String substring3 = m12376y12.substring(2, m12351Z02);
            AbstractC5444k.m9027g(substring3, "substring(...)");
            arrayList.add(substring3);
            m12376y12 = m12376y12.substring(m12351Z02);
            AbstractC5444k.m9027g(m12376y12, "substring(...)");
        }
        AbstractC1154w.m2361v0(arrayList, AbstractC7049p.m12369r1(m12376y12, new char[]{'/'}, 0, 6));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj3 = arrayList.get(i8);
            i8++;
            if (((String) obj3).length() > 0) {
                arrayList2.add(obj3);
            }
        }
        if (arrayList2.size() == 2 && AbstractC5444k.m9023c(arrayList2.get(0), "anime")) {
            Integer m9461a = AbstractC5663i.m9461a((String) arrayList2.get(1));
            return m9461a != null ? new C5657c(new C5655a(m9461a.intValue())) : m9454b(obj2, "no AniList id");
        }
        r7 = null;
        r7 = null;
        r7 = null;
        Double d8 = null;
        if (arrayList2.size() != 3 || !AbstractC5444k.m9023c(arrayList2.get(0), "watch")) {
            if (!arrayList2.equals(AbstractC4759u.m7871M("search"))) {
                return m9454b(obj2, "not a page this app has");
            }
            String m9462b = AbstractC5663i.m9462b(m12373v1, "q");
            if (m9462b != null && (obj = AbstractC7049p.m12333E1(m9462b).toString()) != null) {
                String str2 = obj.length() > 0 ? obj : null;
                if (str2 != null) {
                    return new C5657c(new C5660f(str2));
                }
            }
            return m9454b(obj2, "nothing to search for");
        }
        Integer m9461a2 = AbstractC5663i.m9461a((String) arrayList2.get(1));
        if (m9461a2 == null) {
            return m9454b(obj2, "no AniList id");
        }
        int intValue = m9461a2.intValue();
        String str3 = (String) arrayList2.get(2);
        C7047n c7047n = AbstractC5663i.f22575b;
        if (!c7047n.m12325e(str3)) {
            str3 = null;
        }
        Double m12381w0 = str3 != null ? AbstractC7055v.m12381w0(str3) : null;
        if (m12381w0 != null) {
            double doubleValue = m12381w0.doubleValue();
            if (Math.abs(doubleValue) > Double.MAX_VALUE || doubleValue < 0.0d) {
                m12381w0 = null;
            }
            if (m12381w0 != null) {
                double doubleValue2 = m12381w0.doubleValue();
                String m9462b2 = AbstractC5663i.m9462b(m12373v1, "t");
                if (m9462b2 != null) {
                    if (!c7047n.m12325e(m9462b2)) {
                        m9462b2 = null;
                    }
                    Double m12381w02 = m9462b2 != null ? AbstractC7055v.m12381w0(m9462b2) : null;
                    if (m12381w02 != null) {
                        double doubleValue3 = m12381w02.doubleValue();
                        if (Math.abs(doubleValue3) <= Double.MAX_VALUE && doubleValue3 > 0.0d) {
                            d8 = m12381w02;
                        }
                    }
                }
                return new C5657c(new C5661g(intValue, doubleValue2 != 0.0d ? doubleValue2 : 0.0d, d8));
            }
        }
        return m9454b(obj2, "no episode");
    }

    /* renamed from: b */
    public static final C5658d m9454b(String str, String str2) {
        C7047n c7047n = AbstractC5663i.f22574a;
        if (str.length() > 120) {
            str = AbstractC7049p.m12332D1(120, str).concat("…");
        }
        return new C5658d(AbstractC5147m.m8428G(str2, ": ", str));
    }
}
