package p385s0;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Picture;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import p004A3.C0109A;
import p129P.AbstractC3487a;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10514W;
import p359p0.AbstractC10526e;
import p359p0.C10524d;
import p359p0.C10546v;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.C10739a;
import p377r0.C10740b;
import p393t0.AbstractC10902a;
import p393t0.C10903b;

/* renamed from: s0.k */
/* loaded from: classes3.dex */
public final class C10857k implements InterfaceC10852f {

    /* renamed from: E */
    public static final boolean f46212E = !C10851e.f46156e.m17482b();

    /* renamed from: F */
    public static final Canvas f46213F;

    /* renamed from: A */
    public float f46214A;

    /* renamed from: B */
    public float f46215B;

    /* renamed from: C */
    public float f46216C;

    /* renamed from: D */
    public AbstractC10514W f46217D;

    /* renamed from: b */
    public final AbstractC10902a f46218b;

    /* renamed from: c */
    public final C10546v f46219c;

    /* renamed from: d */
    public final C10870x f46220d;

    /* renamed from: e */
    public final Resources f46221e;

    /* renamed from: f */
    public final Rect f46222f;

    /* renamed from: g */
    public final Picture f46223g;

    /* renamed from: h */
    public final C10740b f46224h;

    /* renamed from: i */
    public final C10546v f46225i;

    /* renamed from: j */
    public int f46226j;

    /* renamed from: k */
    public int f46227k;

    /* renamed from: l */
    public long f46228l;

    /* renamed from: m */
    public boolean f46229m;

    /* renamed from: n */
    public boolean f46230n;

    /* renamed from: o */
    public boolean f46231o;

    /* renamed from: p */
    public final int f46232p;

    /* renamed from: q */
    public int f46233q;

    /* renamed from: r */
    public float f46234r;

    /* renamed from: s */
    public boolean f46235s;

    /* renamed from: t */
    public float f46236t;

    /* renamed from: u */
    public float f46237u;

    /* renamed from: v */
    public float f46238v;

    /* renamed from: w */
    public float f46239w;

    /* renamed from: x */
    public float f46240x;

    /* renamed from: y */
    public long f46241y;

    /* renamed from: z */
    public long f46242z;

    static {
        f46213F = Build.VERSION.SDK_INT >= 23 ? new C10856j() : (Canvas) new C10903b();
    }

