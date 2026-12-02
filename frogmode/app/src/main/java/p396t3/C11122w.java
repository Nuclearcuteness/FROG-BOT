package p396t3;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p129P.AbstractC3489c;
import p172U1.AbstractC4663N;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4681d;
import p172U1.C4695k;
import p172U1.C4704o0;
import p172U1.C4718v0;
import p172U1.C4722x0;
import p172U1.InterfaceC4680c0;
import p172U1.InterfaceC4684e0;
import p190W1.C5215c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p317k2.C8991t;

/* renamed from: t3.w */
/* loaded from: classes3.dex */
public final class C11122w implements InterfaceC4684e0 {

    /* renamed from: m */
    public final C4704o0 f47351m;

    /* renamed from: n */
    public boolean f47352n;

    /* renamed from: o */
    public final InterfaceC11119v f47353o;

    /* renamed from: p */
    public final InterfaceC11116u f47354p;

    /* renamed from: q */
    public final Handler f47355q;

    /* renamed from: r */
    public final long f47356r;

    /* renamed from: s */
    public boolean f47357s;

    /* renamed from: t */
    public final C11125x f47358t;

    public C11122w(Context context, C11130y1 c11130y1, Bundle bundle, InterfaceC11116u interfaceC11116u, Looper looper, C11125x c11125x, C8991t c8991t) {
        C11122w c11122w;
        InterfaceC11119v c11046v;
        AbstractC3489c.m6424D(context, "context must not be null");
        AbstractC3489c.m6424D(c11130y1, "token must not be null");
        AbstractC5622e.m9360g("MediaController", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.1] [" + AbstractC5617G.f22445a + "]");
        this.f47351m = new C4704o0();
        this.f47356r = -9223372036854775807L;
        this.f47354p = interfaceC11116u;
        this.f47355q = new Handler(looper);
        this.f47358t = c11125x;
        if (c11130y1.f47383a.mo17983b()) {
            c8991t.getClass();
            c11046v = new C11060b0(context, this, c11130y1, bundle, looper, c8991t);
            c11122w = this;
        } else {
            c11122w = this;
            c11046v = new C11046V(context, c11122w, c11130y1, bundle, looper);
        }
        c11122w.f47353o = c11046v;
        c11046v.mo18090T0();
    }

