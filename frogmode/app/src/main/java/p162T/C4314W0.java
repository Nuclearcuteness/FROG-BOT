package p162T;

import android.content.Context;
import android.os.Build;
import android.view.Window;
import p008B.C0236j;
import p070I0.AbstractC1585a;
import p095L.AbstractC2757j;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5154p0;
import p188W.C5155q;
import p278g1.InterfaceC7389p;
import p340m7.C10207e;
import p407v.C11363c;

/* renamed from: T.W0 */
/* loaded from: classes3.dex */
public final class C4314W0 extends AbstractC1585a implements InterfaceC7389p {

    /* renamed from: A */
    public Object f16377A;

    /* renamed from: B */
    public boolean f16378B;

    /* renamed from: u */
    public final Window f16379u;

    /* renamed from: v */
    public final boolean f16380v;

    /* renamed from: w */
    public final InterfaceC5040a f16381w;

    /* renamed from: x */
    public final C11363c f16382x;

    /* renamed from: y */
    public final C10207e f16383y;

    /* renamed from: z */
    public final C5136g0 f16384z;

    public C4314W0(Context context, Window window, InterfaceC5040a interfaceC5040a, C11363c c11363c, C10207e c10207e) {
        super(context);
        this.f16379u = window;
        this.f16380v = true;
        this.f16381w = interfaceC5040a;
        this.f16382x = c11363c;
        this.f16383y = c10207e;
        this.f16384z = AbstractC5157r.m8564S(AbstractC4415r0.f17031a, C5112U.f20651r);
    }

    @Override // p278g1.InterfaceC7389p
    /* renamed from: a */
    public final Window mo7451a() {
        return this.f16379u;
    }

    @Override // p070I0.AbstractC1585a
    /* renamed from: b */
    public final void mo3499b(int i8, C5155q c5155q) {
        c5155q.m8509a0(576708319);
        if ((((c5155q.m8524i(this) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            ((InterfaceC5044e) this.f16384z.getValue()).mo3i(c5155q, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0236j(this, i8, 9);
        }
    }

    @Override // p070I0.AbstractC1585a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f16378B;
    }

    @Override // p070I0.AbstractC1585a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i8;
        super.onAttachedToWindow();
        if (!this.f16380v || (i8 = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.f16377A == null) {
            InterfaceC5040a interfaceC5040a = this.f16381w;
            this.f16377A = i8 >= 34 ? AbstractC2757j.m4950i(AbstractC4310V0.m7447a(interfaceC5040a, this.f16382x, this.f16383y)) : AbstractC4291Q0.m7437a(interfaceC5040a);
        }
        AbstractC4291Q0.m7438b(this, this.f16377A);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC4291Q0.m7439c(this, this.f16377A);
        }
        this.f16377A = null;
    }
}
