package p196W7;

import p407v.AbstractC11375i;

/* renamed from: W7.e */
/* loaded from: classes3.dex */
public enum C5523e extends EnumC5462B {
    public C5523e() {
        super("InColumnGroup", 11);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
    
        if (r7.equals("html") == false) goto L40;
     */
    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        char c6 = 2;
        if (EnumC5462B.m9038a(abstractC5497T)) {
            c5514b.m9180v((C5480K) abstractC5497T, false);
            return true;
        }
        int m18602c = AbstractC11375i.m18602c(abstractC5497T.f22216a);
        if (m18602c == 0) {
            c5514b.m9169k(this);
            return true;
        }
        C5564u c5564u = EnumC5462B.f22167p;
        if (m18602c != 1) {
            if (m18602c != 2) {
                if (m18602c == 3) {
                    c5514b.m9182x((C5482L) abstractC5497T);
                    return true;
                }
                if (m18602c != 6) {
                    return m9185e(abstractC5497T, c5514b);
                }
                if (c5514b.m9167i("html")) {
                    return true;
                }
                return m9185e(abstractC5497T, c5514b);
            }
            String m9085l = ((C5488O) abstractC5497T).m9085l();
            m9085l.getClass();
            if (m9085l.equals("template")) {
                c5564u.mo9041d(abstractC5497T, c5514b);
                return true;
            }
            if (!m9085l.equals("colgroup")) {
                return m9185e(abstractC5497T, c5514b);
            }
            if (!c5514b.m9167i(m9085l)) {
                c5514b.m9169k(this);
                return false;
            }
            c5514b.m9146G();
            c5514b.f22283l = EnumC5462B.f22172u;
            return true;
        }
        C5490P c5490p = (C5490P) abstractC5497T;
        String m9085l2 = c5490p.m9085l();
        m9085l2.getClass();
        switch (m9085l2.hashCode()) {
            case -1321546630:
                if (m9085l2.equals("template")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 98688:
                if (m9085l2.equals("col")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 3213227:
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                c5564u.mo9041d(abstractC5497T, c5514b);
                return true;
            case 1:
                c5514b.m9184z(c5490p);
                return true;
            case 2:
                return EnumC5462B.f22170s.mo9041d(abstractC5497T, c5514b);
            default:
                return m9185e(abstractC5497T, c5514b);
        }
    }

    /* renamed from: e */
    public final boolean m9185e(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (!c5514b.m9167i("colgroup")) {
            c5514b.m9169k(this);
            return false;
        }
        c5514b.m9146G();
        c5514b.f22283l = EnumC5462B.f22172u;
        c5514b.m9149J(abstractC5497T);
        return true;
    }
}
