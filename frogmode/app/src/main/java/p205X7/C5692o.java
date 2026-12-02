package p205X7;

import p169T7.C4586c;
import p178U7.AbstractC4814i;
import p178U7.C4812g;
import p187V7.C5060l;
import p304j$.util.Collection;

/* renamed from: X7.o */
/* loaded from: classes3.dex */
public final class C5692o extends AbstractC5693p {

    /* renamed from: a */
    public final /* synthetic */ int f22605a;

    /* renamed from: b */
    public final C4586c f22606b;

    public /* synthetic */ C5692o(C4586c c4586c, int i8) {
        this.f22605a = i8;
        this.f22606b = c4586c;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        switch (this.f22605a) {
            case 0:
                return 8;
            case 1:
                return 7;
            case 2:
                return 7;
            default:
                return 8;
        }
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        switch (this.f22605a) {
            case 0:
                return this.f22606b.mo7621b(c5060l2.m8267c0()).m1061E();
            case 1:
                return this.f22606b.mo7621b(c5060l2.m8266b0()).m1061E();
            case 2:
                return this.f22606b.mo7621b((String) Collection.EL.stream(c5060l2.f20479q).map(new C4812g(2)).collect(AbstractC4814i.m7979l(""))).m1061E();
            default:
                return this.f22606b.mo7621b((String) c5060l2.m8301z().map(new C4812g(2)).collect(AbstractC4814i.m7979l(""))).m1061E();
        }
    }

    public final String toString() {
        C4586c c4586c = this.f22606b;
        switch (this.f22605a) {
            case 0:
                return String.format(":matches(%s)", c4586c);
            case 1:
                return String.format(":matchesOwn(%s)", c4586c);
            case 2:
                return String.format(":matchesWholeOwnText(%s)", c4586c);
            default:
                return String.format(":matchesWholeText(%s)", c4586c);
        }
    }
}
