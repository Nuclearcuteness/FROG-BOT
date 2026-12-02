package p196W7;

import p169T7.AbstractC4587d;
import p178U7.C4806a;
import p187V7.C5051c;
import p187V7.C5056h;
import p187V7.C5057i;

/* renamed from: W7.m */
/* loaded from: classes3.dex */
public enum C5547m extends EnumC5462B {
    public C5547m() {
        super("Initial", 0);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (EnumC5462B.m9038a(abstractC5497T)) {
            return true;
        }
        if (abstractC5497T.m9088a()) {
            c5514b.m9182x((C5482L) abstractC5497T);
            return true;
        }
        boolean m9089b = abstractC5497T.m9089b();
        C5560s c5560s = EnumC5462B.f22165n;
        if (!m9089b) {
            c5514b.f22275d.f20472x = 2;
            c5514b.f22283l = c5560s;
            return c5514b.m9149J(abstractC5497T);
        }
        C5484M c5484m = (C5484M) abstractC5497T;
        C5468E c5468e = c5514b.f22279h;
        String m18515V = c5484m.f22203d.m18515V();
        c5468e.getClass();
        String trim = m18515V.trim();
        if (!c5468e.f22184a) {
            trim = C4806a.m7960c(trim);
        }
        String m18515V2 = c5484m.f22205f.m18515V();
        String m18515V3 = c5484m.f22206g.m18515V();
        C5057i c5057i = new C5057i(trim);
        AbstractC4587d.m7631I(m18515V2);
        AbstractC4587d.m7631I(m18515V3);
        C5051c mo8268j = c5057i.mo8268j();
        mo8268j.m8225a("name", trim);
        mo8268j.m8225a("publicId", m18515V2);
        mo8268j.m8225a("systemId", m18515V3);
        if (c5057i.m8249T("publicId")) {
            c5057i.mo8268j().m8225a("pubSysKey", "PUBLIC");
        } else if (c5057i.m8249T("systemId")) {
            c5057i.mo8268j().m8225a("pubSysKey", "SYSTEM");
        }
        String str = c5484m.f22204e;
        if (str != null) {
            boolean z8 = c5057i.f20495p instanceof C5051c;
            c5057i.m8280R();
            C5056h m8284E = c5057i.m8284E();
            C5468E c5468e2 = m8284E != null ? m8284E.f20471w.f22188o : C5468E.f22182c;
            c5468e2.getClass();
            String m7960c = c5468e2.f22185b ? "pubSysKey" : C4806a.m7960c("pubSysKey");
            C5051c mo8268j2 = c5057i.mo8268j();
            int m8234p = mo8268j2.m8234p(m7960c);
            if (m8234p != -1) {
                mo8268j2.f20463o[m8234p] = str;
                if (!mo8268j2.f20462n[m8234p].equals(m7960c)) {
                    mo8268j2.f20462n[m8234p] = m7960c;
                }
            } else {
                mo8268j2.m8225a(m7960c, str);
            }
        }
        c5514b.f22275d.m8257Q(c5057i);
        if (c5484m.f22207h || !c5057i.mo8283h("name").equals("html") || c5057i.mo8283h("publicId").equalsIgnoreCase("HTML")) {
            c5514b.f22275d.f20472x = 2;
        }
        c5514b.f22283l = c5560s;
        return true;
    }
}
