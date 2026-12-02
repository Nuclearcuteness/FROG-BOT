package p396t3;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.C10375b;
import p003A2.C0044M;
import p003A2.C0087p;
import p011B2.C0320d;
import p038E3.C0753N;
import p055G2.ExecutorC1233r;
import p112N.C3139m;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4658I;
import p172U1.C4662M;
import p172U1.C4664O;
import p172U1.C4665P;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4681d;
import p172U1.C4682d0;
import p172U1.C4695k;
import p172U1.C4704o0;
import p172U1.C4718v0;
import p172U1.C4722x0;
import p172U1.InterfaceC4680c0;
import p190W1.C5215c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5612B;
import p199X1.C5637t;
import p199X1.InterfaceC5634q;
import p270f2.RunnableC7125f0;
import p279g2.RunnableC7427b0;
import p288h2.C7541b;
import p288h2.C7544e;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8323W;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p317k2.C8991t;
import p339m6.C10173M;
import p339m6.InterfaceFutureC10167G;
import p384s.C10825e;
import p403u3.C11256B;
import p403u3.C11258D;
import p403u3.C11263I;
import p403u3.C11269O;
import p403u3.C11271Q;
import p403u3.C11279Z;
import p403u3.C11280a;
import p403u3.C11281a0;
import p403u3.C11291j;
import p403u3.C11295n;
import p403u3.InterfaceC11289h;

/* renamed from: t3.b0 */
/* loaded from: classes3.dex */
public final class C11060b0 implements InterfaceC11119v {

    /* renamed from: a */
    public final Context f47030a;

    /* renamed from: b */
    public final C11122w f47031b;

    /* renamed from: c */
    public final C11130y1 f47032c;

    /* renamed from: d */
    public final C5637t f47033d;

    /* renamed from: e */
    public final C11057a0 f47034e;

    /* renamed from: f */
    public final C8991t f47035f;

    /* renamed from: g */
    public final Bundle f47036g;

    /* renamed from: i */
    public C7541b f47038i;

    /* renamed from: j */
    public C11295n f47039j;

    /* renamed from: k */
    public boolean f47040k;

    /* renamed from: l */
    public boolean f47041l;

    /* renamed from: o */
    public boolean f47044o;

    /* renamed from: m */
    public C0753N f47042m = new C0753N();

    /* renamed from: n */
    public C0753N f47043n = new C0753N();

    /* renamed from: p */
    public C3540c f47045p = new C3540c(5);

    /* renamed from: h */
    public final long f47037h = 100;

    /* renamed from: q */
    public long f47046q = -9223372036854775807L;

    /* renamed from: r */
    public long f47047r = -9223372036854775807L;

    public C11060b0(Context context, C11122w c11122w, C11130y1 c11130y1, Bundle bundle, Looper looper, C8991t c8991t) {
        this.f47033d = new C5637t(looper, C5612B.f22435a, new C11050X(this));
        this.f47030a = context;
        this.f47031b = c11122w;
        this.f47034e = new C11057a0(this, looper);
        this.f47032c = c11130y1;
        this.f47036g = bundle;
        this.f47035f = c8991t;
        C8354n0 c8354n0 = C8354n0.f35980q;
    }

