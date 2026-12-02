package p385s0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;
import p004A3.C0109A;
import p070I0.C1660z;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p244c1.C6457l;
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

/* renamed from: s0.g */
/* loaded from: classes3.dex */
public final class C10853g implements InterfaceC10852f {

    /* renamed from: B */
    public static final AtomicBoolean f46161B = new AtomicBoolean(true);

    /* renamed from: A */
    public AbstractC10514W f46162A;

    /* renamed from: b */
    public final C10546v f46163b;

    /* renamed from: c */
    public final C10740b f46164c;

    /* renamed from: d */
    public final RenderNode f46165d;

    /* renamed from: e */
    public long f46166e;

    /* renamed from: f */
    public Matrix f46167f;

    /* renamed from: g */
    public boolean f46168g;

    /* renamed from: h */
    public long f46169h;

    /* renamed from: i */
    public int f46170i;

    /* renamed from: j */
    public final int f46171j;

    /* renamed from: k */
    public float f46172k;

    /* renamed from: l */
    public boolean f46173l;

    /* renamed from: m */
    public float f46174m;

    /* renamed from: n */
    public float f46175n;

    /* renamed from: o */
    public float f46176o;

    /* renamed from: p */
    public float f46177p;

    /* renamed from: q */
    public float f46178q;

    /* renamed from: r */
    public long f46179r;

    /* renamed from: s */
    public long f46180s;

    /* renamed from: t */
    public float f46181t;

    /* renamed from: u */
    public float f46182u;

    /* renamed from: v */
    public float f46183v;

    /* renamed from: w */
    public float f46184w;

    /* renamed from: x */
    public boolean f46185x;

    /* renamed from: y */
    public boolean f46186y;

    /* renamed from: z */
    public boolean f46187z;

