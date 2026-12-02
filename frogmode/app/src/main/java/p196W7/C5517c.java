package p196W7;

import java.util.ArrayList;
import p178U7.AbstractC4814i;

/* renamed from: W7.c */
/* loaded from: classes3.dex */
public enum C5517c extends EnumC5462B {
    public C5517c() {
        super("InTableText", 9);
    }

    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        if (abstractC5497T.f22216a == 5) {
            c5514b.f22291t.add(new C5480K((C5480K) abstractC5497T));
            return true;
        }
        if (c5514b.f22291t.size() > 0) {
            AbstractC5497T abstractC5497T2 = c5514b.f22278g;
            ArrayList arrayList = c5514b.f22291t;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                C5480K c5480k = (C5480K) obj;
                c5514b.f22278g = c5480k;
                if (EnumC5462B.m9038a(c5480k)) {
                    c5514b.m9180v(c5480k, false);
                } else {
                    c5514b.m9169k(this);
                    boolean m7972e = AbstractC4814i.m7972e(c5514b.m9166h().f20478p.f22193o, AbstractC5460A.f22152z);
                    C5570x c5570x = EnumC5462B.f22170s;
                    if (m7972e) {
                        c5514b.f22294w = true;
                        c5570x.mo9041d(c5480k, c5514b);
                        c5514b.f22294w = false;
                    } else {
                        c5570x.mo9041d(c5480k, c5514b);
                    }
                }
            }
            c5514b.f22278g = abstractC5497T2;
            c5514b.f22291t.clear();
        }
        c5514b.f22283l = c5514b.f22284m;
        return c5514b.m9149J(abstractC5497T);
    }
}
