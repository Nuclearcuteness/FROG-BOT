package p070I0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import p008B.C0208P;
import p359p0.C10524d;
import p359p0.C10542r;
import p359p0.C10546v;
import p359p0.InterfaceC10511T;

/* renamed from: I0.T0 */
/* loaded from: classes3.dex */
public final class C1572T0 implements InterfaceC1658y0 {

    /* renamed from: g */
    public static boolean f5528g = true;

    /* renamed from: a */
    public final RenderNode f5529a;

    /* renamed from: b */
    public int f5530b;

    /* renamed from: c */
    public int f5531c;

    /* renamed from: d */
    public int f5532d;

    /* renamed from: e */
    public int f5533e;

    /* renamed from: f */
    public boolean f5534f;

    public C1572T0(C1660z c1660z) {
        RenderNode create = RenderNode.create("Compose", c1660z);
        this.f5529a = create;
        if (f5528g) {
            create.setScaleX(create.getScaleX());
            create.setScaleY(create.getScaleY());
            create.setTranslationX(create.getTranslationX());
            create.setTranslationY(create.getTranslationY());
            create.setElevation(create.getElevation());
            create.setRotation(create.getRotation());
            create.setRotationX(create.getRotationX());
            create.setRotationY(create.getRotationY());
            create.setCameraDistance(create.getCameraDistance());
            create.setPivotX(create.getPivotX());
            create.setPivotY(create.getPivotY());
            create.setClipToOutline(create.getClipToOutline());
            create.setClipToBounds(false);
            create.setAlpha(create.getAlpha());
            create.isValid();
            create.setLeftTopRightBottom(0, 0, 0, 0);
            create.offsetLeftAndRight(0);
            create.offsetTopAndBottom(0);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 28) {
                C1587a1 c1587a1 = C1587a1.f5599a;
                c1587a1.m3509c(create, c1587a1.m3507a(create));
                c1587a1.m3510d(create, c1587a1.m3508b(create));
            }
            if (i8 >= 24) {
                C1584Z0.f5587a.m3498a(create);
            } else {
                C1582Y0.f5585a.m3497a(create);
            }
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
            f5528g = false;
        }
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: A */
    public final void mo3411A(float f8) {
        this.f5529a.setElevation(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: B */
    public final int mo3412B() {
        return this.f5532d;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: C */
    public final boolean mo3413C() {
        return this.f5529a.getClipToOutline();
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: D */
    public final void mo3414D(int i8) {
        this.f5531c += i8;
        this.f5533e += i8;
        this.f5529a.offsetTopAndBottom(i8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: E */
    public final void mo3415E(boolean z8) {
        this.f5529a.setClipToOutline(z8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: F */
    public final void mo3416F(int i8) {
        if (i8 == 1) {
            this.f5529a.setLayerType(2);
            this.f5529a.setHasOverlappingRendering(true);
        } else if (i8 == 2) {
            this.f5529a.setLayerType(0);
            this.f5529a.setHasOverlappingRendering(false);
        } else {
            this.f5529a.setLayerType(0);
            this.f5529a.setHasOverlappingRendering(true);
        }
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: H */
    public final void mo3418H(Outline outline) {
        this.f5529a.setOutline(outline);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: I */
    public final void mo3419I(int i8) {
        if (Build.VERSION.SDK_INT >= 28) {
            C1587a1.f5599a.m3510d(this.f5529a, i8);
        }
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: J */
    public final boolean mo3420J() {
        return this.f5529a.setHasOverlappingRendering(true);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: K */
    public final void mo3421K(Matrix matrix) {
        this.f5529a.getMatrix(matrix);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: L */
    public final float mo3422L() {
        return this.f5529a.getElevation();
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: a */
    public final float mo3423a() {
        return this.f5529a.getAlpha();
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: b */
    public final void mo3424b(float f8) {
        this.f5529a.setRotationY(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: c */
    public final void mo3425c(float f8) {
        this.f5529a.setAlpha(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: d */
    public final int mo3426d() {
        return this.f5533e - this.f5531c;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: e */
    public final void mo3427e(float f8) {
        this.f5529a.setRotation(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: f */
    public final void mo3428f(float f8) {
        this.f5529a.setTranslationY(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: g */
    public final void mo3429g(float f8) {
        this.f5529a.setScaleX(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: h */
    public final void mo3430h() {
        if (Build.VERSION.SDK_INT >= 24) {
            C1584Z0.f5587a.m3498a(this.f5529a);
        } else {
            C1582Y0.f5585a.m3497a(this.f5529a);
        }
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: i */
    public final void mo3431i(float f8) {
        this.f5529a.setTranslationX(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: j */
    public final void mo3432j(float f8) {
        this.f5529a.setScaleY(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: k */
    public final int mo3433k() {
        return this.f5532d - this.f5530b;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: l */
    public final void mo3434l(float f8) {
        this.f5529a.setCameraDistance(-f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: m */
    public final boolean mo3435m() {
        return this.f5529a.isValid();
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: n */
    public final void mo3436n(float f8) {
        this.f5529a.setRotationX(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: o */
    public final void mo3437o(int i8) {
        this.f5530b += i8;
        this.f5532d += i8;
        this.f5529a.offsetLeftAndRight(i8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: p */
    public final int mo3438p() {
        return this.f5533e;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: q */
    public final boolean mo3439q() {
        return this.f5534f;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: r */
    public final void mo3440r(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f5529a);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: s */
    public final int mo3441s() {
        return this.f5531c;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: t */
    public final int mo3442t() {
        return this.f5530b;
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: u */
    public final void mo3443u(float f8) {
        this.f5529a.setPivotX(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: v */
    public final void mo3444v(boolean z8) {
        this.f5534f = z8;
        this.f5529a.setClipToBounds(z8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: w */
    public final boolean mo3445w(int i8, int i9, int i10, int i11) {
        this.f5530b = i8;
        this.f5531c = i9;
        this.f5532d = i10;
        this.f5533e = i11;
        return this.f5529a.setLeftTopRightBottom(i8, i9, i10, i11);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: x */
    public final void mo3446x(int i8) {
        if (Build.VERSION.SDK_INT >= 28) {
            C1587a1.f5599a.m3509c(this.f5529a, i8);
        }
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: y */
    public final void mo3447y(float f8) {
        this.f5529a.setPivotY(f8);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: z */
    public final void mo3448z(C10546v c10546v, InterfaceC10511T interfaceC10511T, C0208P c0208p) {
        Canvas start = this.f5529a.start(mo3433k(), mo3426d());
        C10524d c10524d = c10546v.f44712a;
        Canvas canvas = c10524d.f44677a;
        c10524d.f44677a = start;
        if (interfaceC10511T != null) {
            c10524d.mo17011m();
            c10524d.mo17001c(interfaceC10511T);
        }
        c0208p.mo350c(c10524d);
        if (interfaceC10511T != null) {
            c10524d.mo17009k();
        }
        c10546v.f44712a.f44677a = canvas;
        this.f5529a.end(start);
    }

    @Override // p070I0.InterfaceC1658y0
    /* renamed from: G */
    public final void mo3417G(C10542r c10542r) {
    }
}
