package p196W7;

import p178U7.AbstractC4814i;

/* renamed from: W7.j */
/* loaded from: classes3.dex */
public enum C5538j extends EnumC5462B {
    public C5538j() {
        super("InSelectInTable", 16);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        boolean m9092e = abstractC5497T.m9092e();
        String[] strArr = AbstractC5460A.f22120F;
        if (m9092e && AbstractC4814i.m7972e(((C5490P) abstractC5497T).m9085l(), strArr)) {
            c5514b.m9169k(this);
            c5514b.m9147H("select");
            c5514b.m9156Q();
            return c5514b.m9149J(abstractC5497T);
        }
        if (abstractC5497T.m9091d()) {
            C5488O c5488o = (C5488O) abstractC5497T;
            if (AbstractC4814i.m7972e(c5488o.m9085l(), strArr)) {
                c5514b.m9169k(this);
                if (!c5514b.m9178t(c5488o.m9085l())) {
                    return false;
                }
                c5514b.m9147H("select");
                c5514b.m9156Q();
                return c5514b.m9149J(abstractC5497T);
            }
        }
        return EnumC5462B.f22154B.mo9041d(abstractC5497T, c5514b);
    }
}
