package p091K4;

import p050F6.AbstractC1130L;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p266e7.EnumC7048o;

/* renamed from: K4.E */
/* loaded from: classes3.dex */
public abstract class AbstractC2049E {

    /* renamed from: a */
    public static final C7047n f7437a;

    /* renamed from: b */
    public static final C7047n f7438b;

    /* renamed from: c */
    public static final C7047n f7439c;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        EnumC7048o enumC7048o2 = EnumC7048o.f28390o;
        f7437a = new C7047n("eval\\(function\\(p,a,c,k,e,[rd]?", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f7438b = new C7047n("\\}\\s*\\('(.*)',\\s*(\\d+),\\s*(\\d+),\\s*'(.*?)'\\.split\\('\\|'\\)", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f7439c = new C7047n("\\b\\w+\\b");
    }

    /* renamed from: a */
    public static boolean m4223a(String str) {
        AbstractC5444k.m9028h(str, "script");
        return f7437a.m12322a(str);
    }

    /* renamed from: b */
    public static String m4224b(String str) {
        AbstractC5444k.m9028h(str, "script");
        String m12208u0 = AbstractC6904o.m12208u0(AbstractC6904o.m12211x0(C7047n.m12321c(f7438b, str), new C2601s(2)), " ", null, 62);
        if (AbstractC7049p.m12354c1(m12208u0)) {
            return null;
        }
        return m12208u0;
    }
}
