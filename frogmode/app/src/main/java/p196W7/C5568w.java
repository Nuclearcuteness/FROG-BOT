package p196W7;

import p178U7.AbstractC4814i;
import p187V7.C5060l;

/* renamed from: W7.w */
/* loaded from: classes3.dex */
public enum C5568w extends EnumC5462B {
    public C5568w() {
        super("AfterHead", 5);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (EnumC5462B.m9038a(abstractC5497T)) {
            c5514b.m9180v((C5480K) abstractC5497T, false);
        } else if (abstractC5497T.m9088a()) {
            c5514b.m9182x((C5482L) abstractC5497T);
        } else if (abstractC5497T.m9089b()) {
            c5514b.m9169k(this);
        } else {
            boolean m9092e = abstractC5497T.m9092e();
            C5564u c5564u = EnumC5462B.f22167p;
            if (m9092e) {
                C5490P c5490p = (C5490P) abstractC5497T;
                String m9085l = c5490p.m9085l();
                boolean equals = m9085l.equals("html");
                C5570x c5570x = EnumC5462B.f22170s;
                if (equals) {
                    return c5570x.mo9041d(abstractC5497T, c5514b);
                }
                if (m9085l.equals("body")) {
                    c5514b.m9183y(c5490p);
                    c5514b.f22293v = false;
                    c5514b.f22283l = c5570x;
                } else if (m9085l.equals("frameset")) {
                    c5514b.m9183y(c5490p);
                    c5514b.f22283l = EnumC5462B.f22158F;
                } else if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22133g)) {
                    c5514b.m9169k(this);
                    C5060l c5060l = c5514b.f22286o;
                    c5514b.f22276e.add(c5060l);
                    c5564u.mo9041d(abstractC5497T, c5514b);
                    c5514b.m9155P(c5060l);
                } else {
                    if (m9085l.equals("head")) {
                        c5514b.m9169k(this);
                        return false;
                    }
                    c5514b.m9151L("body");
                    c5514b.f22293v = true;
                    c5514b.m9149J(abstractC5497T);
                }
            } else if (abstractC5497T.m9091d()) {
                String m9085l2 = ((C5488O) abstractC5497T).m9085l();
                if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22130d)) {
                    c5514b.m9151L("body");
                    c5514b.f22293v = true;
                    c5514b.m9149J(abstractC5497T);
                } else {
                    if (!m9085l2.equals("template")) {
                        c5514b.m9169k(this);
                        return false;
                    }
                    c5564u.mo9041d(abstractC5497T, c5514b);
                }
            } else {
                c5514b.m9151L("body");
                c5514b.f22293v = true;
                c5514b.m9149J(abstractC5497T);
            }
        }
        return true;
    }
}
