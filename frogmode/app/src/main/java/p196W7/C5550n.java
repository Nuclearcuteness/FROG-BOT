package p196W7;

/* renamed from: W7.n */
/* loaded from: classes3.dex */
public enum C5550n extends EnumC5462B {
    public C5550n() {
        super("InFrameset", 19);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        C5490P c5490p;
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
        if (!abstractC5497T.m9092e()) {
            if (abstractC5497T.m9091d() && ((C5488O) abstractC5497T).m9085l().equals("frameset")) {
                if (!c5514b.m9167i("frameset")) {
                    c5514b.m9169k(this);
                    return false;
                }
                c5514b.m9146G();
                if (!c5514b.f22295x && !c5514b.m9167i("frameset")) {
                    c5514b.f22283l = EnumC5462B.f22159G;
                    return true;
                }
            } else {
                if (!abstractC5497T.m9090c()) {
                    c5514b.m9169k(this);
                    return false;
                }
                if (!c5514b.m9167i("html")) {
                    c5514b.m9169k(this);
                }
            }
            return true;
        }
        c5490p = (C5490P) abstractC5497T;
        String m9085l = c5490p.m9085l();
        m9085l.getClass();
        switch (m9085l) {
            case "frameset":
                c5514b.m9183y(c5490p);
                break;
            case "html":
                break;
            case "frame":
                c5514b.m9184z(c5490p);
                break;
            case "noframes":
                break;
            default:
                c5514b.m9169k(this);
                break;
        }
        return true;
    }
}
