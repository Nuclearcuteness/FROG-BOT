package p269f1;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.input.nestedscroll.AbstractC6098a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.InterfaceC6230w;
import com.frogmode.skeleton.R;
import java.util.LinkedHashMap;
import p001A0.C0023e;
import p001A0.C0026h;
import p004A3.C0139m;
import p008B.C0208P;
import p009B0.AbstractC0277H;
import p009B0.C0273D;
import p038E3.C0743D;
import p055G2.RunnableC1218c;
import p062H0.AbstractC1382g;
import p062H0.C1351G;
import p062H0.C1399o0;
import p062H0.InterfaceC1395m0;
import p062H0.InterfaceC1397n0;
import p070I0.AbstractC1535D1;
import p070I0.C1660z;
import p073I3.InterfaceC1761g;
import p078J.C1834U0;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p176U5.AbstractC4802a;
import p184V4.C5000n1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5151o;
import p188W.InterfaceC5141j;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6463r;
import p244c1.InterfaceC6447b;
import p293h7.AbstractC7635F;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p394t1.InterfaceC10954m;

/* renamed from: f1.g */
/* loaded from: classes.dex */
public abstract class AbstractC7080g extends ViewGroup implements InterfaceC10954m, InterfaceC5141j, InterfaceC1397n0 {

    /* renamed from: A */
    public final C7079f f28456A;

    /* renamed from: B */
    public InterfaceC5042c f28457B;

    /* renamed from: C */
    public final int[] f28458C;

    /* renamed from: D */
    public int f28459D;

    /* renamed from: E */
    public int f28460E;

    /* renamed from: F */
    public final C0743D f28461F;

    /* renamed from: G */
    public boolean f28462G;

    /* renamed from: H */
    public final C1351G f28463H;

    /* renamed from: m */
    public final C0023e f28464m;

    /* renamed from: n */
    public final View f28465n;

    /* renamed from: o */
    public final InterfaceC1395m0 f28466o;

    /* renamed from: p */
    public InterfaceC5040a f28467p;

    /* renamed from: q */
    public boolean f28468q;

    /* renamed from: r */
    public InterfaceC5040a f28469r;

    /* renamed from: s */
    public InterfaceC5040a f28470s;

    /* renamed from: t */
    public InterfaceC7738q f28471t;

    /* renamed from: u */
    public InterfaceC5042c f28472u;

    /* renamed from: v */
    public InterfaceC6447b f28473v;

    /* renamed from: w */
    public InterfaceC5042c f28474w;

    /* renamed from: x */
    public InterfaceC6230w f28475x;

    /* renamed from: y */
    public InterfaceC1761g f28476y;

