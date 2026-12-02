package p270f2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Build;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p129P.AbstractC3489c;
import p159S4.C4115U0;
import p172U1.C4689h;
import p172U1.C4726z0;
import p199X1.AbstractC5619b;
import p199X1.C5611A;
import p199X1.C5631n;
import p199X1.C5632o;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: f2.l */
/* loaded from: classes3.dex */
public final class C7136l extends AbstractC7114a implements InterfaceC7089A, InterfaceC7119c0 {

    /* renamed from: w */
    public static final C8354n0 f28712w;

    /* renamed from: x */
    public static final float[] f28713x;

    /* renamed from: y */
    public static final float[] f28714y;

    /* renamed from: h */
    public final C4115U0 f28715h;

    /* renamed from: i */
    public final AbstractC8318Q f28716i;

    /* renamed from: j */
    public final AbstractC8318Q f28717j;

    /* renamed from: k */
    public final boolean f28718k;

    /* renamed from: l */
    public final float[][] f28719l;

    /* renamed from: m */
    public final float[][] f28720m;

    /* renamed from: n */
    public final float[] f28721n;

    /* renamed from: o */
    public final float[] f28722o;

    /* renamed from: p */
    public final float[] f28723p;

    /* renamed from: q */
    public final int f28724q;

    /* renamed from: r */
    public C8354n0 f28725r;

    /* renamed from: s */
    public Gainmap f28726s;

    /* renamed from: t */
    public int f28727t;

    /* renamed from: u */
    public boolean f28728u;

    /* renamed from: v */
    public boolean f28729v;