    /* renamed from: Y0 */
    public static void m18385Y0(Future future) {
        if (future.cancel(false)) {
            return;
        }
        try {
            ((C11122w) AbstractC6577C.m11691D(future)).m18387X0();
        } catch (CancellationException | ExecutionException e3) {
            AbstractC5622e.m9365l("MediaController", "MediaController future failed (so we couldn't release it)", e3);
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: A */
    public final void mo5648A(int i8, List list) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18051A(i8, list);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: A0 */
    public final void mo5649A0(int i8, int i9) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18052A0(i8, i9);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring removeMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: B */
    public final C4676a0 mo6092B() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return !interfaceC11119v.mo18156v() ? C4676a0.f18285b : interfaceC11119v.mo18053B();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: B0 */
    public final void mo5650B0(int i8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18054B0(i8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: C */
    public final long mo5651C() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18055C();
        }
        return 0L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: C0 */
    public final void mo5652C0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18056C0();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekToNext().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: D */
    public final boolean mo5653D() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() && interfaceC11119v.mo18057D();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: D0 */
    public final void mo5654D0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18058D0();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekForward().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: E */
    public final void mo5655E() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18059E();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring clearMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: E0 */
    public final void mo5656E0(InterfaceC4680c0 interfaceC4680c0) {
        AbstractC3489c.m6424D(interfaceC4680c0, "listener must not be null");
        this.f47353o.mo18060E0(interfaceC4680c0);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: F */
    public final void mo5657F(boolean z8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18061F(z8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: F0 */
    public final void mo5658F0(TextureView textureView) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18062F0(textureView);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setVideoTextureView().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: G */
    public final void mo5659G() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18063G();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: G0 */
    public final void mo5660G0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18064G0();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekBack().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: H */
    public final void mo5661H(int i8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18065H(i8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: H0 */
    public final void mo5662H0(float f8) {
        m18390a1();
        AbstractC3489c.m6488y("volume must be between 0 and 1", f8 >= 0.0f && f8 <= 1.0f);
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18066H0(f8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setVolume().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: I */
    public final C4722x0 mo5663I() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() ? interfaceC11119v.mo18067I() : C4722x0.f18706b;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: I0 */
    public final C4665P mo5664I0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() ? interfaceC11119v.mo18068I0() : C4665P.f18163K;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: J */
    public final int mo5665J() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18069J();
        }
        return 0;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: J0 */
    public final void mo5666J0(List list) {
        m18390a1();
        AbstractC3489c.m6424D(list, "mediaItems must not be null");
        for (int i8 = 0; i8 < list.size(); i8++) {
            AbstractC3489c.m6488y("items must not contain null, index=" + i8, list.get(i8) != null);
        }
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18070J0(list);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: K */
    public final void mo5667K(int i8, C4662M c4662m) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18071K(i8, c4662m);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring replaceMediaItem().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: K0 */
    public final void mo5668K0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18072K0();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: L */
    public final long mo5669L() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18073L();
        }
        return 0L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: L0 */
    public final long mo5670L0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18074L0();
        }
        return 0L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: M */
    public final C4665P mo5671M() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() ? interfaceC11119v.mo18075M() : C4665P.f18163K;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: M0 */
    public final long mo5672M0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18076M0();
        }
        return 0L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: N */
    public final boolean mo5673N() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() && interfaceC11119v.mo18077N();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: N0 */
    public final boolean mo5674N0() {
        m18390a1();
        AbstractC4706p0 mo5733r0 = mo5733r0();
        return !mo5733r0.m7797p() && mo5733r0.mo40m(mo5699a0(), this.f47351m, 0L).f18433h;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: O */
    public final void mo5675O(C4662M c4662m, long j8) {
        m18390a1();
        AbstractC3489c.m6424D(c4662m, "mediaItems must not be null");
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18079O(c4662m, j8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: O0 */
    public final C4662M mo5676O0() {
        AbstractC4706p0 mo5733r0 = mo5733r0();
        if (mo5733r0.m7797p()) {
            return null;
        }
        return mo5733r0.mo40m(mo5699a0(), this.f47351m, 0L).f18428c;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: P */
    public final long mo5677P() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18081P();
        }
        return -9223372036854775807L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: P0 */
    public final C4662M mo5678P0(int i8) {
        return mo5733r0().mo40m(i8, this.f47351m, 0L).f18428c;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: Q */
    public final int mo5679Q() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18083Q();
        }
        return -1;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: Q0 */
    public final boolean mo5680Q0(int i8) {
        return mo6092B().m7755a(i8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: R */
    public final C5215c mo5681R() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() ? interfaceC11119v.mo18085R() : C5215c.f21020d;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: R0 */
    public final boolean mo5682R0() {
        m18390a1();
        AbstractC4706p0 mo5733r0 = mo5733r0();
        return !mo5733r0.m7797p() && mo5733r0.mo40m(mo5699a0(), this.f47351m, 0L).f18434i;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: S */
    public final void mo5683S(TextureView textureView) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18087S(textureView);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring clearVideoTextureView().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: S0 */
    public final Looper mo5684S0() {
        return this.f47355q.getLooper();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: T */
    public final C4657H0 mo5685T() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() ? interfaceC11119v.mo18089T() : C4657H0.f18078d;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: T0 */
    public final boolean mo5686T0() {
        return false;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: U */
    public final void mo5687U() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18091U();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: U0 */
    public final int mo5688U0() {
        return mo5733r0().mo42o();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: V */
    public final float mo5689V() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18093V();
        }
        return 1.0f;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: V0 */
    public final boolean mo5690V0() {
        m18390a1();
        AbstractC4706p0 mo5733r0 = mo5733r0();
        return !mo5733r0.m7797p() && mo5733r0.mo40m(mo5699a0(), this.f47351m, 0L).m7790a();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: W */
    public final void mo5691W() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18095W();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    /* renamed from: W0 */
    public final void m18386W0() {
        AbstractC3489c.m6426F(Looper.myLooper() == this.f47355q.getLooper());
        AbstractC3489c.m6426F(!this.f47357s);
        this.f47357s = true;
        C11125x c11125x = this.f47358t;
        c11125x.f47371v = true;
        C11122w c11122w = c11125x.f47370u;
        if (c11122w != null) {
            c11125x.m16290n(c11122w);
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: X */
    public final C4681d mo5693X() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return !interfaceC11119v.mo18156v() ? C4681d.f18301h : interfaceC11119v.mo18097X();
    }

    /* renamed from: X0 */
    public final void m18387X0() {
        m18390a1();
        if (this.f47352n) {
            return;
        }
        AbstractC5622e.m9360g("MediaController", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.1] [" + AbstractC5617G.f22445a + "] [" + AbstractC4663N.m7717b() + "]");
        this.f47352n = true;
        Handler handler = this.f47355q;
        handler.removeCallbacksAndMessages(null);
        try {
            this.f47353o.mo18101a();
        } catch (Exception e3) {
            AbstractC5622e.m9356c("MediaController", "Exception while releasing impl", e3);
        }
        if (this.f47357s) {
            AbstractC3489c.m6426F(Looper.myLooper() == handler.getLooper());
            this.f47354p.mo16767a();
        } else {
            this.f47357s = true;
            C11125x c11125x = this.f47358t;
            c11125x.getClass();
            c11125x.m16291o(new SecurityException("Session rejected the connection request."));
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: Y */
    public final void mo5695Y(C4681d c4681d, boolean z8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18098Y(c4681d, z8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setAudioAttributes().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: Z */
    public final int mo5697Z() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18099Z();
        }
        return -1;
    }

    /* renamed from: Z0 */
    public final void m18388Z0(Runnable runnable) {
        AbstractC5617G.m9285b0(this.f47355q, runnable);
    }

    /* renamed from: a */
    public final boolean m18389a() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() && interfaceC11119v.mo18086R0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: a0 */
    public final int mo5699a0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18102a0();
        }
        return -1;
    }

    /* renamed from: a1 */
    public final void m18390a1() {
        AbstractC3489c.m6425E("MediaController method is called from a wrong thread. See javadoc of MediaController for details.", Looper.myLooper() == this.f47355q.getLooper());
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: b */
    public final int mo5700b() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18104b();
        }
        return 1;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: b0 */
    public final void mo5701b0(int i8, boolean z8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18105b0(i8, z8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: c */
    public final void mo5702c() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18107c();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring prepare().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: c0 */
    public final C4695k mo5703c0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return !interfaceC11119v.mo18156v() ? C4695k.f18371e : interfaceC11119v.mo18108c0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: d */
    public final int mo5704d() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18109d();
        }
        return 0;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: d0 */
    public final void mo5705d0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18110d0();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: e */
    public final void mo5706e(float f8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18112e(f8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: e0 */
    public final void mo5707e0(int i8, int i9) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18113e0(i8, i9);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: f */
    public final boolean mo5708f() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() && interfaceC11119v.mo18115f();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: f0 */
    public final void mo5709f0(boolean z8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18116f0(z8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: g */
    public final void mo5710g(C4673Y c4673y) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18118g(c4673y);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: g0 */
    public final void mo5711g0(int i8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18119g0(i8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: h */
    public final void mo5712h() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18121h();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring play().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: h0 */
    public final int mo5713h0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18122h0();
        }
        return -1;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: i */
    public final void mo5714i(int i8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18123i(i8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: i0 */
    public final void mo5715i0(SurfaceView surfaceView) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18124i0(surfaceView);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setVideoSurfaceView().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: j */
    public final void mo5716j() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18125j();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring pause().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: j0 */
    public final void mo5717j0(SurfaceView surfaceView) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18126j0(surfaceView);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring clearVideoSurfaceView().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: k */
    public final C4673Y mo5718k() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() ? interfaceC11119v.mo18127k() : C4673Y.f18255d;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: k0 */
    public final void mo5719k0(int i8, int i9) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18128k0(i8, i9);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring moveMediaItem().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: l */
    public final void mo5720l(long j8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18129l(j8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: l0 */
    public final void mo5721l0(int i8, int i9, int i10) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18130l0(i8, i9, i10);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring moveMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: m */
    public final void mo5722m(List list, int i8, long j8) {
        m18390a1();
        AbstractC3489c.m6424D(list, "mediaItems must not be null");
        for (int i9 = 0; i9 < list.size(); i9++) {
            AbstractC3489c.m6488y("items must not contain null, index=" + i9, list.get(i9) != null);
        }
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18132m(list, i8, j8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: m0 */
    public final int mo5723m0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18133m0();
        }
        return 0;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: n */
    public final C4672X mo5724n() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18135n();
        }
        return null;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: n0 */
    public final void mo5725n0(int i8, int i9, List list) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18136n0(i8, i9, list);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring replaceMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: o */
    public final int mo5726o() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18138o();
        }
        return 0;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: o0 */
    public final void mo5727o0(List list) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18139o0(list);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: p */
    public final void mo5728p(boolean z8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18141p(z8);
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: p0 */
    public final void mo5729p0(C4718v0 c4718v0) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (!interfaceC11119v.mo18156v()) {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        interfaceC11119v.mo18142p0(c4718v0);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: q */
    public final void mo5730q(Surface surface) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18143q(surface);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setVideoSurface().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: q0 */
    public final long mo5731q0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18144q0();
        }
        return -9223372036854775807L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: r */
    public final boolean mo5732r() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() && interfaceC11119v.mo18146r();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: r0 */
    public final AbstractC4706p0 mo5733r0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() ? interfaceC11119v.mo18147r0() : AbstractC4706p0.f18442a;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: s */
    public final void mo5734s(int i8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18149s(i8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: s0 */
    public final boolean mo5735s0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18150s0();
        }
        return false;
    }

    @Override // p172U1.InterfaceC4684e0
    public final void stop() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.stop();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring stop().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: t */
    public final long mo5736t() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18151t();
        }
        return 0L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: t0 */
    public final void mo5737t0(C4665P c4665p) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18152t0(c4665p);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: u */
    public final void mo5738u(InterfaceC4680c0 interfaceC4680c0) {
        m18390a1();
        AbstractC3489c.m6424D(interfaceC4680c0, "listener must not be null");
        this.f47353o.mo18153u(interfaceC4680c0);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: u0 */
    public final void mo5739u0(int i8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18154u0(i8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring removeMediaItem().");
        }
    }

    /* renamed from: v */
    public final boolean m18391v() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() && interfaceC11119v.mo18088S0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: v0 */
    public final void mo5741v0(C4662M c4662m) {
        m18390a1();
        AbstractC3489c.m6424D(c4662m, "mediaItems must not be null");
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18157v0(c4662m);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: w */
    public final long mo5742w() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18159w();
        }
        return -9223372036854775807L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: w0 */
    public final void mo5743w0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18160w0();
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: x */
    public final long mo5744x() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18162x();
        }
        return 0L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: x0 */
    public final boolean mo5745x0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return interfaceC11119v.mo18156v() && interfaceC11119v.mo18163x0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: y */
    public final long mo5746y() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18165y();
        }
        return 0L;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: y0 */
    public final C4718v0 mo5747y0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        return !interfaceC11119v.mo18156v() ? C4718v0.f18622F : interfaceC11119v.mo18166y0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: z */
    public final void mo5748z(int i8, long j8) {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            interfaceC11119v.mo18168z(i8, j8);
        } else {
            AbstractC5622e.m9364k("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: z0 */
    public final long mo5749z0() {
        m18390a1();
        InterfaceC11119v interfaceC11119v = this.f47353o;
        if (interfaceC11119v.mo18156v()) {
            return interfaceC11119v.mo18169z0();
        }
        return 0L;
    }
}
