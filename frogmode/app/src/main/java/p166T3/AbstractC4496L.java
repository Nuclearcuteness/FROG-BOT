package p166T3;

import android.os.Build;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6510s;
import p266e7.AbstractC7049p;

/* renamed from: T3.L */
/* loaded from: classes.dex */
public abstract class AbstractC4496L {

    /* renamed from: a */
    public boolean f17408a;

    /* renamed from: b */
    public UUID f17409b;

    /* renamed from: c */
    public C6510s f17410c;

    /* renamed from: d */
    public final Set f17411d;

    public AbstractC4496L(Class cls) {
        UUID randomUUID = UUID.randomUUID();
        AbstractC5444k.m9027g(randomUUID, "randomUUID()");
        this.f17409b = randomUUID;
        String uuid = this.f17409b.toString();
        AbstractC5444k.m9027g(uuid, "id.toString()");
        this.f17410c = new C6510s(uuid, (EnumC4493I) null, cls.getName(), (String) null, (C4508i) null, (C4508i) null, 0L, 0L, 0L, (C4503d) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, (String) null, 16777210);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1125G.m2224c0(1));
        AbstractC1145n.m2286t0(strArr, linkedHashSet);
        this.f17411d = linkedHashSet;
    }

    /* renamed from: a */
    public final AbstractC4496L m7550a(String str) {
        AbstractC5444k.m9028h(str, "tag");
        this.f17411d.add(str);
        return mo7546d();
    }

    /* renamed from: b */
    public final AbstractC4497M m7551b() {
        AbstractC4497M mo7545c = mo7545c();
        C4503d c4503d = this.f17410c.f26283j;
        int i8 = Build.VERSION.SDK_INT;
        boolean z8 = (i8 >= 24 && c4503d.m7557a()) || c4503d.f17440e || c4503d.f17438c || (i8 >= 23 && c4503d.f17439d);
        C6510s c6510s = this.f17410c;
        if (c6510s.f26290q) {
            if (z8) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            if (c6510s.f26280g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        if (c6510s.f26297x == null) {
            List m12370s1 = AbstractC7049p.m12370s1(c6510s.f26276c, new String[]{"."}, 0, 6);
            String str = m12370s1.size() == 1 ? (String) m12370s1.get(0) : (String) AbstractC1147p.m2307S0(m12370s1);
            if (str.length() > 127) {
                str = AbstractC7049p.m12332D1(127, str);
            }
            c6510s.f26297x = str;
        }
        UUID randomUUID = UUID.randomUUID();
        AbstractC5444k.m9027g(randomUUID, "randomUUID()");
        this.f17409b = randomUUID;
        String uuid = randomUUID.toString();
        AbstractC5444k.m9027g(uuid, "id.toString()");
        C6510s c6510s2 = this.f17410c;
        AbstractC5444k.m9028h(c6510s2, "other");
        this.f17410c = new C6510s(uuid, c6510s2.f26275b, c6510s2.f26276c, c6510s2.f26277d, new C4508i(c6510s2.f26278e), new C4508i(c6510s2.f26279f), c6510s2.f26280g, c6510s2.f26281h, c6510s2.f26282i, new C4503d(c6510s2.f26283j), c6510s2.f26284k, c6510s2.f26285l, c6510s2.f26286m, c6510s2.f26287n, c6510s2.f26288o, c6510s2.f26289p, c6510s2.f26290q, c6510s2.f26291r, c6510s2.f26292s, c6510s2.f26294u, c6510s2.f26295v, c6510s2.f26296w, c6510s2.f26297x, 524288);
        return mo7545c;
    }

    /* renamed from: c */
    public abstract AbstractC4497M mo7545c();

    /* renamed from: d */
    public abstract AbstractC4496L mo7546d();

    /* renamed from: e */
    public final AbstractC4496L m7552e(int i8, long j8, TimeUnit timeUnit) {
        AbstractC5147m.m8455z(i8, "backoffPolicy");
        AbstractC5444k.m9028h(timeUnit, "timeUnit");
        this.f17408a = true;
        C6510s c6510s = this.f17410c;
        c6510s.f26285l = i8;
        long millis = timeUnit.toMillis(j8);
        String str = C6510s.f26272y;
        if (millis > 18000000) {
            C4521v.m7575e().m7582h(str, "Backoff delay duration exceeds maximum value");
        }
        if (millis < 10000) {
            C4521v.m7575e().m7582h(str, "Backoff delay duration less than minimum value");
        }
        c6510s.f26286m = AbstractC3487a.m6303G(millis, 10000L, 18000000L);
        return mo7546d();
    }

    /* renamed from: f */
    public final AbstractC4496L m7553f(C4503d c4503d) {
        AbstractC5444k.m9028h(c4503d, "constraints");
        this.f17410c.f26283j = c4503d;
        return mo7546d();
    }
}
