package p320k5;

import java.util.LinkedHashMap;
import p050F6.AbstractC1154w;
import p091K4.C2620t4;
import p195W6.AbstractC5444k;

/* renamed from: k5.z5 */
/* loaded from: classes3.dex */
public final class C9470z5 {

    /* renamed from: a */
    public final LinkedHashMap f39989a;

    public C9470z5() {
        C9081J5 c9081j5 = C9081J5.f38085u;
        this.f39989a = new LinkedHashMap();
    }

    /* renamed from: a */
    public final synchronized Throwable m15723a(C9263d5 c9263d5, C9245b7 c9245b7) {
        AbstractC5444k.m9028h(c9263d5, "source");
        C9461y5 c9461y5 = new C9461y5(c9263d5, c9245b7);
        C9452x5 c9452x5 = (C9452x5) this.f39989a.get(c9461y5);
        if (c9452x5 == null) {
            return null;
        }
        if (c9452x5.f39921b > ((Number) C9081J5.f38085u.mo15a()).longValue()) {
            return c9452x5.f39920a;
        }
        this.f39989a.remove(c9461y5);
        return null;
    }

    /* renamed from: b */
    public final synchronized void m15724b(C9263d5 c9263d5, Throwable th, C9245b7 c9245b7) {
        AbstractC5444k.m9028h(c9263d5, "source");
        long longValue = ((Number) C9081J5.f38085u.mo15a()).longValue();
        AbstractC1154w.m2365z0(this.f39989a.entrySet(), new C2620t4(16, longValue));
        this.f39989a.put(new C9461y5(c9263d5, c9245b7), new C9452x5(th, longValue + 20000));
    }
}
