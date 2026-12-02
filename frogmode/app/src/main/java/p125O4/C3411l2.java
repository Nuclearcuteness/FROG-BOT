package p125O4;

import com.anilili.playback.PlaybackService;
import p011B2.C0320d;
import p019C1.C0431a;
import p109M4.C3057n0;
import p123O2.AbstractC3243d;
import p172U1.C4676a0;
import p172U1.InterfaceC4684e0;
import p186V6.InterfaceC5042c;

/* renamed from: O4.l2 */
/* loaded from: classes3.dex */
public final class C3411l2 extends AbstractC3243d {
    public C3411l2(AbstractC3243d abstractC3243d) {
        super(2, abstractC3243d);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: B */
    public final C4676a0 mo6092B() {
        C4676a0 mo6092B = ((InterfaceC4684e0) this.f11719n).mo6092B();
        mo6092B.getClass();
        C0320d c0320d = new C0320d(5);
        c0320d.m813b(mo6092B.f18287a);
        c0320d.m814c(9, 7, 8, 6);
        return new C4676a0(c0320d.m815d());
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: C0 */
    public final void mo5652C0() {
        C3057n0 c3057n0 = C3057n0.f11008a;
        C0431a c0431a = PlaybackService.f26556M;
        c3057n0.m5415e("PlaybackService seekToNext navigator=" + (PlaybackService.f26567X != null));
        InterfaceC5042c interfaceC5042c = PlaybackService.f26567X;
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(1);
        } else {
            super.mo5652C0();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: G */
    public final void mo5659G() {
        C3057n0 c3057n0 = C3057n0.f11008a;
        C0431a c0431a = PlaybackService.f26556M;
        c3057n0.m5415e("PlaybackService seekToNextMediaItem navigator=" + (PlaybackService.f26567X != null));
        InterfaceC5042c interfaceC5042c = PlaybackService.f26567X;
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(1);
        } else {
            super.mo5659G();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: K0 */
    public final void mo5668K0() {
        C3057n0 c3057n0 = C3057n0.f11008a;
        C0431a c0431a = PlaybackService.f26556M;
        c3057n0.m5415e("PlaybackService seekToPrevious navigator=" + (PlaybackService.f26567X != null));
        InterfaceC5042c interfaceC5042c = PlaybackService.f26567X;
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(-1);
        } else {
            super.mo5668K0();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: Q0 */
    public final boolean mo5680Q0(int i8) {
        return i8 == 9 || i8 == 7 || i8 == 8 || i8 == 6 || ((InterfaceC4684e0) this.f11719n).mo5680Q0(i8);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: U */
    public final void mo5687U() {
        C3057n0 c3057n0 = C3057n0.f11008a;
        C0431a c0431a = PlaybackService.f26556M;
        c3057n0.m5415e("PlaybackService seekToPreviousMediaItem navigator=" + (PlaybackService.f26567X != null));
        InterfaceC5042c interfaceC5042c = PlaybackService.f26567X;
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(-1);
        } else {
            super.mo5687U();
        }
    }
}
