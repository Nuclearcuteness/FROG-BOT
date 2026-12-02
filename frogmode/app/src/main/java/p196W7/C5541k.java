package p196W7;

import p159S4.AbstractC4069E1;
import p178U7.AbstractC4814i;
import p407v.AbstractC11375i;

/* renamed from: W7.k */
/* loaded from: classes3.dex */
public enum C5541k extends EnumC5462B {
    public C5541k() {
        super("InTemplate", 17);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        int m18602c = AbstractC11375i.m18602c(abstractC5497T.f22216a);
        C5570x c5570x = EnumC5462B.f22170s;
        if (m18602c != 0) {
            C5564u c5564u = EnumC5462B.f22167p;
            if (m18602c == 1) {
                String m9085l = ((C5490P) abstractC5497T).m9085l();
                if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22124J)) {
                    c5564u.mo9041d(abstractC5497T, c5514b);
                    return true;
                }
                if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22125K)) {
                    c5514b.m9148I();
                    C5574z c5574z = EnumC5462B.f22172u;
                    c5514b.m9152M(c5574z);
                    c5514b.f22283l = c5574z;
                    return c5514b.m9149J(abstractC5497T);
                }
                if (m9085l.equals("col")) {
                    c5514b.m9148I();
                    C5523e c5523e = EnumC5462B.f22175x;
                    c5514b.m9152M(c5523e);
                    c5514b.f22283l = c5523e;
                    return c5514b.m9149J(abstractC5497T);
                }
                if (m9085l.equals("tr")) {
                    c5514b.m9148I();
                    C5526f c5526f = EnumC5462B.f22176y;
                    c5514b.m9152M(c5526f);
                    c5514b.f22283l = c5526f;
                    return c5514b.m9149J(abstractC5497T);
                }
                if (!m9085l.equals("td") && !m9085l.equals("th")) {
                    c5514b.m9148I();
                    c5514b.m9152M(c5570x);
                    c5514b.f22283l = c5570x;
                    return c5514b.m9149J(abstractC5497T);
                }
                c5514b.m9148I();
                C5529g c5529g = EnumC5462B.f22177z;
                c5514b.m9152M(c5529g);
                c5514b.f22283l = c5529g;
                return c5514b.m9149J(abstractC5497T);
            }
            if (m18602c == 2) {
                if (((C5488O) abstractC5497T).m9085l().equals("template")) {
                    c5564u.mo9041d(abstractC5497T, c5514b);
                    return true;
                }
                c5514b.m9169k(this);
                return false;
            }
            if (m18602c != 3 && m18602c != 4) {
                if (m18602c != 6) {
                    throw new IllegalStateException("Unexpected state: ".concat(AbstractC4069E1.m7214A(abstractC5497T.f22216a)));
                }
                if (c5514b.m9144D("template")) {
                    c5514b.m9169k(this);
                    c5514b.m9147H("template");
                    c5514b.m9161c();
                    c5514b.m9148I();
                    c5514b.m9156Q();
                    if (c5514b.f22283l != EnumC5462B.f22156D && c5514b.f22290s.size() < 12) {
                        return c5514b.m9149J(abstractC5497T);
                    }
                }
                return true;
            }
        }
        c5570x.mo9041d(abstractC5497T, c5514b);
        return true;
    }
}
