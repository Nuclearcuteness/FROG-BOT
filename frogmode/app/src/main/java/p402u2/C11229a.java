package p402u2;

import java.util.HashMap;
import java.util.Locale;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8321U;
import p349o.AbstractC10303E;

/* renamed from: u2.a */
/* loaded from: classes3.dex */
public final class C11229a {

    /* renamed from: a */
    public final String f47711a;

    /* renamed from: b */
    public final int f47712b;

    /* renamed from: c */
    public final String f47713c;

    /* renamed from: d */
    public final int f47714d;

    /* renamed from: e */
    public final HashMap f47715e = new HashMap();

    /* renamed from: f */
    public int f47716f = -1;

    /* renamed from: g */
    public String f47717g;

    /* renamed from: h */
    public String f47718h;

    /* renamed from: i */
    public String f47719i;

    public C11229a(int i8, int i9, String str, String str2) {
        this.f47711a = str;
        this.f47712b = i8;
        this.f47713c = str2;
        this.f47714d = i9;
    }

    /* renamed from: b */
    public static String m18443b(int i8, int i9, int i10, String str) {
        String str2 = AbstractC5617G.f22445a;
        Locale locale = Locale.US;
        return i8 + " " + str + "/" + i9 + "/" + i10;
    }

    /* renamed from: a */
    public final C11231c m18444a() {
        String m18443b;
        C11230b m18445a;
        HashMap hashMap = this.f47715e;
        try {
            if (hashMap.containsKey("rtpmap")) {
                String str = (String) hashMap.get("rtpmap");
                String str2 = AbstractC5617G.f22445a;
                m18445a = C11230b.m18445a(str);
            } else {
                int i8 = this.f47714d;
                AbstractC3489c.m6489z(i8 < 96);
                if (i8 == 0) {
                    m18443b = m18443b(0, 8000, 1, "PCMU");
                } else if (i8 == 8) {
                    m18443b = m18443b(8, 8000, 1, "PCMA");
                } else if (i8 == 10) {
                    m18443b = m18443b(10, 44100, 2, "L16");
                } else {
                    if (i8 != 11) {
                        throw new IllegalStateException(AbstractC10303E.m16467u(i8, "Unsupported static paylod type "));
                    }
                    m18443b = m18443b(11, 44100, 1, "L16");
                }
                m18445a = C11230b.m18445a(m18443b);
            }
            return new C11231c(this, AbstractC8321U.m13932a(hashMap), m18445a);
        } catch (C4670V e3) {
            throw new IllegalStateException(e3);
        }
    }
}
