package p196W7;

import p178U7.AbstractC4814i;
import p187V7.C5051c;

/* renamed from: W7.z */
/* loaded from: classes3.dex */
public enum C5574z extends EnumC5462B {
    public C5574z() {
        super("InTable", 8);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (abstractC5497T.f22216a == 5 && AbstractC4814i.m7972e(c5514b.m9166h().f20478p.f22193o, AbstractC5460A.f22152z)) {
            c5514b.f22291t.clear();
            c5514b.f22284m = c5514b.f22283l;
            c5514b.f22283l = EnumC5462B.f22173v;
            return c5514b.m9149J(abstractC5497T);
        }
        if (abstractC5497T.m9088a()) {
            c5514b.m9182x((C5482L) abstractC5497T);
            return true;
        }
        if (abstractC5497T.m9089b()) {
            c5514b.m9169k(this);
            return false;
        }
        boolean m9092e = abstractC5497T.m9092e();
        C5564u c5564u = EnumC5462B.f22167p;
        if (!m9092e) {
            if (!abstractC5497T.m9091d()) {
                if (!abstractC5497T.m9090c()) {
                    m9191e(abstractC5497T, c5514b);
                    return true;
                }
                if (c5514b.m9167i("html")) {
                    c5514b.m9169k(this);
                }
                return true;
            }
            String m9085l = ((C5488O) abstractC5497T).m9085l();
            if (m9085l.equals("table")) {
                if (!c5514b.m9178t(m9085l)) {
                    c5514b.m9169k(this);
                    return false;
                }
                c5514b.m9147H("table");
                c5514b.m9156Q();
                return true;
            }
            if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22151y)) {
                c5514b.m9169k(this);
                return false;
            }
            if (m9085l.equals("template")) {
                c5564u.mo9041d(abstractC5497T, c5514b);
                return true;
            }
            m9191e(abstractC5497T, c5514b);
            return true;
        }
        C5490P c5490p = (C5490P) abstractC5497T;
        String m9085l2 = c5490p.m9085l();
        if (m9085l2.equals("caption")) {
            c5514b.m9163e();
            c5514b.f22289r.add(null);
            c5514b.m9183y(c5490p);
            c5514b.f22283l = EnumC5462B.f22174w;
            return true;
        }
        if (m9085l2.equals("colgroup")) {
            c5514b.m9163e();
            c5514b.m9183y(c5490p);
            c5514b.f22283l = EnumC5462B.f22175x;
            return true;
        }
        if (m9085l2.equals("col")) {
            c5514b.m9163e();
            c5514b.m9151L("colgroup");
            return c5514b.m9149J(abstractC5497T);
        }
        if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22144r)) {
            c5514b.m9163e();
            c5514b.m9183y(c5490p);
            c5514b.f22283l = EnumC5462B.f22176y;
            return true;
        }
        if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22145s)) {
            c5514b.m9163e();
            c5514b.m9151L("tbody");
            return c5514b.m9149J(abstractC5497T);
        }
        if (m9085l2.equals("table")) {
            c5514b.m9169k(this);
            if (c5514b.m9178t(m9085l2)) {
                c5514b.m9147H(m9085l2);
                if (c5514b.m9156Q()) {
                    return c5514b.m9149J(abstractC5497T);
                }
                c5514b.m9183y(c5490p);
                return true;
            }
        } else {
            if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22146t)) {
                return c5564u.mo9041d(abstractC5497T, c5514b);
            }
            if (m9085l2.equals("input")) {
                C5051c c5051c = c5490p.f22211g;
                if (c5051c == null || !c5051c.m8228j("type").equalsIgnoreCase("hidden")) {
                    m9191e(abstractC5497T, c5514b);
                    return true;
                }
                c5514b.m9184z(c5490p);
                return true;
            }
            if (!m9085l2.equals("form")) {
                m9191e(abstractC5497T, c5514b);
                return true;
            }
            c5514b.m9169k(this);
            if (c5514b.f22287p == null && !c5514b.m9144D("template")) {
                c5514b.m9143B(c5490p, false, false);
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final void m9191e(AbstractC5497T abstractC5497T, C5514b c5514b) {
        c5514b.m9169k(this);
        c5514b.f22294w = true;
        EnumC5462B.f22170s.mo9041d(abstractC5497T, c5514b);
        c5514b.f22294w = false;
    }
}
