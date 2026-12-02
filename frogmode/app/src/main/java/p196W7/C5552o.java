package p196W7;

/* renamed from: W7.o */
/* loaded from: classes3.dex */
public enum C5552o extends EnumC5462B {
    public C5552o() {
        super("AfterFrameset", 20);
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
        if (abstractC5497T.m9091d() && ((C5488O) abstractC5497T).m9085l().equals("html")) {
            c5514b.f22283l = EnumC5462B.f22161I;
            return true;
        }
        if (abstractC5497T.m9092e() && ((C5490P) abstractC5497T).m9085l().equals("noframes")) {
            return EnumC5462B.f22167p.mo9041d(abstractC5497T, c5514b);
        }
        if (abstractC5497T.m9090c()) {
            return true;
        }
        c5514b.m9169k(this);
        return false;
    }
}
