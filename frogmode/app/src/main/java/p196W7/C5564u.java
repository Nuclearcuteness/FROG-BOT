package p196W7;

import p178U7.AbstractC4814i;
import p187V7.C5060l;
import p407v.AbstractC11375i;

/* renamed from: W7.u */
/* loaded from: classes3.dex */
public enum C5564u extends EnumC5462B {
    public C5564u() {
        super("InHead", 3);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (EnumC5462B.m9038a(abstractC5497T)) {
            c5514b.m9180v((C5480K) abstractC5497T, false);
            return true;
        }
        int m18602c = AbstractC11375i.m18602c(abstractC5497T.f22216a);
        if (m18602c == 0) {
            c5514b.m9169k(this);
            return false;
        }
        if (m18602c != 1) {
            if (m18602c != 2) {
                if (m18602c != 3) {
                    c5514b.m9150K("head");
                    return c5514b.m9149J(abstractC5497T);
                }
                c5514b.m9182x((C5482L) abstractC5497T);
                return true;
            }
            String m9085l = ((C5488O) abstractC5497T).m9085l();
            if (m9085l.equals("head")) {
                c5514b.m9146G();
                c5514b.f22283l = EnumC5462B.f22169r;
                return true;
            }
            if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22129c)) {
                c5514b.m9150K("head");
                return c5514b.m9149J(abstractC5497T);
            }
            if (!m9085l.equals("template")) {
                c5514b.m9169k(this);
                return false;
            }
            if (!c5514b.m9144D(m9085l)) {
                c5514b.m9169k(this);
                return true;
            }
            c5514b.m9172n(true);
            if (!c5514b.m9167i(m9085l)) {
                c5514b.m9169k(this);
            }
            c5514b.m9147H(m9085l);
            c5514b.m9161c();
            c5514b.m9148I();
            c5514b.m9156Q();
            return true;
        }
        C5490P c5490p = (C5490P) abstractC5497T;
        String m9085l2 = c5490p.m9085l();
        if (m9085l2.equals("html")) {
            return EnumC5462B.f22170s.mo9041d(abstractC5497T, c5514b);
        }
        if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22127a)) {
            C5060l m9184z = c5514b.m9184z(c5490p);
            if (m9085l2.equals("base") && m9184z.m8297t("href") && !c5514b.f22285n) {
                String mo8282a = m9184z.mo8282a("href");
                if (mo8282a.length() != 0) {
                    c5514b.f22277f = mo8282a;
                    c5514b.f22285n = true;
                    c5514b.f22275d.m8290M(mo8282a);
                }
            }
            return true;
        }
        if (m9085l2.equals("meta")) {
            c5514b.m9184z(c5490p);
            return true;
        }
        if (m9085l2.equals("title")) {
            EnumC5462B.m9039b(c5490p, c5514b, c5514b.m9158S(c5490p).m9057l());
            return true;
        }
        if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22128b)) {
            EnumC5462B.m9039b(c5490p, c5514b, c5514b.m9158S(c5490p).m9057l());
            return true;
        }
        if (m9085l2.equals("noscript")) {
            c5514b.m9183y(c5490p);
            c5514b.f22283l = EnumC5462B.f22168q;
            return true;
        }
        if (m9085l2.equals("script")) {
            c5514b.f22274c.m9114o(EnumC5549m1.f22351r);
            c5514b.f22284m = c5514b.f22283l;
            c5514b.f22283l = EnumC5462B.f22171t;
            c5514b.m9183y(c5490p);
            return true;
        }
        if (m9085l2.equals("head")) {
            c5514b.m9169k(this);
            return false;
        }
        if (!m9085l2.equals("template")) {
            c5514b.m9150K("head");
            return c5514b.m9149J(abstractC5497T);
        }
        c5514b.m9183y(c5490p);
        c5514b.f22289r.add(null);
        c5514b.f22293v = false;
        C5541k c5541k = EnumC5462B.f22156D;
        c5514b.f22283l = c5541k;
        c5514b.m9152M(c5541k);
        return true;
    }
}
