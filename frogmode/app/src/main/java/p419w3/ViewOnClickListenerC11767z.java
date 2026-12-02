package p419w3;

import android.os.Build;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import androidx.media3.p232ui.SubtitleView;
import java.util.List;
import p055G2.RunnableC1237v;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4667S;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4678b0;
import p172U1.C4681d;
import p172U1.C4682d0;
import p172U1.C4695k;
import p172U1.C4700m0;
import p172U1.C4718v0;
import p172U1.C4722x0;
import p172U1.InterfaceC4680c0;
import p172U1.InterfaceC4684e0;
import p190W1.C5215c;
import p300i5.RunnableC8295z4;

/* renamed from: w3.z */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC11767z implements InterfaceC4680c0, View.OnClickListener, InterfaceC11759r, InterfaceC11750i {

    /* renamed from: m */
    public final C4700m0 f49895m = new C4700m0();

    /* renamed from: n */
    public Object f49896n;

    /* renamed from: o */
    public final /* synthetic */ C11729D f49897o;

    public ViewOnClickListenerC11767z(C11729D c11729d) {
        this.f49897o = c11729d;
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: A */
    public final /* synthetic */ void mo6189A(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: B */
    public final void mo6190B() {
        C11729D c11729d = this.f49897o;
        View view = c11729d.f49620o;
        if (view != null) {
            view.setVisibility(4);
            if (!c11729d.m18940b()) {
                c11729d.m18941c();
                return;
            }
            ImageView imageView = c11729d.f49624s;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        }
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: C */
    public final void mo6191C(int i8, C4682d0 c4682d0, C4682d0 c4682d02) {
        C11760s c11760s;
        C11729D c11729d = this.f49897o;
        if (c11729d.m18942d() && c11729d.f49615R && (c11760s = c11729d.f49629x) != null) {
            c11760s.m18982g();
        }
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: D */
    public final void mo6192D(C4722x0 c4722x0) {
        C11729D c11729d = this.f49897o;
        InterfaceC4684e0 interfaceC4684e0 = c11729d.f49602E;
        interfaceC4684e0.getClass();
        AbstractC4706p0 mo5733r0 = interfaceC4684e0.mo5680Q0(17) ? interfaceC4684e0.mo5733r0() : AbstractC4706p0.f18442a;
        if (mo5733r0.m7797p()) {
            this.f49896n = null;
        } else {
            boolean mo5680Q0 = interfaceC4684e0.mo5680Q0(30);
            C4700m0 c4700m0 = this.f49895m;
            if (!mo5680Q0 || interfaceC4684e0.mo5663I().f18708a.isEmpty()) {
                Object obj = this.f49896n;
                if (obj != null) {
                    int mo37b = mo5733r0.mo37b(obj);
                    if (mo37b != -1) {
                        if (interfaceC4684e0.mo5699a0() == mo5733r0.mo38f(mo37b, c4700m0, false).f18397c) {
                            return;
                        }
                    }
                    this.f49896n = null;
                }
            } else {
                this.f49896n = mo5733r0.mo38f(interfaceC4684e0.mo5679Q(), c4700m0, true).f18396b;
            }
        }
        c11729d.m18952n(false);
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: F */
    public final /* synthetic */ void mo6193F(C4695k c4695k) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: G */
    public final /* synthetic */ void mo6194G(int i8, boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: H */
    public final void mo6195H(int i8, boolean z8) {
        C11729D c11729d = this.f49897o;
        c11729d.m18949k();
        if (!c11729d.m18942d() || !c11729d.f49615R) {
            c11729d.m18943e(false);
            return;
        }
        C11760s c11760s = c11729d.f49629x;
        if (c11760s != null) {
            c11760s.m18982g();
        }
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: I */
    public final /* synthetic */ void mo6196I(float f8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: K */
    public final void mo6197K(int i8) {
        C11729D c11729d = this.f49897o;
        c11729d.m18949k();
        c11729d.m18951m();
        if (!c11729d.m18942d() || !c11729d.f49615R) {
            c11729d.m18943e(false);
            return;
        }
        C11760s c11760s = c11729d.f49629x;
        if (c11760s != null) {
            c11760s.m18982g();
        }
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: L */
    public final /* synthetic */ void mo6198L(long j8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: N */
    public final /* synthetic */ void mo6199N(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: O */
    public final /* synthetic */ void mo6200O(C4673Y c4673y) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: P */
    public final void mo6201P(int i8, int i9) {
        if (Build.VERSION.SDK_INT == 34) {
            C11729D c11729d = this.f49897o;
            if ((c11729d.f49621p instanceof SurfaceView) && c11729d.f49617T) {
                C11728C c11728c = c11729d.f49623r;
                c11728c.getClass();
                c11729d.f49598A.post(new RunnableC1237v(c11728c, (SurfaceView) c11729d.f49621p, new RunnableC8295z4(c11729d, 2), 20));
            }
        }
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: Q */
    public final /* synthetic */ void mo6202Q(C4676a0 c4676a0) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: R */
    public final /* synthetic */ void mo6203R(C4681d c4681d) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: S */
    public final /* synthetic */ void mo6204S(InterfaceC4684e0 interfaceC4684e0, C4678b0 c4678b0) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: T */
    public final /* synthetic */ void mo6205T(C4672X c4672x) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: U */
    public final /* synthetic */ void mo6206U(int i8, boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: V */
    public final /* synthetic */ void mo6207V(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: b */
    public final void mo6209b(C4657H0 c4657h0) {
        C11729D c11729d;
        InterfaceC4684e0 interfaceC4684e0;
        if (c4657h0.equals(C4657H0.f18078d) || (interfaceC4684e0 = (c11729d = this.f49897o).f49602E) == null || interfaceC4684e0.mo5700b() == 1) {
            return;
        }
        c11729d.m18948j();
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: c */
    public final void mo6210c(C5215c c5215c) {
        SubtitleView subtitleView = this.f49897o.f49626u;
        if (subtitleView != null) {
            subtitleView.setCues(c5215c.f21023a);
        }
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: d */
    public final /* synthetic */ void mo6211d(List list) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: k */
    public final /* synthetic */ void mo6212k(int i8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: l */
    public final /* synthetic */ void mo6213l(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: m */
    public final /* synthetic */ void mo6214m(int i8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: n */
    public final /* synthetic */ void mo6215n(C4672X c4672x) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: o */
    public final /* synthetic */ void mo6216o(C4667S c4667s) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f49897o.m18947i();
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: p */
    public final /* synthetic */ void mo6217p(int i8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: q */
    public final /* synthetic */ void mo6218q(long j8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: r */
    public final /* synthetic */ void mo6219r(C4665P c4665p) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: s */
    public final /* synthetic */ void mo6220s(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: t */
    public final /* synthetic */ void mo6221t(int i8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: u */
    public final /* synthetic */ void mo6222u(int i8, C4662M c4662m) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: v */
    public final /* synthetic */ void mo6223v(long j8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: x */
    public final /* synthetic */ void mo6224x(C4718v0 c4718v0) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: y */
    public final /* synthetic */ void mo6225y(C4665P c4665p) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: z */
    public final /* synthetic */ void mo6226z(AbstractC4706p0 abstractC4706p0, int i8) {
    }
}
