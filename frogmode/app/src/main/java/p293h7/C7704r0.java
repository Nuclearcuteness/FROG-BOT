package p293h7;

/* renamed from: h7.r0 */
/* loaded from: classes.dex */
public final class C7704r0 extends AbstractC7700p0 {

    /* renamed from: q */
    public final C7716x0 f31533q;

    /* renamed from: r */
    public final C7706s0 f31534r;

    /* renamed from: s */
    public final C7699p f31535s;

    /* renamed from: t */
    public final Object f31536t;

    public C7704r0(C7716x0 c7716x0, C7706s0 c7706s0, C7699p c7699p, Object obj) {
        this.f31533q = c7716x0;
        this.f31534r = c7706s0;
        this.f31535s = c7699p;
        this.f31536t = obj;
    }

    @Override // p293h7.InterfaceC7686i0
    /* renamed from: c */
    public final void mo13259c(Throwable th) {
        C7699p c7699p = this.f31535s;
        C7716x0 c7716x0 = this.f31533q;
        c7716x0.getClass();
        C7699p m13327f0 = C7716x0.m13327f0(c7699p);
        C7706s0 c7706s0 = this.f31534r;
        Object obj = this.f31536t;
        if (m13327f0 != null) {
            while (AbstractC7635F.m13240u(m13327f0.f31530q, false, new C7704r0(c7716x0, c7706s0, m13327f0, obj), 1) == C7630C0.f31442m) {
                m13327f0 = C7716x0.m13327f0(m13327f0);
                if (m13327f0 == null) {
                }
            }
            return;
        }
        c7716x0.mo13260w(c7716x0.m13335P(c7706s0, obj));
    }
}
