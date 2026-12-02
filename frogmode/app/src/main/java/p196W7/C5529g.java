package p196W7;

import p178U7.AbstractC4814i;

/* renamed from: W7.g */
/* loaded from: classes3.dex */
public enum C5529g extends EnumC5462B {
    public C5529g() {
        super("InRow", 13);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        boolean m9092e = abstractC5497T.m9092e();
        C5574z c5574z = EnumC5462B.f22172u;
        C5526f c5526f = EnumC5462B.f22176y;
        if (m9092e) {
            C5490P c5490p = (C5490P) abstractC5497T;
            String m9085l = c5490p.m9085l();
            if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22147u)) {
                c5514b.m9164f();
                c5514b.m9183y(c5490p);
                c5514b.f22283l = EnumC5462B.f22153A;
                c5514b.f22289r.add(null);
                return true;
            }
            if (!AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22117C)) {
                return c5574z.mo9041d(abstractC5497T, c5514b);
            }
            if (!c5514b.m9178t("tr")) {
                c5514b.m9169k(this);
                return false;
            }
            c5514b.m9164f();
            c5514b.m9146G();
            c5514b.f22283l = c5526f;
            return c5514b.m9149J(abstractC5497T);
        }
        if (!abstractC5497T.m9091d()) {
            return c5574z.mo9041d(abstractC5497T, c5514b);
        }
        String m9085l2 = ((C5488O) abstractC5497T).m9085l();
        if (m9085l2.equals("tr")) {
            if (!c5514b.m9178t(m9085l2)) {
                c5514b.m9169k(this);
                return false;
            }
            c5514b.m9164f();
            c5514b.m9146G();
            c5514b.f22283l = c5526f;
            return true;
        }
        if (m9085l2.equals("table")) {
            if (!c5514b.m9178t("tr")) {
                c5514b.m9169k(this);
                return false;
            }
            c5514b.m9164f();
            c5514b.m9146G();
            c5514b.f22283l = c5526f;
            return c5514b.m9149J(abstractC5497T);
        }
        if (!AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22144r)) {
            if (!AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22118D)) {
                return c5574z.mo9041d(abstractC5497T, c5514b);
            }
            c5514b.m9169k(this);
            return false;
        }
        if (!c5514b.m9178t(m9085l2)) {
            c5514b.m9169k(this);
            return false;
        }
        if (!c5514b.m9178t("tr")) {
            return false;
        }
        c5514b.m9164f();
        c5514b.m9146G();
        c5514b.f22283l = c5526f;
        return c5514b.m9149J(abstractC5497T);
    }
}