    public C10853g(C1660z c1660z, C10546v c10546v, C10740b c10740b) {
        this.f46163b = c10546v;
        this.f46164c = c10740b;
        RenderNode create = RenderNode.create("Compose", c1660z);
        this.f46165d = create;
        this.f46166e = 0L;
        this.f46169h = 0L;
        if (f46161B.getAndSet(false)) {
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
                C10867u c10867u = C10867u.f46254a;
                c10867u.m17550c(create, c10867u.m17548a(create));
                c10867u.m17551d(create, c10867u.m17549b(create));
            }
            if (i8 >= 24) {
                C10866t.f46253a.m17547a(create);
            } else {
                C10865s.f46252a.m17546a(create);
            }
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
        }
        create.setClipToBounds(false);
        m17523N(0);
        this.f46170i = 0;
        this.f46171j = 3;
        this.f46172k = 1.0f;
        this.f46174m = 1.0f;
        this.f46175n = 1.0f;
        long j8 = C10548x.f44714b;
        this.f46179r = j8;
        this.f46180s = j8;
        this.f46184w = 8.0f;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: A */
    public final void mo17484A(int i8) {
        this.f46170i = i8;
        if (i8 != 1 && this.f46171j == 3) {
            m17523N(i8);
        } else {
            m17523N(1);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: B */
    public final void mo17485B(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m, C10849c c10849c, C0109A c0109a) {
        Canvas start = this.f46165d.start(Math.max((int) (this.f46166e >> 32), (int) (this.f46169h >> 32)), Math.max((int) (this.f46166e & 4294967295L), (int) (4294967295L & this.f46169h)));
        try {
            C10546v c10546v = this.f46163b;
            C10524d c10524d = c10546v.f44712a;
            Canvas canvas = c10524d.f44677a;
            c10524d.f44677a = start;
            C10740b c10740b = this.f46164c;
            long m6335h0 = AbstractC3487a.m6335h0(this.f46166e);
            C6491A c6491a = c10740b.f45701n;
            C6491A c6491a2 = c10740b.f45701n;
            InterfaceC6447b m11308y = c6491a.m11308y();
            EnumC6458m m11269A = c6491a2.m11269A();
            InterfaceC10545u m11306w = c6491a2.m11306w();
            long m11270B = c6491a2.m11270B();
            C10849c c10849c2 = (C10849c) c6491a2.f26215o;
            c6491a2.m11285V(interfaceC6447b);
            c6491a2.m11286W(enumC6458m);
            c6491a2.m11284U(c10524d);
            c6491a2.m11287X(m6335h0);
            c6491a2.f26215o = c10849c;
            c10524d.mo17011m();
            try {
                c0109a.mo350c(c10740b);
                c10524d.mo17009k();
                c6491a2.m11285V(m11308y);
                c6491a2.m11286W(m11269A);
                c6491a2.m11284U(m11306w);
                c6491a2.m11287X(m11270B);
                c6491a2.f26215o = c10849c2;
                c10546v.f44712a.f44677a = canvas;
            } catch (Throwable th) {
                c10524d.mo17009k();
                c6491a2.m11285V(m11308y);
                c6491a2.m11286W(m11269A);
                c6491a2.m11284U(m11306w);
                c6491a2.m11287X(m11270B);
                c6491a2.f26215o = c10849c2;
                throw th;
            }
        } finally {
            this.f46165d.end(start);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: C */
    public final void mo17486C(long j8) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f46180s = j8;
            C10867u.f46254a.m17551d(this.f46165d, AbstractC10513V.m16884E(j8));
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: D */
    public final Matrix mo17487D() {
        Matrix matrix = this.f46167f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f46167f = matrix;
        }
        this.f46165d.getMatrix(matrix);
        return matrix;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: E */
    public final float mo17488E() {
        return this.f46182u;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: F */
    public final float mo17489F() {
        return this.f46178q;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: G */
    public final float mo17490G() {
        return this.f46175n;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: H */
    public final void mo17491H(AbstractC10514W abstractC10514W) {
        this.f46162A = abstractC10514W;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: I */
    public final float mo17492I() {
        return this.f46183v;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: J */
    public final int mo17493J() {
        return this.f46171j;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: K */
    public final void mo17494K(long j8) {
        if (AbstractC10102f.m16065m0(j8)) {
            this.f46173l = true;
            this.f46165d.setPivotX(((int) (this.f46166e >> 32)) / 2.0f);
            this.f46165d.setPivotY(((int) (this.f46166e & 4294967295L)) / 2.0f);
        } else {
            this.f46173l = false;
            this.f46165d.setPivotX(C10333c.m16533f(j8));
            this.f46165d.setPivotY(C10333c.m16534g(j8));
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: L */
    public final long mo17495L() {
        return this.f46179r;
    }

    /* renamed from: M */
    public final void m17522M() {
        boolean z8 = this.f46185x;
        boolean z9 = false;
        boolean z10 = z8 && !this.f46168g;
        if (z8 && this.f46168g) {
            z9 = true;
        }
        if (z10 != this.f46186y) {
            this.f46186y = z10;
            this.f46165d.setClipToBounds(z10);
        }
        if (z9 != this.f46187z) {
            this.f46187z = z9;
            this.f46165d.setClipToOutline(z9);
        }
    }

    /* renamed from: N */
    public final void m17523N(int i8) {
        RenderNode renderNode = this.f46165d;
        if (i8 == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        } else if (i8 == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: a */
    public final float mo17496a() {
        return this.f46172k;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: b */
    public final void mo17497b(float f8) {
        this.f46182u = f8;
        this.f46165d.setRotationY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: c */
    public final void mo17498c(float f8) {
        this.f46172k = f8;
        this.f46165d.setAlpha(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: d */
    public final float mo17499d() {
        return this.f46174m;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: e */
    public final void mo17500e(float f8) {
        this.f46183v = f8;
        this.f46165d.setRotation(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: f */
    public final void mo17501f(float f8) {
        this.f46177p = f8;
        this.f46165d.setTranslationY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: g */
    public final void mo17502g(float f8) {
        this.f46174m = f8;
        this.f46165d.setScaleX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: h */
    public final void mo17503h() {
        if (Build.VERSION.SDK_INT >= 24) {
            C10866t.f46253a.m17547a(this.f46165d);
        } else {
            C10865s.f46252a.m17546a(this.f46165d);
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: i */
    public final void mo17504i(float f8) {
        this.f46176o = f8;
        this.f46165d.setTranslationX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: j */
    public final void mo17505j(float f8) {
        this.f46175n = f8;
        this.f46165d.setScaleY(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: k */
    public final void mo17506k(float f8) {
        this.f46178q = f8;
        this.f46165d.setElevation(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: l */
    public final void mo17507l(float f8) {
        this.f46184w = f8;
        this.f46165d.setCameraDistance(-f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: m */
    public final boolean mo17508m() {
        return this.f46165d.isValid();
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: n */
    public final void mo17509n(float f8) {
        this.f46181t = f8;
        this.f46165d.setRotationX(f8);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: o */
    public final float mo17510o() {
        return this.f46177p;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: p */
    public final AbstractC10514W mo17511p() {
        return this.f46162A;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: q */
    public final long mo17512q() {
        return this.f46180s;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: r */
    public final void mo17513r(long j8) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f46179r = j8;
            C10867u.f46254a.m17550c(this.f46165d, AbstractC10513V.m16884E(j8));
        }
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: s */
    public final void mo17514s(Outline outline, long j8) {
        this.f46169h = j8;
        this.f46165d.setOutline(outline);
        this.f46168g = outline != null;
        m17522M();
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: t */
    public final void mo17515t(InterfaceC10545u interfaceC10545u) {
        DisplayListCanvas m17021b = AbstractC10526e.m17021b(interfaceC10545u);
        AbstractC5444k.m9026f(m17021b, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        m17021b.drawRenderNode(this.f46165d);
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: u */
    public final float mo17516u() {
        return this.f46184w;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: v */
    public final void mo17517v(int i8, long j8, int i9) {
        int i10 = (int) (j8 >> 32);
        int i11 = (int) (4294967295L & j8);
        this.f46165d.setLeftTopRightBottom(i8, i9, i8 + i10, i9 + i11);
        if (C6457l.m11147a(this.f46166e, j8)) {
            return;
        }
        if (this.f46173l) {
            this.f46165d.setPivotX(i10 / 2.0f);
            this.f46165d.setPivotY(i11 / 2.0f);
        }
        this.f46166e = j8;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: w */
    public final float mo17518w() {
        return this.f46176o;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: x */
    public final void mo17519x(boolean z8) {
        this.f46185x = z8;
        m17522M();
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: y */
    public final int mo17520y() {
        return this.f46170i;
    }

    @Override // p385s0.InterfaceC10852f
    /* renamed from: z */
    public final float mo17521z() {
        return this.f46181t;
    }

    public /* synthetic */ C10853g(C1660z c1660z) {
        this(c1660z, new C10546v(), new C10740b());
    }
}
