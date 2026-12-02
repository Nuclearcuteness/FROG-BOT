package p193W4;

import java.util.ArrayList;
import java.util.Set;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: W4.u2 */
/* loaded from: classes3.dex */
public final class C5407u2 {

    /* renamed from: a */
    public static final C5407u2 f22003a = new C5407u2();

    /* renamed from: b */
    public static final C12505z f22004b;

    /* renamed from: c */
    public static final C7047n f22005c;

    /* renamed from: d */
    public static final C7047n f22006d;

    /* renamed from: e */
    public static final Set f22007e;

    static {
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://weebcentral.com/");
        f22004b = c12504y.m19777d();
        f22005c = new C7047n("[A-Z0-9]{26}");
        f22006d = new C7047n("Page\\s+(\\d+)", EnumC7048o.f28389n);
        f22007e = AbstractC1130L.m2244W("planeptune.us", "lowee.us", "lastation.us", "compsci88.com");
    }

    /* renamed from: a */
    public static C12505z m8875a(String str, String str2) {
        String str3;
        C12505z c12505z = f22004b;
        C12505z m19796k = c12505z.m19796k(str);
        if (m19796k == null || !m19796k.f52741j || !AbstractC5444k.m9023c(m19796k.f52735d, c12505z.f52735d) || m19796k.f52736e != c12505z.f52736e || m19796k.f52733b.length() != 0 || m19796k.f52734c.length() != 0) {
            return null;
        }
        ArrayList arrayList = m19796k.f52737f;
        if (AbstractC5444k.m9023c(AbstractC1147p.m2301M0(arrayList), str2) && (str3 = (String) AbstractC1147p.m2302N0(1, arrayList)) != null && f22005c.m12325e(str3)) {
            return m19796k;
        }
        return null;
    }
}
