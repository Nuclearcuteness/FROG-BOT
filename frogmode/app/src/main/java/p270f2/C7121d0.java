package p270f2;

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
import p129P.AbstractC3489c;
import p159S4.C4115U0;
import p172U1.C4719w;
import p172U1.C4726z0;
import p172U1.InterfaceC4717v;
import p199X1.AbstractC5619b;
import p199X1.C5611A;
import p199X1.C5632o;

/* renamed from: f2.d0 */
/* loaded from: classes3.dex */
public final class C7121d0 extends AbstractC7114a {

    /* renamed from: h */
    public final C4115U0 f28650h;

    /* renamed from: i */
    public final C7135k0[] f28651i;

    /* renamed from: j */
    public int f28652j;

    public C7121d0(Context context, boolean z8) {
        super(2, z8);
        try {
            C4115U0 c4115u0 = new C4115U0(context, "shaders/vertex_shader_transformation_es2.glsl", "shaders/fragment_shader_transformation_es2.glsl");
            this.f28650h = c4115u0;
            float[] m9334g = AbstractC5619b.m9334g();
            c4115u0.m7297A("uTexTransformationMatrix", m9334g);
            c4115u0.m7297A("uTransformationMatrix", m9334g);
            c4115u0.m7297A("uRgbMatrix", m9334g);
            c4115u0.m7321y(AbstractC5619b.m9349v());
            this.f28651i = new C7135k0[2];
        } catch (C5632o | IOException e3) {
            throw C4726z0.m7823a(e3);
        }
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: a */
    public final void mo12425a() {
        try {
            this.f28617a.m5580d();
            try {
                GLES20.glDeleteProgram(this.f28650h.f15182n);
                AbstractC5619b.m9331d();
            } catch (C5632o e3) {
                throw new C4726z0(e3);
            }
        } catch (C5632o e8) {
            throw new C4726z0(e8);
        }
    }

    @Override // p270f2.AbstractC7114a
    /* renamed from: b */
    public final C5611A mo12453b(int i8, int i9) {
        return new C5611A(i8, i9);
    }

    @Override // p270f2.AbstractC7114a, p270f2.InterfaceC7100L
    public final void flush() {
        this.f28652j = 0;
        super.flush();
    }

    @Override // p270f2.AbstractC7114a, p270f2.InterfaceC7100L
    /* renamed from: g */
    public final void mo12431g(InterfaceC4717v interfaceC4717v, C4719w c4719w, long j8) {
        AbstractC3489c.m6426F(this.f28652j < 2);
        super.mo12431g(interfaceC4717v, c4719w, j8);
        int i8 = this.f28652j;
        this.f28652j = i8 + 1;
        ArrayDeque arrayDeque = (ArrayDeque) this.f28617a.f11528a;
        C4719w c4719w2 = arrayDeque.isEmpty() ? null : (C4719w) arrayDeque.getLast();
        c4719w2.getClass();
        this.f28651i[i8] = new C7135k0(c4719w2, j8);
    }

    @Override // p270f2.AbstractC7114a
    /* renamed from: h */
    public final void mo12454h(int i8, long j8) {
        C4115U0 c4115u0 = this.f28650h;
        try {
            GLES20.glUseProgram(c4115u0.f15182n);
            AbstractC5619b.m9331d();
            c4115u0.m7300D(i8, 0, "uTexSampler");
            c4115u0.m7308j();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (C5632o e3) {
            throw C4726z0.m7823a(e3);
        }
    }

    @Override // p270f2.AbstractC7114a, p270f2.InterfaceC7100L
    /* renamed from: j */
    public final void mo12434j() {
        for (int i8 = 0; i8 < this.f28652j; i8++) {
            super.mo12428d(this.f28651i[i8].f28710a);
        }
        this.f28652j = 0;
        super.mo12434j();
    }

    /* renamed from: k */
    public final void m12457k(long j8) {
        int i8 = this.f28652j;
        if (i8 >= 2) {
            C7135k0[] c7135k0Arr = this.f28651i;
            C7135k0 c7135k0 = c7135k0Arr[1];
            if (j8 < c7135k0.f28711b) {
                return;
            }
            C7135k0 c7135k02 = c7135k0Arr[0];
            c7135k0Arr[0] = c7135k0;
            this.f28652j = i8 - 1;
            super.mo12428d(c7135k02.f28710a);
        }
    }

    @Override // p270f2.AbstractC7114a, p270f2.InterfaceC7100L
    /* renamed from: d */
    public final void mo12428d(C4719w c4719w) {
    }
}
