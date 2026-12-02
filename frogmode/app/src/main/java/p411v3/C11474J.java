package p411v3;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.nio.ByteBuffer;
import p038E3.C0767b;
import p172U1.C4711s;
import p199X1.AbstractC5619b;
import p262e2.C6939f;
import p335m2.C10127h;

/* renamed from: v3.J */
/* loaded from: classes3.dex */
public final class C11474J extends AbstractC11475K {

    /* renamed from: Q */
    public final C10127h f48725Q;

    /* renamed from: R */
    public final LogSessionId f48726R;

    /* renamed from: S */
    public boolean f48727S;

    public C11474J(C10127h c10127h, C0767b c0767b, InterfaceC11494c interfaceC11494c, LogSessionId logSessionId) {
        super(1, c0767b, interfaceC11494c);
        this.f48725Q = c10127h;
        this.f48726R = logSessionId;
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: S */
    public final boolean mo18722S() {
        C6939f mo18703f = this.f48729F.mo18703f();
        if (mo18703f != null) {
            if (!this.f48727S) {
                if (this.f48730G.m18796e()) {
                    ByteBuffer byteBuffer = mo18703f.f27786q;
                    byteBuffer.getClass();
                    byteBuffer.limit(0);
                    mo18703f.m9531b(4);
                    this.f48731H = this.f48729F.mo18698a();
                    return false;
                }
                ByteBuffer m18795d = this.f48730G.m18795d();
                if (m18795d != null) {
                    mo18703f.m12236h(m18795d.limit());
                    mo18703f.f27786q.put(m18795d).flip();
                    C11520p c11520p = this.f48730G;
                    MediaCodec.BufferInfo bufferInfo = c11520p.m18798g(false) ? c11520p.f49047a : null;
                    bufferInfo.getClass();
                    mo18703f.f27788s = bufferInfo.presentationTimeUs;
                    mo18703f.f22682n = bufferInfo.flags;
                    this.f48730G.m18801j();
                    this.f48727S = true;
                }
            }
            if (this.f48729F.mo18698a()) {
                this.f48727S = false;
                return true;
            }
        }
        return false;
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: T */
    public final void mo18723T(C4711s c4711s) {
        C10127h c10127h = this.f48725Q;
        LogSessionId logSessionId = this.f48726R;
        C11522q c11522q = (C11522q) c10127h.f43374n;
        c11522q.getClass();
        C11520p m18804a = c11522q.m18804a(AbstractC5619b.m9339l(c4711s), c4711s, null, false, logSessionId);
        c10127h.f43375o = m18804a.m18794c();
        this.f48730G = m18804a;
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: a0 */
    public final boolean mo18724a0(C6939f c6939f) {
        if (c6939f.m9532d(4)) {
            return false;
        }
        long j8 = c6939f.f27788s - this.f48728E;
        c6939f.f27788s = j8;
        if (this.f48730G == null || j8 >= 0) {
            return false;
        }
        c6939f.mo12234f();
        return true;
    }

    @Override // p279g2.InterfaceC7461s0, p279g2.InterfaceC7465u0
    public final String getName() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
