package p385s0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p004A3.C0109A;
import p129P.AbstractC3487a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10514W;
import p359p0.AbstractC10526e;
import p359p0.C10524d;
import p359p0.C10546v;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.C10740b;

/* renamed from: s0.i */
/* loaded from: classes.dex */
public final class C10855i implements InterfaceC10852f {

    /* renamed from: b */
    public final C10546v f46188b;

    /* renamed from: c */
    public final C10740b f46189c;

    /* renamed from: d */
    public final RenderNode f46190d;

    /* renamed from: e */
    public long f46191e;

    /* renamed from: f */
    public Matrix f46192f;

    /* renamed from: g */
    public boolean f46193g;

    /* renamed from: h */
    public float f46194h;

    /* renamed from: i */
    public final int f46195i;

    /* renamed from: j */
    public float f46196j;

    /* renamed from: k */
    public float f46197k;

    /* renamed from: l */
    public float f46198l;

    /* renamed from: m */
    public float f46199m;

    /* renamed from: n */
    public float f46200n;

    /* renamed from: o */
    public long f46201o;

    /* renamed from: p */
    public long f46202p;

    /* renamed from: q */
    public float f46203q;

    /* renamed from: r */
    public float f46204r;

    /* renamed from: s */
    public float f46205s;

    /* renamed from: t */
    public float f46206t;

    /* renamed from: u */
    public boolean f46207u;

    /* renamed from: v */
    public boolean f46208v;

    /* renamed from: w */
    public boolean f46209w;

    /* renamed from: x */
    public AbstractC10514W f46210x;

    /* renamed from: y */
    public int f46211y;

    public C10855i() {
        C10546v c10546v = new C10546v();
        C10740b c10740b = new C10740b();
        this.f46188b = c10546v;
        this.f46189c = c10740b;
        RenderNode m17525b = AbstractC10854h.m17525b();
        this.f46190d = m17525b;
        this.f46191e = 0L;
        m17525b.setClipToBounds(false);
        m17543N(m17525b, 0);
        this.f46194h = 1.0f;
        this.f46195i = 3;
        this.f46196j = 1.0f;
        this.f46197k = 1.0f;
        long j8 = C10548x.f44714b;
        this.f46201o = j8;
        this.f46202p = j8;
        this.f46206t = 8.0f;
        this.f46211y = 0;
    }