    public C10857k(AbstractC10902a abstractC10902a) {
        C10546v c10546v = new C10546v();
        C10740b c10740b = new C10740b();
        this.f46218b = abstractC10902a;
        this.f46219c = c10546v;
        C10870x c10870x = new C10870x(abstractC10902a, c10546v, c10740b);
        this.f46220d = c10870x;
        this.f46221e = abstractC10902a.getResources();
        this.f46222f = new Rect();
        boolean z8 = f46212E;
        this.f46223g = z8 ? new Picture() : null;
        this.f46224h = z8 ? new C10740b() : null;
        this.f46225i = z8 ? new C10546v() : null;
        abstractC10902a.addView(c10870x);
        c10870x.setClipBounds(null);
        this.f46228l = 0L;
        View.generateViewId();
        this.f46232p = 3;
        this.f46233q = 0;
        this.f46234r = 1.0f;
        this.f46236t = 1.0f;
        this.f46237u = 1.0f;
        long j8 = C10548x.f44714b;
        this.f46241y = j8;
        this.f46242z = j8;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: A */
    public final void mo17484A(int i8) {
        this.f46233q = i8;
        C10870x c10870x = this.f46220d;
        boolean z8 = true;
        if (i8 == 1 || this.f46232p != 3) {
            c10870x.setLayerType(2, null);
            c10870x.setCanUseCompositingLayer$ui_graphics_release(true);
            return;
        }
        if (i8 == 1) {
            c10870x.setLayerType(2, null);
        } else if (i8 == 2) {
            c10870x.setLayerType(0, null);
            z8 = false;
        } else {
            c10870x.setLayerType(0, null);
        }
        c10870x.setCanUseCompositingLayer$ui_graphics_release(z8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: B */
    public final void mo17485B(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m, C10849c c10849c, C0109A c0109a) {
        C10870x c10870x = this.f46220d;
        ViewParent parent = c10870x.getParent();
        AbstractC10902a abstractC10902a = this.f46218b;
        if (parent == null) {
            abstractC10902a.addView(c10870x);
        }
        c10870x.f46264s = interfaceC6447b;
        c10870x.f46265t = enumC6458m;
        c10870x.f46266u = c0109a;
        c10870x.f46267v = c10849c;
        if (c10870x.isAttachedToWindow()) {
            c10870x.setVisibility(4);
            c10870x.setVisibility(0);
            try {
                C10546v c10546v = this.f46219c;
                Canvas canvas = f46213F;
                C10524d c10524d = c10546v.f44712a;
                Canvas canvas2 = c10524d.f44677a;
                c10524d.f44677a = canvas;
                abstractC10902a.m17736a(c10524d, c10870x, c10870x.getDrawingTime());
                c10546v.f44712a.f44677a = canvas2;
            } catch (Throwable unused) {
            }
            Picture picture = this.f46223g;
            if (picture != null) {
                long j8 = this.f46228l;
                Canvas beginRecording = picture.beginRecording((int) (j8 >> 32), (int) (j8 & 4294967295L));
                try {
                    C10546v c10546v2 = this.f46225i;
                    if (c10546v2 != null) {
                        C10524d c10524d2 = c10546v2.f44712a;
                        Canvas canvas3 = c10524d2.f44677a;
                        c10524d2.f44677a = beginRecording;
                        C10740b c10740b = this.f46224h;
                        if (c10740b != null) {
                            C10739a c10739a = c10740b.f45700m;
                            long m6335h0 = AbstractC3487a.m6335h0(this.f46228l);
                            InterfaceC6447b interfaceC6447b2 = c10739a.f45696a;
                            EnumC6458m enumC6458m2 = c10739a.f45697b;
                            InterfaceC10545u interfaceC10545u = c10739a.f45698c;
                            long j9 = c10739a.f45699d;
                            c10739a.f45696a = interfaceC6447b;
                            c10739a.f45697b = enumC6458m;
                            c10739a.f45698c = c10524d2;
                            c10739a.f45699d = m6335h0;
                            c10524d2.mo17011m();
                            c0109a.mo350c(c10740b);
                            c10524d2.mo17009k();
                            c10739a.f45696a = interfaceC6447b2;
                            c10739a.f45697b = enumC6458m2;
                            c10739a.f45698c = interfaceC10545u;
                            c10739a.f45699d = j9;
                        }
                        c10524d2.f44677a = canvas3;
                    }
                    picture.endRecording();
                } catch (Throwable th) {
                    picture.endRecording();
                    throw th;
                }
            }
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: C */
    public final void mo17486C(long j8) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f46242z = j8;
            this.f46220d.setOutlineSpotShadowColor(AbstractC10513V.m16884E(j8));
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: D */
    public final Matrix mo17487D() {
        return this.f46220d.getMatrix();
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: E */
    public final float mo17488E() {
        return this.f46215B;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: F */
    public final float mo17489F() {
        return this.f46240x;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: G */
    public final float mo17490G() {
        return this.f46237u;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: H */
    public final void mo17491H(AbstractC10514W abstractC10514W) {
        this.f46217D = abstractC10514W;
        if (Build.VERSION.SDK_INT >= 31) {
            this.f46220d.setRenderEffect(abstractC10514W != null ? abstractC10514W.m16917a() : null);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: I */
    public final float mo17492I() {
        return this.f46216C;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: J */
    public final int mo17493J() {
        return this.f46232p;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: K */
    public final void mo17494K(long j8) {
        boolean m16065m0 = AbstractC10102f.m16065m0(j8);
        C10870x c10870x = this.f46220d;
        if (!m16065m0) {
            this.f46235s = false;
            c10870x.setPivotX(C10333c.m16533f(j8));
            c10870x.setPivotY(C10333c.m16534g(j8));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                c10870x.resetPivot();
                return;
            }
            this.f46235s = true;
            c10870x.setPivotX(((int) (this.f46228l >> 32)) / 2.0f);
            c10870x.setPivotY(((int) (this.f46228l & 4294967295L)) / 2.0f);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: L */
    public final long mo17495L() {
        return this.f46241y;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: a */
    public final float mo17496a() {
        return this.f46234r;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: b */
    public final void mo17497b(float f8) {
        this.f46215B = f8;
        this.f46220d.setRotationY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: c */
    public final void mo17498c(float f8) {
        this.f46234r = f8;
        this.f46220d.setAlpha(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: d */
    public final float mo17499d() {
        return this.f46236t;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: e */
    public final void mo17500e(float f8) {
        this.f46216C = f8;
        this.f46220d.setRotation(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: f */
    public final void mo17501f(float f8) {
        this.f46239w = f8;
        this.f46220d.setTranslationY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: g */
    public final void mo17502g(float f8) {
        this.f46236t = f8;
        this.f46220d.setScaleX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: h */
    public final void mo17503h() {
        this.f46218b.removeViewInLayout(this.f46220d);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: i */
    public final void mo17504i(float f8) {
        this.f46238v = f8;
        this.f46220d.setTranslationX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: j */
    public final void mo17505j(float f8) {
        this.f46237u = f8;
        this.f46220d.setScaleY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: k */
    public final void mo17506k(float f8) {
        this.f46240x = f8;
        this.f46220d.setElevation(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: l */
    public final void mo17507l(float f8) {
        this.f46220d.setCameraDistance(f8 * this.f46221e.getDisplayMetrics().densityDpi);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: m */
    public final /* synthetic */ boolean mo17508m() {
        return true;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: n */
    public final void mo17509n(float f8) {
        this.f46214A = f8;
        this.f46220d.setRotationX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: o */
    public final float mo17510o() {
        return this.f46239w;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: p */
    public final AbstractC10514W mo17511p() {
        return this.f46217D;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: q */
    public final long mo17512q() {
        return this.f46242z;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: r */
    public final void mo17513r(long j8) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f46241y = j8;
            this.f46220d.setOutlineAmbientShadowColor(AbstractC10513V.m16884E(j8));
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: s */
    public final void mo17514s(Outline outline, long j8) {
        C10870x c10870x = this.f46220d;
        c10870x.f46262q = outline;
        c10870x.invalidateOutline();
        if ((this.f46231o || c10870x.getClipToOutline()) && outline != null) {
            c10870x.setClipToOutline(true);
            if (this.f46231o) {
                this.f46231o = false;
                this.f46229m = true;
            }
        }
        this.f46230n = outline != null;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: t */
    public final void mo17515t(InterfaceC10545u interfaceC10545u) {
        Rect rect;
        boolean z8 = this.f46229m;
        C10870x c10870x = this.f46220d;
        if (z8) {
            if ((this.f46231o || c10870x.getClipToOutline()) && !this.f46230n) {
                rect = this.f46222f;
                rect.left = 0;
                rect.top = 0;
                rect.right = c10870x.getWidth();
                rect.bottom = c10870x.getHeight();
            } else {
                rect = null;
            }
            c10870x.setClipBounds(rect);
        }
        Canvas m17021b = AbstractC10526e.m17021b(interfaceC10545u);
        if (m17021b.isHardwareAccelerated()) {
            this.f46218b.m17736a(interfaceC10545u, c10870x, c10870x.getDrawingTime());
        } else {
            Picture picture = this.f46223g;
            if (picture != null) {
                m17021b.drawPicture(picture);
            }
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: u */
    public final float mo17516u() {
        return this.f46220d.getCameraDistance() / this.f46221e.getDisplayMetrics().densityDpi;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: v */
    public final void mo17517v(int i8, long j8, int i9) {
        boolean m11147a = C6457l.m11147a(this.f46228l, j8);
        C10870x c10870x = this.f46220d;
        if (m11147a) {
            int i10 = this.f46226j;
            if (i10 != i8) {
                c10870x.offsetLeftAndRight(i8 - i10);
            }
            int i11 = this.f46227k;
            if (i11 != i9) {
                c10870x.offsetTopAndBottom(i9 - i11);
            }
        } else {
            if (this.f46231o || c10870x.getClipToOutline()) {
                this.f46229m = true;
            }
            int i12 = (int) (j8 >> 32);
            int i13 = (int) (4294967295L & j8);
            c10870x.layout(i8, i9, i8 + i12, i9 + i13);
            this.f46228l = j8;
            if (this.f46235s) {
                c10870x.setPivotX(i12 / 2.0f);
                c10870x.setPivotY(i13 / 2.0f);
            }
        }
        this.f46226j = i8;
        this.f46227k = i9;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: w */
    public final float mo17518w() {
        return this.f46238v;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: x */
    public final void mo17519x(boolean z8) {
        boolean z9 = false;
        this.f46231o = z8 && !this.f46230n;
        this.f46229m = true;
        if (z8 && this.f46230n) {
            z9 = true;
        }
        this.f46220d.setClipToOutline(z9);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: y */
    public final int mo17520y() {
        return this.f46233q;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: z */
    public final float mo17521z() {
        return this.f46214A;
    }
}
