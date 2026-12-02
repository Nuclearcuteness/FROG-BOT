package p064H2;

import android.opengl.GLES20;
import android.util.Log;
import p159S4.C4115U0;
import p199X1.C5632o;

/* renamed from: H2.h */
/* loaded from: classes3.dex */
public final class C1428h {

    /* renamed from: i */
    public static final float[] f4963i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: j */
    public static final float[] f4964j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: k */
    public static final float[] f4965k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: a */
    public int f4966a;

    /* renamed from: b */
    public C1426f f4967b;

    /* renamed from: c */
    public C4115U0 f4968c;

    /* renamed from: d */
    public int f4969d;

    /* renamed from: e */
    public int f4970e;

    /* renamed from: f */
    public int f4971f;

    /* renamed from: g */
    public int f4972g;

    /* renamed from: h */
    public int f4973h;

    /* renamed from: b */
    public static boolean m3131b(C1427g c1427g) {
        C1426f[] c1426fArr = c1427g.f4959a.f4953a;
        if (c1426fArr.length == 1 && c1426fArr[0].f4955b == 0) {
            C1426f[] c1426fArr2 = c1427g.f4960b.f4953a;
            if (c1426fArr2.length == 1 && c1426fArr2[0].f4955b == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m3132a() {
        try {
            C4115U0 c4115u0 = new C4115U0("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f4968c = c4115u0;
            this.f4969d = GLES20.glGetUniformLocation(c4115u0.f15182n, "uMvpMatrix");
            this.f4970e = GLES20.glGetUniformLocation(this.f4968c.f15182n, "uTexMatrix");
            this.f4971f = this.f4968c.m7315r("aPosition");
            this.f4972g = this.f4968c.m7315r("aTexCoords");
            this.f4973h = GLES20.glGetUniformLocation(this.f4968c.f15182n, "uTexture");
        } catch (C5632o e3) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e3);
        }
    }
}