    static {
        C8316O c8316o = AbstractC8318Q.f35904n;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        AbstractC8367u.m13977e(objArr);
        f28712w = AbstractC8318Q.m13920n(4, objArr);
        f28713x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        f28714y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public C7136l(C4115U0 c4115u0, AbstractC8318Q abstractC8318Q, AbstractC8318Q abstractC8318Q2, boolean z8) {
        super(1, z8);
        this.f28715h = c4115u0;
        this.f28716i = abstractC8318Q;
        this.f28717j = abstractC8318Q2;
        this.f28718k = z8;
        int[] iArr = {abstractC8318Q.size(), 16};
        Class cls = Float.TYPE;
        this.f28719l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.f28720m = (float[][]) Array.newInstance((Class<?>) cls, abstractC8318Q2.size(), 16);
        this.f28721n = AbstractC5619b.m9334g();
        this.f28722o = AbstractC5619b.m9334g();
        this.f28723p = new float[16];
        this.f28725r = f28712w;
        this.f28727t = -1;
        int i8 = 9729;
        for (int i9 = 0; i9 < abstractC8318Q.size(); i9++) {
            i8 = Math.max(i8, ((InterfaceC7104P) abstractC8318Q.get(i9)).mo12444e());
        }
        this.f28724q = i8;
    }

    /* renamed from: k */
    public static C7136l m12468k(Context context, C8354n0 c8354n0, AbstractC8318Q abstractC8318Q, boolean z8) {
        return new C7136l(m12470m(context, "shaders/vertex_shader_transformation_es2.glsl", abstractC8318Q.isEmpty() ? "shaders/fragment_shader_copy_es2.glsl" : "shaders/fragment_shader_transformation_es2.glsl"), AbstractC8318Q.m13922p(c8354n0), AbstractC8318Q.m13922p(abstractC8318Q), z8);
    }

    /* renamed from: l */
    public static C7136l m12469l(Context context, C8354n0 c8354n0, List list, C4689h c4689h, int i8) {
        boolean m7773g = C4689h.m7773g(c4689h);
        boolean z8 = i8 == 2;
        C4115U0 m12470m = m12470m(context, m7773g ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl", m7773g ? "shaders/fragment_shader_oetf_es3.glsl" : z8 ? "shaders/fragment_shader_transformation_sdr_oetf_es2.glsl" : list.isEmpty() ? "shaders/fragment_shader_copy_es2.glsl" : "shaders/fragment_shader_transformation_es2.glsl");
        int i9 = c4689h.f18349c;
        if (m7773g) {
            AbstractC3489c.m6489z(i9 == 7 || i9 == 6);
            m12470m.m7299C(i9, "uOutputColorTransfer");
        } else if (z8) {
            AbstractC3489c.m6489z(i9 == 3 || i9 == 10);
            m12470m.m7299C(i9, "uOutputColorTransfer");
        }
        return new C7136l(m12470m, AbstractC8318Q.m13922p(c8354n0), AbstractC8318Q.m13922p(list), m7773g);
    }

    /* renamed from: m */
    public static C4115U0 m12470m(Context context, String str, String str2) {
        try {
            C4115U0 c4115u0 = new C4115U0(context, str, str2);
            c4115u0.m7297A("uTexTransformationMatrix", AbstractC5619b.m9334g());
            return c4115u0;
        } catch (C5632o | IOException e3) {
            throw new C4726z0(e3);
        }
    }

    /* renamed from: n */
    public static C7136l m12471n(C4115U0 c4115u0, C4689h c4689h, C4689h c4689h2, C8354n0 c8354n0) {
        boolean m7773g = C4689h.m7773g(c4689h);
        int i8 = c4689h.f18347a;
        boolean z8 = (i8 == 1 || i8 == 2) && c4689h2.f18347a == 6;
        int i9 = c4689h2.f18349c;
        if (m7773g) {
            if (i9 == 3) {
                i9 = 10;
            }
            AbstractC3489c.m6489z(i9 == 1 || i9 == 10 || i9 == 6 || i9 == 7);
            c4115u0.m7299C(i9, "uOutputColorTransfer");
        } else if (z8) {
            AbstractC3489c.m6489z(i9 == 1 || i9 == 6 || i9 == 7);
            c4115u0.m7299C(i9, "uOutputColorTransfer");
        } else {
            c4115u0.m7299C(0, "uSdrWorkingColorSpace");
            AbstractC3489c.m6489z(i9 == 3 || i9 == 1);
            c4115u0.m7299C(i9, "uOutputColorTransfer");
        }
        return new C7136l(c4115u0, c8354n0, C8354n0.f35980q, m7773g || z8);
    }

    /* renamed from: q */
    public static boolean m12472q(float[][] fArr, float[][] fArr2) {
        boolean z8 = false;
        for (int i8 = 0; i8 < fArr.length; i8++) {
            float[] fArr3 = fArr[i8];
            float[] fArr4 = fArr2[i8];
            if (!Arrays.equals(fArr3, fArr4)) {
                AbstractC3489c.m6425E("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z8 = true;
            }
        }
        return z8;
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: a */
    public final void mo12425a() {
        try {
            this.f28617a.m5580d();
            try {
                GLES20.glDeleteProgram(this.f28715h.f15182n);
                AbstractC5619b.m9331d();
                int i8 = this.f28727t;
                if (i8 != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i8}, 0);
                    AbstractC5619b.m9331d();
                }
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
        return AbstractC7105Q.m12448c(i8, i9, this.f28716i);
    }

    @Override // p270f2.AbstractC7114a
    /* renamed from: h */
    public final void mo12454h(int i8, long j8) {
        boolean z8;
        C4115U0 c4115u0 = this.f28715h;
        AbstractC8318Q abstractC8318Q = this.f28717j;
        int[] iArr = {abstractC8318Q.size(), 16};
        int i9 = 0;
        Class cls = Float.TYPE;
        float[][] fArr = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (abstractC8318Q.size() > 0) {
            abstractC8318Q.get(0).getClass();
            throw new ClassCastException();
        }
        boolean m12472q = m12472q(this.f28720m, fArr);
        float[] fArr2 = this.f28722o;
        if (m12472q) {
            Matrix.setIdentityM(fArr2, 0);
            if (abstractC8318Q.size() > 0) {
                abstractC8318Q.get(0).getClass();
                throw new ClassCastException();
            }
            z8 = true;
        } else {
            z8 = false;
        }
        AbstractC8318Q abstractC8318Q2 = this.f28716i;
        float[][] fArr3 = (float[][]) Array.newInstance((Class<?>) cls, abstractC8318Q2.size(), 16);
        for (int i10 = 0; i10 < abstractC8318Q2.size(); i10++) {
            fArr3[i10] = ((InterfaceC7104P) abstractC8318Q2.get(i10)).mo12443c(j8);
        }
        float[][] fArr4 = this.f28719l;
        boolean m12472q2 = m12472q(fArr4, fArr3);
        float[] fArr5 = this.f28721n;
        if (m12472q2) {
            Matrix.setIdentityM(fArr5, 0);
            this.f28725r = f28712w;
            int length = fArr4.length;
            int i11 = 0;
            while (true) {
                float[] fArr6 = this.f28723p;
                if (i11 >= length) {
                    Matrix.invertM(fArr6, 0, fArr5, 0);
                    this.f28725r = AbstractC7105Q.m12450e(fArr6, this.f28725r);
                    break;
                }
                float[] fArr7 = fArr4[i11];
                Matrix.multiplyMM(fArr6, 0, fArr7, 0, this.f28721n, 0);
                System.arraycopy(fArr6, i9, fArr5, i9, fArr6.length);
                C8354n0 m12450e = AbstractC7105Q.m12450e(fArr7, this.f28725r);
                AbstractC3489c.m6488y("A polygon must have at least 3 vertices.", m12450e.f35982p >= 3);
                int i12 = 4;
                C8315N c8315n = new C8315N(4);
                c8315n.m13908e(m12450e);
                float[][] fArr8 = AbstractC7105Q.f28576a;
                int i13 = 0;
                while (i13 < 6) {
                    float[] fArr9 = fArr8[i13];
                    C8354n0 m13918i = c8315n.m13918i();
                    C8315N c8315n2 = new C8315N(i12);
                    for (int i14 = 0; i14 < m13918i.f35982p; i14++) {
                        float[] fArr10 = (float[]) m13918i.get(i14);
                        float[] fArr11 = (float[]) m13918i.get(((r5 + i14) - 1) % m13918i.f35982p);
                        if (AbstractC7105Q.m12449d(fArr10, fArr9)) {
                            if (!AbstractC7105Q.m12449d(fArr11, fArr9)) {
                                float[] m12447b = AbstractC7105Q.m12447b(fArr9, fArr9, fArr11, fArr10);
                                if (!Arrays.equals(fArr10, m12447b)) {
                                    c8315n2.m13904a(m12447b);
                                }
                            }
                            c8315n2.m13904a(fArr10);
                        } else if (AbstractC7105Q.m12449d(fArr11, fArr9)) {
                            float[] m12447b2 = AbstractC7105Q.m12447b(fArr9, fArr9, fArr11, fArr10);
                            if (!Arrays.equals(fArr11, m12447b2)) {
                                c8315n2.m13904a(m12447b2);
                            }
                        }
                    }
                    i13++;
                    c8315n = c8315n2;
                    i12 = 4;
                }
                C8354n0 m13918i2 = c8315n.m13918i();
                this.f28725r = m13918i2;
                if (m13918i2.f35982p < 3) {
                    break;
                }
                i11++;
                i9 = 0;
            }
            i9 = 1;
        }
        boolean z9 = z8 || i9 != 0;
        if (this.f28725r.f35982p < 3) {
            return;
        }
        if (this.f28728u && !z9 && this.f28729v) {
            return;
        }
        try {
            GLES20.glUseProgram(c4115u0.f15182n);
            AbstractC5619b.m9331d();
            m12474p();
            int i15 = this.f28724q;
            HashMap hashMap = (HashMap) c4115u0.f15187s;
            C5631n c5631n = (C5631n) hashMap.get("uTexSampler");
            c5631n.getClass();
            c5631n.f22502e = i8;
            c5631n.f22503f = 0;
            c5631n.f22504g = i15;
            c4115u0.m7297A("uTransformationMatrix", fArr5);
            C5631n c5631n2 = (C5631n) hashMap.get("uRgbMatrix");
            if (c5631n2 != null) {
                System.arraycopy(fArr2, 0, c5631n2.f22500c, 0, fArr2.length);
            }
            C8354n0 c8354n0 = this.f28725r;
            float[] fArr12 = new float[c8354n0.f35982p * 4];
            for (int i16 = 0; i16 < c8354n0.f35982p; i16++) {
                System.arraycopy(c8354n0.get(i16), 0, fArr12, i16 * 4, 4);
            }
            c4115u0.m7321y(fArr12);
            c4115u0.m7308j();
            GLES20.glDrawArrays(6, 0, this.f28725r.f35982p);
            AbstractC5619b.m9331d();
            this.f28729v = true;
        } catch (C5632o e3) {
            throw new C4726z0(e3);
        }
    }

    @Override // p270f2.AbstractC7114a
    /* renamed from: i */
    public final boolean mo12455i() {
        return (this.f28729v && this.f28728u) ? false : true;
    }

    /* renamed from: o */
    public final void m12473o(Gainmap gainmap) {
        Bitmap gainmapContents;
        Bitmap gainmapContents2;
        float[] gamma;
        float[] gamma2;
        float[] ratioMax;
        float[] ratioMax2;
        float[] ratioMin;
        float[] ratioMin2;
        float[] epsilonHdr;
        float[] epsilonHdr2;
        float[] epsilonSdr;
        float[] epsilonSdr2;
        float displayRatioForFullHdr;
        float displayRatioForFullHdr2;
        float minDisplayRatioForHdrTransition;
        float minDisplayRatioForHdrTransition2;
        Bitmap gainmapContents3;
        Bitmap gainmapContents4;
        Bitmap gainmapContents5;
        Bitmap gainmapContents6;
        if (this.f28718k) {
            Gainmap gainmap2 = this.f28726s;
            if (gainmap2 != null) {
                gamma = gainmap2.getGamma();
                gamma2 = gainmap.getGamma();
                if (gamma == gamma2) {
                    ratioMax = gainmap2.getRatioMax();
                    ratioMax2 = gainmap.getRatioMax();
                    if (ratioMax == ratioMax2) {
                        ratioMin = gainmap2.getRatioMin();
                        ratioMin2 = gainmap.getRatioMin();
                        if (ratioMin == ratioMin2) {
                            epsilonHdr = gainmap2.getEpsilonHdr();
                            epsilonHdr2 = gainmap.getEpsilonHdr();
                            if (epsilonHdr == epsilonHdr2) {
                                epsilonSdr = gainmap2.getEpsilonSdr();
                                epsilonSdr2 = gainmap.getEpsilonSdr();
                                if (epsilonSdr == epsilonSdr2) {
                                    displayRatioForFullHdr = gainmap2.getDisplayRatioForFullHdr();
                                    displayRatioForFullHdr2 = gainmap.getDisplayRatioForFullHdr();
                                    if (displayRatioForFullHdr == displayRatioForFullHdr2) {
                                        minDisplayRatioForHdrTransition = gainmap2.getMinDisplayRatioForHdrTransition();
                                        minDisplayRatioForHdrTransition2 = gainmap.getMinDisplayRatioForHdrTransition();
                                        if (minDisplayRatioForHdrTransition == minDisplayRatioForHdrTransition2) {
                                            gainmapContents3 = gainmap2.getGainmapContents();
                                            gainmapContents4 = gainmap.getGainmapContents();
                                            if (gainmapContents3 == gainmapContents4) {
                                                gainmapContents5 = gainmap2.getGainmapContents();
                                                int generationId = gainmapContents5.getGenerationId();
                                                gainmapContents6 = gainmap.getGainmapContents();
                                                if (generationId == gainmapContents6.getGenerationId()) {
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.f28729v = false;
            this.f28726s = gainmap;
            int i8 = this.f28727t;
            if (i8 != -1) {
                gainmapContents = gainmap.getGainmapContents();
                AbstractC5619b.m9328a(gainmapContents.getWidth(), gainmapContents.getHeight());
                AbstractC5619b.m9329b(3553, i8, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                AbstractC5619b.m9331d();
                return;
            }
            gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            AbstractC5619b.m9331d();
            int i9 = iArr[0];
            AbstractC5619b.m9328a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            AbstractC5619b.m9329b(3553, i9, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            AbstractC5619b.m9331d();
            this.f28727t = i9;
        }
    }

    /* renamed from: p */
    public final void m12474p() {
        Bitmap gainmapContents;
        float[] gamma;
        int i8;
        float[] ratioMin;
        float[] ratioMax;
        float[] epsilonSdr;
        float[] epsilonHdr;
        float displayRatioForFullHdr;
        float minDisplayRatioForHdrTransition;
        float[] ratioMax2;
        float[] ratioMin2;
        if (this.f28726s == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 34) {
            throw new IllegalStateException("Gainmaps not supported under API 34.");
        }
        int i9 = this.f28727t;
        C4115U0 c4115u0 = this.f28715h;
        c4115u0.m7300D(i9, 1, "uGainmapTexSampler");
        Gainmap gainmap = this.f28726s;
        gainmapContents = gainmap.getGainmapContents();
        int i10 = gainmapContents.getConfig() == Bitmap.Config.ALPHA_8 ? 1 : 0;
        gamma = gainmap.getGamma();
        int i11 = (gamma[0] == 1.0f && gamma[1] == 1.0f && gamma[2] == 1.0f) ? 1 : 0;
        if (AbstractC7105Q.m12446a(gamma)) {
            ratioMax2 = gainmap.getRatioMax();
            if (AbstractC7105Q.m12446a(ratioMax2)) {
                ratioMin2 = gainmap.getRatioMin();
                if (AbstractC7105Q.m12446a(ratioMin2)) {
                    i8 = 1;
                    c4115u0.m7299C(i10, "uGainmapIsAlpha");
                    c4115u0.m7299C(i11, "uNoGamma");
                    c4115u0.m7299C(i8, "uSingleChannel");
                    ratioMin = gainmap.getRatioMin();
                    c4115u0.m7297A("uLogRatioMin", new float[]{(float) Math.log(ratioMin[0]), (float) Math.log(ratioMin[1]), (float) Math.log(ratioMin[2])});
                    ratioMax = gainmap.getRatioMax();
                    c4115u0.m7297A("uLogRatioMax", new float[]{(float) Math.log(ratioMax[0]), (float) Math.log(ratioMax[1]), (float) Math.log(ratioMax[2])});
                    epsilonSdr = gainmap.getEpsilonSdr();
                    c4115u0.m7297A("uEpsilonSdr", epsilonSdr);
                    epsilonHdr = gainmap.getEpsilonHdr();
                    c4115u0.m7297A("uEpsilonHdr", epsilonHdr);
                    c4115u0.m7297A("uGainmapGamma", gamma);
                    displayRatioForFullHdr = gainmap.getDisplayRatioForFullHdr();
                    c4115u0.m7322z(displayRatioForFullHdr, "uDisplayRatioHdr");
                    minDisplayRatioForHdrTransition = gainmap.getMinDisplayRatioForHdrTransition();
                    c4115u0.m7322z(minDisplayRatioForHdrTransition, "uDisplayRatioSdr");
                    AbstractC5619b.m9331d();
                }
            }
        }
        i8 = 0;
        c4115u0.m7299C(i10, "uGainmapIsAlpha");
        c4115u0.m7299C(i11, "uNoGamma");
        c4115u0.m7299C(i8, "uSingleChannel");
        ratioMin = gainmap.getRatioMin();
        c4115u0.m7297A("uLogRatioMin", new float[]{(float) Math.log(ratioMin[0]), (float) Math.log(ratioMin[1]), (float) Math.log(ratioMin[2])});
        ratioMax = gainmap.getRatioMax();
        c4115u0.m7297A("uLogRatioMax", new float[]{(float) Math.log(ratioMax[0]), (float) Math.log(ratioMax[1]), (float) Math.log(ratioMax[2])});
        epsilonSdr = gainmap.getEpsilonSdr();
        c4115u0.m7297A("uEpsilonSdr", epsilonSdr);
        epsilonHdr = gainmap.getEpsilonHdr();
        c4115u0.m7297A("uEpsilonHdr", epsilonHdr);
        c4115u0.m7297A("uGainmapGamma", gamma);
        displayRatioForFullHdr = gainmap.getDisplayRatioForFullHdr();
        c4115u0.m7322z(displayRatioForFullHdr, "uDisplayRatioHdr");
        minDisplayRatioForHdrTransition = gainmap.getMinDisplayRatioForHdrTransition();
        c4115u0.m7322z(minDisplayRatioForHdrTransition, "uDisplayRatioSdr");
        AbstractC5619b.m9331d();
    }
}