    /* renamed from: N */
    public static void m17543N(RenderNode renderNode, int i8) {
        if (i8 == 1) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (i8 == 2) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: A */
    public final void mo17484A(int i8) {
        this.f46211y = i8;
        if (i8 != 1 && this.f46195i == 3 && this.f46210x == null) {
            m17543N(this.f46190d, i8);
        } else {
            m17543N(this.f46190d, 1);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: B */
    public final void mo17485B(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m, C10849c c10849c, C0109A c0109a) {
        RecordingCanvas beginRecording;
        C10740b c10740b = this.f46189c;
        beginRecording = this.f46190d.beginRecording();
        try {
            C10546v c10546v = this.f46188b;
            C10524d c10524d = c10546v.f44712a;
            Canvas canvas = c10524d.f44677a;
            c10524d.f44677a = beginRecording;
            C6491A c6491a = c10740b.f45701n;
            c6491a.m11285V(interfaceC6447b);
            c6491a.m11286W(enumC6458m);
            c6491a.f26215o = c10849c;
            c6491a.m11287X(this.f46191e);
            c6491a.m11284U(c10524d);
            c0109a.mo350c(c10740b);
            c10546v.f44712a.f44677a = canvas;
        } finally {
            this.f46190d.endRecording();
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: C */
    public final void mo17486C(long j8) {
        this.f46202p = j8;
        this.f46190d.setSpotShadowColor(AbstractC10513V.m16884E(j8));
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: D */
    public final Matrix mo17487D() {
        Matrix matrix = this.f46192f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f46192f = matrix;
        }
        this.f46190d.getMatrix(matrix);
        return matrix;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: E */
    public final float mo17488E() {
        return this.f46204r;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: F */
    public final float mo17489F() {
        return this.f46200n;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: G */
    public final float mo17490G() {
        return this.f46197k;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: H */
    public final void mo17491H(AbstractC10514W abstractC10514W) {
        this.f46210x = abstractC10514W;
        if (Build.VERSION.SDK_INT >= 31) {
            C10868v.f46255a.m17552a(this.f46190d, abstractC10514W);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: I */
    public final float mo17492I() {
        return this.f46205s;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: J */
    public final int mo17493J() {
        return this.f46195i;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: K */
    public final void mo17494K(long j8) {
        if (AbstractC10102f.m16065m0(j8)) {
            this.f46190d.resetPivot();
        } else {
            this.f46190d.setPivotX(C10333c.m16533f(j8));
            this.f46190d.setPivotY(C10333c.m16534g(j8));
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: L */
    public final long mo17495L() {
        return this.f46201o;
    }

    /* renamed from: M */
    public final void m17544M() {
        boolean z8 = this.f46207u;
        boolean z9 = false;
        boolean z10 = z8 && !this.f46193g;
        if (z8 && this.f46193g) {
            z9 = true;
        }
        if (z10 != this.f46208v) {
            this.f46208v = z10;
            this.f46190d.setClipToBounds(z10);
        }
        if (z9 != this.f46209w) {
            this.f46209w = z9;
            this.f46190d.setClipToOutline(z9);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: a */
    public final float mo17496a() {
        return this.f46194h;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: b */
    public final void mo17497b(float f8) {
        this.f46204r = f8;
        this.f46190d.setRotationY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: c */
    public final void mo17498c(float f8) {
        this.f46194h = f8;
        this.f46190d.setAlpha(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: d */
    public final float mo17499d() {
        return this.f46196j;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: e */
    public final void mo17500e(float f8) {
        this.f46205s = f8;
        this.f46190d.setRotationZ(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: f */
    public final void mo17501f(float f8) {
        this.f46199m = f8;
        this.f46190d.setTranslationY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: g */
    public final void mo17502g(float f8) {
        this.f46196j = f8;
        this.f46190d.setScaleX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: h */
    public final void mo17503h() {
        this.f46190d.discardDisplayList();
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: i */
    public final void mo17504i(float f8) {
        this.f46198l = f8;
        this.f46190d.setTranslationX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: j */
    public final void mo17505j(float f8) {
        this.f46197k = f8;
        this.f46190d.setScaleY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: k */
    public final void mo17506k(float f8) {
        this.f46200n = f8;
        this.f46190d.setElevation(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: l */
    public final void mo17507l(float f8) {
        this.f46206t = f8;
        this.f46190d.setCameraDistance(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: m */
    public final boolean mo17508m() {
        boolean hasDisplayList;
        hasDisplayList = this.f46190d.hasDisplayList();
        return hasDisplayList;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: n */
    public final void mo17509n(float f8) {
        this.f46203q = f8;
        this.f46190d.setRotationX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: o */
    public final float mo17510o() {
        return this.f46199m;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: p */
    public final AbstractC10514W mo17511p() {
        return this.f46210x;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: q */
    public final long mo17512q() {
        return this.f46202p;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: r */
    public final void mo17513r(long j8) {
        this.f46201o = j8;
        this.f46190d.setAmbientShadowColor(AbstractC10513V.m16884E(j8));
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: s */
    public final void mo17514s(Outline outline, long j8) {
        this.f46190d.setOutline(outline);
        this.f46193g = outline != null;
        m17544M();
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: t */
    public final void mo17515t(InterfaceC10545u interfaceC10545u) {
        AbstractC10526e.m17021b(interfaceC10545u).drawRenderNode(this.f46190d);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: u */
    public final float mo17516u() {
        return this.f46206t;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: v */
    public final void mo17517v(int i8, long j8, int i9) {
        this.f46190d.setPosition(i8, i9, ((int) (j8 >> 32)) + i8, ((int) (4294967295L & j8)) + i9);
        this.f46191e = AbstractC3487a.m6335h0(j8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: w */
    public final float mo17518w() {
        return this.f46198l;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: x */
    public final void mo17519x(boolean z8) {
        this.f46207u = z8;
        m17544M();
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: y */
    public final int mo17520y() {
        return this.f46211y;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: z */
    public final float mo17521z() {
        return this.f46203q;
    }
}
