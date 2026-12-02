package p399u;

import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.C6457l;
import p359p0.AbstractC10513V;
import p359p0.C10529f0;
import p359p0.C10548x;
import p368q0.C10660d;
import p407v.C11387o;
import p407v.C11391q;

/* renamed from: u.s */
/* loaded from: classes.dex */
public final class C11196s extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C11196s f47607o = new C11196s(1, 0);

    /* renamed from: p */
    public static final C11196s f47608p = new C11196s(1, 1);

    /* renamed from: q */
    public static final C11196s f47609q = new C11196s(1, 2);

    /* renamed from: r */
    public static final C11196s f47610r = new C11196s(1, 3);

    /* renamed from: s */
    public static final C11196s f47611s = new C11196s(1, 4);

    /* renamed from: n */
    public final /* synthetic */ int f47612n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11196s(int i8, int i9) {
        super(i8);
        this.f47612n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f47612n) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                long m17060b = C10548x.m17060b(((C10548x) obj).f44723a, C10660d.f45436t);
                return new C11391q(C10548x.m17063e(m17060b), C10548x.m17067i(m17060b), C10548x.m17066h(m17060b), C10548x.m17064f(m17060b));
            case 2:
                long j8 = ((C10529f0) obj).f44685a;
                return new C11387o(C10529f0.m17026b(j8), C10529f0.m17027c(j8));
            case 3:
                C11387o c11387o = (C11387o) obj;
                return new C10529f0(AbstractC10513V.m16900j(c11387o.f48318a, c11387o.f48319b));
            default:
                long j9 = ((C6457l) obj).f25998a;
                return new C6457l(AbstractC3487a.m6332g(0, 0));
        }
    }
}
