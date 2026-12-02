package p196W7;

import p178U7.AbstractC4814i;
import p407v.AbstractC11375i;

/* renamed from: W7.i */
/* loaded from: classes3.dex */
public enum C5535i extends EnumC5462B {
    public C5535i() {
        super("InSelect", 15);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0056, code lost:
    
        if (r8.equals("optgroup") == false) goto L24;
     */
    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        char c6 = 3;
        int m18602c = AbstractC11375i.m18602c(abstractC5497T.f22216a);
        if (m18602c == 0) {
            c5514b.m9169k(this);
            return false;
        }
        C5564u c5564u = EnumC5462B.f22167p;
        if (m18602c == 1) {
            C5490P c5490p = (C5490P) abstractC5497T;
            String m9085l = c5490p.m9085l();
            if (m9085l.equals("html")) {
                return EnumC5462B.f22170s.mo9041d(c5490p, c5514b);
            }
            if (m9085l.equals("option")) {
                if (c5514b.m9167i("option")) {
                    c5514b.m9150K("option");
                }
                c5514b.m9183y(c5490p);
                return true;
            }
            if (m9085l.equals("optgroup")) {
                if (c5514b.m9167i("option")) {
                    c5514b.m9150K("option");
                }
                if (c5514b.m9167i("optgroup")) {
                    c5514b.m9150K("optgroup");
                }
                c5514b.m9183y(c5490p);
                return true;
            }
            if (m9085l.equals("select")) {
                c5514b.m9169k(this);
                return c5514b.m9150K("select");
            }
            if (!AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22119E)) {
                if (m9085l.equals("script") || m9085l.equals("template")) {
                    return c5564u.mo9041d(abstractC5497T, c5514b);
                }
                c5514b.m9169k(this);
                return false;
            }
            c5514b.m9169k(this);
            if (!c5514b.m9176r("select")) {
                return false;
            }
            do {
                c5514b.m9147H("select");
                c5514b.m9156Q();
            } while (c5514b.m9176r("select"));
            return c5514b.m9149J(c5490p);
        }
        if (m18602c != 2) {
            if (m18602c == 3) {
                c5514b.m9182x((C5482L) abstractC5497T);
                return true;
            }
            if (m18602c == 4) {
                c5514b.m9180v((C5480K) abstractC5497T, false);
                return true;
            }
            if (m18602c != 6) {
                c5514b.m9169k(this);
                return false;
            }
            if (!c5514b.m9167i("html")) {
                c5514b.m9169k(this);
            }
            return true;
        }
        String m9085l2 = ((C5488O) abstractC5497T).m9085l();
        m9085l2.getClass();
        switch (m9085l2.hashCode()) {
            case -1321546630:
                if (m9085l2.equals("template")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -1010136971:
                if (m9085l2.equals("option")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -906021636:
                if (m9085l2.equals("select")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -80773204:
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                return c5564u.mo9041d(abstractC5497T, c5514b);
            case 1:
                if (c5514b.m9167i("option")) {
                    c5514b.m9146G();
                    return true;
                }
                c5514b.m9169k(this);
                return true;
            case 2:
                if (!c5514b.m9176r(m9085l2)) {
                    c5514b.m9169k(this);
                    return false;
                }
                c5514b.m9147H(m9085l2);
                c5514b.m9156Q();
                return true;
            case 3:
                if (c5514b.m9167i("option") && c5514b.m9159a(c5514b.m9166h()) != null && c5514b.m9159a(c5514b.m9166h()).m8298v("optgroup")) {
                    c5514b.m9150K("option");
                }
                if (c5514b.m9167i("optgroup")) {
                    c5514b.m9146G();
                    return true;
                }
                c5514b.m9169k(this);
                return true;
            default:
                c5514b.m9169k(this);
                return false;
        }
    }
}
