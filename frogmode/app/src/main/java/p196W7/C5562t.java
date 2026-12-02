package p196W7;

import p178U7.AbstractC4814i;

/* renamed from: W7.t */
/* loaded from: classes3.dex */
public enum C5562t extends EnumC5462B {
    public C5562t() {
        super("BeforeHead", 2);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (EnumC5462B.m9038a(abstractC5497T)) {
            c5514b.m9180v((C5480K) abstractC5497T, false);
            return true;
        }
        if (abstractC5497T.m9088a()) {
            c5514b.m9182x((C5482L) abstractC5497T);
            return true;
        }
        if (abstractC5497T.m9089b()) {
            c5514b.m9169k(this);
            return false;
        }
        if (abstractC5497T.m9092e() && ((C5490P) abstractC5497T).m9085l().equals("html")) {
            return EnumC5462B.f22170s.mo9041d(abstractC5497T, c5514b);
        }
        if (abstractC5497T.m9092e()) {
            C5490P c5490p = (C5490P) abstractC5497T;
            if (c5490p.m9085l().equals("head")) {
                c5514b.f22286o = c5514b.m9183y(c5490p);
                c5514b.f22283l = EnumC5462B.f22167p;
                return true;
            }
        }
        if (abstractC5497T.m9091d() && AbstractC4814i.m7972e(((C5488O) abstractC5497T).m9085l(), AbstractC5460A.f22131e)) {
            c5514b.m9151L("head");
            return c5514b.m9149J(abstractC5497T);
        }
        if (abstractC5497T.m9091d()) {
            c5514b.m9169k(this);
            return false;
        }
        c5514b.m9151L("head");
        return c5514b.m9149J(abstractC5497T);
    }
}
