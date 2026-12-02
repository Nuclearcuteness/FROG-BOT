package p003A2;

import p172U1.AbstractC4706p0;
import p172U1.C4656H;
import p172U1.C4662M;
import p172U1.C4677b;
import p172U1.C4700m0;
import p172U1.C4704o0;

/* renamed from: A2.A0 */
/* loaded from: classes3.dex */
public final class C0029A0 extends AbstractC0101w {

    /* renamed from: f */
    public final /* synthetic */ int f53f = 1;

    /* renamed from: g */
    public final Object f54g;

    public C0029A0(AbstractC4706p0 abstractC4706p0, C4662M c4662m) {
        super(abstractC4706p0);
        this.f54g = c4662m;
    }

    @Override // p003A2.AbstractC0101w, p172U1.AbstractC4706p0
    /* renamed from: f */
    public C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        switch (this.f53f) {
            case 1:
                AbstractC4706p0 abstractC4706p0 = this.f377e;
                C4700m0 mo38f = abstractC4706p0.mo38f(i8, c4700m0, z8);
                if (abstractC4706p0.mo40m(mo38f.f18397c, (C4704o0) this.f54g, 0L).m7790a()) {
                    mo38f.m7788j(c4700m0.f18395a, c4700m0.f18396b, c4700m0.f18397c, c4700m0.f18398d, c4700m0.f18399e, C4677b.f18288f, true);
                } else {
                    mo38f.f18400f = true;
                }
                return mo38f;
            default:
                return super.mo38f(i8, c4700m0, z8);
        }
    }

    @Override // p003A2.AbstractC0101w, p172U1.AbstractC4706p0
    /* renamed from: m */
    public C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        switch (this.f53f) {
            case 0:
                super.mo40m(i8, c4704o0, j8);
                C4662M c4662m = (C4662M) this.f54g;
                c4704o0.f18428c = c4662m;
                C4656H c4656h = c4662m.f18121b;
                c4704o0.getClass();
                return c4704o0;
            default:
                return super.mo40m(i8, c4704o0, j8);
        }
    }

    public C0029A0(AbstractC4706p0 abstractC4706p0) {
        super(abstractC4706p0);
        this.f54g = new C4704o0();
    }
}
