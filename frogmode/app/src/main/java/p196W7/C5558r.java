package p196W7;

import java.util.ArrayList;
import p159S4.AbstractC4069E1;
import p178U7.AbstractC4814i;
import p187V7.C5051c;
import p187V7.C5060l;
import p407v.AbstractC11375i;

/* renamed from: W7.r */
/* loaded from: classes3.dex */
public enum C5558r extends EnumC5462B {
    public C5558r() {
        super("ForeignContent", 23);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        C5051c c5051c;
        C5051c c5051c2;
        C5051c c5051c3;
        C5060l m9166h;
        int m18602c = AbstractC11375i.m18602c(abstractC5497T.f22216a);
        if (m18602c == 0) {
            c5514b.m9169k(this);
            return true;
        }
        if (m18602c == 1) {
            C5490P c5490p = (C5490P) abstractC5497T;
            if (AbstractC4814i.m7971d(c5490p.f22209e, AbstractC5460A.f22126L)) {
                return c5514b.f22283l.mo9041d(abstractC5497T, c5514b);
            }
            if (c5490p.f22209e.equals("font") && (((c5051c = c5490p.f22211g) != null && c5051c.m8234p("color") != -1) || (((c5051c2 = c5490p.f22211g) != null && c5051c2.m8234p("face") != -1) || ((c5051c3 = c5490p.f22211g) != null && c5051c3.m8234p("size") != -1)))) {
                return c5514b.f22283l.mo9041d(abstractC5497T, c5514b);
            }
            String str = c5514b.m9166h().f20478p.f22191m;
            c5514b.m9142A(c5490p, str);
            EnumC5549m1 m9057l = c5514b.f22280i.m9076s(c5490p.f22208d.m18515V(), c5490p.f22209e, str, c5514b.f22279h.f22184a).m9057l();
            if (m9057l != null) {
                if (c5490p.f22209e.equals("script")) {
                    c5514b.f22274c.m9114o(EnumC5549m1.f22351r);
                    return true;
                }
                c5514b.f22274c.m9114o(m9057l);
            }
        } else {
            if (m18602c == 2) {
                C5488O c5488o = (C5488O) abstractC5497T;
                if (c5488o.f22209e.equals("br") || c5488o.f22209e.equals("p")) {
                    return c5514b.f22283l.mo9041d(abstractC5497T, c5514b);
                }
                if (c5488o.f22209e.equals("script") && c5514b.f22276e.size() != 0 && (m9166h = c5514b.m9166h()) != null) {
                    C5472G c5472g = m9166h.f20478p;
                    if (c5472g.f22193o.equals("script") && c5472g.f22191m.equals("http://www.w3.org/2000/svg")) {
                        c5514b.m9146G();
                        return true;
                    }
                }
                ArrayList arrayList = c5514b.f22276e;
                if (arrayList.isEmpty()) {
                    throw new IllegalStateException("Stack unexpectedly empty");
                }
                int size = arrayList.size() - 1;
                C5060l c5060l = (C5060l) arrayList.get(size);
                if (!c5060l.m8298v(c5488o.f22209e)) {
                    c5514b.m9169k(this);
                }
                do {
                    if (size != 0) {
                        if (c5060l.m8298v(c5488o.f22209e)) {
                            String str2 = c5060l.f20478p.f22193o;
                            for (int size2 = c5514b.f22276e.size() - 1; size2 >= 0 && !c5514b.m9146G().m8298v(str2); size2--) {
                            }
                        } else {
                            size--;
                            c5060l = (C5060l) arrayList.get(size);
                        }
                    }
                } while (!c5060l.f20478p.f22191m.equals("http://www.w3.org/1999/xhtml"));
                return c5514b.f22283l.mo9041d(abstractC5497T, c5514b);
            }
            if (m18602c == 3) {
                c5514b.m9182x((C5482L) abstractC5497T);
                return true;
            }
            if (m18602c == 4) {
                C5480K c5480k = (C5480K) abstractC5497T;
                if (EnumC5462B.m9038a(c5480k)) {
                    c5514b.m9180v(c5480k, false);
                    return true;
                }
                c5514b.m9180v(c5480k, true);
                c5514b.f22293v = false;
                return true;
            }
            if (m18602c != 6) {
                throw new IllegalStateException("Unexpected state: ".concat(AbstractC4069E1.m7214A(abstractC5497T.f22216a)));
            }
        }
        return true;
    }
}
