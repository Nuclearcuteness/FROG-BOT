package p070I0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p008B.C0208P;
import p009B0.AbstractC0289f;
import p359p0.C10524d;
import p359p0.C10542r;
import p359p0.C10546v;
import p359p0.InterfaceC10511T;

/* renamed from: I0.U0 */
/* loaded from: classes3.dex */
public final class C1574U0 implements InterfaceC1658y0 {

    /* renamed from: a */
    public final RenderNode f5535a = AbstractC0289f.m655d();

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: A */
    public final void mo3411A(float f8) {
        this.f5535a.setElevation(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: B */
    public final int mo3412B() {
        int right;
        right = this.f5535a.getRight();
        return right;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: C */
    public final boolean mo3413C() {
        boolean clipToOutline;
        clipToOutline = this.f5535a.getClipToOutline();
        return clipToOutline;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: D */
    public final void mo3414D(int i8) {
        this.f5535a.offsetTopAndBottom(i8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: E */
    public final void mo3415E(boolean z8) {
        this.f5535a.setClipToOutline(z8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: F */
    public final void mo3416F(int i8) {
        RenderNode renderNode = this.f5535a;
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

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: G */
    public final void mo3417G(C10542r c10542r) {
        if (Build.VERSION.SDK_INT >= 31) {
            C1576V0.f5537a.m3480a(this.f5535a, c10542r);
        }
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: H */
    public final void mo3418H(Outline outline) {
        this.f5535a.setOutline(outline);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: I */
    public final void mo3419I(int i8) {
        this.f5535a.setSpotShadowColor(i8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: J */
    public final boolean mo3420J() {
        boolean hasOverlappingRendering;
        hasOverlappingRendering = this.f5535a.setHasOverlappingRendering(true);
        return hasOverlappingRendering;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: K */
    public final void mo3421K(Matrix matrix) {
        this.f5535a.getMatrix(matrix);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: L */
    public final float mo3422L() {
        float elevation;
        elevation = this.f5535a.getElevation();
        return elevation;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: a */
    public final float mo3423a() {
        float alpha;
        alpha = this.f5535a.getAlpha();
        return alpha;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: b */
    public final void mo3424b(float f8) {
        this.f5535a.setRotationY(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: c */
    public final void mo3425c(float f8) {
        this.f5535a.setAlpha(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: d */
    public final int mo3426d() {
        int height;
        height = this.f5535a.getHeight();
        return height;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: e */
    public final void mo3427e(float f8) {
        this.f5535a.setRotationZ(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: f */
    public final void mo3428f(float f8) {
        this.f5535a.setTranslationY(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: g */
    public final void mo3429g(float f8) {
        this.f5535a.setScaleX(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: h */
    public final void mo3430h() {
        this.f5535a.discardDisplayList();
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: i */
    public final void mo3431i(float f8) {
        this.f5535a.setTranslationX(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: j */
    public final void mo3432j(float f8) {
        this.f5535a.setScaleY(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: k */
    public final int mo3433k() {
        int width;
        width = this.f5535a.getWidth();
        return width;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: l */
    public final void mo3434l(float f8) {
        this.f5535a.setCameraDistance(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: m */
    public final boolean mo3435m() {
        boolean hasDisplayList;
        hasDisplayList = this.f5535a.hasDisplayList();
        return hasDisplayList;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: n */
    public final void mo3436n(float f8) {
        this.f5535a.setRotationX(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: o */
    public final void mo3437o(int i8) {
        this.f5535a.offsetLeftAndRight(i8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: p */
    public final int mo3438p() {
        int bottom;
        bottom = this.f5535a.getBottom();
        return bottom;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: q */
    public final boolean mo3439q() {
        boolean clipToBounds;
        clipToBounds = this.f5535a.getClipToBounds();
        return clipToBounds;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: r */
    public final void mo3440r(Canvas canvas) {
        canvas.drawRenderNode(this.f5535a);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: s */
    public final int mo3441s() {
        int top;
        top = this.f5535a.getTop();
        return top;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: t */
    public final int mo3442t() {
        int left;
        left = this.f5535a.getLeft();
        return left;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: u */
    public final void mo3443u(float f8) {
        this.f5535a.setPivotX(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: v */
    public final void mo3444v(boolean z8) {
        this.f5535a.setClipToBounds(z8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: w */
    public final boolean mo3445w(int i8, int i9, int i10, int i11) {
        boolean position;
        position = this.f5535a.setPosition(i8, i9, i10, i11);
        return position;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: x */
    public final void mo3446x(int i8) {
        this.f5535a.setAmbientShadowColor(i8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: y */
    public final void mo3447y(float f8) {
        this.f5535a.setPivotY(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: z */
    public final void mo3448z(C10546v c10546v, InterfaceC10511T interfaceC10511T, C0208P c0208p) {
        RecordingCanvas beginRecording;
        beginRecording = this.f5535a.beginRecording();
        C10524d c10524d = c10546v.f44712a;
        Canvas canvas = c10524d.f44677a;
        c10524d.f44677a = beginRecording;
        if (interfaceC10511T != null) {
            c10524d.mo17011m();
            c10524d.mo17001c(interfaceC10511T);
        }
        c0208p.mo350c(c10524d);
        if (interfaceC10511T != null) {
            c10524d.mo17009k();
        }
        c10546v.f44712a.f44677a = canvas;
        this.f5535a.endRecording();
    }
}
