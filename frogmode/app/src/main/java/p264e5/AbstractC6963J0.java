package p264e5;

import java.util.List;
import java.util.Locale;
import p050F6.AbstractC1148q;
import p195W6.AbstractC5444k;

/* renamed from: e5.J0 */
/* loaded from: classes3.dex */
public abstract class AbstractC6963J0 {

    /* renamed from: a */
    public static final List f27949a = AbstractC1148q.m2345h0("WINTER", "SPRING", "SUMMER", "FALL");

    /* renamed from: a */
    public static final List m12276a() {
        return f27949a;
    }

    /* renamed from: b */
    public static final C6965K0 m12277b(int i8, int i9) {
        return (1 > i8 || i8 >= 4) ? (4 > i8 || i8 >= 7) ? (7 > i8 || i8 >= 10) ? new C6965K0("FALL", i9) : new C6965K0("SUMMER", i9) : new C6965K0("SPRING", i9) : new C6965K0("WINTER", i9);
    }

    /* renamed from: c */
    public static final String m12278c(String str, Integer num) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String valueOf = String.valueOf(lowerCase.charAt(0));
            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(locale);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            sb.append((Object) upperCase);
            String substring = lowerCase.substring(1);
            AbstractC5444k.m9027g(substring, "substring(...)");
            sb.append(substring);
            lowerCase = sb.toString();
        }
        if (num == null) {
            return lowerCase;
        }
        return lowerCase + " " + num;
    }

    /* renamed from: d */
    public static final C6965K0 m12279d(C6965K0 c6965k0, int i8) {
        int m12281a = c6965k0.m12281a() + i8;
        List list = f27949a;
        int size = list.size();
        int i9 = m12281a % size;
        if (i9 == 0) {
            i9 = 0;
        } else if ((((m12281a ^ size) >> 31) | 1) <= 0) {
            i9 += size;
        }
        String str = (String) list.get(i9);
        int size2 = list.size();
        int i10 = m12281a / size2;
        if (m12281a - (size2 * i10) != 0 && (((m12281a ^ size2) >> 31) | 1) < 0) {
            i10--;
        }
        return new C6965K0(str, i10);
    }

    /* renamed from: e */
    public static final C6965K0 m12280e(C6965K0 c6965k0, int i8, C6965K0 c6965k02) {
        C6965K0 m12279d = m12279d(c6965k0, i8);
        if (m12279d.f27954b >= 1900 && m12279d.m12281a() <= m12279d(c6965k02, 2).m12281a()) {
            return m12279d;
        }
        return null;
    }
}
