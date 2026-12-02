package p270f2;

import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.support.v4.media.session.C6062z;
import p095L.C2770w;
import p118N5.C3192l;
import p159S4.C4115U0;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5632o;

/* renamed from: f2.n */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7140n implements InterfaceC7145p0 {

    /* renamed from: a */
    public final /* synthetic */ int f28736a;

    /* renamed from: b */
    public final /* synthetic */ C7148r f28737b;

    public /* synthetic */ C7140n(C7148r c7148r, int i8) {
        this.f28736a = i8;
        this.f28737b = c7148r;
    }

    @Override // p270f2.InterfaceC7145p0
    public final void run() {
        switch (this.f28736a) {
            case 0:
                C7148r c7148r = this.f28737b;
                c7148r.getClass();
                try {
                    C6062z c6062z = (C6062z) c7148r.f28755f;
                    c6062z.getClass();
                    try {
                        C4115U0 c4115u0 = (C4115U0) c6062z.f24123p;
                        if (c4115u0 != null) {
                            GLES20.glDeleteProgram(c4115u0.f15182n);
                            AbstractC5619b.m9331d();
                        }
                    } catch (C5632o e3) {
                        AbstractC5622e.m9358e("CompositorGlProgram", "Error releasing GL Program", e3);
                    }
                    ((C3192l) c7148r.f28758i).m5580d();
                    AbstractC5619b.m9341n((EGLDisplay) c7148r.f28763n, (EGLSurface) c7148r.f28764o);
                    break;
                } catch (C5632o e8) {
                    AbstractC5622e.m9358e("DefaultVideoCompositor", "Error releasing GL resources", e8);
                    return;
                }
            case 1:
                this.f28737b.m12484c();
                break;
            default:
                C7148r c7148r2 = this.f28737b;
                c7148r2.getClass();
                EGLDisplay m9347t = AbstractC5619b.m9347t();
                c7148r2.f28763n = m9347t;
                int[] iArr = AbstractC5619b.f22461b;
                C2770w c2770w = (C2770w) c7148r2.f28754e;
                c7148r2.f28764o = c2770w.mo5054l(c2770w.mo5049g(m9347t, 2, iArr), (EGLDisplay) c7148r2.f28763n);
                break;
        }
    }
}
