package p070I0;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p001A0.C0020b;
import p004A3.C0143q;
import p062H0.InterfaceC1393l0;
import p100L4.C2792A;
import p195W6.AbstractC5444k;
import p350o0.C10332b;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.C10506N;
import p359p0.C10516Y;
import p359p0.C10524d;
import p359p0.C10529f0;
import p359p0.C10546v;
import p359p0.InterfaceC10511T;
import p359p0.InterfaceC10545u;
import p385s0.C10849c;

/* renamed from: I0.m1 */
/* loaded from: classes.dex */
public final class C1623m1 extends View implements InterfaceC1393l0 {

    /* renamed from: B */
    public static final C1617k1 f5663B = new C1617k1();

    /* renamed from: C */
    public static Method f5664C;

    /* renamed from: D */
    public static Field f5665D;

    /* renamed from: E */
    public static boolean f5666E;

    /* renamed from: F */
    public static boolean f5667F;

    /* renamed from: A */
    public int f5668A;

    /* renamed from: m */
    public final C1660z f5669m;

    /* renamed from: n */
    public final C1534D0 f5670n;

    /* renamed from: o */
    public C0143q f5671o;

    /* renamed from: p */
    public C0020b f5672p;

    /* renamed from: q */
    public final C1563O0 f5673q;

    /* renamed from: r */
    public boolean f5674r;

    /* renamed from: s */
    public Rect f5675s;

    /* renamed from: t */
    public boolean f5676t;

    /* renamed from: u */
    public boolean f5677u;

    /* renamed from: v */
    public final C10546v f5678v;

    /* renamed from: w */
    public final C1557L0 f5679w;

    /* renamed from: x */
    public long f5680x;

    /* renamed from: y */
    public boolean f5681y;

    /* renamed from: z */
    public final long f5682z;

    public C1623m1(C1660z c1660z, C1534D0 c1534d0, C0143q c0143q, C0020b c0020b) {
        super(c1660z.getContext());
        this.f5669m = c1660z;
        this.f5670n = c1534d0;
        this.f5671o = c0143q;
        this.f5672p = c0020b;
        this.f5673q = new C1563O0();
        this.f5678v = new C10546v();
        this.f5679w = new C1557L0(C1643t0.f5707p);
        this.f5680x = C10529f0.f44683b;
        this.f5681y = true;
        setWillNotDraw(false);
        c1534d0.addView(this);
        this.f5682z = View.generateViewId();
    }

    private final InterfaceC10511T getManualClipPath() {
        if (!getClipToOutline()) {
            return null;
        }
        C1563O0 c1563o0 = this.f5673q;
        if (c1563o0.m3400e()) {
            return null;
        }
        return c1563o0.m3399d();
    }

