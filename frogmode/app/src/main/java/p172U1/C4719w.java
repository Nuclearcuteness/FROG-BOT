package p172U1;

import android.opengl.GLES20;
import p199X1.AbstractC5619b;

/* renamed from: U1.w */
/* loaded from: classes3.dex */
public final class C4719w {

    /* renamed from: e */
    public static final C4719w f18688e = new C4719w(-1, -1, -1, -1);

    /* renamed from: a */
    public final int f18689a;

    /* renamed from: b */
    public final int f18690b;

    /* renamed from: c */
    public final int f18691c;

    /* renamed from: d */
    public final int f18692d;

    public C4719w(int i8, int i9, int i10, int i11) {
        this.f18689a = i8;
        this.f18690b = i9;
        this.f18691c = i10;
        this.f18692d = i11;
    }

    /* renamed from: a */
    public final void m7817a() {
        int i8 = this.f18689a;
        if (i8 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i8}, 0);
            AbstractC5619b.m9331d();
        }
        int i9 = this.f18690b;
        if (i9 != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i9}, 0);
            AbstractC5619b.m9331d();
        }
    }
}
