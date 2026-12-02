package p205X7;

import p187V7.AbstractC5065q;
import p187V7.C5060l;

/* renamed from: X7.C */
/* loaded from: classes3.dex */
public final class C5676C extends AbstractC5677D {
    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        return this.f22580a.mo9469c() * 3;
    }

    @Override // p205X7.AbstractC5677D
    /* renamed from: k */
    public final boolean mo9471k(C5060l c5060l, AbstractC5065q abstractC5065q) {
        if (c5060l == abstractC5065q) {
            return false;
        }
        C5060l c5060l2 = abstractC5065q.f20497m;
        for (AbstractC5065q m8296s = c5060l2 != null ? c5060l2.m8296s() : abstractC5065q; m8296s != null && m8296s != abstractC5065q; m8296s = m8296s.m8300x()) {
            if (m9477l(c5060l, m8296s)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return String.format("%s ~ ", this.f22580a);
    }
}
