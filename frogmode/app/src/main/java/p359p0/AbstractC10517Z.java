package p359p0;

import android.graphics.Shader;
import p195W6.AbstractC5444k;
import p350o0.C10336f;

/* renamed from: p0.Z */
/* loaded from: classes.dex */
public abstract class AbstractC10517Z extends AbstractC10543s {

    /* renamed from: a */
    public Shader f44658a;

    /* renamed from: b */
    public long f44659b = 9205357640488583168L;

    @Override // p359p0.AbstractC10543s
    /* renamed from: a */
    public final void mo16938a(float f8, long j8, C10533i c10533i) {
        Shader shader = this.f44658a;
        if (shader == null || !C10336f.m16551a(this.f44659b, j8)) {
            if (C10336f.m16556f(j8)) {
                shader = null;
                this.f44658a = null;
                this.f44659b = 9205357640488583168L;
            } else {
                shader = mo16870b(j8);
                this.f44658a = shader;
                this.f44659b = j8;
            }
        }
        long m16893c = AbstractC10513V.m16893c(c10533i.f44692a.getColor());
        long j9 = C10548x.f44714b;
        if (!C10548x.m17062d(m16893c, j9)) {
            c10533i.m17035e(j9);
        }
        if (!AbstractC5444k.m9023c(c10533i.f44694c, shader)) {
            c10533i.m17038h(shader);
        }
        if (c10533i.f44692a.getAlpha() / 255.0f == f8) {
            return;
        }
        c10533i.m17033c(f8);
    }

    /* renamed from: b */
    public abstract Shader mo16870b(long j8);
}
