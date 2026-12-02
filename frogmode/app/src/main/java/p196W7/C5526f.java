package p196W7;

import p178U7.AbstractC4814i;
import p407v.AbstractC11375i;

/* renamed from: W7.f */
/* loaded from: classes3.dex */
public enum C5526f extends EnumC5462B {
    public C5526f() {
        super("InTableBody", 12);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        int m18602c = AbstractC11375i.m18602c(abstractC5497T.f22216a);
        C5574z c5574z = EnumC5462B.f22172u;
        if (m18602c == 1) {
            C5490P c5490p = (C5490P) abstractC5497T;
            String m9085l = c5490p.m9085l();
            if (m9085l.equals("tr")) {
                c5514b.m9162d("tbody", "tfoot", "thead", "template");
                c5514b.m9183y(c5490p);
                c5514b.f22283l = EnumC5462B.f22177z;
                return true;
            }
            if (!AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22147u)) {
                return AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22115A) ? m9186e(abstractC5497T, c5514b) : c5574z.mo9041d(abstractC5497T, c5514b);
            }
            c5514b.m9169k(this);
            c5514b.m9151L("tr");
            return c5514b.m9149J(c5490p);
        }
        if (m18602c != 2) {
            return c5574z.mo9041d(abstractC5497T, c5514b);
        }
        String m9085l2 = ((C5488O) abstractC5497T).m9085l();
        if (!AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22121G)) {
            if (m9085l2.equals("table")) {
                return m9186e(abstractC5497T, c5514b);
            }
            if (!AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22116B)) {
                return c5574z.mo9041d(abstractC5497T, c5514b);
            }
            c5514b.m9169k(this);
            return false;
        }
        if (!c5514b.m9178t(m9085l2)) {
            c5514b.m9169k(this);
            return false;
        }
        c5514b.m9162d("tbody", "tfoot", "thead", "template");
        c5514b.m9146G();
        c5514b.f22283l = c5574z;
        return true;
    }

    /* renamed from: e */
    public final boolean m9186e(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (!c5514b.m9178t("tbody") && !c5514b.m9178t("thead") && !c5514b.m9175q("tfoot")) {
            c5514b.m9169k(this);
            return false;
        }
        c5514b.m9162d("tbody", "tfoot", "thead", "template");
        c5514b.m9150K(c5514b.m9166h().f20478p.f22193o);
        return c5514b.m9149J(abstractC5497T);
    }
}