    /* renamed from: z */
    public final C7079f f28477z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7080g(Context context, C5151o c5151o, int i8, C0023e c0023e, View view, InterfaceC1395m0 interfaceC1395m0) {
        super(context);
        int i9 = 0;
        int i10 = 1;
        this.f28464m = c0023e;
        this.f28465n = view;
        this.f28466o = interfaceC1395m0;
        LinkedHashMap linkedHashMap = AbstractC1535D1.f5387a;
        setTag(R.id.androidx_compose_ui_view_composition_context, c5151o);
        setSaveFromParentEnabled(false);
        addView(view);
        this.f28467p = C7078e.f28452q;
        this.f28469r = C7078e.f28451p;
        this.f28470s = C7078e.f28450o;
        C7735n c7735n = C7735n.f31624m;
        this.f28471t = c7735n;
        this.f28473v = AbstractC3487a.m6328e();
        this.f28477z = new C7079f(this, i10);
        this.f28456A = new C7079f(this, i9);
        this.f28458C = new int[2];
        this.f28459D = Integer.MIN_VALUE;
        this.f28460E = Integer.MIN_VALUE;
        this.f28461F = new C0743D();
        C1351G c1351g = new C1351G(3);
        c1351g.f4674w = this;
        InterfaceC7738q m10275d = AbstractC6100a.m10275d(AbstractC6092a.m10252a(AbstractC0277H.m606k(AbstractC3225m.m5612a(AbstractC6098a.m10270a(c7735n, AbstractC7082i.f28478a, c0023e), true, C7074a.f28437q), this), new C0139m(this, c1351g, this, 9)), new C7075b(this, c1351g, 2));
        c1351g.f4666o = i8;
        c1351g.m2862Z(this.f28471t.mo483j(m10275d));
        this.f28472u = new C5000n1(c1351g, 21, m10275d);
        c1351g.m2859W(this.f28473v);
        this.f28474w = new C0208P(20, c1351g);
        c1351g.f4658Q = new C7075b(this, c1351g, i9);
        c1351g.f4659R = new C0273D(this, i10);
        c1351g.m2861Y(new C1834U0(this, i10, c1351g));
        this.f28463H = c1351g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1399o0 getSnapshotObserver() {
        if (isAttachedToWindow()) {
            return ((C1660z) this.f28466o).getSnapshotObserver();
        }
        AbstractC5779a.m9577U("Expected AndroidViewHolder to be attached when observing reads.");
        throw null;
    }

    /* renamed from: k */
    public static final int m12401k(AbstractC7080g abstractC7080g, int i8, int i9, int i10) {
        abstractC7080g.getClass();
        return (i10 >= 0 || i8 == i9) ? View.MeasureSpec.makeMeasureSpec(AbstractC3487a.m6301E(i10, i8, i9), 1073741824) : (i10 != -2 || i9 == Integer.MAX_VALUE) ? (i10 != -1 || i9 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i9, 1073741824) : View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE);
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: a */
    public final void mo10129a(View view, View view2, int i8, int i9) {
        this.f28461F.m1606c(i8, i9);
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: b */
    public final void mo10130b(ViewGroup viewGroup, int i8, int i9, int i10, int i11, int i12) {
        if (this.f28465n.isNestedScrollingEnabled()) {
            long m16042I = AbstractC10102f.m16042I(AbstractC7082i.m12406e(i8), AbstractC7082i.m12406e(i9));
            long m16042I2 = AbstractC10102f.m16042I(AbstractC7082i.m12406e(i10), AbstractC7082i.m12406e(i11));
            int m12408g = AbstractC7082i.m12408g(i12);
            C0026h c0026h = this.f28464m.f31a;
            C0026h c0026h2 = null;
            if (c0026h != null && c0026h.f31637y) {
                c0026h2 = (C0026h) AbstractC1382g.m3007h(c0026h);
            }
            C0026h c0026h3 = c0026h2;
            if (c0026h3 != null) {
                c0026h3.mo10L(m12408g, m16042I, m16042I2);
            }
        }
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: c */
    public final void mo10131c(View view, int i8) {
        this.f28461F.m1607d(i8);
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: d */
    public final void mo2074d() {
        View view = this.f28465n;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.f28469r.mo15a();
        }
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: e */
    public final void mo2075e() {
        this.f28470s.mo15a();
    }

    @Override // p394t1.InterfaceC10954m
    /* renamed from: f */
    public final void mo10133f(ViewGroup viewGroup, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        if (this.f28465n.isNestedScrollingEnabled()) {
            long m16042I = AbstractC10102f.m16042I(AbstractC7082i.m12406e(i8), AbstractC7082i.m12406e(i9));
            long m16042I2 = AbstractC10102f.m16042I(AbstractC7082i.m12406e(i10), AbstractC7082i.m12406e(i11));
            int m12408g = AbstractC7082i.m12408g(i12);
            C0026h c0026h = this.f28464m.f31a;
            C0026h c0026h2 = null;
            if (c0026h != null && c0026h.f31637y) {
                c0026h2 = (C0026h) AbstractC1382g.m3007h(c0026h);
            }
            C0026h c0026h3 = c0026h2;
            long mo10L = c0026h3 != null ? c0026h3.mo10L(m12408g, m16042I, m16042I2) : 0L;
            iArr[0] = AbstractC4802a.m7936g(C10333c.m16533f(mo10L));
            iArr[1] = AbstractC4802a.m7936g(C10333c.m16534g(mo10L));
        }
    }

    @Override // p188W.InterfaceC5141j
    /* renamed from: g */
    public final void mo2077g() {
        this.f28469r.mo15a();
        removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f28458C;
        getLocationInWindow(iArr);
        int i8 = iArr[0];
        region.op(i8, iArr[1], getWidth() + i8, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final InterfaceC6447b getDensity() {
        return this.f28473v;
    }

    public final View getInteropView() {
        return this.f28465n;
    }

    public final C1351G getLayoutNode() {
        return this.f28463H;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f28465n.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final InterfaceC6230w getLifecycleOwner() {
        return this.f28475x;
    }

    public final InterfaceC7738q getModifier() {
        return this.f28471t;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f28461F.m1605b();
    }

    public final InterfaceC5042c getOnDensityChanged$ui_release() {
        return this.f28474w;
    }

    public final InterfaceC5042c getOnModifierChanged$ui_release() {
        return this.f28472u;
    }

    public final InterfaceC5042c getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f28457B;
    }

    public final InterfaceC5040a getRelease() {
        return this.f28470s;
    }

    public final InterfaceC5040a getReset() {
        return this.f28469r;
    }

    public final InterfaceC1761g getSavedStateRegistryOwner() {
        return this.f28476y;
    }

    public final InterfaceC5040a getUpdate() {
        return this.f28467p;
    }

    public final View getView() {
        return this.f28465n;
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: h */
    public final void mo10135h(int i8, int i9, int i10, int[] iArr) {
        if (this.f28465n.isNestedScrollingEnabled()) {
            long m16042I = AbstractC10102f.m16042I(AbstractC7082i.m12406e(i8), AbstractC7082i.m12406e(i9));
            int m12408g = AbstractC7082i.m12408g(i10);
            C0026h c0026h = this.f28464m.f31a;
            C0026h c0026h2 = null;
            if (c0026h != null && c0026h.f31637y) {
                c0026h2 = (C0026h) AbstractC1382g.m3007h(c0026h);
            }
            long mo11d0 = c0026h2 != null ? c0026h2.mo11d0(m12408g, m16042I) : 0L;
            iArr[0] = AbstractC4802a.m7936g(C10333c.m16533f(mo11d0));
            iArr[1] = AbstractC4802a.m7936g(C10333c.m16534g(mo11d0));
        }
    }

    @Override // p394t1.InterfaceC10952l
    /* renamed from: i */
    public final boolean mo10136i(View view, View view2, int i8, int i9) {
        return ((i8 & 2) == 0 && (i8 & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f28462G) {
            this.f28463H.m2885y();
            return null;
        }
        this.f28465n.postOnAnimation(new RunnableC1218c(13, this.f28456A));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f28465n.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f28477z.mo15a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f28462G) {
            this.f28463H.m2885y();
            return;
        }
        this.f28465n.postOnAnimation(new RunnableC1218c(13, this.f28456A));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().f4902a.m12757c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        this.f28465n.layout(0, 0, i10 - i8, i11 - i9);
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        View view = this.f28465n;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i8), View.MeasureSpec.getSize(i9));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i8, i9);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.f28459D = i8;
        this.f28460E = i9;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f8, float f9, boolean z8) {
        if (!this.f28465n.isNestedScrollingEnabled()) {
            return false;
        }
        AbstractC7635F.m13243x(this.f28464m.m18c(), null, null, new C7076c(z8, this, AbstractC6463r.m11197q(AbstractC7082i.m12407f(f8), AbstractC7082i.m12407f(f9)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f8, float f9) {
        if (!this.f28465n.isNestedScrollingEnabled()) {
            return false;
        }
        AbstractC7635F.m13243x(this.f28464m.m18c(), null, null, new C7077d(this, AbstractC6463r.m11197q(AbstractC7082i.m12407f(f8), AbstractC7082i.m12407f(f9)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i8) {
        super.onWindowVisibilityChanged(i8);
        if (Build.VERSION.SDK_INT >= 23 || i8 != 0) {
            return;
        }
        this.f28463H.m2885y();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z8) {
        InterfaceC5042c interfaceC5042c = this.f28457B;
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(Boolean.valueOf(z8));
        }
        super.requestDisallowInterceptTouchEvent(z8);
    }

    public final void setDensity(InterfaceC6447b interfaceC6447b) {
        if (interfaceC6447b != this.f28473v) {
            this.f28473v = interfaceC6447b;
            InterfaceC5042c interfaceC5042c = this.f28474w;
            if (interfaceC5042c != null) {
                interfaceC5042c.mo350c(interfaceC6447b);
            }
        }
    }

    public final void setLifecycleOwner(InterfaceC6230w interfaceC6230w) {
        if (interfaceC6230w != this.f28475x) {
            this.f28475x = interfaceC6230w;
            AbstractC6195S.m10582k(this, interfaceC6230w);
        }
    }

    public final void setModifier(InterfaceC7738q interfaceC7738q) {
        if (interfaceC7738q != this.f28471t) {
            this.f28471t = interfaceC7738q;
            InterfaceC5042c interfaceC5042c = this.f28472u;
            if (interfaceC5042c != null) {
                interfaceC5042c.mo350c(interfaceC7738q);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(InterfaceC5042c interfaceC5042c) {
        this.f28474w = interfaceC5042c;
    }

    public final void setOnModifierChanged$ui_release(InterfaceC5042c interfaceC5042c) {
        this.f28472u = interfaceC5042c;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(InterfaceC5042c interfaceC5042c) {
        this.f28457B = interfaceC5042c;
    }

    public final void setRelease(InterfaceC5040a interfaceC5040a) {
        this.f28470s = interfaceC5040a;
    }

    public final void setReset(InterfaceC5040a interfaceC5040a) {
        this.f28469r = interfaceC5040a;
    }

    public final void setSavedStateRegistryOwner(InterfaceC1761g interfaceC1761g) {
        if (interfaceC1761g != this.f28476y) {
            this.f28476y = interfaceC1761g;
            AbstractC5779a.m9572O(this, interfaceC1761g);
        }
    }

    public final void setUpdate(InterfaceC5040a interfaceC5040a) {
        this.f28467p = interfaceC5040a;
        this.f28468q = true;
        this.f28477z.mo15a();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // p062H0.InterfaceC1397n0
    /* renamed from: z */
    public final boolean mo2886z() {
        return isAttachedToWindow();
    }
}
