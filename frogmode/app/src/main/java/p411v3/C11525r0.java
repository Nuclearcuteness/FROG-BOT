package p411v3;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.util.List;
import java.util.concurrent.Executor;
import p055G2.C1194A;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4724y0;
import p172U1.C4726z0;
import p172U1.InterfaceC4645B0;
import p172U1.InterfaceC4651E0;
import p172U1.InterfaceC4653F0;
import p172U1.InterfaceC4655G0;
import p262e2.C6939f;
import p270f2.C7127g0;
import p270f2.C7154x;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p396t3.C11053Y0;

/* renamed from: v3.r0 */
/* loaded from: classes3.dex */
public final class C11525r0 extends AbstractC11491a0 {

    /* renamed from: e */
    public final C11523q0 f49082e;

    /* renamed from: f */
    public final C11519o0 f49083f;

    /* renamed from: g */
    public final C6939f f49084g;

    /* renamed from: h */
    public volatile long f49085h;

    /* renamed from: i */
    public long f49086i;

    /* renamed from: j */
    public boolean f49087j;

    public C11525r0(Context context, C4711s c4711s, C11501f0 c11501f0, C4724y0 c4724y0, List list, final C7154x c7154x, InterfaceC11510k interfaceC11510k, C11487X c11487x, C11053Y0 c11053y0, C3540c c3540c, C4693j c4693j, long j8, boolean z8, C8354n0 c8354n0, int i8, LogSessionId logSessionId) {
        super(c4711s, c11487x);
        boolean z9 = i8 < 1;
        this.f49085h = -9223372036854775807L;
        this.f49086i = -9223372036854775807L;
        C4689h c4689h = c4711s.f18538D;
        c4689h.getClass();
        C4689h c4689h2 = c4689h.f18349c == 2 ? Objects.equals(c4711s.f18564n, "image/jpeg_r") ? new C4689h(6, 1, 7, -1, -1, null) : C4689h.f18339h : c4689h;
        C4709r m7810a = c4711s.m7810a();
        m7810a.f18456C = c4689h2;
        C11519o0 c11519o0 = new C11519o0(interfaceC11510k, new C4711s(m7810a), c8354n0, c11487x.f48805b.mo5046b(2), c11501f0, c3540c, logSessionId);
        this.f49083f = c11519o0;
        this.f49084g = new C6939f(0);
        if (c11519o0.f49041h == 2 && C4689h.m7773g(c4689h)) {
            c4689h2 = C4689h.f18339h;
        }
        try {
            C11523q0 c11523q0 = new C11523q0(this, context, z8 ? new C1194A(c7154x) : new InterfaceC4651E0(c7154x) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory

                /* renamed from: a */
                public final InterfaceC4645B0 f24915a;

                {
                    this.f24915a = c7154x;
                }

                @Override // p172U1.InterfaceC4651E0
                /* renamed from: a */
                public final InterfaceC4655G0 mo2431a(Context context2, C4689h c4689h3, C4693j c4693j2, InterfaceC4653F0 interfaceC4653F0, Executor executor, long j9, boolean z10) {
                    return new C7127g0(context2, this.f24915a, c4689h3, interfaceC4653F0, c4693j2, executor, z10);
                }
            }, c4689h2, c4693j, c4724y0, list, c11053y0, j8, i8, z9);
            this.f49082e = c11523q0;
            c11523q0.f49070a.mo7698b();
        } catch (C4726z0 e3) {
            throw new C11478N(5001, "Video frame processing error", e3);
        }
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: j */
    public final InterfaceC11482S mo18706j(C11534z c11534z, C4711s c4711s, int i8) {
        try {
            C11523q0 c11523q0 = this.f49082e;
            InterfaceC4655G0 interfaceC4655G0 = c11523q0.f49070a;
            interfaceC4655G0.mo7703g(i8);
            return new C11521p0(interfaceC4655G0, i8, c11523q0.f49074e);
        } catch (C4726z0 e3) {
            throw new C11478N(5001, "Video frame processing error", e3);
        }
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: k */
    public final C6939f mo18707k() {
        C6939f c6939f = this.f49084g;
        C11519o0 c11519o0 = this.f49083f;
        MediaCodec.BufferInfo bufferInfo = null;
        c6939f.f27786q = c11519o0.f49044k != null ? c11519o0.f49044k.m18795d() : null;
        if (this.f49084g.f27786q == null) {
            return null;
        }
        C11519o0 c11519o02 = this.f49083f;
        if (c11519o02.f49044k != null) {
            C11520p c11520p = c11519o02.f49044k;
            if (c11520p.m18798g(false)) {
                bufferInfo = c11520p.f49047a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.f49082e.f49070a.mo7708l() == this.f49087j && this.f49085h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.f49085h;
        }
        C6939f c6939f2 = this.f49084g;
        long j8 = bufferInfo.presentationTimeUs;
        c6939f2.f27788s = j8;
        c6939f2.f22682n = bufferInfo.flags;
        this.f49086i = j8;
        return c6939f2;
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: l */
    public final C4711s mo18708l() {
        C11519o0 c11519o0 = this.f49083f;
        if (c11519o0.f49044k == null) {
            return null;
        }
        C11520p c11520p = c11519o0.f49044k;
        c11520p.m18798g(false);
        C4711s c4711s = c11520p.f49056j;
        if (c4711s == null || c11519o0.f49045l == 0) {
            return c4711s;
        }
        C4709r m7810a = c4711s.m7810a();
        m7810a.f18492y = c11519o0.f49045l;
        return new C4711s(m7810a);
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: m */
    public final boolean mo18709m() {
        boolean z8;
        C11519o0 c11519o0 = this.f49083f;
        if (c11519o0.f49044k == null || !c11519o0.f49044k.m18796e()) {
            C11523q0 c11523q0 = this.f49082e;
            if (c11523q0.f49073d) {
                z8 = false;
            } else {
                boolean z9 = c11523q0.f49078i.f49085h != -9223372036854775807L;
                synchronized (c11523q0.f49071b) {
                    z8 = c11523q0.f49076g == 0 && z9;
                }
            }
            if (!z8) {
                return false;
            }
        }
        return true;
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: o */
    public final void mo18710o() {
        this.f49082e.f49070a.mo7697a();
        C11519o0 c11519o0 = this.f49083f;
        if (c11519o0.f49044k != null) {
            c11519o0.f49044k.m18800i();
        }
        c11519o0.f49046m = true;
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: p */
    public final void mo18711p() {
        if (this.f49086i == 0) {
            this.f49087j = true;
        }
        C11519o0 c11519o0 = this.f49083f;
        if (c11519o0.f49044k != null) {
            c11519o0.f49044k.m18801j();
        }
        C11523q0 c11523q0 = this.f49082e;
        if (c11523q0.f49073d) {
            return;
        }
        synchronized (c11523q0.f49071b) {
            AbstractC3489c.m6426F(c11523q0.f49076g > 0);
            c11523q0.f49076g--;
        }
        c11523q0.m18805e();
    }
}
