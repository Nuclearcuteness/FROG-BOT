package p396t3;

import java.util.List;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: t3.q1 */
/* loaded from: classes3.dex */
public final class C11106q1 extends AbstractC4706p0 {

    /* renamed from: g */
    public static final C11106q1 f47272g;

    /* renamed from: h */
    public static final Object f47273h;

    /* renamed from: e */
    public final AbstractC8318Q f47274e;

    /* renamed from: f */
    public final C11103p1 f47275f;

    static {
        C8316O c8316o = AbstractC8318Q.f35904n;
        f47272g = new C11106q1(C8354n0.f35980q, null);
        f47273h = new Object();
    }

    public C11106q1(AbstractC8318Q abstractC8318Q, C11103p1 c11103p1) {
        this.f47274e = abstractC8318Q;
        this.f47275f = c11103p1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: b */
    public final int mo37b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // p172U1.AbstractC4706p0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11106q1)) {
            return false;
        }
        C11106q1 c11106q1 = (C11106q1) obj;
        return Objects.equals(this.f47274e, c11106q1.f47274e) && Objects.equals(this.f47275f, c11106q1.f47275f);
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        C11103p1 m18340s = m18340s(i8);
        c4700m0.m7787i(Long.valueOf(m18340s.f47270b), null, i8, AbstractC5617G.m9277V(m18340s.f47271c), 0L);
        return c4700m0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: h */
    public final int mo41h() {
        return mo42o();
    }

    @Override // p172U1.AbstractC4706p0
    public final int hashCode() {
        return Objects.hash(this.f47274e, this.f47275f);
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: l */
    public final Object mo39l(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: m */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        C11103p1 m18340s = m18340s(i8);
        c4704o0.m7791b(f47273h, m18340s.f47269a, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, true, false, null, 0L, AbstractC5617G.m9277V(m18340s.f47271c), i8, i8, 0L);
        return c4704o0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: o */
    public final int mo42o() {
        return this.f47274e.size() + (this.f47275f == null ? 0 : 1);
    }

    /* renamed from: q */
    public final C11106q1 m18338q(int i8, List list) {
        C8315N c8315n = new C8315N(4);
        AbstractC8318Q abstractC8318Q = this.f47274e;
        c8315n.m13908e(abstractC8318Q.subList(0, i8));
        for (int i9 = 0; i9 < list.size(); i9++) {
            c8315n.m13904a(new C11103p1((C4662M) list.get(i9), -1L, -9223372036854775807L));
        }
        c8315n.m13908e(abstractC8318Q.subList(i8, abstractC8318Q.size()));
        return new C11106q1(c8315n.m13918i(), this.f47275f);
    }

    /* renamed from: r */
    public final long m18339r(int i8) {
        if (i8 < 0) {
            return -1L;
        }
        AbstractC8318Q abstractC8318Q = this.f47274e;
        if (i8 < abstractC8318Q.size()) {
            return ((C11103p1) abstractC8318Q.get(i8)).f47270b;
        }
        return -1L;
    }

    /* renamed from: s */
    public final C11103p1 m18340s(int i8) {
        C11103p1 c11103p1;
        AbstractC8318Q abstractC8318Q = this.f47274e;
        return (i8 != abstractC8318Q.size() || (c11103p1 = this.f47275f) == null) ? (C11103p1) abstractC8318Q.get(i8) : c11103p1;
    }
}
