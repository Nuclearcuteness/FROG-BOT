package p446z4;

import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p100L4.C2792A;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p333m0.AbstractC10102f;
import p420w4.C11826u;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11862s;

/* renamed from: z4.f */
/* loaded from: classes3.dex */
public abstract class AbstractC12440f {

    /* renamed from: a */
    public static final C11862s f52442a = AbstractC10102f.m16041H(new C11826u(20));

    /* renamed from: a */
    public static boolean m19674a(String str) {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        AbstractC5444k.m9028h(str, "token");
        Long m19675b = m19675b(str, "exp");
        return m19675b != null && m19675b.longValue() <= currentTimeMillis + 60;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Long m19675b(String str, String str2) {
        Object m7903z;
        String str3;
        Integer m19051h;
        try {
            str3 = (String) AbstractC1147p.m2302N0(1, AbstractC7049p.m12369r1(str, new char[]{'.'}, 0, 6));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (str3 != null) {
            C3591m c3591m = C3591m.f12992p;
            C3591m m5105j = C2792A.m5105j(str3);
            if (m5105j == null) {
                throw new IllegalArgumentException("Invalid Base64");
            }
            AbstractC11857n abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(f52442a.m19040d(new String(m5105j.mo6604r(), AbstractC7034a.f28352a))).get(str2);
            AbstractC11841E m19054k = abstractC11857n != null ? AbstractC11858o.m19054k(abstractC11857n) : null;
            if (m19054k == null || (m7903z = AbstractC11858o.m19055l(m19054k)) == null) {
                if (m19054k != null && (m19051h = AbstractC11858o.m19051h(m19054k)) != null) {
                    m7903z = Long.valueOf(m19051h.intValue());
                }
            }
            return (Long) (m7903z instanceof C0913l ? null : m7903z);
        }
        m7903z = null;
        return (Long) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: c */
    public static final Integer m19676c(String str) {
        Long m19675b = m19675b(str, "sub");
        if (m19675b != null) {
            return Integer.valueOf((int) m19675b.longValue());
        }
        return null;
    }
}
