package p205X7;

import p169T7.C4586c;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p187V7.AbstractC5065q;
import p188W.AbstractC5147m;

/* renamed from: X7.r */
/* loaded from: classes3.dex */
public final class C5695r extends AbstractC5697t {

    /* renamed from: a */
    public final /* synthetic */ int f22607a = 1;

    /* renamed from: b */
    public final Object f22608b;

    public C5695r(C4586c c4586c) {
        this.f22608b = c4586c;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        switch (this.f22607a) {
            case 0:
                return 6;
            default:
                return 8;
        }
    }

    @Override // p205X7.AbstractC5697t
    /* renamed from: i */
    public final boolean mo9486i(AbstractC5065q abstractC5065q) {
        switch (this.f22607a) {
            case 0:
                return C4806a.m7960c(abstractC5065q.mo8254A()).contains((String) this.f22608b);
            default:
                return ((C4586c) this.f22608b).mo7621b(abstractC5065q.mo8254A()).m1061E();
        }
    }

    public final String toString() {
        Object obj = this.f22608b;
        switch (this.f22607a) {
            case 0:
                return AbstractC5147m.m8448s(new StringBuilder(":contains("), (String) obj, ")");
            default:
                return String.format(":matches(%s)", (C4586c) obj);
        }
    }

    public C5695r(String str) {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        AbstractC4814i.m7969b(str, m7970c, false);
        this.f22608b = C4806a.m7960c(AbstractC4814i.m7980m(m7970c));
    }
}
