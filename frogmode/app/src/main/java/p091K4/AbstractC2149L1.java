package p091K4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;

/* renamed from: K4.L1 */
/* loaded from: classes3.dex */
public abstract class AbstractC2149L1 {

    /* renamed from: a */
    public static final C7047n f7788a;

    /* renamed from: b */
    public static final C7047n f7789b;

    /* renamed from: c */
    public static final C7047n f7790c;

    /* renamed from: d */
    public static final C7047n f7791d;

    /* renamed from: e */
    public static final C7047n f7792e;

    /* renamed from: f */
    public static final C7047n f7793f;

    /* renamed from: g */
    public static final C7047n f7794g;

    /* renamed from: h */
    public static final C7047n f7795h;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f7788a = new C7047n("<div\\b[^>]*\\bclass\\s*=\\s*['\"][^'\"]*\\b(?:similarimg|chart)\\b[^'\"]*['\"][^>]*>", enumC7048o);
        f7789b = new C7047n("<a\\b[^>]*\\bhref\\s*=\\s*['\"]?(?:/)?(anime\\.php\\?[^'\"\\s>]+)", enumC7048o);
        f7790c = new C7047n("<div\\b[^>]*\\bclass\\s*=\\s*['\"][^'\"]*\\b(?:similarname|charttitle)\\b[^'\"]*['\"][^>]*>\\s*<a\\b[^>]*>([\\s\\S]*?)</a>", enumC7048o);
        f7791d = new C7047n("<img\\b[^>]*>", enumC7048o);
        f7792e = new C7047n("gatea\\(\\s*(?:\"|&quot;|')([0-9a-f]+)(?:\"|&quot;|')\\s*\\)", enumC7048o);
        f7793f = new C7047n("<div\\b[^>]*\\bwatch2\\b[^>]*>\\s*(\\d+(?:\\.\\d+)?)\\s*</div>", enumC7048o);
        f7794g = new C7047n("<source\\b[^>]*>", enumC7048o);
        f7795h = new C7047n("<!--[\\s\\S]*?-->");
    }

    /* renamed from: a */
    public static List m4290a(String str) {
        String str2;
        Float m12382x0;
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(f7792e, str), new C2601s(24)));
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        int i9 = 0;
        for (Object obj : m12199B0) {
            int i10 = i9 + 1;
            C2121J1 c2121j1 = null;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C0911j c0911j = (C0911j) obj;
            String str3 = (String) c0911j.f3268m;
            int intValue = ((Number) c0911j.f3269n).intValue();
            C0911j c0911j2 = (C0911j) AbstractC1147p.m2302N0(i10, m12199B0);
            String substring = str.substring(intValue, c0911j2 != null ? ((Number) c0911j2.f3269n).intValue() : str.length());
            AbstractC5444k.m9027g(substring, "substring(...)");
            C7045l m12323b = f7793f.m12323b(substring, 0);
            if (m12323b != null && (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null && (m12382x0 = AbstractC7055v.m12382x0(str2)) != null) {
                c2121j1 = new C2121J1((int) m12382x0.floatValue(), str3);
            }
            if (c2121j1 != null) {
                arrayList.add(c2121j1);
            }
            i9 = i10;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (hashSet.add(Integer.valueOf(((C2121J1) obj2).f7683a))) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC1147p.m2324j1(arrayList2, new C2133K(9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        if (r7 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        r4 = new p091K4.C2135K1(r5, p266e7.AbstractC7049p.m12333E1(r7).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00dd, code lost:
    
        if (r7 == null) goto L45;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m4291b(String str) {
        String str2;
        String str3;
        String str4;
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(f7788a, str), new C2601s(23)));
        List list = m12199B0;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        int i8 = 0;
        int i9 = 0;
        for (Object obj : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            int intValue = ((Number) obj).intValue();
            Integer num = (Integer) AbstractC1147p.m2302N0(i10, m12199B0);
            String substring = str.substring(intValue, num != null ? num.intValue() : str.length());
            AbstractC5444k.m9027g(substring, "substring(...)");
            arrayList.add(substring);
            i9 = i10;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            String str5 = (String) obj2;
            C7045l m12323b = f7789b.m12323b(str5, 0);
            if (m12323b != null && (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                if (AbstractC7049p.m12354c1(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    C7045l m12323b2 = f7790c.m12323b(str5, 0);
                    if (m12323b2 != null && (str4 = (String) ((C1127I) m12323b2.m12317a()).get(1)) != null) {
                        str3 = AbstractC2017B9.m4174n(str4);
                        if (AbstractC7049p.m12354c1(str3)) {
                            str3 = null;
                        }
                    }
                    C7045l m12323b3 = f7791d.m12323b(str5, 0);
                    if (m12323b3 != null) {
                        String m4166f = AbstractC2017B9.m4166f(AbstractC2017B9.m4164d(m12323b3.m12319c(), "alt"));
                        if (AbstractC7049p.m12354c1(m4166f)) {
                            m4166f = null;
                        }
                        str3 = m4166f;
                    } else {
                        str3 = null;
                    }
                }
            }
            C2135K1 c2135k1 = null;
            if (c2135k1 != null) {
                arrayList2.add(c2135k1);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj3 = arrayList2.get(i8);
            i8++;
            if (hashSet.add(((C2135K1) obj3).f7727a)) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }
}
