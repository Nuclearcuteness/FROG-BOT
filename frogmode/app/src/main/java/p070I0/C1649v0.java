package p070I0;

import p004A3.C0143q;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5154p0;
import p188W.C5155q;
import p251d.AbstractActivityC6803m;

/* renamed from: I0.v0 */
/* loaded from: classes.dex */
public final class C1649v0 extends AbstractC1585a {

    /* renamed from: u */
    public final C5136g0 f5716u;

    /* renamed from: v */
    public boolean f5717v;

    public C1649v0(AbstractActivityC6803m abstractActivityC6803m) {
        super(abstractActivityC6803m);
        this.f5716u = AbstractC5157r.m8564S(null, C5112U.f20651r);
    }

    @Override // p070I0.AbstractC1585a
    /* renamed from: b */
    public final void mo3499b(int i8, C5155q c5155q) {
        c5155q.m8509a0(420213850);
        if ((((c5155q.m8524i(this) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f5716u.getValue();
            if (interfaceC5044e == null) {
                c5155q.m8506Y(358373017);
            } else {
                c5155q.m8506Y(150107752);
                interfaceC5044e.mo3i(c5155q, 0);
            }
            c5155q.m8536q(false);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0143q(this, i8, 7);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C1649v0.class.getName();
    }

    @Override // p070I0.AbstractC1585a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f5717v;
    }

    public final void setContent(InterfaceC5044e interfaceC5044e) {
        this.f5717v = true;
        this.f5716u.setValue(interfaceC5044e);
        if (isAttachedToWindow()) {
            m3501d();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
