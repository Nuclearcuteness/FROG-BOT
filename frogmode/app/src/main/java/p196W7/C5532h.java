package p196W7;

import p178U7.AbstractC4814i;

/* renamed from: W7.h */
/* loaded from: classes3.dex */
public enum C5532h extends EnumC5462B {
    public C5532h() {
        super("InCell", 14);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        boolean m9091d = abstractC5497T.m9091d();
        C5570x c5570x = EnumC5462B.f22170s;
        if (!m9091d) {
            if (!abstractC5497T.m9092e() || !AbstractC4814i.m7972e(((C5490P) abstractC5497T).m9085l(), AbstractC5460A.f22150x)) {
                return c5570x.mo9041d(abstractC5497T, c5514b);
            }
            if (!c5514b.m9178t("td") && !c5514b.m9178t("th")) {
                c5514b.m9169k(this);
                return false;
            }
            if (c5514b.m9178t("td")) {
                c5514b.m9150K("td");
            } else {
                c5514b.m9150K("th");
            }
            return c5514b.m9149J(abstractC5497T);
        }
        String m9085l = ((C5488O) abstractC5497T).m9085l();
        if (!AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22147u)) {
            if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22148v)) {
                c5514b.m9169k(this);
                return false;
            }
            if (!AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22149w)) {
                return c5570x.mo9041d(abstractC5497T, c5514b);
            }
            if (!c5514b.m9178t(m9085l)) {
                c5514b.m9169k(this);
                return false;
            }
            if (c5514b.m9178t("td")) {
                c5514b.m9150K("td");
            } else {
                c5514b.m9150K("th");
            }
            return c5514b.m9149J(abstractC5497T);
        }
        boolean m9178t = c5514b.m9178t(m9085l);
        C5529g c5529g = EnumC5462B.f22177z;
        if (!m9178t) {
            c5514b.m9169k(this);
            c5514b.f22283l = c5529g;
            return false;
        }
        c5514b.m9172n(false);
        if (!c5514b.m9167i(m9085l)) {
            c5514b.m9169k(this);
        }
        c5514b.m9147H(m9085l);
        c5514b.m9161c();
        c5514b.f22283l = c5529g;
        return true;
    }
}
