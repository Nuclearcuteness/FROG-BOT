package p196W7;

import p178U7.AbstractC4814i;
import p403u3.C11272S;

/* renamed from: W7.v */
/* loaded from: classes3.dex */
public enum C5566v extends EnumC5462B {
    public C5566v() {
        super("InHeadNoscript", 4);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (abstractC5497T.m9089b()) {
            c5514b.m9169k(this);
            return true;
        }
        if (abstractC5497T.m9092e() && ((C5490P) abstractC5497T).m9085l().equals("html")) {
            return EnumC5462B.f22170s.mo9041d(abstractC5497T, c5514b);
        }
        boolean m9091d = abstractC5497T.m9091d();
        C5564u c5564u = EnumC5462B.f22167p;
        if (m9091d && ((C5488O) abstractC5497T).m9085l().equals("noscript")) {
            c5514b.m9146G();
            c5514b.f22283l = c5564u;
            return true;
        }
        if (EnumC5462B.m9038a(abstractC5497T) || abstractC5497T.m9088a() || (abstractC5497T.m9092e() && AbstractC4814i.m7972e(((C5490P) abstractC5497T).m9085l(), AbstractC5460A.f22132f))) {
            return c5564u.mo9041d(abstractC5497T, c5514b);
        }
        if (abstractC5497T.m9091d() && ((C5488O) abstractC5497T).m9085l().equals("br")) {
            c5514b.m9169k(this);
            C5480K c5480k = new C5480K();
            String obj = abstractC5497T.toString();
            C11272S c11272s = c5480k.f22201d;
            c11272s.m18511R();
            c11272s.f47926n = obj;
            c5514b.m9180v(c5480k, false);
            return true;
        }
        if ((abstractC5497T.m9092e() && AbstractC4814i.m7972e(((C5490P) abstractC5497T).m9085l(), AbstractC5460A.f22122H)) || abstractC5497T.m9091d()) {
            c5514b.m9169k(this);
            return false;
        }
        c5514b.m9169k(this);
        C5480K c5480k2 = new C5480K();
        String obj2 = abstractC5497T.toString();
        C11272S c11272s2 = c5480k2.f22201d;
        c11272s2.m18511R();
        c11272s2.f47926n = obj2;
        c5514b.m9180v(c5480k2, false);
        return true;
    }
}
