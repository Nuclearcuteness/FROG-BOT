package p154S;

import android.view.View;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;
import p000A.C0015p;
import p001A0.C0020b;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p247c4.C6496e;
import p359p0.AbstractC10526e;
import p359p0.InterfaceC10545u;

/* renamed from: S.b */
/* loaded from: classes.dex */
public final class C4009b extends AbstractC4030w implements InterfaceC4026s {

    /* renamed from: J */
    public C4025r f14732J;

    /* renamed from: K */
    public C4027t f14733K;

    @Override // p154S.AbstractC4030w
    /* renamed from: B0 */
    public final void mo7191B0(C0015p c0015p) {
        C4027t c4027t = this.f14733K;
        if (c4027t != null) {
            c4027t.m7203d();
        }
    }

    @Override // p154S.InterfaceC4026s
    /* renamed from: Z */
    public final void mo7189Z() {
        this.f14733K = null;
        AbstractC1382g.m3009j(this);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        C4025r c4025r = this.f14732J;
        if (c4025r != null) {
            mo7189Z();
            C6496e c6496e = c4025r.f14782p;
            C4027t c4027t = (C4027t) ((LinkedHashMap) c6496e.f26225n).get(this);
            if (c4027t != null) {
                c4027t.m7202c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c6496e.f26225n;
                C4027t c4027t2 = (C4027t) linkedHashMap.get(this);
                if (c4027t2 != null) {
                }
                linkedHashMap.remove(this);
                c4025r.f14781o.add(c4027t);
            }
        }
    }

    @Override // p154S.AbstractC4030w
    /* renamed from: y0 */
    public final void mo7192y0(C0015p c0015p, long j8, float f8) {
        C4025r c4025r = this.f14732J;
        if (c4025r == null) {
            c4025r = AbstractC4003A.m7186a(AbstractC4003A.m7187b((View) AbstractC1382g.m3005f(this, AndroidCompositionLocals_androidKt.f24552f)));
            this.f14732J = c4025r;
            AbstractC5444k.m9025e(c4025r);
        }
        C4027t m7199a = c4025r.m7199a(this);
        int m9570M = AbstractC5779a.m9570M(f8);
        long m7511a = this.f14797C.m7511a();
        this.f14798D.mo15a();
        m7199a.m7201b(c0015p, this.f14795A, j8, m9570M, m7511a, 0.1f, new C0020b(19, this));
        this.f14733K = m7199a;
        AbstractC1382g.m3009j(this);
    }

    @Override // p154S.AbstractC4030w
    /* renamed from: z0 */
    public final void mo7193z0(C1353I c1353i) {
        InterfaceC10545u m11306w = c1353i.f4678m.f45701n.m11306w();
        C4027t c4027t = this.f14733K;
        if (c4027t != null) {
            long j8 = this.f14801G;
            long m7511a = this.f14797C.m7511a();
            this.f14798D.mo15a();
            c4027t.m7204e(j8, m7511a, 0.1f);
            c4027t.draw(AbstractC10526e.m17021b(m11306w));
        }
    }
}
