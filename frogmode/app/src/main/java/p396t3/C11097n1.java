package p396t3;

import p172U1.AbstractC4706p0;
import p172U1.C4654G;
import p172U1.C4662M;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p199X1.AbstractC5617G;

/* renamed from: t3.n1 */
/* loaded from: classes3.dex */
public final class C11097n1 extends AbstractC4706p0 {

    /* renamed from: k */
    public static final Object f47246k = new Object();

    /* renamed from: e */
    public final C4662M f47247e;

    /* renamed from: f */
    public final boolean f47248f;

    /* renamed from: g */
    public final boolean f47249g;

    /* renamed from: h */
    public final boolean f47250h;

    /* renamed from: i */
    public final C4654G f47251i;

    /* renamed from: j */
    public final long f47252j;

    public C11097n1(C11100o1 c11100o1) {
        this.f47247e = c11100o1.mo5676O0();
        this.f47248f = c11100o1.mo5674N0();
        this.f47249g = c11100o1.mo5682R0();
        this.f47250h = !c11100o1.mo5733r0().m7797p() && c11100o1.mo5733r0().mo40m(c11100o1.mo5699a0(), new C4704o0(), 0L).f18436k;
        this.f47251i = c11100o1.mo5690V0() ? C4654G.f18051f : null;
        this.f47252j = AbstractC5617G.m9277V(c11100o1.mo5677P());
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: b */
    public final int mo37b(Object obj) {
        return f47246k.equals(obj) ? 0 : -1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        Object obj = f47246k;
        c4700m0.m7787i(obj, obj, 0, this.f47252j, 0L);
        c4700m0.f18400f = this.f47250h;
        return c4700m0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: h */
    public final int mo41h() {
        return 1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: l */
    public final Object mo39l(int i8) {
        return f47246k;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: m */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        c4704o0.m7791b(f47246k, this.f47247e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f47248f, this.f47249g, this.f47251i, 0L, this.f47252j, 0, 0, 0L);
        c4704o0.f18436k = this.f47250h;
        return c4704o0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: o */
    public final int mo42o() {
        return 1;
    }
}