    /* renamed from: V0 */
    public static List m18193V0(List list) {
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: W0 */
    public static C11281a0 m18194W0(C11281a0 c11281a0) {
        if (c11281a0 == null) {
            return null;
        }
        if (c11281a0.f47954p > 0.0f) {
            return c11281a0;
        }
        AbstractC5622e.m9364k("MCImplLegacy", "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        AbstractCollection abstractCollection = c11281a0.f47959u;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new C11281a0(c11281a0.f47951m, c11281a0.f47952n, c11281a0.f47953o, 1.0f, c11281a0.f47955q, c11281a0.f47956r, c11281a0.f47957s, c11281a0.f47958t, arrayList, c11281a0.f47960v, c11281a0.f47961w);
    }

    /* renamed from: X0 */
    public static C4682d0 m18195X0(int i8, C4662M c4662m, long j8, boolean z8) {
        return new C4682d0(null, i8, c4662m, null, i8, j8, j8, z8 ? 0 : -1, z8 ? 0 : -1);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: A */
    public final void mo18051A(int i8, List list) {
        AbstractC3489c.m6489z(i8 >= 0);
        if (list.isEmpty()) {
            return;
        }
        C11106q1 c11106q1 = (C11106q1) ((C11094m1) this.f47045p.f12843m).f47214j;
        if (c11106q1.m7797p()) {
            mo18132m(list, 0, -9223372036854775807L);
            return;
        }
        int min = Math.min(i8, mo18147r0().mo42o());
        C11106q1 m18338q = c11106q1.m18338q(min, list);
        int mo18102a0 = mo18102a0();
        int size = list.size();
        if (mo18102a0 >= min) {
            mo18102a0 += size;
        }
        C11094m1 m18312m = ((C11094m1) this.f47045p.f12843m).m18312m(m18338q, mo18102a0);
        C3540c c3540c = this.f47045p;
        m18203e1(new C3540c(m18312m, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        if (m18199a1()) {
            m18196U0(min, list);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: A0 */
    public final void mo18052A0(int i8, int i9) {
        AbstractC3489c.m6489z(i8 >= 0 && i9 >= i8);
        int mo42o = mo18147r0().mo42o();
        int min = Math.min(i9, mo42o);
        if (i8 >= mo42o || i8 == min) {
            return;
        }
        C11106q1 c11106q1 = (C11106q1) ((C11094m1) this.f47045p.f12843m).f47214j;
        c11106q1.getClass();
        C8315N c8315n = new C8315N(4);
        AbstractC8318Q abstractC8318Q = c11106q1.f47274e;
        c8315n.m13908e(abstractC8318Q.subList(0, i8));
        c8315n.m13908e(abstractC8318Q.subList(min, abstractC8318Q.size()));
        C11106q1 c11106q12 = new C11106q1(c8315n.m13918i(), c11106q1.f47275f);
        int mo18102a0 = mo18102a0();
        int i10 = min - i8;
        if (mo18102a0 >= i8) {
            mo18102a0 = mo18102a0 < min ? -1 : mo18102a0 - i10;
        }
        if (mo18102a0 == -1) {
            mo18102a0 = AbstractC5617G.m9298i(i8, 0, c11106q12.mo42o() - 1);
            AbstractC5622e.m9364k("MCImplLegacy", "Currently playing item is removed. Assumes item at " + mo18102a0 + " is the new current item");
        }
        C11094m1 m18312m = ((C11094m1) this.f47045p.f12843m).m18312m(c11106q12, mo18102a0);
        C3540c c3540c = this.f47045p;
        m18203e1(new C3540c(m18312m, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        if (m18199a1()) {
            while (i8 < min && i8 < this.f47042m.f2628a.size()) {
                this.f47038i.m13066s(((C11269O) this.f47042m.f2628a.get(i8)).f47917m);
                i8++;
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: B */
    public final C4676a0 mo18053B() {
        return (C4676a0) this.f47045p.f12845o;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: B0 */
    public final void mo18054B0(int i8) {
        mo18113e0(i8, 1);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: C */
    public final long mo18055C() {
        return ((C11094m1) this.f47045p.f12843m).f47207c.f47345e;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: C0 */
    public final void mo18056C0() {
        ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).skipToNext();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: D */
    public final boolean mo18057D() {
        return ((C11094m1) this.f47045p.f12843m).f47224t;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: D0 */
    public final void mo18058D0() {
        ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).fastForward();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: E */
    public final void mo18059E() {
        mo18052A0(0, Integer.MAX_VALUE);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: E0 */
    public final void mo18060E0(InterfaceC4680c0 interfaceC4680c0) {
        this.f47033d.m9382a(interfaceC4680c0);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: F */
    public final void mo18061F(boolean z8) {
        if (z8 != mo18163x0()) {
            C11094m1 m18310k = ((C11094m1) this.f47045p.f12843m).m18310k(z8);
            C3540c c3540c = this.f47045p;
            m18203e1(new C3540c(m18310k, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        }
        C10375b m13061m = this.f47038i.m13061m();
        AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", z8 ? 1 : 0);
        m13061m.m16627Y("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: F0 */
    public final void mo18062F0(TextureView textureView) {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support setting TextureView");
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: G */
    public final void mo18063G() {
        ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).skipToNext();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: G0 */
    public final void mo18064G0() {
        ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).rewind();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: H */
    public final void mo18065H(int i8) {
        int mo18138o = mo18138o() - 1;
        if (mo18138o >= mo18108c0().f18377b) {
            C11094m1 m18302c = ((C11094m1) this.f47045p.f12843m).m18302c(mo18138o, mo18150s0());
            C3540c c3540c = this.f47045p;
            m18203e1(new C3540c(m18302c, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        }
        ((C11256B) this.f47038i.f31039m).f47879a.adjustVolume(-1, i8);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: H0 */
    public final void mo18066H0(float f8) {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support setting player volume");
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: I */
    public final C4722x0 mo18067I() {
        return C4722x0.f18706b;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: I0 */
    public final C4665P mo18068I0() {
        C4662M m18317s = ((C11094m1) this.f47045p.f12843m).m18317s();
        return m18317s == null ? C4665P.f18163K : m18317s.f18123d;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: J */
    public final int mo18069J() {
        return ((C11094m1) this.f47045p.f12843m).f47207c.f47346f;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: J0 */
    public final void mo18070J0(List list) {
        mo18132m(list, 0, -9223372036854775807L);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: K */
    public final void mo18071K(int i8, C4662M c4662m) {
        mo18136n0(i8, i8 + 1, AbstractC8318Q.m13924t(c4662m));
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: K0 */
    public final void mo18072K0() {
        ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).skipToPrevious();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: L */
    public final long mo18073L() {
        return ((C11094m1) this.f47045p.f12843m).f47202C;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: L0 */
    public final long mo18074L0() {
        long m18293h = AbstractC11085j1.m18293h((C11094m1) this.f47045p.f12843m, this.f47046q, this.f47047r, this.f47031b.f47356r);
        this.f47046q = m18293h;
        return m18293h;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: M */
    public final C4665P mo18075M() {
        return ((C11094m1) this.f47045p.f12843m).f47217m;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: M0 */
    public final long mo18076M0() {
        return ((C11094m1) this.f47045p.f12843m).f47200A;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: N */
    public final boolean mo18077N() {
        return ((C11094m1) this.f47045p.f12843m).f47226v;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: N0 */
    public final InterfaceFutureC10167G mo18078N0(C11112s1 c11112s1) {
        Bundle bundle = Bundle.EMPTY;
        C11115t1 c11115t1 = (C11115t1) this.f47045p.f12844n;
        c11115t1.getClass();
        boolean contains = c11115t1.f47316a.contains(c11112s1);
        String str = c11112s1.f47303b;
        if (contains) {
            this.f47038i.m13061m().m16627Y(str, bundle);
            return AbstractC6577C.m11693F(new C11124w1(0));
        }
        C10173M c10173m = new C10173M();
        ResultReceiverC11054Z resultReceiverC11054Z = new ResultReceiverC11054Z(this.f47031b.f47355q, c10173m);
        C7541b c7541b = this.f47038i;
        c7541b.getClass();
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command must neither be null nor empty");
        }
        ((C11256B) c7541b.f31039m).f47879a.sendCommand(str, bundle, resultReceiverC11054Z);
        return c10173m;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: O */
    public final void mo18079O(C4662M c4662m, long j8) {
        mo18132m(AbstractC8318Q.m13924t(c4662m), 0, j8);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: O0 */
    public final C11115t1 mo18080O0() {
        return (C11115t1) this.f47045p.f12844n;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: P */
    public final long mo18081P() {
        return mo18144q0();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: P0 */
    public final Bundle mo18082P0() {
        return this.f47036g;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: Q */
    public final int mo18083Q() {
        return mo18102a0();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: Q0 */
    public final AbstractC8318Q mo18084Q0() {
        return (AbstractC8318Q) this.f47045p.f12846p;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: R */
    public final C5215c mo18085R() {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support getting Cue");
        return C5215c.f21020d;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: R0 */
    public final boolean mo18086R0() {
        return this.f47041l;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: S */
    public final void mo18087S(TextureView textureView) {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support clearing TextureView");
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: S0 */
    public final boolean mo18088S0() {
        return this.f47041l;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: T */
    public final C4657H0 mo18089T() {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support getting VideoSize");
        return C4657H0.f18078d;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: T0 */
    public final void mo18090T0() {
        C11130y1 c11130y1 = this.f47032c;
        int type = c11130y1.f47383a.getType();
        C11122w c11122w = this.f47031b;
        if (type != 0) {
            c11122w.m18388Z0(new RunnableC11052Y(this, 0));
            return;
        }
        Object mo17985d = c11130y1.f47383a.mo17985d();
        AbstractC3489c.m6427G(mo17985d);
        c11122w.m18388Z0(new RunnableC7125f0(this, 21, (C11271Q) mo17985d));
        c11122w.f47355q.postDelayed(new RunnableC11052Y(this, 1), 500L);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: U */
    public final void mo18091U() {
        ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).skipToPrevious();
    }

    /* renamed from: U0 */
    public final void m18196U0(int i8, List list) {
        ArrayList arrayList = new ArrayList();
        RunnableC7427b0 runnableC7427b0 = new RunnableC7427b0(this, new AtomicInteger(0), list, arrayList, i8, 1);
        for (int i9 = 0; i9 < list.size(); i9++) {
            byte[] bArr = ((C4662M) list.get(i9)).f18123d.f18219k;
            if (bArr == null) {
                arrayList.add(null);
                runnableC7427b0.run();
            } else {
                InterfaceFutureC10167G mo1248r = this.f47035f.mo1248r(bArr);
                arrayList.add(mo1248r);
                Handler handler = this.f47031b.f47355q;
                Objects.requireNonNull(handler);
                mo1248r.mo11832c(runnableC7427b0, new ExecutorC1233r(1, handler));
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: V */
    public final float mo18093V() {
        return 1.0f;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: W */
    public final void mo18095W() {
        m18201c1(mo18102a0(), 0L);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: X */
    public final C4681d mo18097X() {
        return ((C11094m1) this.f47045p.f12843m).f47219o;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: Y */
    public final void mo18098Y(C4681d c4681d, boolean z8) {
        AbstractC5622e.m9364k("MCImplLegacy", "Legacy session doesn't support setting audio attributes remotely");
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x065f, code lost:
    
        if (r15 != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0661, code lost:
    
        r15 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0663, code lost:
    
        if (r15 != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x02c8, code lost:
    
        if (r15 != false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x02d0, code lost:
    
        if (p396t3.AbstractC11107r.m18364x(r13, 512) == false) goto L147;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x077c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0785 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x07c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x062a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02c8  */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.util.AbstractCollection, java.util.List] */
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18197Y0(boolean z8, C0753N c0753n) {
        MediaController.PlaybackInfo playbackInfo;
        boolean z9;
        long j8;
        boolean z10;
        C11122w c11122w;
        boolean z11;
        C11106q1 c11106q1;
        String str;
        long j9;
        int i8;
        C4665P c4665p;
        int i9;
        int i10;
        C4665P c4665p2;
        C11263I c11263i;
        String str2;
        boolean z12;
        long j10;
        C4665P c4665p3;
        int i11;
        boolean z13;
        AbstractC8318Q m18190f;
        int i12;
        int i13;
        C11115t1 c11115t1;
        int i14;
        C11118u1 c11118u1;
        C4672X c4672x;
        AbstractC8318Q abstractC8318Q;
        long j11;
        C11263I c11263i2;
        C11258D c11258d;
        C4681d c4681d;
        boolean z14;
        int i15;
        C4695k m5531c;
        boolean m7797p;
        C11103p1 c11103p1;
        int i16;
        AbstractC8318Q abstractC8318Q2;
        boolean z15;
        Integer num;
        Integer num2;
        Integer num3;
        if (this.f47040k || !this.f47041l) {
            return;
        }
        C0753N c0753n2 = this.f47042m;
        C3540c c3540c = this.f47045p;
        String packageName = ((C11256B) this.f47038i.f31039m).f47879a.getPackageName();
        long flags = ((C11256B) this.f47038i.f31039m).f47879a.getFlags();
        boolean z16 = ((C11256B) this.f47038i.f31039m).f47883e.m18492a() != null;
        int ratingType = ((C11256B) this.f47038i.f31039m).f47879a.getRatingType();
        C11122w c11122w2 = this.f47031b;
        long j12 = c11122w2.f47356r;
        String volumeControlId = (Build.VERSION.SDK_INT >= 30 && (playbackInfo = ((C11256B) this.f47038i.f31039m).f47879a.getPlaybackInfo()) != null) ? playbackInfo.getVolumeControlId() : null;
        boolean z17 = this.f47044o;
        List list = c0753n2.f2628a;
        List list2 = c0753n.f2628a;
        boolean z18 = list != list2;
        if (z18) {
            C11106q1 c11106q12 = C11106q1.f47272g;
            z9 = z17;
            AbstractC8367u.m13979g(4, "initialCapacity");
            j8 = flags;
            Object[] objArr = new Object[4];
            z10 = z16;
            int i17 = 0;
            int i18 = 0;
            while (i17 < list2.size()) {
                C11269O c11269o = (C11269O) list2.get(i17);
                AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
                int i19 = i17;
                C11122w c11122w3 = c11122w2;
                boolean z19 = z18;
                C11103p1 c11103p12 = new C11103p1(AbstractC11107r.m18349i(c11269o.f47917m), c11269o.f47918n, -9223372036854775807L);
                int i20 = i18 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i20);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i18] = c11103p12;
                z18 = z19;
                i17 = i19 + 1;
                i18 = i20;
                c11122w2 = c11122w3;
            }
            c11122w = c11122w2;
            z11 = z18;
            c11106q1 = new C11106q1(AbstractC8318Q.m13920n(i18, objArr), null);
        } else {
            z9 = z17;
            j8 = flags;
            z10 = z16;
            c11122w = c11122w2;
            z11 = z18;
            C11106q1 c11106q13 = (C11106q1) ((C11094m1) c3540c.f12843m).f47214j;
            c11106q1 = new C11106q1(c11106q13.f47274e, c11106q13.f47275f);
        }
        C11263I c11263i3 = (C11263I) c0753n2.f2633f;
        C11263I c11263i4 = (C11263I) c0753n.f2633f;
        boolean z20 = c11263i3 != c11263i4 || z8;
        C11281a0 c11281a0 = (C11281a0) c0753n2.f2632e;
        boolean z21 = z20;
        long j13 = c11281a0 == null ? -1L : c11281a0.f47960v;
        boolean z22 = z11;
        C11281a0 c11281a02 = (C11281a0) c0753n.f2632e;
        long j14 = j13;
        long j15 = c11281a02 == null ? -1L : c11281a02.f47960v;
        boolean z23 = j14 != j15 || z8;
        long m18344d = AbstractC11107r.m18344d(c11263i4);
        if (z21 || z23 || z22) {
            long j16 = j15;
            List list3 = c0753n.f2628a;
            if (list3 == null || j16 == -1) {
                str = volumeControlId;
            } else {
                str = volumeControlId;
                i8 = 0;
                while (i8 < list3.size()) {
                    j9 = j12;
                    if (((C11269O) list3.get(i8)).f47918n == j16) {
                        break;
                    }
                    i8++;
                    j12 = j9;
                }
            }
            j9 = j12;
            i8 = -1;
            boolean z24 = c11263i4 != null;
            C4665P m18351k = (z24 && z21) ? AbstractC11107r.m18351k(c11263i4, ratingType) : (z24 || !z23) ? ((C11094m1) c3540c.f12843m).f47230z : i8 == -1 ? C4665P.f18163K : AbstractC11107r.m18350j(((C11269O) list3.get(i8)).f47917m, ratingType);
            AbstractC8318Q abstractC8318Q3 = c11106q1.f47274e;
            int i21 = -1;
            if (i8 == -1) {
                if (!z21) {
                    i21 = -1;
                } else if (z24) {
                    AbstractC5622e.m9364k("MCImplLegacy", "Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                    CharSequence charSequence = c11263i4.f47900m.getCharSequence("android.media.metadata.MEDIA_ID");
                    c11106q1 = new C11106q1(abstractC8318Q3, new C11103p1(AbstractC11107r.m18348h(charSequence != null ? charSequence.toString() : null, c11263i4, ratingType), -1L, m18344d));
                    i9 = c11106q1.mo42o() - 1;
                    c4665p = m18351k;
                    i10 = i9;
                    c4665p2 = c4665p;
                } else {
                    c11106q1 = new C11106q1(abstractC8318Q3, null);
                    c4665p = m18351k;
                    i9 = 0;
                    i10 = i9;
                    c4665p2 = c4665p;
                }
            }
            if (i8 != i21) {
                c11106q1 = new C11106q1(abstractC8318Q3, null);
                if (z24) {
                    C4662M c4662m = i8 >= c11106q1.mo42o() ? null : c11106q1.m18340s(i8).f47269a;
                    c4662m.getClass();
                    C4662M m18348h = AbstractC11107r.m18348h(c4662m.f18120a, c11263i4, ratingType);
                    AbstractC8318Q abstractC8318Q4 = c11106q1.f47274e;
                    int size = abstractC8318Q4.size();
                    C11103p1 c11103p13 = c11106q1.f47275f;
                    AbstractC3489c.m6489z(i8 < size || (i8 == abstractC8318Q4.size() && c11103p13 != null));
                    if (i8 == abstractC8318Q4.size()) {
                        c11106q1 = new C11106q1(abstractC8318Q4, new C11103p1(m18348h, -1L, m18344d));
                    } else {
                        i9 = i8;
                        long j17 = ((C11103p1) abstractC8318Q4.get(i8)).f47270b;
                        c4665p = m18351k;
                        C8315N c8315n = new C8315N(4);
                        c8315n.m13908e(abstractC8318Q4.subList(0, i9));
                        c8315n.m13904a(new C11103p1(m18348h, j17, m18344d));
                        c8315n.m13908e(abstractC8318Q4.subList(i9 + 1, abstractC8318Q4.size()));
                        c11106q1 = new C11106q1(c8315n.m13918i(), c11103p13);
                        i10 = i9;
                        c4665p2 = c4665p;
                    }
                }
                c4665p = m18351k;
                i9 = i8;
                i10 = i9;
                c4665p2 = c4665p;
            }
            c4665p = m18351k;
            i9 = 0;
            i10 = i9;
            c4665p2 = c4665p;
        } else {
            C11094m1 c11094m1 = (C11094m1) c3540c.f12843m;
            i10 = c11094m1.f47207c.f47341a.f18323b;
            str = volumeControlId;
            j9 = j12;
            c4665p2 = c11094m1.f47230z;
        }
        C11258D c11258d2 = (C11258D) c0753n.f2631d;
        int i22 = c11258d2 != null ? c11258d2.f47886c : 0;
        C0320d c0320d = new C0320d(5);
        int i23 = i10;
        long j18 = c11281a02 == null ? 0L : c11281a02.f47955q;
        if (c11281a02 != null) {
            switch (c11281a02.f47951m) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    c11263i = c11263i4;
                    str2 = "MCImplLegacy";
                    z12 = true;
                    break;
            }
            if (AbstractC11107r.m18364x(j18, 4L) || z12) {
                j10 = 4;
                if (AbstractC11107r.m18364x(j18, 2L)) {
                }
            } else {
                j10 = 4;
            }
            c0320d.m812a(1);
            if (AbstractC11107r.m18364x(j18, 16384L)) {
                c0320d.m812a(2);
            }
            if ((AbstractC11107r.m18364x(j18, 32768L) && AbstractC11107r.m18364x(j18, 1024L)) || ((AbstractC11107r.m18364x(j18, 65536L) && AbstractC11107r.m18364x(j18, 2048L)) || (AbstractC11107r.m18364x(j18, 131072L) && AbstractC11107r.m18364x(j18, 8192L)))) {
                c0320d.m814c(31, 2);
            }
            if (AbstractC11107r.m18364x(j18, 8L)) {
                c0320d.m812a(11);
            }
            if (AbstractC11107r.m18364x(j18, 64L)) {
                c0320d.m812a(12);
            }
            if (AbstractC11107r.m18364x(j18, 256L)) {
                c0320d.m814c(5, 4);
            }
            if (AbstractC11107r.m18364x(j18, 32L)) {
                c0320d.m814c(9, 8);
            }
            if (AbstractC11107r.m18364x(j18, 16L)) {
                c0320d.m814c(7, 6);
            }
            if (AbstractC11107r.m18364x(j18, 4194304L)) {
                c0320d.m812a(13);
            }
            if (AbstractC11107r.m18364x(j18, 1L)) {
                c0320d.m812a(3);
            }
            if (i22 == 1) {
                c0320d.m814c(26, 34);
            } else if (i22 == 2) {
                c0320d.m814c(26, 34, 25, 33);
            }
            c0320d.m814c(23, 17, 18, 16, 21, 32);
            if ((j8 & j10) != 0) {
                c0320d.m812a(20);
                if (AbstractC11107r.m18364x(j18, 4096L)) {
                    c0320d.m812a(10);
                }
            }
            if (z10) {
                if (AbstractC11107r.m18364x(j18, 262144L)) {
                    c0320d.m812a(15);
                }
                if (AbstractC11107r.m18364x(j18, 2097152L)) {
                    c0320d.m812a(14);
                }
            }
            C4676a0 c4676a0 = new C4676a0(c0320d.m815d());
            CharSequence charSequence2 = (CharSequence) c0753n2.f2634g;
            CharSequence charSequence3 = (CharSequence) c0753n.f2634g;
            if (charSequence2 == charSequence3) {
                c4665p3 = ((C11094m1) c3540c.f12843m).f47217m;
            } else if (charSequence3 == null) {
                c4665p3 = C4665P.f18163K;
            } else {
                C4664O c4664o = new C4664O();
                c4664o.f18137a = charSequence3;
                c4665p3 = new C4665P(c4664o);
            }
            C4665P c4665p4 = c4665p3;
            int m18357q = AbstractC11107r.m18357q(c0753n.f2629b);
            boolean m18359s = AbstractC11107r.m18359s(c0753n.f2630c);
            if (c11281a0 != c11281a02 || z9) {
                HashSet hashSet = new HashSet();
                C8354n0 c8354n0 = C11112s1.f47297d;
                for (int i24 = 0; i24 < c8354n0.size(); i24++) {
                    hashSet.add(new C11112s1(((Integer) c8354n0.get(i24)).intValue()));
                }
                if (!z10) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            C11112s1 c11112s1 = (C11112s1) it.next();
                            if (c11112s1.f47302a == 40010) {
                                hashSet.remove(c11112s1);
                            }
                        }
                    }
                }
                if (c11281a02 != null) {
                    for (C11279Z c11279z : c11281a02.f47959u) {
                        String str3 = c11279z.f47944m;
                        Bundle bundle = c11279z.f47947p;
                        if (bundle == null) {
                            bundle = Bundle.EMPTY;
                        }
                        hashSet.add(new C11112s1(str3, bundle));
                    }
                }
                C11115t1 c11115t12 = new C11115t1(hashSet);
                if (c11281a02 == null) {
                    C8316O c8316o = AbstractC8318Q.f35904n;
                    i11 = m18357q;
                    m18190f = C8354n0.f35980q;
                    z13 = m18359s;
                } else {
                    ?? r9 = c11281a02.f47959u;
                    AbstractC8367u.m13979g(4, "initialCapacity");
                    Object[] objArr2 = new Object[4];
                    int i25 = 0;
                    for (C11279Z c11279z2 : r9) {
                        String str4 = c11279z2.f47944m;
                        Bundle bundle2 = c11279z2.f47947p;
                        if (bundle2 != null) {
                            i12 = m18357q;
                            i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                        } else {
                            i12 = m18357q;
                            i13 = 0;
                        }
                        boolean z25 = m18359s;
                        C11056a c11056a = new C11056a(i13, c11279z2.f47946o);
                        C11112s1 c11112s12 = new C11112s1(str4, bundle2 == null ? Bundle.EMPTY : bundle2);
                        AbstractC3489c.m6488y("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", c11056a.f46994c == -1);
                        c11056a.f46993b = c11112s12;
                        c11056a.f46997f = c11279z2.f47945n;
                        c11056a.f46999h = true;
                        String string = bundle2 != null ? bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT") : null;
                        if (string != null) {
                            Uri parse = Uri.parse(string);
                            String scheme = parse.getScheme();
                            if (Objects.equals(scheme, "content") || Objects.equals(scheme, "android.resource")) {
                                c11056a.m18173c(parse);
                            }
                        }
                        C11059b m18171a = c11056a.m18171a();
                        int i26 = i25 + 1;
                        int m13903g2 = AbstractC8312K.m13903g(objArr2.length, i26);
                        if (m13903g2 > objArr2.length) {
                            objArr2 = Arrays.copyOf(objArr2, m13903g2);
                        }
                        objArr2[i25] = m18171a;
                        i25 = i26;
                        m18357q = i12;
                        m18359s = z25;
                    }
                    i11 = m18357q;
                    z13 = m18359s;
                    m18190f = C11059b.m18190f(AbstractC8318Q.m13920n(i25, objArr2), c4676a0, (Bundle) c0753n.f2635h);
                }
                c11115t1 = c11115t12;
            } else {
                c11115t1 = (C11115t1) c3540c.f12844n;
                m18190f = (AbstractC8318Q) c3540c.f12846p;
                i11 = m18357q;
                z13 = m18359s;
            }
            Context context = this.f47030a;
            C4672X m18353m = AbstractC11107r.m18353m(c11281a02, context);
            if (c11281a02 == null || c11281a02.f47951m == 7 || (i14 = c11281a02.f47956r) == 0) {
                c4672x = m18353m;
                abstractC8318Q = m18190f;
                j11 = j9;
                c11263i2 = c11263i;
                c11118u1 = null;
            } else {
                int m18358r = AbstractC11107r.m18358r(i14);
                CharSequence charSequence4 = c11281a02.f47957s;
                String charSequence5 = charSequence4 != null ? charSequence4.toString() : AbstractC11107r.m18363w(context, m18358r);
                Bundle bundle3 = c11281a02.f47961w;
                if (bundle3 == null) {
                    bundle3 = Bundle.EMPTY;
                }
                c11118u1 = new C11118u1(charSequence5, m18358r, bundle3);
                c4672x = m18353m;
                abstractC8318Q = m18190f;
                j11 = j9;
                c11263i2 = c11263i;
            }
            long m18343c = AbstractC11107r.m18343c(c11281a02, c11263i2, j11);
            long m18341a = AbstractC11107r.m18341a(c11281a02, c11263i2, j11);
            AbstractC8318Q abstractC8318Q5 = abstractC8318Q;
            int m18291f = AbstractC11085j1.m18291f(AbstractC11107r.m18341a(c11281a02, c11263i2, j11), AbstractC11107r.m18344d(c11263i2));
            long m18341a2 = AbstractC11107r.m18341a(c11281a02, c11263i2, j11) - AbstractC11107r.m18343c(c11281a02, c11263i2, j11);
            boolean z26 = (c11263i2 == null || c11263i2.m18480a("android.media.metadata.ADVERTISEMENT") == 0) ? false : true;
            C4673Y c4673y = c11281a02 == null ? C4673Y.f18255d : new C4673Y(c11281a02.f47954p);
            if (c11258d2 == null) {
                c4681d = C4681d.f18301h;
                c11258d = c11258d2;
            } else {
                c11258d = c11258d2;
                C11280a c11280a = c11258d.f47885b.f47966a;
                AudioAttributes audioAttributes = c11280a.f47949a;
                audioAttributes.getClass();
                int contentType = audioAttributes.getContentType();
                AudioAttributes audioAttributes2 = c11280a.f47949a;
                audioAttributes2.getClass();
                int flags2 = audioAttributes2.getFlags();
                AudioAttributes audioAttributes3 = c11280a.f47949a;
                audioAttributes3.getClass();
                c4681d = new C4681d(contentType, flags2, audioAttributes3.getUsage(), 1, 0, false);
            }
            if (c11281a02 != null) {
                switch (c11281a02.f47951m) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        z14 = true;
                        break;
                }
                if (c11281a02 != null) {
                    try {
                        long m18344d2 = AbstractC11107r.m18344d(c11263i2);
                        boolean z27 = m18344d2 != -9223372036854775807L && AbstractC11107r.m18343c(c11281a02, c11263i2, j11) >= m18344d2;
                        int i27 = c11281a02.f47951m;
                        switch (i27) {
                            case 1:
                                break;
                            case 0:
                            case 7:
                            case 8:
                                i15 = 1;
                                break;
                            case 2:
                                break;
                            case 3:
                                i15 = 3;
                                break;
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                i15 = 2;
                                break;
                            default:
                                throw new C11104q("Invalid state of PlaybackStateCompat: " + i27);
                        }
                    } catch (C11104q unused) {
                        AbstractC5622e.m9357d(str2, "Received invalid playback state " + c11281a02.f47951m + " from package " + packageName + ". Keeping the previous state.");
                        i15 = ((C11094m1) c3540c.f12843m).f47229y;
                    }
                    int i28 = i15;
                    boolean z28 = c11281a02 != null && c11281a02.f47951m == 3;
                    if (c11258d != null) {
                        m5531c = C4695k.f18371e;
                    } else {
                        int i29 = c11258d.f47884a == 2 ? 1 : 0;
                        C3139m c3139m = new C3139m(i29);
                        c3139m.f11243d = c11258d.f47887d;
                        AbstractC3489c.m6489z(i29 != 0 || str == null);
                        c3139m.f11244e = str;
                        m5531c = c3139m.m5531c();
                    }
                    C4695k c4695k = m5531c;
                    int i30 = c11258d != null ? 0 : c11258d.f47888e;
                    boolean z29 = c11258d != null && c11258d.f47888e == 0;
                    C11094m1 c11094m12 = (C11094m1) c3540c.f12843m;
                    long j19 = c11094m12.f47200A;
                    C11121v1 c11121v1 = new C11121v1(m18195X0(i23, i23 >= c11106q1.mo42o() ? null : c11106q1.m18340s(i23).f47269a, m18343c, z26), z26, SystemClock.elapsedRealtime(), m18344d, m18341a, m18291f, m18341a2, -9223372036854775807L, m18344d, m18341a);
                    C4682d0 c4682d0 = C11121v1.f47329k;
                    int i31 = i11;
                    C11094m1 c11094m13 = new C11094m1(c4672x, 0, c11121v1, c4682d0, c4682d0, 0, c4673y, i31, z13, C4657H0.f18078d, c11106q1, 0, c4665p4, 1.0f, c4681d, C5215c.f21020d, c4695k, i30, z29, z14, 1, 0, i28, z28, false, c4665p2, j19, c11094m12.f47201B, c11094m12.f47202C, C4722x0.f18706b, C4718v0.f18622F);
                    C3540c c3540c2 = new C3540c(c11094m13, c11115t1, c4676a0, abstractC8318Q5, (Bundle) c0753n.f2635h, c11118u1);
                    C0753N c0753n3 = this.f47042m;
                    C3540c c3540c3 = this.f47045p;
                    C11122w c11122w4 = c11122w;
                    long j20 = c11122w4.f47356r;
                    m7797p = ((C11094m1) c3540c3.f12843m).f47214j.m7797p();
                    boolean m7797p2 = c11106q1.m7797p();
                    if (!m7797p && m7797p2) {
                        num2 = null;
                        num = null;
                    } else if (m7797p || m7797p2) {
                        C4662M m18317s = ((C11094m1) c3540c3.f12843m).m18317s();
                        AbstractC3489c.m6427G(m18317s);
                        c11103p1 = c11106q1.f47275f;
                        if (c11103p1 != null || !m18317s.equals(c11103p1.f47269a)) {
                            i16 = 0;
                            while (true) {
                                abstractC8318Q2 = c11106q1.f47274e;
                                if (i16 >= abstractC8318Q2.size()) {
                                    z15 = false;
                                } else if (!m18317s.equals(((C11103p1) abstractC8318Q2.get(i16)).f47269a)) {
                                    i16++;
                                }
                            }
                            if (z15) {
                                num = 4;
                                num2 = 3;
                            } else {
                                if (!m18317s.equals(c11094m13.m18317s())) {
                                    num = 0;
                                    num2 = 1;
                                    Pair create = Pair.create(num, num2);
                                    m18202d1(z8, c0753n, true, c3540c2, (Integer) create.first, (Integer) create.second);
                                    if (this.f47044o) {
                                        return;
                                    }
                                    this.f47044o = false;
                                    AbstractC3489c.m6426F(Looper.myLooper() == c11122w4.f47355q.getLooper());
                                    c11122w4.f47354p.getClass();
                                    return;
                                }
                                long m18343c2 = AbstractC11107r.m18343c((C11281a0) c0753n3.f2632e, (C11263I) c0753n3.f2633f, j20);
                                long m18343c3 = AbstractC11107r.m18343c(c11281a02, c11263i2, j20);
                                if (m18343c3 == 0 && i31 == 1) {
                                    num = 0;
                                    num3 = 0;
                                } else {
                                    num = Math.abs(m18343c2 - m18343c3) > 100 ? 5 : null;
                                    num3 = null;
                                }
                                num2 = num3;
                            }
                        }
                        z15 = true;
                        if (z15) {
                        }
                    } else {
                        num = 0;
                        num2 = 3;
                    }
                    Pair create2 = Pair.create(num, num2);
                    m18202d1(z8, c0753n, true, c3540c2, (Integer) create2.first, (Integer) create2.second);
                    if (this.f47044o) {
                    }
                }
                i15 = 1;
                int i282 = i15;
                if (c11281a02 != null) {
                    if (c11258d != null) {
                    }
                    C4695k c4695k2 = m5531c;
                    if (c11258d != null) {
                    }
                    if (c11258d != null) {
                        C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                        long j192 = c11094m122.f47200A;
                        C11121v1 c11121v12 = new C11121v1(m18195X0(i23, i23 >= c11106q1.mo42o() ? null : c11106q1.m18340s(i23).f47269a, m18343c, z26), z26, SystemClock.elapsedRealtime(), m18344d, m18341a, m18291f, m18341a2, -9223372036854775807L, m18344d, m18341a);
                        C4682d0 c4682d02 = C11121v1.f47329k;
                        int i312 = i11;
                        C11094m1 c11094m132 = new C11094m1(c4672x, 0, c11121v12, c4682d02, c4682d02, 0, c4673y, i312, z13, C4657H0.f18078d, c11106q1, 0, c4665p4, 1.0f, c4681d, C5215c.f21020d, c4695k2, i30, z29, z14, 1, 0, i282, z28, false, c4665p2, j192, c11094m122.f47201B, c11094m122.f47202C, C4722x0.f18706b, C4718v0.f18622F);
                        C3540c c3540c22 = new C3540c(c11094m132, c11115t1, c4676a0, abstractC8318Q5, (Bundle) c0753n.f2635h, c11118u1);
                        C0753N c0753n32 = this.f47042m;
                        C3540c c3540c32 = this.f47045p;
                        C11122w c11122w42 = c11122w;
                        long j202 = c11122w42.f47356r;
                        m7797p = ((C11094m1) c3540c32.f12843m).f47214j.m7797p();
                        boolean m7797p22 = c11106q1.m7797p();
                        if (!m7797p) {
                        }
                        if (m7797p) {
                        }
                        C4662M m18317s2 = ((C11094m1) c3540c32.f12843m).m18317s();
                        AbstractC3489c.m6427G(m18317s2);
                        c11103p1 = c11106q1.f47275f;
                        if (c11103p1 != null) {
                        }
                        i16 = 0;
                        while (true) {
                            abstractC8318Q2 = c11106q1.f47274e;
                            if (i16 >= abstractC8318Q2.size()) {
                            }
                            i16++;
                        }
                        if (z15) {
                        }
                        Pair create22 = Pair.create(num, num2);
                        m18202d1(z8, c0753n, true, c3540c22, (Integer) create22.first, (Integer) create22.second);
                        if (this.f47044o) {
                        }
                    }
                    C11094m1 c11094m1222 = (C11094m1) c3540c.f12843m;
                    long j1922 = c11094m1222.f47200A;
                    C11121v1 c11121v122 = new C11121v1(m18195X0(i23, i23 >= c11106q1.mo42o() ? null : c11106q1.m18340s(i23).f47269a, m18343c, z26), z26, SystemClock.elapsedRealtime(), m18344d, m18341a, m18291f, m18341a2, -9223372036854775807L, m18344d, m18341a);
                    C4682d0 c4682d022 = C11121v1.f47329k;
                    int i3122 = i11;
                    C11094m1 c11094m1322 = new C11094m1(c4672x, 0, c11121v122, c4682d022, c4682d022, 0, c4673y, i3122, z13, C4657H0.f18078d, c11106q1, 0, c4665p4, 1.0f, c4681d, C5215c.f21020d, c4695k2, i30, z29, z14, 1, 0, i282, z28, false, c4665p2, j1922, c11094m1222.f47201B, c11094m1222.f47202C, C4722x0.f18706b, C4718v0.f18622F);
                    C3540c c3540c222 = new C3540c(c11094m1322, c11115t1, c4676a0, abstractC8318Q5, (Bundle) c0753n.f2635h, c11118u1);
                    C0753N c0753n322 = this.f47042m;
                    C3540c c3540c322 = this.f47045p;
                    C11122w c11122w422 = c11122w;
                    long j2022 = c11122w422.f47356r;
                    m7797p = ((C11094m1) c3540c322.f12843m).f47214j.m7797p();
                    boolean m7797p222 = c11106q1.m7797p();
                    if (!m7797p) {
                    }
                    if (m7797p) {
                    }
                    C4662M m18317s22 = ((C11094m1) c3540c322.f12843m).m18317s();
                    AbstractC3489c.m6427G(m18317s22);
                    c11103p1 = c11106q1.f47275f;
                    if (c11103p1 != null) {
                    }
                    i16 = 0;
                    while (true) {
                        abstractC8318Q2 = c11106q1.f47274e;
                        if (i16 >= abstractC8318Q2.size()) {
                        }
                        i16++;
                    }
                    if (z15) {
                    }
                    Pair create222 = Pair.create(num, num2);
                    m18202d1(z8, c0753n, true, c3540c222, (Integer) create222.first, (Integer) create222.second);
                    if (this.f47044o) {
                    }
                }
                if (c11258d != null) {
                }
                C4695k c4695k22 = m5531c;
                if (c11258d != null) {
                }
                if (c11258d != null) {
                }
                C11094m1 c11094m12222 = (C11094m1) c3540c.f12843m;
                long j19222 = c11094m12222.f47200A;
                C11121v1 c11121v1222 = new C11121v1(m18195X0(i23, i23 >= c11106q1.mo42o() ? null : c11106q1.m18340s(i23).f47269a, m18343c, z26), z26, SystemClock.elapsedRealtime(), m18344d, m18341a, m18291f, m18341a2, -9223372036854775807L, m18344d, m18341a);
                C4682d0 c4682d0222 = C11121v1.f47329k;
                int i31222 = i11;
                C11094m1 c11094m13222 = new C11094m1(c4672x, 0, c11121v1222, c4682d0222, c4682d0222, 0, c4673y, i31222, z13, C4657H0.f18078d, c11106q1, 0, c4665p4, 1.0f, c4681d, C5215c.f21020d, c4695k22, i30, z29, z14, 1, 0, i282, z28, false, c4665p2, j19222, c11094m12222.f47201B, c11094m12222.f47202C, C4722x0.f18706b, C4718v0.f18622F);
                C3540c c3540c2222 = new C3540c(c11094m13222, c11115t1, c4676a0, abstractC8318Q5, (Bundle) c0753n.f2635h, c11118u1);
                C0753N c0753n3222 = this.f47042m;
                C3540c c3540c3222 = this.f47045p;
                C11122w c11122w4222 = c11122w;
                long j20222 = c11122w4222.f47356r;
                m7797p = ((C11094m1) c3540c3222.f12843m).f47214j.m7797p();
                boolean m7797p2222 = c11106q1.m7797p();
                if (!m7797p) {
                }
                if (m7797p) {
                }
                C4662M m18317s222 = ((C11094m1) c3540c3222.f12843m).m18317s();
                AbstractC3489c.m6427G(m18317s222);
                c11103p1 = c11106q1.f47275f;
                if (c11103p1 != null) {
                }
                i16 = 0;
                while (true) {
                    abstractC8318Q2 = c11106q1.f47274e;
                    if (i16 >= abstractC8318Q2.size()) {
                    }
                    i16++;
                }
                if (z15) {
                }
                Pair create2222 = Pair.create(num, num2);
                m18202d1(z8, c0753n, true, c3540c2222, (Integer) create2222.first, (Integer) create2222.second);
                if (this.f47044o) {
                }
            }
            z14 = false;
            if (c11281a02 != null) {
            }
            i15 = 1;
            int i2822 = i15;
            if (c11281a02 != null) {
            }
            if (c11258d != null) {
            }
            C4695k c4695k222 = m5531c;
            if (c11258d != null) {
            }
            if (c11258d != null) {
            }
            C11094m1 c11094m122222 = (C11094m1) c3540c.f12843m;
            long j192222 = c11094m122222.f47200A;
            C11121v1 c11121v12222 = new C11121v1(m18195X0(i23, i23 >= c11106q1.mo42o() ? null : c11106q1.m18340s(i23).f47269a, m18343c, z26), z26, SystemClock.elapsedRealtime(), m18344d, m18341a, m18291f, m18341a2, -9223372036854775807L, m18344d, m18341a);
            C4682d0 c4682d02222 = C11121v1.f47329k;
            int i312222 = i11;
            C11094m1 c11094m132222 = new C11094m1(c4672x, 0, c11121v12222, c4682d02222, c4682d02222, 0, c4673y, i312222, z13, C4657H0.f18078d, c11106q1, 0, c4665p4, 1.0f, c4681d, C5215c.f21020d, c4695k222, i30, z29, z14, 1, 0, i2822, z28, false, c4665p2, j192222, c11094m122222.f47201B, c11094m122222.f47202C, C4722x0.f18706b, C4718v0.f18622F);
            C3540c c3540c22222 = new C3540c(c11094m132222, c11115t1, c4676a0, abstractC8318Q5, (Bundle) c0753n.f2635h, c11118u1);
            C0753N c0753n32222 = this.f47042m;
            C3540c c3540c32222 = this.f47045p;
            C11122w c11122w42222 = c11122w;
            long j202222 = c11122w42222.f47356r;
            m7797p = ((C11094m1) c3540c32222.f12843m).f47214j.m7797p();
            boolean m7797p22222 = c11106q1.m7797p();
            if (!m7797p) {
            }
            if (m7797p) {
            }
            C4662M m18317s2222 = ((C11094m1) c3540c32222.f12843m).m18317s();
            AbstractC3489c.m6427G(m18317s2222);
            c11103p1 = c11106q1.f47275f;
            if (c11103p1 != null) {
            }
            i16 = 0;
            while (true) {
                abstractC8318Q2 = c11106q1.f47274e;
                if (i16 >= abstractC8318Q2.size()) {
                }
                i16++;
            }
            if (z15) {
            }
            Pair create22222 = Pair.create(num, num2);
            m18202d1(z8, c0753n, true, c3540c22222, (Integer) create22222.first, (Integer) create22222.second);
            if (this.f47044o) {
            }
        }
        c11263i = c11263i4;
        str2 = "MCImplLegacy";
        z12 = false;
        if (AbstractC11107r.m18364x(j18, 4L)) {
        }
        j10 = 4;
        if (AbstractC11107r.m18364x(j18, 2L)) {
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: Z */
    public final int mo18099Z() {
        return -1;
    }

    /* renamed from: Z0 */
    public final void m18198Z0() {
        C4704o0 c4704o0 = new C4704o0();
        AbstractC3489c.m6426F(m18199a1() && !((C11094m1) this.f47045p.f12843m).f47214j.m7797p());
        C11094m1 c11094m1 = (C11094m1) this.f47045p.f12843m;
        C11106q1 c11106q1 = (C11106q1) c11094m1.f47214j;
        int i8 = c11094m1.f47207c.f47341a.f18323b;
        c11106q1.mo40m(i8, c4704o0, 0L);
        C4662M c4662m = c4704o0.f18428c;
        if (c11106q1.m18339r(i8) == -1) {
            C4658I c4658i = c4662m.f18125f;
            if (c4658i.f18089a != null) {
                if (((C11094m1) this.f47045p.f12843m).f47224t) {
                    C10375b m13061m = this.f47038i.m13061m();
                    Uri uri = c4658i.f18089a;
                    Bundle bundle = c4658i.f18091c;
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    m13061m.mo16622T(uri, bundle);
                } else {
                    C10375b m13061m2 = this.f47038i.m13061m();
                    Uri uri2 = c4658i.f18089a;
                    Bundle bundle2 = c4658i.f18091c;
                    if (bundle2 == null) {
                        bundle2 = Bundle.EMPTY;
                    }
                    m13061m2.mo16626X(uri2, bundle2);
                }
            } else if (c4658i.f18090b == null) {
                boolean z8 = ((C11094m1) this.f47045p.f12843m).f47224t;
                String str = c4662m.f18120a;
                if (z8) {
                    C10375b m13061m3 = this.f47038i.m13061m();
                    Bundle bundle3 = c4658i.f18091c;
                    if (bundle3 == null) {
                        bundle3 = Bundle.EMPTY;
                    }
                    ((MediaController.TransportControls) m13061m3.f44270n).playFromMediaId(str, bundle3);
                } else {
                    C10375b m13061m4 = this.f47038i.m13061m();
                    Bundle bundle4 = c4658i.f18091c;
                    if (bundle4 == null) {
                        bundle4 = Bundle.EMPTY;
                    }
                    m13061m4.mo16624V(str, bundle4);
                }
            } else if (((C11094m1) this.f47045p.f12843m).f47224t) {
                C10375b m13061m5 = this.f47038i.m13061m();
                String str2 = c4658i.f18090b;
                Bundle bundle5 = c4658i.f18091c;
                if (bundle5 == null) {
                    bundle5 = Bundle.EMPTY;
                }
                ((MediaController.TransportControls) m13061m5.f44270n).playFromSearch(str2, bundle5);
            } else {
                C10375b m13061m6 = this.f47038i.m13061m();
                String str3 = c4658i.f18090b;
                Bundle bundle6 = c4658i.f18091c;
                if (bundle6 == null) {
                    bundle6 = Bundle.EMPTY;
                }
                m13061m6.mo16625W(str3, bundle6);
            }
        } else if (((C11094m1) this.f47045p.f12843m).f47224t) {
            ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).play();
        } else {
            this.f47038i.m13061m().mo16623U();
        }
        if (((C11094m1) this.f47045p.f12843m).f47207c.f47341a.f18327f != 0) {
            ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).seekTo(((C11094m1) this.f47045p.f12843m).f47207c.f47341a.f18327f);
        }
        if (((C4676a0) this.f47045p.f12845o).m7755a(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < c11106q1.mo42o(); i9++) {
                if (i9 != i8 && c11106q1.m18339r(i9) == -1) {
                    c11106q1.mo40m(i9, c4704o0, 0L);
                    arrayList.add(c4704o0.f18428c);
                }
            }
            m18196U0(0, arrayList);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: a */
    public final void mo18101a() {
        Messenger messenger;
        if (this.f47040k) {
            return;
        }
        this.f47040k = true;
        C11295n c11295n = this.f47039j;
        if (c11295n != null) {
            C11291j c11291j = c11295n.f47981a;
            C8991t c8991t = c11291j.f47975f;
            if (c8991t != null && (messenger = c11291j.f47976g) != null) {
                try {
                    Message obtain = Message.obtain();
                    obtain.what = 7;
                    obtain.arg1 = 1;
                    obtain.replyTo = messenger;
                    ((Messenger) c8991t.f37638n).send(obtain);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            c11291j.f47971b.disconnect();
            this.f47039j = null;
        }
        C7541b c7541b = this.f47038i;
        if (c7541b != null) {
            Set set = (Set) c7541b.f31040n;
            C11057a0 c11057a0 = this.f47034e;
            if (set.remove(c11057a0)) {
                try {
                    ((C11256B) c7541b.f31039m).m18477b(c11057a0);
                } finally {
                    c11057a0.m18184j(null);
                }
            } else {
                Log.w("MediaControllerCompat", "the callback has never been registered");
            }
            c11057a0.f47004d.removeCallbacksAndMessages(null);
            this.f47038i = null;
        }
        this.f47041l = false;
        this.f47033d.m9385d();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: a0 */
    public final int mo18102a0() {
        return ((C11094m1) this.f47045p.f12843m).f47207c.f47341a.f18323b;
    }

    /* renamed from: a1 */
    public final boolean m18199a1() {
        return ((C11094m1) this.f47045p.f12843m).f47229y != 1;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: b */
    public final int mo18104b() {
        return ((C11094m1) this.f47045p.f12843m).f47229y;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: b0 */
    public final void mo18105b0(int i8, boolean z8) {
        if (Build.VERSION.SDK_INT < 23) {
            AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support setting mute state at API level less than 23");
            return;
        }
        if (z8 != mo18150s0()) {
            C11094m1 m18302c = ((C11094m1) this.f47045p.f12843m).m18302c(mo18138o(), z8);
            C3540c c3540c = this.f47045p;
            m18203e1(new C3540c(m18302c, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        }
        ((C11256B) this.f47038i.f31039m).f47879a.adjustVolume(z8 ? -100 : 100, i8);
    }

    /* renamed from: b1 */
    public final void m18200b1() {
        C11263I c11263i;
        int mo18484n;
        if (this.f47040k || this.f47041l) {
            return;
        }
        this.f47041l = true;
        C11258D m13059k = this.f47038i.m13059k();
        C11281a0 m18194W0 = m18194W0(this.f47038i.m13060l());
        MediaMetadata metadata = ((C11256B) this.f47038i.f31039m).f47879a.getMetadata();
        if (metadata != null) {
            C10825e c10825e = C11263I.f47898o;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            c11263i = C11263I.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            c11263i.f47901n = metadata;
        } else {
            c11263i = null;
        }
        List<MediaSession.QueueItem> queue = ((C11256B) this.f47038i.f31039m).f47879a.getQueue();
        List m18193V0 = m18193V0(queue != null ? C11269O.m18491a(queue) : null);
        CharSequence queueTitle = ((C11256B) this.f47038i.f31039m).f47879a.getQueueTitle();
        InterfaceC11289h m18492a = ((C11256B) this.f47038i.f31039m).f47883e.m18492a();
        int i8 = -1;
        if (m18492a != null) {
            try {
                i8 = m18492a.mo18483d();
            } catch (RemoteException | SecurityException e3) {
                Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", e3);
            }
        }
        InterfaceC11289h m18492a2 = ((C11256B) this.f47038i.f31039m).f47883e.m18492a();
        if (m18492a2 != null) {
            try {
                mo18484n = m18492a2.mo18484n();
            } catch (RemoteException | SecurityException e8) {
                Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", e8);
            }
            m18197Y0(true, new C0753N(m13059k, m18194W0, c11263i, m18193V0, queueTitle, i8, mo18484n, ((C11256B) this.f47038i.f31039m).f47879a.getExtras()));
        }
        mo18484n = -1;
        m18197Y0(true, new C0753N(m13059k, m18194W0, c11263i, m18193V0, queueTitle, i8, mo18484n, ((C11256B) this.f47038i.f31039m).f47879a.getExtras()));
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: c */
    public final void mo18107c() {
        C11094m1 c11094m1 = (C11094m1) this.f47045p.f12843m;
        if (c11094m1.f47229y != 1) {
            return;
        }
        C11094m1 m18305f = c11094m1.m18305f(c11094m1.f47214j.m7797p() ? 4 : 2, null);
        C3540c c3540c = this.f47045p;
        m18203e1(new C3540c(m18305f, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        if (((C11094m1) this.f47045p.f12843m).f47214j.m7797p()) {
            return;
        }
        m18198Z0();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: c0 */
    public final C4695k mo18108c0() {
        return ((C11094m1) this.f47045p.f12843m).f47221q;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* renamed from: c1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18201c1(int i8, long j8) {
        Integer num;
        Integer num2;
        long j9;
        long j10;
        long j11;
        int i9;
        C11094m1 m18309j;
        int i10 = i8;
        long j12 = j8;
        AbstractC3489c.m6489z(i10 >= 0);
        int mo18102a0 = mo18102a0();
        AbstractC4706p0 abstractC4706p0 = ((C11094m1) this.f47045p.f12843m).f47214j;
        if ((abstractC4706p0.m7797p() || i10 < abstractC4706p0.mo42o()) && !mo18146r()) {
            if (i10 != mo18102a0) {
                long m18339r = ((C11106q1) ((C11094m1) this.f47045p.f12843m).f47214j).m18339r(i10);
                if (m18339r != -1) {
                    ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).skipToQueueItem(m18339r);
                    num = 2;
                    long mo18074L0 = mo18074L0();
                    if (j12 != -9223372036854775807L) {
                        j12 = mo18074L0;
                        num2 = null;
                    } else {
                        ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).seekTo(j12);
                        num2 = 1;
                    }
                    if (num != null) {
                        long mo18055C = mo18055C();
                        long mo18144q0 = mo18144q0();
                        long max = j12 < mo18074L0 ? j12 : Math.max(j12, mo18055C);
                        j9 = max;
                        i9 = mo18144q0 == -9223372036854775807L ? 0 : (int) ((100 * max) / mo18144q0);
                        j10 = max - j12;
                        j11 = mo18144q0;
                    } else {
                        j9 = 0;
                        j10 = 0;
                        j11 = -9223372036854775807L;
                        i9 = 0;
                    }
                    m18309j = ((C11094m1) this.f47045p.f12843m).m18309j(new C11121v1(m18195X0(i10, abstractC4706p0.m7797p() ? abstractC4706p0.mo40m(i10, new C4704o0(), 0L).f18428c : null, j12, false), false, SystemClock.elapsedRealtime(), j11, j9, i9, j10, -9223372036854775807L, j11, j9));
                    if (m18309j.f47229y != 1) {
                        m18309j = m18309j.m18305f(2, null);
                    }
                    C11094m1 c11094m1 = m18309j;
                    C3540c c3540c = this.f47045p;
                    m18203e1(new C3540c(c11094m1, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), num2, num);
                }
                AbstractC4069E1.m7235u("Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=", i10, "MCImplLegacy");
            }
            i10 = mo18102a0;
            num = null;
            long mo18074L02 = mo18074L0();
            if (j12 != -9223372036854775807L) {
            }
            if (num != null) {
            }
            m18309j = ((C11094m1) this.f47045p.f12843m).m18309j(new C11121v1(m18195X0(i10, abstractC4706p0.m7797p() ? abstractC4706p0.mo40m(i10, new C4704o0(), 0L).f18428c : null, j12, false), false, SystemClock.elapsedRealtime(), j11, j9, i9, j10, -9223372036854775807L, j11, j9));
            if (m18309j.f47229y != 1) {
            }
            C11094m1 c11094m12 = m18309j;
            C3540c c3540c2 = this.f47045p;
            m18203e1(new C3540c(c11094m12, (C11115t1) c3540c2.f12844n, (C4676a0) c3540c2.f12845o, (AbstractC8318Q) c3540c2.f12846p, (Bundle) c3540c2.f12847q, (C11118u1) null), num2, num);
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: d */
    public final int mo18109d() {
        return ((C11094m1) this.f47045p.f12843m).f47212h;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: d0 */
    public final void mo18110d0() {
        mo18065H(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x00c7, code lost:
    
        if (r4 != r8) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c4, code lost:
    
        if (android.text.TextUtils.equals(r3.f47957s, r13.f47957s) != false) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18202d1(boolean z8, C0753N c0753n, boolean z9, final C3540c c3540c, Integer num, Integer num2) {
        int i8;
        boolean z10;
        final int i9;
        boolean z11;
        final int i10 = 5;
        final int i11 = 4;
        C0753N c0753n2 = this.f47042m;
        C3540c c3540c2 = this.f47045p;
        if (c0753n2 != c0753n) {
            this.f47042m = new C0753N(c0753n);
        }
        if (z9) {
            this.f47043n = this.f47042m;
        }
        this.f47045p = c3540c;
        C11122w c11122w = this.f47031b;
        AbstractC8318Q abstractC8318Q = (AbstractC8318Q) c3540c.f12846p;
        if (z8) {
            c11122w.m18386W0();
            AbstractC8318Q abstractC8318Q2 = (AbstractC8318Q) c3540c2.f12846p;
            abstractC8318Q2.getClass();
            if (AbstractC8367u.m13983l(abstractC8318Q2, abstractC8318Q)) {
                return;
            }
            c11122w.f47355q.post(new RunnableC7125f0(this, 22, c3540c));
            return;
        }
        AbstractC4706p0 abstractC4706p0 = ((C11094m1) c3540c2.f12843m).f47214j;
        C11094m1 c11094m1 = (C11094m1) c3540c.f12843m;
        boolean equals = abstractC4706p0.equals(c11094m1.f47214j);
        C5637t c5637t = this.f47033d;
        if (!equals) {
            c5637t.m9384c(0, new InterfaceC5634q() { // from class: t3.W
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i11) {
                        case 0:
                            interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                            break;
                        case 1:
                            interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                            break;
                        case 2:
                            C11094m1 c11094m12 = (C11094m1) c3540c.f12843m;
                            interfaceC4680c0.mo6206U(c11094m12.f47222r, c11094m12.f47223s);
                            break;
                        case 3:
                            interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                            break;
                        case 4:
                            C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                            interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                            break;
                        case 7:
                            interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                            break;
                        case 8:
                            interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                            break;
                        case 9:
                            interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                            break;
                        case 10:
                            interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                            break;
                        default:
                            interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                            break;
                    }
                }
            });
        }
        if (!Objects.equals((CharSequence) c0753n2.f2634g, (CharSequence) c0753n.f2634g)) {
            c5637t.m9384c(15, new InterfaceC5634q() { // from class: t3.W
                @Override // p199X1.InterfaceC5634q
                /* renamed from: c */
                public final void mo87c(Object obj) {
                    InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                    switch (i10) {
                        case 0:
                            interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                            break;
                        case 1:
                            interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                            break;
                        case 2:
                            C11094m1 c11094m12 = (C11094m1) c3540c.f12843m;
                            interfaceC4680c0.mo6206U(c11094m12.f47222r, c11094m12.f47223s);
                            break;
                        case 3:
                            interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                            break;
                        case 4:
                            C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                            interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                            break;
                        case 5:
                            interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                            break;
                        case 6:
                            interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                            break;
                        case 7:
                            interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                            break;
                        case 8:
                            interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                            break;
                        case 9:
                            interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                            break;
                        case 10:
                            interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                            break;
                        default:
                            interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                            break;
                    }
                }
            });
        }
        if (num != null) {
            c5637t.m9384c(11, new C0044M(c3540c2, c3540c, num, i11));
        }
        if (num2 != null) {
            c5637t.m9384c(1, new C0087p(c3540c, 19, num2));
        }
        C11281a0 c11281a0 = (C11281a0) c0753n2.f2632e;
        if (c11281a0 != null) {
            i8 = 7;
            if (c11281a0.f47951m == 7) {
                z10 = true;
                C11281a0 c11281a02 = (C11281a0) c0753n.f2632e;
                boolean z12 = c11281a02 == null && c11281a02.f47951m == i8;
                if (!z10 && z12) {
                    String str = AbstractC5617G.f22445a;
                    if (c11281a0.f47956r == c11281a02.f47956r) {
                    }
                    C4672X m18353m = AbstractC11107r.m18353m(c11281a02, this.f47030a);
                    c5637t.m9384c(10, new C7544e(3, m18353m));
                    if (m18353m != null) {
                        c5637t.m9384c(10, new C7544e(4, m18353m));
                    }
                }
                if (((C11263I) c0753n2.f2633f) != ((C11263I) c0753n.f2633f)) {
                    c5637t.m9384c(14, new C11050X(this));
                }
                C11094m1 c11094m12 = (C11094m1) c3540c2.f12843m;
                if (c11094m12.f47229y != c11094m1.f47229y) {
                    final int i12 = 6;
                    c5637t.m9384c(4, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i12) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (c11094m12.f47224t != c11094m1.f47224t) {
                    i9 = 7;
                    c5637t.m9384c(5, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i9) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                } else {
                    i9 = 7;
                }
                if (c11094m12.f47226v != c11094m1.f47226v) {
                    final int i13 = 8;
                    c5637t.m9384c(i9, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i13) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (!c11094m12.f47211g.equals(c11094m1.f47211g)) {
                    final int i14 = 9;
                    c5637t.m9384c(12, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i14) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (c11094m12.f47212h != c11094m1.f47212h) {
                    final int i15 = 10;
                    c5637t.m9384c(8, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i15) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (c11094m12.f47213i != c11094m1.f47213i) {
                    final int i16 = 11;
                    c5637t.m9384c(9, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i16) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (c11094m12.f47219o.equals(c11094m1.f47219o)) {
                    z11 = false;
                } else {
                    z11 = false;
                    final Object[] objArr = 0 == true ? 1 : 0;
                    c5637t.m9384c(20, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (objArr) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (!c11094m12.f47221q.equals(c11094m1.f47221q)) {
                    final int i17 = 1;
                    c5637t.m9384c(29, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i17) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (c11094m12.f47222r != c11094m1.f47222r || c11094m12.f47223s != c11094m1.f47223s) {
                    final int i18 = 2;
                    c5637t.m9384c(30, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i18) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (!((C4676a0) c3540c2.f12845o).equals((C4676a0) c3540c.f12845o)) {
                    final int i19 = 3;
                    c5637t.m9384c(13, new InterfaceC5634q() { // from class: t3.W
                        @Override // p199X1.InterfaceC5634q
                        /* renamed from: c */
                        public final void mo87c(Object obj) {
                            InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
                            switch (i19) {
                                case 0:
                                    interfaceC4680c0.mo6203R(((C11094m1) c3540c.f12843m).f47219o);
                                    break;
                                case 1:
                                    interfaceC4680c0.mo6193F(((C11094m1) c3540c.f12843m).f47221q);
                                    break;
                                case 2:
                                    C11094m1 c11094m122 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6206U(c11094m122.f47222r, c11094m122.f47223s);
                                    break;
                                case 3:
                                    interfaceC4680c0.mo6202Q((C4676a0) c3540c.f12845o);
                                    break;
                                case 4:
                                    C11094m1 c11094m13 = (C11094m1) c3540c.f12843m;
                                    interfaceC4680c0.mo6226z(c11094m13.f47214j, c11094m13.f47215k);
                                    break;
                                case 5:
                                    interfaceC4680c0.mo6225y(((C11094m1) c3540c.f12843m).f47217m);
                                    break;
                                case 6:
                                    interfaceC4680c0.mo6197K(((C11094m1) c3540c.f12843m).f47229y);
                                    break;
                                case 7:
                                    interfaceC4680c0.mo6195H(4, ((C11094m1) c3540c.f12843m).f47224t);
                                    break;
                                case 8:
                                    interfaceC4680c0.mo6207V(((C11094m1) c3540c.f12843m).f47226v);
                                    break;
                                case 9:
                                    interfaceC4680c0.mo6200O(((C11094m1) c3540c.f12843m).f47211g);
                                    break;
                                case 10:
                                    interfaceC4680c0.mo6212k(((C11094m1) c3540c.f12843m).f47212h);
                                    break;
                                default:
                                    interfaceC4680c0.mo6199N(((C11094m1) c3540c.f12843m).f47213i);
                                    break;
                            }
                        }
                    });
                }
                if (!((C11115t1) c3540c2.f12844n).equals((C11115t1) c3540c.f12844n)) {
                    c11122w.getClass();
                    AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                    c11122w.f47354p.mo16764J();
                }
                AbstractC8318Q abstractC8318Q3 = (AbstractC8318Q) c3540c2.f12846p;
                abstractC8318Q3.getClass();
                if (!AbstractC8367u.m13983l(abstractC8318Q3, abstractC8318Q)) {
                    c11122w.getClass();
                    AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                    InterfaceC11116u interfaceC11116u = c11122w.f47354p;
                    interfaceC11116u.mo16774w(c11122w, abstractC8318Q);
                    interfaceC11116u.mo16762E();
                }
                if (((C11118u1) c3540c.f12848r) != null) {
                    c11122w.getClass();
                    if (Looper.myLooper() == c11122w.f47355q.getLooper()) {
                        z11 = true;
                    }
                    AbstractC3489c.m6426F(z11);
                    c11122w.f47354p.getClass();
                }
                c5637t.m9383b();
                return;
            }
        } else {
            i8 = 7;
        }
        z10 = false;
        C11281a0 c11281a022 = (C11281a0) c0753n.f2632e;
        if (c11281a022 == null) {
        }
        if (!z10) {
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: e */
    public final void mo18112e(float f8) {
        if (f8 != mo18127k().f18258a) {
            C11094m1 m18304e = ((C11094m1) this.f47045p.f12843m).m18304e(new C4673Y(f8));
            C3540c c3540c = this.f47045p;
            m18203e1(new C3540c(m18304e, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        }
        this.f47038i.m13061m().mo16629a0(f8);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: e0 */
    public final void mo18113e0(int i8, int i9) {
        int i10;
        C4695k mo18108c0 = mo18108c0();
        if (mo18108c0.f18377b <= i8 && ((i10 = mo18108c0.f18378c) == 0 || i8 <= i10)) {
            C11094m1 m18302c = ((C11094m1) this.f47045p.f12843m).m18302c(i8, mo18150s0());
            C3540c c3540c = this.f47045p;
            m18203e1(new C3540c(m18302c, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        }
        ((C11256B) this.f47038i.f31039m).f47879a.setVolumeTo(i8, i9);
    }

    /* renamed from: e1 */
    public final void m18203e1(C3540c c3540c, Integer num, Integer num2) {
        m18202d1(false, this.f47042m, false, c3540c, num, num2);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: f */
    public final boolean mo18115f() {
        return false;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: f0 */
    public final void mo18116f0(boolean z8) {
        mo18105b0(1, z8);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: g */
    public final void mo18118g(C4673Y c4673y) {
        if (!c4673y.equals(mo18127k())) {
            C11094m1 m18304e = ((C11094m1) this.f47045p.f12843m).m18304e(c4673y);
            C3540c c3540c = this.f47045p;
            m18203e1(new C3540c(m18304e, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        }
        this.f47038i.m13061m().mo16629a0(c4673y.f18258a);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: g0 */
    public final void mo18119g0(int i8) {
        int mo18138o = mo18138o();
        int i9 = mo18108c0().f18378c;
        if (i9 == 0 || mo18138o + 1 <= i9) {
            C11094m1 m18302c = ((C11094m1) this.f47045p.f12843m).m18302c(mo18138o + 1, mo18150s0());
            C3540c c3540c = this.f47045p;
            m18203e1(new C3540c(m18302c, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        }
        ((C11256B) this.f47038i.f31039m).f47879a.adjustVolume(1, i8);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: h */
    public final void mo18121h() {
        mo18141p(true);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: h0 */
    public final int mo18122h0() {
        return -1;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: i */
    public final void mo18123i(int i8) {
        if (i8 != mo18109d()) {
            C11094m1 m18308i = ((C11094m1) this.f47045p.f12843m).m18308i(i8);
            C3540c c3540c = this.f47045p;
            m18203e1(new C3540c(m18308i, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        }
        C10375b m13061m = this.f47038i.m13061m();
        int m18354n = AbstractC11107r.m18354n(i8);
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", m18354n);
        m13061m.m16627Y("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: i0 */
    public final void mo18124i0(SurfaceView surfaceView) {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support setting SurfaceView");
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: j */
    public final void mo18125j() {
        mo18141p(false);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: j0 */
    public final void mo18126j0(SurfaceView surfaceView) {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support clearing SurfaceView");
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: k */
    public final C4673Y mo18127k() {
        return ((C11094m1) this.f47045p.f12843m).f47211g;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: k0 */
    public final void mo18128k0(int i8, int i9) {
        mo18130l0(i8, i8 + 1, i9);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: l */
    public final void mo18129l(long j8) {
        m18201c1(mo18102a0(), j8);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: l0 */
    public final void mo18130l0(int i8, int i9, int i10) {
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9 && i10 >= 0);
        C11106q1 c11106q1 = (C11106q1) ((C11094m1) this.f47045p.f12843m).f47214j;
        int mo42o = c11106q1.mo42o();
        int min = Math.min(i9, mo42o);
        int i11 = min - i8;
        int i12 = mo42o - i11;
        int i13 = i12 - 1;
        int min2 = Math.min(i10, i12);
        if (i8 >= mo42o || i8 == min || i8 == min2) {
            return;
        }
        int mo18102a0 = mo18102a0();
        if (mo18102a0 >= i8) {
            mo18102a0 = mo18102a0 < min ? -1 : mo18102a0 - i11;
        }
        if (mo18102a0 == -1) {
            mo18102a0 = AbstractC5617G.m9298i(i8, 0, i13);
            AbstractC5622e.m9364k("MCImplLegacy", "Currently playing item will be removed and added back to mimic move. Assumes item at " + mo18102a0 + " would be the new current item");
        }
        if (mo18102a0 >= min2) {
            mo18102a0 += i11;
        }
        ArrayList arrayList = new ArrayList(c11106q1.f47274e);
        AbstractC5617G.m9276U(arrayList, i8, min, min2);
        C11094m1 m18312m = ((C11094m1) this.f47045p.f12843m).m18312m(new C11106q1(AbstractC8318Q.m13922p(arrayList), c11106q1.f47275f), mo18102a0);
        C3540c c3540c = this.f47045p;
        m18203e1(new C3540c(m18312m, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        if (m18199a1()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i14 = 0; i14 < i11; i14++) {
                arrayList2.add((C11269O) this.f47042m.f2628a.get(i8));
                this.f47038i.m13066s(((C11269O) this.f47042m.f2628a.get(i8)).f47917m);
            }
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                this.f47038i.m13053a(((C11269O) arrayList2.get(i15)).f47917m, i15 + min2);
            }
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: m */
    public final void mo18132m(List list, int i8, long j8) {
        if (list.isEmpty()) {
            mo18059E();
            return;
        }
        C11094m1 m18313n = ((C11094m1) this.f47045p.f12843m).m18313n(C11106q1.f47272g.m18338q(0, list), new C11121v1(m18195X0(i8, (C4662M) list.get(i8), j8 == -9223372036854775807L ? 0L : j8, false), false, SystemClock.elapsedRealtime(), -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L), 0);
        C3540c c3540c = this.f47045p;
        m18203e1(new C3540c(m18313n, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        if (m18199a1()) {
            m18198Z0();
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: m0 */
    public final int mo18133m0() {
        return 0;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: n */
    public final C4672X mo18135n() {
        return ((C11094m1) this.f47045p.f12843m).f47205a;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: n0 */
    public final void mo18136n0(int i8, int i9, List list) {
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9);
        int mo42o = ((C11106q1) ((C11094m1) this.f47045p.f12843m).f47214j).mo42o();
        if (i8 > mo42o) {
            return;
        }
        int min = Math.min(i9, mo42o);
        mo18051A(min, list);
        mo18052A0(i8, min);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: o */
    public final int mo18138o() {
        C11094m1 c11094m1 = (C11094m1) this.f47045p.f12843m;
        if (c11094m1.f47221q.f18376a == 1) {
            return c11094m1.f47222r;
        }
        C7541b c7541b = this.f47038i;
        if (c7541b == null) {
            return 0;
        }
        C11258D m13059k = c7541b.m13059k();
        AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
        if (m13059k == null) {
            return 0;
        }
        return m13059k.f47888e;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: o0 */
    public final void mo18139o0(List list) {
        mo18051A(Integer.MAX_VALUE, list);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: p */
    public final void mo18141p(boolean z8) {
        C11094m1 c11094m1 = (C11094m1) this.f47045p.f12843m;
        if (c11094m1.f47224t == z8) {
            return;
        }
        this.f47046q = AbstractC11085j1.m18293h(c11094m1, this.f47046q, this.f47047r, this.f47031b.f47356r);
        this.f47047r = SystemClock.elapsedRealtime();
        C11094m1 m18303d = ((C11094m1) this.f47045p.f12843m).m18303d(1, 0, z8);
        C3540c c3540c = this.f47045p;
        m18203e1(new C3540c(m18303d, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        if (!m18199a1() || ((C11094m1) this.f47045p.f12843m).f47214j.m7797p()) {
            return;
        }
        if (z8) {
            ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).play();
        } else {
            ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).pause();
        }
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: q */
    public final void mo18143q(Surface surface) {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support setting Surface");
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: q0 */
    public final long mo18144q0() {
        return ((C11094m1) this.f47045p.f12843m).f47207c.f47344d;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: r */
    public final boolean mo18146r() {
        return ((C11094m1) this.f47045p.f12843m).f47207c.f47342b;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: r0 */
    public final AbstractC4706p0 mo18147r0() {
        return ((C11094m1) this.f47045p.f12843m).f47214j;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: s */
    public final void mo18149s(int i8) {
        m18201c1(i8, 0L);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: s0 */
    public final boolean mo18150s0() {
        C11094m1 c11094m1 = (C11094m1) this.f47045p.f12843m;
        if (c11094m1.f47221q.f18376a == 1) {
            return c11094m1.f47223s;
        }
        C7541b c7541b = this.f47038i;
        if (c7541b == null) {
            return false;
        }
        C11258D m13059k = c7541b.m13059k();
        AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
        return m13059k != null && m13059k.f47888e == 0;
    }

    @Override // p396t3.InterfaceC11119v
    public final void stop() {
        C11094m1 c11094m1 = (C11094m1) this.f47045p.f12843m;
        if (c11094m1.f47229y == 1) {
            return;
        }
        C11121v1 c11121v1 = c11094m1.f47207c;
        C4682d0 c4682d0 = c11121v1.f47341a;
        long j8 = c4682d0.f18327f;
        long j9 = c11121v1.f47344d;
        C11094m1 m18309j = c11094m1.m18309j(new C11121v1(c4682d0, false, SystemClock.elapsedRealtime(), j9, j8, AbstractC11085j1.m18291f(j8, j9), 0L, -9223372036854775807L, j9, j8));
        C11094m1 c11094m12 = (C11094m1) this.f47045p.f12843m;
        if (c11094m12.f47229y != 1) {
            m18309j = m18309j.m18305f(1, c11094m12.f47205a);
        }
        C11094m1 c11094m13 = m18309j;
        C3540c c3540c = this.f47045p;
        m18203e1(new C3540c(c11094m13, (C11115t1) c3540c.f12844n, (C4676a0) c3540c.f12845o, (AbstractC8318Q) c3540c.f12846p, (Bundle) c3540c.f12847q, (C11118u1) null), null, null);
        ((MediaController.TransportControls) this.f47038i.m13061m().f44270n).stop();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: t */
    public final long mo18151t() {
        return ((C11094m1) this.f47045p.f12843m).f47201B;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: t0 */
    public final void mo18152t0(C4665P c4665p) {
        AbstractC5622e.m9364k("MCImplLegacy", "Session doesn't support setting playlist metadata");
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: u */
    public final void mo18153u(InterfaceC4680c0 interfaceC4680c0) {
        this.f47033d.m9386e(interfaceC4680c0);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: u0 */
    public final void mo18154u0(int i8) {
        mo18052A0(i8, i8 + 1);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: v */
    public final boolean mo18156v() {
        return this.f47041l;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: v0 */
    public final void mo18157v0(C4662M c4662m) {
        mo18079O(c4662m, -9223372036854775807L);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: w */
    public final long mo18159w() {
        return -9223372036854775807L;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: w0 */
    public final void mo18160w0() {
        mo18119g0(1);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: x */
    public final long mo18162x() {
        return mo18074L0();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: x0 */
    public final boolean mo18163x0() {
        return ((C11094m1) this.f47045p.f12843m).f47213i;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: y */
    public final long mo18165y() {
        return ((C11094m1) this.f47045p.f12843m).f47207c.f47347g;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: y0 */
    public final C4718v0 mo18166y0() {
        return C4718v0.f18622F;
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: z */
    public final void mo18168z(int i8, long j8) {
        m18201c1(i8, j8);
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: z0 */
    public final long mo18169z0() {
        return mo18055C();
    }

    @Override // p396t3.InterfaceC11119v
    /* renamed from: p0 */
    public final void mo18142p0(C4718v0 c4718v0) {
    }
}
