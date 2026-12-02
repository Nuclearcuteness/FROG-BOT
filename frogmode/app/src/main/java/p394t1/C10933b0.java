package p394t1;

import android.view.WindowInsets;
import p334m1.C10110b;
import p379r2.AbstractC10767s;
import p385s0.AbstractC10854h;

/* renamed from: t1.b0 */
/* loaded from: classes.dex */
public class C10933b0 extends AbstractC10939e0 {

    /* renamed from: c */
    public final WindowInsets.Builder f46548c;

    public C10933b0() {
        this.f46548c = AbstractC10854h.m17526c();
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: b */
    public C10955m0 mo17797b() {
        WindowInsets build;
        m17834a();
        build = this.f46548c.build();
        C10955m0 m17875c = C10955m0.m17875c(null, build);
        m17875c.f46590a.mo17846q(this.f46556b);
        return m17875c;
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: d */
    public void mo17800d(C10110b c10110b) {
        this.f46548c.setMandatorySystemGestureInsets(c10110b.m16173d());
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: e */
    public void mo17798e(C10110b c10110b) {
        this.f46548c.setStableInsets(c10110b.m16173d());
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: f */
    public void mo17801f(C10110b c10110b) {
        this.f46548c.setSystemGestureInsets(c10110b.m16173d());
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: g */
    public void mo17799g(C10110b c10110b) {
        this.f46548c.setSystemWindowInsets(c10110b.m16173d());
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: h */
    public void mo17802h(C10110b c10110b) {
        this.f46548c.setTappableElementInsets(c10110b.m16173d());
    }

    public C10933b0(C10955m0 c10955m0) {
        super(c10955m0);
        WindowInsets.Builder m17526c;
        WindowInsets m17876b = c10955m0.m17876b();
        if (m17876b != null) {
            m17526c = AbstractC10767s.m17305e(m17876b);
        } else {
            m17526c = AbstractC10854h.m17526c();
        }
        this.f46548c = m17526c;
    }
}
