package p123O2;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.List;
import p050F6.C1144m;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4681d;
import p172U1.C4695k;
import p172U1.C4704o0;
import p172U1.C4713t;
import p172U1.C4718v0;
import p172U1.C4722x0;
import p172U1.InterfaceC4680c0;
import p172U1.InterfaceC4684e0;
import p190W1.C5215c;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;

/* renamed from: O2.d */
/* loaded from: classes3.dex */
public abstract class AbstractC3243d implements InterfaceC4684e0 {

    /* renamed from: m */
    public final /* synthetic */ int f11718m;

    /* renamed from: n */
    public final Object f11719n;

    public /* synthetic */ AbstractC3243d(int i8, Object obj) {
        this.f11718m = i8;
        this.f11719n = obj;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: A */
    public void mo5648A(int i8, List list) {
        ((InterfaceC4684e0) this.f11719n).mo5648A(i8, list);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: A0 */
    public void mo5649A0(int i8, int i9) {
        ((InterfaceC4684e0) this.f11719n).mo5649A0(i8, i9);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: B0 */
    public void mo5650B0(int i8) {
        ((InterfaceC4684e0) this.f11719n).mo5650B0(i8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: C */
    public long mo5651C() {
        switch (this.f11718m) {
            case 1:
                return mo5670L0();
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5651C();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: C0 */
    public void mo5652C0() {
        int mo340e;
        switch (this.f11718m) {
            case 1:
                if (!mo5733r0().m7797p() && !mo5732r()) {
                    if (!m5698a()) {
                        if (!mo5690V0() || !mo5682R0()) {
                            m5692W0(9);
                            break;
                        } else {
                            mo5694X0(mo5699a0(), -9223372036854775807L, false);
                            break;
                        }
                    } else {
                        AbstractC4706p0 mo5733r0 = mo5733r0();
                        if (mo5733r0.m7797p()) {
                            mo340e = -1;
                        } else {
                            int mo5699a0 = mo5699a0();
                            int mo5704d = mo5704d();
                            if (mo5704d == 1) {
                                mo5704d = 0;
                            }
                            mo340e = mo5733r0.mo340e(mo5699a0, mo5704d, mo5745x0());
                        }
                        if (mo340e != -1) {
                            if (mo340e != mo5699a0()) {
                                mo5694X0(mo340e, -9223372036854775807L, false);
                                break;
                            } else {
                                mo5694X0(mo5699a0(), -9223372036854775807L, true);
                                break;
                            }
                        } else {
                            m5692W0(9);
                            break;
                        }
                    }
                } else {
                    m5692W0(9);
                    break;
                }
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5652C0();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: D */
    public boolean mo5653D() {
        return ((InterfaceC4684e0) this.f11719n).mo5653D();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: D0 */
    public void mo5654D0() {
        switch (this.f11718m) {
            case 1:
                long mo5670L0 = mo5670L0() + mo5736t();
                long mo5731q0 = mo5731q0();
                if (mo5731q0 != -9223372036854775807L) {
                    mo5670L0 = Math.min(mo5670L0, mo5731q0);
                }
                mo5694X0(mo5699a0(), Math.max(mo5670L0, 0L), false);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5654D0();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: E */
    public void mo5655E() {
        switch (this.f11718m) {
            case 1:
                mo5649A0(0, Integer.MAX_VALUE);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5655E();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: E0 */
    public void mo5656E0(InterfaceC4680c0 interfaceC4680c0) {
        ((InterfaceC4684e0) this.f11719n).mo5656E0(new C4713t(this, interfaceC4680c0));
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: F */
    public void mo5657F(boolean z8) {
        ((InterfaceC4684e0) this.f11719n).mo5657F(z8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: F0 */
    public void mo5658F0(TextureView textureView) {
        ((InterfaceC4684e0) this.f11719n).mo5658F0(textureView);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: G */
    public void mo5659G() {
        int mo340e;
        switch (this.f11718m) {
            case 1:
                AbstractC4706p0 mo5733r0 = mo5733r0();
                if (mo5733r0.m7797p()) {
                    mo340e = -1;
                } else {
                    int mo5699a0 = mo5699a0();
                    int mo5704d = mo5704d();
                    if (mo5704d == 1) {
                        mo5704d = 0;
                    }
                    mo340e = mo5733r0.mo340e(mo5699a0, mo5704d, mo5745x0());
                }
                if (mo340e != -1) {
                    if (mo340e != mo5699a0()) {
                        mo5694X0(mo340e, -9223372036854775807L, false);
                        break;
                    } else {
                        mo5694X0(mo5699a0(), -9223372036854775807L, true);
                        break;
                    }
                } else {
                    m5692W0(8);
                    break;
                }
            default:
                ((InterfaceC4684e0) this.f11719n).mo5659G();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: G0 */
    public void mo5660G0() {
        switch (this.f11718m) {
            case 1:
                long mo5670L0 = mo5670L0() + (-mo5672M0());
                long mo5731q0 = mo5731q0();
                if (mo5731q0 != -9223372036854775807L) {
                    mo5670L0 = Math.min(mo5670L0, mo5731q0);
                }
                mo5694X0(mo5699a0(), Math.max(mo5670L0, 0L), false);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5660G0();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: H */
    public void mo5661H(int i8) {
        ((InterfaceC4684e0) this.f11719n).mo5661H(i8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: H0 */
    public void mo5662H0(float f8) {
        ((InterfaceC4684e0) this.f11719n).mo5662H0(f8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: I */
    public C4722x0 mo5663I() {
        return ((InterfaceC4684e0) this.f11719n).mo5663I();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: I0 */
    public C4665P mo5664I0() {
        return ((InterfaceC4684e0) this.f11719n).mo5664I0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: J */
    public int mo5665J() {
        switch (this.f11718m) {
            case 1:
                long mo5651C = mo5651C();
                long mo5731q0 = mo5731q0();
                if (mo5651C == -9223372036854775807L || mo5731q0 == -9223372036854775807L) {
                    return 0;
                }
                if (mo5731q0 == 0) {
                    return 100;
                }
                return AbstractC5617G.m9298i(AbstractC5617G.m9283a0(mo5651C, mo5731q0), 0, 100);
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5665J();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: J0 */
    public void mo5666J0(List list) {
        ((InterfaceC4684e0) this.f11719n).mo5666J0(list);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: K */
    public void mo5667K(int i8, C4662M c4662m) {
        switch (this.f11718m) {
            case 1:
                mo5725n0(i8, i8 + 1, AbstractC8318Q.m13924t(c4662m));
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5667K(i8, c4662m);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: K0 */
    public void mo5668K0() {
        switch (this.f11718m) {
            case 1:
                if (!mo5733r0().m7797p() && !mo5732r()) {
                    boolean m5740v = m5740v();
                    if (mo5690V0() && !mo5674N0()) {
                        if (!m5740v) {
                            m5692W0(7);
                            break;
                        } else {
                            m5696Y0(7);
                            break;
                        }
                    } else if (m5740v && mo5670L0() <= mo5669L()) {
                        m5696Y0(7);
                        break;
                    } else {
                        mo5694X0(mo5699a0(), 0L, false);
                        break;
                    }
                } else {
                    m5692W0(7);
                    break;
                }
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5668K0();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: L */
    public long mo5669L() {
        return ((InterfaceC4684e0) this.f11719n).mo5669L();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: L0 */
    public long mo5670L0() {
        return ((InterfaceC4684e0) this.f11719n).mo5670L0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: M */
    public C4665P mo5671M() {
        return ((InterfaceC4684e0) this.f11719n).mo5671M();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: M0 */
    public long mo5672M0() {
        return ((InterfaceC4684e0) this.f11719n).mo5672M0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: N */
    public boolean mo5673N() {
        switch (this.f11718m) {
            case 1:
                return mo5700b() == 3 && mo5653D() && mo5723m0() == 0;
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5673N();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: N0 */
    public boolean mo5674N0() {
        switch (this.f11718m) {
            case 1:
                AbstractC4706p0 mo5733r0 = mo5733r0();
                return !mo5733r0.m7797p() && mo5733r0.mo40m(mo5699a0(), (C4704o0) this.f11719n, 0L).f18433h;
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5674N0();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: O */
    public void mo5675O(C4662M c4662m, long j8) {
        switch (this.f11718m) {
            case 1:
                mo5722m(AbstractC8318Q.m13924t(c4662m), 0, j8);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5675O(c4662m, j8);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: O0 */
    public C4662M mo5676O0() {
        switch (this.f11718m) {
            case 1:
                AbstractC4706p0 mo5733r0 = mo5733r0();
                if (mo5733r0.m7797p()) {
                    return null;
                }
                return mo5733r0.mo40m(mo5699a0(), (C4704o0) this.f11719n, 0L).f18428c;
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5676O0();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: P */
    public long mo5677P() {
        switch (this.f11718m) {
            case 1:
                AbstractC4706p0 mo5733r0 = mo5733r0();
                if (mo5733r0.m7797p()) {
                    return -9223372036854775807L;
                }
                return AbstractC5617G.m9307m0(mo5733r0.mo40m(mo5699a0(), (C4704o0) this.f11719n, 0L).f18438m);
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5677P();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: P0 */
    public C4662M mo5678P0(int i8) {
        switch (this.f11718m) {
            case 1:
                return mo5733r0().mo40m(i8, (C4704o0) this.f11719n, 0L).f18428c;
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5678P0(i8);
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: Q */
    public int mo5679Q() {
        switch (this.f11718m) {
            case 1:
                return mo5699a0();
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5679Q();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: Q0 */
    public boolean mo5680Q0(int i8) {
        return mo6092B().m7755a(i8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: R */
    public C5215c mo5681R() {
        return ((InterfaceC4684e0) this.f11719n).mo5681R();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: R0 */
    public boolean mo5682R0() {
        switch (this.f11718m) {
            case 1:
                AbstractC4706p0 mo5733r0 = mo5733r0();
                return !mo5733r0.m7797p() && mo5733r0.mo40m(mo5699a0(), (C4704o0) this.f11719n, 0L).f18434i;
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5682R0();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: S */
    public void mo5683S(TextureView textureView) {
        ((InterfaceC4684e0) this.f11719n).mo5683S(textureView);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: S0 */
    public Looper mo5684S0() {
        return ((InterfaceC4684e0) this.f11719n).mo5684S0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: T */
    public C4657H0 mo5685T() {
        return ((InterfaceC4684e0) this.f11719n).mo5685T();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: T0 */
    public boolean mo5686T0() {
        switch (this.f11718m) {
            case 1:
                return true;
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5686T0();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: U */
    public void mo5687U() {
        switch (this.f11718m) {
            case 1:
                m5696Y0(6);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5687U();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: U0 */
    public int mo5688U0() {
        switch (this.f11718m) {
            case 1:
                return mo5733r0().mo42o();
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5688U0();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: V */
    public float mo5689V() {
        return ((InterfaceC4684e0) this.f11719n).mo5689V();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: V0 */
    public boolean mo5690V0() {
        switch (this.f11718m) {
            case 1:
                AbstractC4706p0 mo5733r0 = mo5733r0();
                return !mo5733r0.m7797p() && mo5733r0.mo40m(mo5699a0(), (C4704o0) this.f11719n, 0L).m7790a();
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5690V0();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: W */
    public void mo5691W() {
        switch (this.f11718m) {
            case 1:
                mo5694X0(mo5699a0(), -9223372036854775807L, false);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5691W();
                break;
        }
    }

    /* renamed from: W0 */
    public void m5692W0(int i8) {
        mo5694X0(-1, -9223372036854775807L, false);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: X */
    public C4681d mo5693X() {
        return ((InterfaceC4684e0) this.f11719n).mo5693X();
    }

    /* renamed from: X0 */
    public abstract void mo5694X0(int i8, long j8, boolean z8);

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: Y */
    public void mo5695Y(C4681d c4681d, boolean z8) {
        ((InterfaceC4684e0) this.f11719n).mo5695Y(c4681d, z8);
    }

    /* renamed from: Y0 */
    public void m5696Y0(int i8) {
        int mo341k;
        AbstractC4706p0 mo5733r0 = mo5733r0();
        if (mo5733r0.m7797p()) {
            mo341k = -1;
        } else {
            int mo5699a0 = mo5699a0();
            int mo5704d = mo5704d();
            if (mo5704d == 1) {
                mo5704d = 0;
            }
            mo341k = mo5733r0.mo341k(mo5699a0, mo5704d, mo5745x0());
        }
        if (mo341k == -1) {
            m5692W0(i8);
        } else if (mo341k == mo5699a0()) {
            mo5694X0(mo5699a0(), -9223372036854775807L, true);
        } else {
            mo5694X0(mo341k, -9223372036854775807L, false);
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: Z */
    public int mo5697Z() {
        return ((InterfaceC4684e0) this.f11719n).mo5697Z();
    }

    /* renamed from: a */
    public boolean m5698a() {
        int mo340e;
        AbstractC4706p0 mo5733r0 = mo5733r0();
        if (mo5733r0.m7797p()) {
            mo340e = -1;
        } else {
            int mo5699a0 = mo5699a0();
            int mo5704d = mo5704d();
            if (mo5704d == 1) {
                mo5704d = 0;
            }
            mo340e = mo5733r0.mo340e(mo5699a0, mo5704d, mo5745x0());
        }
        return mo340e != -1;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: a0 */
    public int mo5699a0() {
        return ((InterfaceC4684e0) this.f11719n).mo5699a0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: b */
    public int mo5700b() {
        return ((InterfaceC4684e0) this.f11719n).mo5700b();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: b0 */
    public void mo5701b0(int i8, boolean z8) {
        ((InterfaceC4684e0) this.f11719n).mo5701b0(i8, z8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: c */
    public void mo5702c() {
        ((InterfaceC4684e0) this.f11719n).mo5702c();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: c0 */
    public C4695k mo5703c0() {
        return ((InterfaceC4684e0) this.f11719n).mo5703c0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: d */
    public int mo5704d() {
        return ((InterfaceC4684e0) this.f11719n).mo5704d();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: d0 */
    public void mo5705d0() {
        ((InterfaceC4684e0) this.f11719n).mo5705d0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: e */
    public void mo5706e(float f8) {
        switch (this.f11718m) {
            case 1:
                mo5710g(new C4673Y(f8, mo5718k().f18259b));
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5706e(f8);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: e0 */
    public void mo5707e0(int i8, int i9) {
        ((InterfaceC4684e0) this.f11719n).mo5707e0(i8, i9);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: f */
    public boolean mo5708f() {
        return ((InterfaceC4684e0) this.f11719n).mo5708f();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: f0 */
    public void mo5709f0(boolean z8) {
        ((InterfaceC4684e0) this.f11719n).mo5709f0(z8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: g */
    public void mo5710g(C4673Y c4673y) {
        ((InterfaceC4684e0) this.f11719n).mo5710g(c4673y);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: g0 */
    public void mo5711g0(int i8) {
        ((InterfaceC4684e0) this.f11719n).mo5711g0(i8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: h */
    public void mo5712h() {
        switch (this.f11718m) {
            case 1:
                mo5728p(true);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5712h();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: h0 */
    public int mo5713h0() {
        return ((InterfaceC4684e0) this.f11719n).mo5713h0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: i */
    public void mo5714i(int i8) {
        ((InterfaceC4684e0) this.f11719n).mo5714i(i8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: i0 */
    public void mo5715i0(SurfaceView surfaceView) {
        ((InterfaceC4684e0) this.f11719n).mo5715i0(surfaceView);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: j */
    public void mo5716j() {
        switch (this.f11718m) {
            case 1:
                mo5728p(false);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5716j();
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: j0 */
    public void mo5717j0(SurfaceView surfaceView) {
        ((InterfaceC4684e0) this.f11719n).mo5717j0(surfaceView);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: k */
    public C4673Y mo5718k() {
        return ((InterfaceC4684e0) this.f11719n).mo5718k();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: k0 */
    public void mo5719k0(int i8, int i9) {
        switch (this.f11718m) {
            case 1:
                if (i8 != i9) {
                    mo5721l0(i8, i8 + 1, i9);
                    break;
                }
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5719k0(i8, i9);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: l */
    public void mo5720l(long j8) {
        switch (this.f11718m) {
            case 1:
                mo5694X0(mo5699a0(), j8, false);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5720l(j8);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: l0 */
    public void mo5721l0(int i8, int i9, int i10) {
        ((InterfaceC4684e0) this.f11719n).mo5721l0(i8, i9, i10);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: m */
    public void mo5722m(List list, int i8, long j8) {
        ((InterfaceC4684e0) this.f11719n).mo5722m(list, i8, j8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: m0 */
    public int mo5723m0() {
        return ((InterfaceC4684e0) this.f11719n).mo5723m0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: n */
    public C4672X mo5724n() {
        return ((InterfaceC4684e0) this.f11719n).mo5724n();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: n0 */
    public void mo5725n0(int i8, int i9, List list) {
        ((InterfaceC4684e0) this.f11719n).mo5725n0(i8, i9, list);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: o */
    public int mo5726o() {
        return ((InterfaceC4684e0) this.f11719n).mo5726o();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: o0 */
    public void mo5727o0(List list) {
        switch (this.f11718m) {
            case 1:
                mo5648A(Integer.MAX_VALUE, list);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5727o0(list);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: p */
    public void mo5728p(boolean z8) {
        ((InterfaceC4684e0) this.f11719n).mo5728p(z8);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: p0 */
    public void mo5729p0(C4718v0 c4718v0) {
        ((InterfaceC4684e0) this.f11719n).mo5729p0(c4718v0);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: q */
    public void mo5730q(Surface surface) {
        ((InterfaceC4684e0) this.f11719n).mo5730q(surface);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: q0 */
    public long mo5731q0() {
        switch (this.f11718m) {
            case 1:
                return mo5677P();
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5731q0();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: r */
    public boolean mo5732r() {
        return ((InterfaceC4684e0) this.f11719n).mo5732r();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: r0 */
    public AbstractC4706p0 mo5733r0() {
        return ((InterfaceC4684e0) this.f11719n).mo5733r0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: s */
    public void mo5734s(int i8) {
        switch (this.f11718m) {
            case 1:
                mo5694X0(i8, -9223372036854775807L, false);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5734s(i8);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: s0 */
    public boolean mo5735s0() {
        return ((InterfaceC4684e0) this.f11719n).mo5735s0();
    }

    @Override // p172U1.InterfaceC4684e0
    public void stop() {
        ((InterfaceC4684e0) this.f11719n).stop();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: t */
    public long mo5736t() {
        return ((InterfaceC4684e0) this.f11719n).mo5736t();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: t0 */
    public void mo5737t0(C4665P c4665p) {
        ((InterfaceC4684e0) this.f11719n).mo5737t0(c4665p);
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: u */
    public void mo5738u(InterfaceC4680c0 interfaceC4680c0) {
        ((InterfaceC4684e0) this.f11719n).mo5738u(new C4713t(this, interfaceC4680c0));
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: u0 */
    public void mo5739u0(int i8) {
        switch (this.f11718m) {
            case 1:
                mo5649A0(i8, i8 + 1);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5739u0(i8);
                break;
        }
    }

    /* renamed from: v */
    public boolean m5740v() {
        int mo341k;
        AbstractC4706p0 mo5733r0 = mo5733r0();
        if (mo5733r0.m7797p()) {
            mo341k = -1;
        } else {
            int mo5699a0 = mo5699a0();
            int mo5704d = mo5704d();
            if (mo5704d == 1) {
                mo5704d = 0;
            }
            mo341k = mo5733r0.mo341k(mo5699a0, mo5704d, mo5745x0());
        }
        return mo341k != -1;
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: v0 */
    public void mo5741v0(C4662M c4662m) {
        switch (this.f11718m) {
            case 1:
                mo5666J0(AbstractC8318Q.m13924t(c4662m));
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5741v0(c4662m);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: w */
    public long mo5742w() {
        switch (this.f11718m) {
            case 1:
                AbstractC4706p0 mo5733r0 = mo5733r0();
                if (mo5733r0.m7797p()) {
                    return -9223372036854775807L;
                }
                int mo5699a0 = mo5699a0();
                C4704o0 c4704o0 = (C4704o0) this.f11719n;
                if (mo5733r0.mo40m(mo5699a0, c4704o0, 0L).f18431f == -9223372036854775807L) {
                    return -9223372036854775807L;
                }
                return (AbstractC5617G.m9261F(c4704o0.f18432g) - c4704o0.f18431f) - mo5744x();
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5742w();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: w0 */
    public void mo5743w0() {
        ((InterfaceC4684e0) this.f11719n).mo5743w0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: x */
    public long mo5744x() {
        switch (this.f11718m) {
            case 1:
                return mo5670L0();
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5744x();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: x0 */
    public boolean mo5745x0() {
        return ((InterfaceC4684e0) this.f11719n).mo5745x0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: y */
    public long mo5746y() {
        return ((InterfaceC4684e0) this.f11719n).mo5746y();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: y0 */
    public C4718v0 mo5747y0() {
        return ((InterfaceC4684e0) this.f11719n).mo5747y0();
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: z */
    public void mo5748z(int i8, long j8) {
        switch (this.f11718m) {
            case 1:
                mo5694X0(i8, j8, false);
                break;
            default:
                ((InterfaceC4684e0) this.f11719n).mo5748z(i8, j8);
                break;
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: z0 */
    public long mo5749z0() {
        switch (this.f11718m) {
            case 1:
                return mo5670L0();
            default:
                return ((InterfaceC4684e0) this.f11719n).mo5749z0();
        }
    }

    public AbstractC3243d(int i8) {
        this.f11718m = i8;
        switch (i8) {
            case 3:
                this.f11719n = new C1144m();
                break;
            default:
                this.f11719n = new C4704o0();
                break;
        }
    }
}
