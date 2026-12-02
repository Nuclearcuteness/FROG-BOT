package p205X7;

import java.util.Arrays;
import java.util.List;
import p178U7.AbstractC4814i;
import p187V7.AbstractC5064p;
import p187V7.C5060l;

/* renamed from: X7.c */
/* loaded from: classes3.dex */
public final class C5680c extends AbstractC5681d {
    public C5680c(AbstractC5693p... abstractC5693pArr) {
        List asList = Arrays.asList(abstractC5693pArr);
        if (this.f22585c > 1) {
            this.f22583a.add(new C5679b(asList));
        } else {
            this.f22583a.addAll(asList);
        }
        m9478i();
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        for (int i8 = 0; i8 < this.f22585c; i8++) {
            if (((AbstractC5693p) this.f22584b.get(i8)).mo9474d(c5060l, c5060l2)) {
                return true;
            }
        }
        return false;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: e */
    public final boolean mo9475e(C5060l c5060l, AbstractC5064p abstractC5064p) {
        for (int i8 = 0; i8 < this.f22585c; i8++) {
            if (((AbstractC5693p) this.f22584b.get(i8)).mo9475e(c5060l, abstractC5064p)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return AbstractC4814i.m7978k(", ", this.f22583a);
    }
}
