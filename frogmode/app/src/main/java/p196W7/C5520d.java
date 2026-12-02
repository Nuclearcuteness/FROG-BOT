package p196W7;

import p178U7.AbstractC4814i;

/* renamed from: W7.d */
/* loaded from: classes3.dex */
public enum C5520d extends EnumC5462B {
    public C5520d() {
        super("InCaption", 10);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        boolean m9091d = abstractC5497T.m9091d();
        C5574z c5574z = EnumC5462B.f22172u;
        if (m9091d && ((C5488O) abstractC5497T).m9085l().equals("caption")) {
            if (!c5514b.m9178t("caption")) {
                c5514b.m9169k(this);
                return false;
            }
            c5514b.m9172n(false);
            if (!c5514b.m9167i("caption")) {
                c5514b.m9169k(this);
            }
            c5514b.m9147H("caption");
            c5514b.m9161c();
            c5514b.f22283l = c5574z;
            return true;
        }
        if ((!abstractC5497T.m9092e() || !AbstractC4814i.m7972e(((C5490P) abstractC5497T).m9085l(), AbstractC5460A.f22150x)) && (!abstractC5497T.m9091d() || !((C5488O) abstractC5497T).m9085l().equals("table"))) {
            if (!abstractC5497T.m9091d() || !AbstractC4814i.m7972e(((C5488O) abstractC5497T).m9085l(), AbstractC5460A.f22123I)) {
                return EnumC5462B.f22170s.mo9041d(abstractC5497T, c5514b);
            }
            c5514b.m9169k(this);
            return false;
        }
        if (!c5514b.m9178t("caption")) {
            c5514b.m9169k(this);
            return false;
        }
        c5514b.m9172n(false);
        if (!c5514b.m9167i("caption")) {
            c5514b.m9169k(this);
        }
        c5514b.m9147H("caption");
        c5514b.m9161c();
        c5514b.f22283l = c5574z;
        c5574z.mo9041d(abstractC5497T, c5514b);
        return true;
    }
}
