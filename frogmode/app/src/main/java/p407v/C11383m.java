package p407v;

import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;

/* renamed from: v.m */
/* loaded from: classes.dex */
public final class C11383m implements InterfaceC5113U0 {

    /* renamed from: m */
    public final C11328C0 f48298m;

    /* renamed from: n */
    public final C5136g0 f48299n;

    /* renamed from: o */
    public AbstractC11393r f48300o;

    /* renamed from: p */
    public long f48301p;

    /* renamed from: q */
    public long f48302q;

    /* renamed from: r */
    public boolean f48303r;

    public /* synthetic */ C11383m(C11328C0 c11328c0, Object obj, AbstractC11393r abstractC11393r, int i8) {
        this(c11328c0, obj, (i8 & 4) != 0 ? null : abstractC11393r, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* renamed from: a */
    public final Object m18605a() {
        return this.f48298m.f48067b.mo350c(this.f48300o);
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        return this.f48299n.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f48299n.getValue() + ", velocity=" + m18605a() + ", isRunning=" + this.f48303r + ", lastFrameTimeNanos=" + this.f48301p + ", finishedTimeNanos=" + this.f48302q + ')';
    }

    public C11383m(C11328C0 c11328c0, Object obj, AbstractC11393r abstractC11393r, long j8, long j9, boolean z8) {
        AbstractC11393r abstractC11393r2;
        this.f48298m = c11328c0;
        this.f48299n = AbstractC5157r.m8564S(obj, C5112U.f20651r);
        if (abstractC11393r != null) {
            abstractC11393r2 = AbstractC11365d.m18580k(abstractC11393r);
        } else {
            abstractC11393r2 = (AbstractC11393r) c11328c0.f48066a.mo350c(obj);
            abstractC11393r2.mo18611d();
        }
        this.f48300o = abstractC11393r2;
        this.f48301p = j8;
        this.f48302q = j9;
        this.f48303r = z8;
    }
}
