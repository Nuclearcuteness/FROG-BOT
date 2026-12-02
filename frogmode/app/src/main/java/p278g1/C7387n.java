package p278g1;

import android.content.Context;
import android.view.View;
import android.view.Window;
import p008B.C0236j;
import p070I0.AbstractC1585a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5154p0;
import p188W.C5155q;

/* renamed from: g1.n */
/* loaded from: classes3.dex */
public final class C7387n extends AbstractC1585a implements InterfaceC7389p {

    /* renamed from: u */
    public final Window f30271u;

    /* renamed from: v */
    public final C5136g0 f30272v;

    /* renamed from: w */
    public boolean f30273w;

    /* renamed from: x */
    public boolean f30274x;

    public C7387n(Context context, Window window) {
        super(context);
        this.f30271u = window;
        this.f30272v = AbstractC5157r.m8564S(AbstractC7385l.f30269a, C5112U.f20651r);
    }

    @Override // p278g1.InterfaceC7389p
    /* renamed from: a */
    public final Window mo7451a() {
        return this.f30271u;
    }

    @Override // p070I0.AbstractC1585a
    /* renamed from: b */
    public final void mo3499b(int i8, C5155q c5155q) {
        c5155q.m8509a0(1735448596);
        if ((((c5155q.m8524i(this) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            ((InterfaceC5044e) this.f30272v.getValue()).mo3i(c5155q, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0236j(this, i8, 11);
        }
    }

    @Override // p070I0.AbstractC1585a
    /* renamed from: g */
    public final void mo3504g(int i8, int i9, int i10, boolean z8, int i11) {
        View childAt;
        super.mo3504g(i8, i9, i10, z8, i11);
        if (this.f30273w || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.f30271u.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // p070I0.AbstractC1585a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f30274x;
    }

    @Override // p070I0.AbstractC1585a
    /* renamed from: h */
    public final void mo3505h(int i8, int i9) {
        if (this.f30273w) {
            super.mo3505h(i8, i9);
            return;
        }
        super.mo3505h(View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }
}
