package p196W7;

/* renamed from: W7.p */
/* loaded from: classes3.dex */
public enum C5554p extends EnumC5462B {
    public C5554p() {
        super("AfterAfterBody", 21);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (abstractC5497T.m9088a()) {
            c5514b.m9182x((C5482L) abstractC5497T);
            return true;
        }
        boolean m9089b = abstractC5497T.m9089b();
        C5570x c5570x = EnumC5462B.f22170s;
        if (m9089b || (abstractC5497T.m9092e() && ((C5490P) abstractC5497T).m9085l().equals("html"))) {
            return c5570x.mo9041d(abstractC5497T, c5514b);
        }
        if (EnumC5462B.m9038a(abstractC5497T)) {
            c5514b.m9181w((C5480K) abstractC5497T, c5514b.f22275d);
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