    private final void setInvalidated(boolean z8) {
        if (z8 != this.f5676t) {
            this.f5676t = z8;
            this.f5669m.m3595y(this, z8);
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: a */
    public final void mo3073a(C0143q c0143q, C0020b c0020b) {
        if (Build.VERSION.SDK_INT >= 23 || f5667F) {
            this.f5670n.addView(this);
        } else {
            setVisibility(0);
        }
        this.f5674r = false;
        this.f5677u = false;
        this.f5680x = C10529f0.f44683b;
        this.f5671o = c0143q;
        this.f5672p = c0020b;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: b */
    public final long mo3074b(long j8, boolean z8) {
        C1557L0 c1557l0 = this.f5679w;
        if (!z8) {
            return C10506N.m16872b(j8, c1557l0.m3327b(this));
        }
        float[] m3326a = c1557l0.m3326a(this);
        if (m3326a != null) {
            return C10506N.m16872b(j8, m3326a);
        }
        return 9187343241974906880L;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: c */
    public final void mo3075c(long j8) {
        int i8 = (int) (j8 >> 32);
        int i9 = (int) (j8 & 4294967295L);
        if (i8 == getWidth() && i9 == getHeight()) {
            return;
        }
        setPivotX(C10529f0.m17026b(this.f5680x) * i8);
        setPivotY(C10529f0.m17027c(this.f5680x) * i9);
        setOutlineProvider(this.f5673q.m3397b() != null ? f5663B : null);
        layout(getLeft(), getTop(), getLeft() + i8, getTop() + i9);
        m3553m();
        this.f5679w.m3328c();
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: d */
    public final void mo3076d(C10516Y c10516y) {
        C0020b c0020b;
        int i8 = c10516y.f44644m | this.f5668A;
        if ((i8 & 4096) != 0) {
            long j8 = c10516y.f44657z;
            this.f5680x = j8;
            setPivotX(C10529f0.m17026b(j8) * getWidth());
            setPivotY(C10529f0.m17027c(this.f5680x) * getHeight());
        }
        if ((i8 & 1) != 0) {
            setScaleX(c10516y.f44645n);
        }
        if ((i8 & 2) != 0) {
            setScaleY(c10516y.f44646o);
        }
        if ((i8 & 4) != 0) {
            setAlpha(c10516y.f44647p);
        }
        if ((i8 & 8) != 0) {
            setTranslationX(c10516y.f44648q);
        }
        if ((i8 & 16) != 0) {
            setTranslationY(c10516y.f44649r);
        }
        if ((i8 & 32) != 0) {
            setElevation(c10516y.f44650s);
        }
        if ((i8 & 1024) != 0) {
            setRotation(c10516y.f44655x);
        }
        if ((i8 & 256) != 0) {
            setRotationX(c10516y.f44653v);
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
            setRotationY(c10516y.f44654w);
        }
        if ((i8 & 2048) != 0) {
            setCameraDistancePx(c10516y.f44656y);
        }
        boolean z8 = true;
        boolean z9 = getManualClipPath() != null;
        boolean z10 = c10516y.f44637B;
        C2792A c2792a = AbstractC10513V.f44630a;
        boolean z11 = z10 && c10516y.f44636A != c2792a;
        if ((i8 & 24576) != 0) {
            this.f5674r = z10 && c10516y.f44636A == c2792a;
            m3553m();
            setClipToOutline(z11);
        }
        boolean m3402g = this.f5673q.m3402g(c10516y.f44643H, c10516y.f44647p, z11, c10516y.f44650s, c10516y.f44639D);
        C1563O0 c1563o0 = this.f5673q;
        if (c1563o0.m3398c()) {
            setOutlineProvider(c1563o0.m3397b() != null ? f5663B : null);
        }
        boolean z12 = getManualClipPath() != null;
        if (z9 != z12 || (z12 && m3402g)) {
            invalidate();
        }
        if (!this.f5677u && getElevation() > 0.0f && (c0020b = this.f5672p) != null) {
            c0020b.mo15a();
        }
        if ((i8 & 7963) != 0) {
            this.f5679w.m3328c();
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            int i10 = i8 & 64;
            C1629o1 c1629o1 = C1629o1.f5691a;
            if (i10 != 0) {
                c1629o1.m3555a(this, AbstractC10513V.m16884E(c10516y.f44651t));
            }
            if ((i8 & 128) != 0) {
                c1629o1.m3556b(this, AbstractC10513V.m16884E(c10516y.f44652u));
            }
        }
        if (i9 >= 31 && (131072 & i8) != 0) {
            C1632p1.f5696a.m3558a(this, c10516y.f44642G);
        }
        if ((i8 & 32768) != 0) {
            int i11 = c10516y.f44638C;
            if (i11 == 1) {
                setLayerType(2, null);
            } else if (i11 == 2) {
                setLayerType(0, null);
                z8 = false;
            } else {
                setLayerType(0, null);
            }
            this.f5681y = z8;
        }
        this.f5668A = c10516y.f44644m;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z8;
        C10546v c10546v = this.f5678v;
        C10524d c10524d = c10546v.f44712a;
        Canvas canvas2 = c10524d.f44677a;
        c10524d.f44677a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z8 = false;
        } else {
            c10524d.mo17011m();
            this.f5673q.m3396a(c10524d);
            z8 = true;
        }
        C0143q c0143q = this.f5671o;
        if (c0143q != null) {
            c0143q.mo3i(c10524d, null);
        }
        if (z8) {
            c10524d.mo17009k();
        }
        c10546v.f44712a.f44677a = canvas2;
        setInvalidated(false);
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: e */
    public final void mo3077e(float[] fArr) {
        C10506N.m16877g(fArr, this.f5679w.m3327b(this));
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: f */
    public final void mo3078f(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        boolean z8 = getElevation() > 0.0f;
        this.f5677u = z8;
        if (z8) {
            interfaceC10545u.mo17016r();
        }
        this.f5670n.m3273a(interfaceC10545u, this, getDrawingTime());
        if (this.f5677u) {
            interfaceC10545u.mo17012n();
        }
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: g */
    public final void mo3079g(float[] fArr) {
        float[] m3326a = this.f5679w.m3326a(this);
        if (m3326a != null) {
            C10506N.m16877g(fArr, m3326a);
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C1534D0 getContainer() {
        return this.f5670n;
    }

    public long getLayerId() {
        return this.f5682z;
    }

    public final C1660z getOwnerView() {
        return this.f5669m;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC1620l1.m3550a(this.f5669m);
        }
        return -1L;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: h */
    public final void mo3080h() {
        setInvalidated(false);
        C1660z c1660z = this.f5669m;
        c1660z.f5777L = true;
        this.f5671o = null;
        this.f5672p = null;
        boolean m3580G = c1660z.m3580G(this);
        if (Build.VERSION.SDK_INT >= 23 || f5667F || !m3580G) {
            this.f5670n.removeViewInLayout(this);
        } else {
            setVisibility(8);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f5681y;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: i */
    public final void mo3081i(long j8) {
        int i8 = (int) (j8 >> 32);
        int left = getLeft();
        C1557L0 c1557l0 = this.f5679w;
        if (i8 != left) {
            offsetLeftAndRight(i8 - getLeft());
            c1557l0.m3328c();
        }
        int i9 = (int) (j8 & 4294967295L);
        if (i9 != getTop()) {
            offsetTopAndBottom(i9 - getTop());
            c1557l0.m3328c();
        }
    }

    @Override // android.view.View, p062H0.InterfaceC1393l0
    public final void invalidate() {
        if (this.f5676t) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f5669m.invalidate();
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: j */
    public final void mo3082j() {
        if (!this.f5676t || f5667F) {
            return;
        }
        AbstractC1577W.m3482B(this);
        setInvalidated(false);
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: k */
    public final boolean mo3083k(long j8) {
        float m16533f = C10333c.m16533f(j8);
        float m16534g = C10333c.m16534g(j8);
        if (this.f5674r) {
            return 0.0f <= m16533f && m16533f < ((float) getWidth()) && 0.0f <= m16534g && m16534g < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.f5673q.m3401f(j8);
        }
        return true;
    }

    @Override // p062H0.InterfaceC1393l0
    /* renamed from: l */
    public final void mo3084l(C10332b c10332b, boolean z8) {
        C1557L0 c1557l0 = this.f5679w;
        if (!z8) {
            C10506N.m16873c(c1557l0.m3327b(this), c10332b);
            return;
        }
        float[] m3326a = c1557l0.m3326a(this);
        if (m3326a != null) {
            C10506N.m16873c(m3326a, c10332b);
            return;
        }
        c10332b.f44129a = 0.0f;
        c10332b.f44130b = 0.0f;
        c10332b.f44131c = 0.0f;
        c10332b.f44132d = 0.0f;
    }

    /* renamed from: m */
    public final void m3553m() {
        Rect rect;
        if (this.f5674r) {
            Rect rect2 = this.f5675s;
            if (rect2 == null) {
                this.f5675s = new Rect(0, 0, getWidth(), getHeight());
            } else {
                AbstractC5444k.m9025e(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f5675s;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    public final void setCameraDistancePx(float f8) {
        setCameraDistance(f8 * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
    }
}
