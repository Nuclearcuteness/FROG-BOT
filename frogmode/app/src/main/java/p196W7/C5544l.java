package p196W7;

import p187V7.C5060l;

/* renamed from: W7.l */
/* loaded from: classes3.dex */
public enum C5544l extends EnumC5462B {
    public C5544l() {
        super("AfterBody", 18);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        C5060l m9173o = c5514b.m9173o("html");
        boolean m9038a = EnumC5462B.m9038a(abstractC5497T);
        C5570x c5570x = EnumC5462B.f22170s;
        if (m9038a) {
            if (m9173o != null) {
                c5514b.m9181w((C5480K) abstractC5497T, m9173o);
                return true;
            }
            c5570x.mo9041d(abstractC5497T, c5514b);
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
            return c5570x.mo9041d(abstractC5497T, c5514b);
        }
        if (abstractC5497T.m9091d() && ((C5488O) abstractC5497T).m9085l().equals("html")) {
            if (c5514b.f22295x) {
                c5514b.m9169k(this);
                return false;
            }
            c5514b.f22283l = EnumC5462B.f22160H;
            return true;
        }
        if (abstractC5497T.m9090c()) {
            return true;
        }
        c5514b.m9169k(this);
        if (!c5514b.m9144D("body")) {
            c5514b.f22276e.add(c5514b.f22275d.m8247d0());
        }
        c5514b.f22283l = c5570x;
        return c5514b.m9149J(abstractC5497T);
    }
}
