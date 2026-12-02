package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Arrays;
import java.util.WeakHashMap;
import p008B.AbstractC0203L;
import p038E3.AbstractC0747H;
import p038E3.C0748I;
import p038E3.C0753N;
import p038E3.C0758T;
import p038E3.C0785n;
import p038E3.C0788q;
import p038E3.C0790s;
import p038E3.C0791t;
import p038E3.C0792u;
import p038E3.C0794w;
import p095L.C2770w;
import p349o.AbstractC10303E;
import p394t1.AbstractC10914J;
import p401u1.C11212g;

/* loaded from: classes3.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: D */
    public boolean f25258D;

    /* renamed from: E */
    public final int f25259E;

    /* renamed from: F */
    public int[] f25260F;

    /* renamed from: G */
    public View[] f25261G;

    /* renamed from: H */
    public final SparseIntArray f25262H;

    /* renamed from: I */
    public final SparseIntArray f25263I;

    /* renamed from: J */
    public final C2770w f25264J;

    /* renamed from: K */
    public final Rect f25265K;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f25258D = false;
        this.f25259E = -1;
        this.f25262H = new SparseIntArray();
        this.f25263I = new SparseIntArray();
        C2770w c2770w = new C2770w(2);
        this.f25264J = c2770w;
        this.f25265K = new Rect();
        int i10 = AbstractC0747H.m1620D(context, attributeSet, i8, i9).f2600b;
        if (i10 == this.f25259E) {
            return;
        }
        this.f25258D = true;
        if (i10 < 1) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i10, "Span count should be at least 1. Provided "));
        }
        this.f25259E = i10;
        c2770w.m5063y();
        m1662h0();
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: E */
    public final int mo1628E(C0753N c0753n, C0758T c0758t) {
        if (this.f25269o == 0) {
            return this.f25259E;
        }
        if (c0758t.m1706b() < 1) {
            return 0;
        }
        return m10694Y0(c0758t.m1706b() - 1, c0753n, c0758t) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: E0 */
    public final View mo10687E0(C0753N c0753n, C0758T c0758t, boolean z8, boolean z9) {
        int i8;
        int i9;
        int m1686u = m1686u();
        int i10 = 1;
        if (z9) {
            i9 = m1686u() - 1;
            i8 = -1;
            i10 = -1;
        } else {
            i8 = m1686u;
            i9 = 0;
        }
        int m1706b = c0758t.m1706b();
        m10721y0();
        int m1814j = this.f25271q.m1814j();
        int m1811g = this.f25271q.m1811g();
        View view = null;
        View view2 = null;
        while (i9 != i8) {
            View m1685t = m1685t(i9);
            int m1619C = AbstractC0747H.m1619C(m1685t);
            if (m1619C >= 0 && m1619C < m1706b && m10695Z0(m1619C, c0753n, c0758t) == 0) {
                if (((C0748I) m1685t.getLayoutParams()).f2617a.m1714g()) {
                    if (view2 == null) {
                        view2 = m1685t;
                    }
                } else {
                    if (this.f25271q.m1809e(m1685t) < m1811g && this.f25271q.m1806b(m1685t) >= m1814j) {
                        return m1685t;
                    }
                    if (view == null) {
                        view = m1685t;
                    }
                }
            }
            i9 += i10;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        r22.f2835b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v37 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo10688K0(C0753N c0753n, C0758T c0758t, C0792u c0792u, C0791t c0791t) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int m1624v;
        int i16;
        ?? r8;
        int i17;
        View m1804b;
        C0794w c0794w = this.f25271q;
        switch (c0794w.f2856d) {
            case 0:
                i8 = c0794w.f2853a.f2614l;
                break;
            default:
                i8 = c0794w.f2853a.f2613k;
                break;
        }
        boolean z8 = i8 != 1073741824;
        int i18 = m1686u() > 0 ? this.f25260F[this.f25259E] : 0;
        if (z8) {
            m10698c1();
        }
        boolean z9 = c0792u.f2842e == 1;
        int i19 = this.f25259E;
        if (!z9) {
            i19 = m10695Z0(c0792u.f2841d, c0753n, c0758t) + m10696a1(c0792u.f2841d, c0753n, c0758t);
        }
        int i20 = 0;
        while (i20 < this.f25259E && (i17 = c0792u.f2841d) >= 0 && i17 < c0758t.m1706b() && i19 > 0) {
            int i21 = c0792u.f2841d;
            int m10696a1 = m10696a1(i21, c0753n, c0758t);
            if (m10696a1 > this.f25259E) {
                throw new IllegalArgumentException(AbstractC0203L.m514o(AbstractC0203L.m517r(i21, m10696a1, "Item at position ", " requires ", " spans but GridLayoutManager has only "), this.f25259E, " spans."));
            }
            i19 -= m10696a1;
            if (i19 >= 0 && (m1804b = c0792u.m1804b(c0753n)) != null) {
                this.f25261G[i20] = m1804b;
                i20++;
            }
        }
        if (z9) {
            i10 = i20;
            i9 = 0;
            i11 = 1;
        } else {
            i9 = i20 - 1;
            i10 = -1;
            i11 = -1;
        }
        int i22 = 0;
        while (i9 != i10) {
            View view = this.f25261G[i9];
            C0788q c0788q = (C0788q) view.getLayoutParams();
            int m10696a12 = m10696a1(AbstractC0747H.m1619C(view), c0753n, c0758t);
            c0788q.f2818f = m10696a12;
            c0788q.f2817e = i22;
            i22 += m10696a12;
            i9 += i11;
        }
        float f8 = 0.0f;
        int i23 = 0;
        for (int i24 = 0; i24 < i20; i24++) {
            View view2 = this.f25261G[i24];
            if (c0792u.f2848k != null) {
                r8 = 0;
                r8 = 0;
                if (z9) {
                    m1648a(view2, -1, true);
                } else {
                    m1648a(view2, 0, true);
                }
            } else if (z9) {
                r8 = 0;
                m1648a(view2, -1, false);
            } else {
                r8 = 0;
                m1648a(view2, 0, false);
            }
            RecyclerView recyclerView = this.f2604b;
            Rect rect = this.f25265K;
            if (recyclerView == null) {
                rect.set(r8, r8, r8, r8);
            } else {
                rect.set(recyclerView.m10735G(view2));
            }
            m10697b1(view2, i8, r8);
            int m1807c = this.f25271q.m1807c(view2);
            if (m1807c > i23) {
                i23 = m1807c;
            }
            float m1808d = (this.f25271q.m1808d(view2) * 1.0f) / ((C0788q) view2.getLayoutParams()).f2818f;
            if (m1808d > f8) {
                f8 = m1808d;
            }
        }
        if (z8) {
            m10691V0(Math.max(Math.round(f8 * this.f25259E), i18));
            i23 = 0;
            for (int i25 = 0; i25 < i20; i25++) {
                View view3 = this.f25261G[i25];
                m10697b1(view3, 1073741824, true);
                int m1807c2 = this.f25271q.m1807c(view3);
                if (m1807c2 > i23) {
                    i23 = m1807c2;
                }
            }
        }
        for (int i26 = 0; i26 < i20; i26++) {
            View view4 = this.f25261G[i26];
            if (this.f25271q.m1807c(view4) != i23) {
                C0788q c0788q2 = (C0788q) view4.getLayoutParams();
                Rect rect2 = c0788q2.f2618b;
                int i27 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0788q2).topMargin + ((ViewGroup.MarginLayoutParams) c0788q2).bottomMargin;
                int i28 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c0788q2).leftMargin + ((ViewGroup.MarginLayoutParams) c0788q2).rightMargin;
                int m10693X0 = m10693X0(c0788q2.f2817e, c0788q2.f2818f);
                if (this.f25269o == 1) {
                    i16 = AbstractC0747H.m1624v(m10693X0, 1073741824, i28, false, ((ViewGroup.MarginLayoutParams) c0788q2).width);
                    m1624v = View.MeasureSpec.makeMeasureSpec(i23 - i27, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i23 - i28, 1073741824);
                    m1624v = AbstractC0747H.m1624v(m10693X0, 1073741824, i27, false, ((ViewGroup.MarginLayoutParams) c0788q2).height);
                    i16 = makeMeasureSpec;
                }
                if (m1682r0(view4, i16, m1624v, (C0748I) view4.getLayoutParams())) {
                    view4.measure(i16, m1624v);
                }
            }
        }
        c0791t.f2834a = i23;
        if (this.f25269o != 1) {
            if (c0792u.f2843f == -1) {
                int i29 = c0792u.f2839b;
                i13 = i29 - i23;
                i12 = i29;
            } else {
                int i30 = c0792u.f2839b;
                i12 = i30 + i23;
                i13 = i30;
            }
            i14 = 0;
            i15 = 0;
        } else if (c0792u.f2843f == -1) {
            i15 = c0792u.f2839b;
            i14 = i15 - i23;
            i13 = 0;
            i12 = 0;
        } else {
            int i31 = c0792u.f2839b;
            i14 = i31;
            i12 = 0;
            i15 = i31 + i23;
            i13 = 0;
        }
        for (int i32 = 0; i32 < i20; i32++) {
            View view5 = this.f25261G[i32];
            C0788q c0788q3 = (C0788q) view5.getLayoutParams();
            if (this.f25269o != 1) {
                i14 = m1627B() + this.f25260F[c0788q3.f2817e];
                i15 = this.f25271q.m1808d(view5) + i14;
            } else if (m10708J0()) {
                int m1689z = m1689z() + this.f25260F[this.f25259E - c0788q3.f2817e];
                i12 = m1689z;
                i13 = m1689z - this.f25271q.m1808d(view5);
            } else {
                i13 = m1689z() + this.f25260F[c0788q3.f2817e];
                i12 = this.f25271q.m1808d(view5) + i13;
            }
            AbstractC0747H.m1622I(view5, i13, i14, i12, i15);
            if (c0788q3.f2617a.m1714g() || c0788q3.f2617a.m1717j()) {
                c0791t.f2836c = true;
            }
            c0791t.f2837d = view5.hasFocusable() | c0791t.f2837d;
        }
        Arrays.fill(this.f25261G, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: L0 */
    public final void mo10689L0(C0753N c0753n, C0758T c0758t, C0790s c0790s, int i8) {
        m10698c1();
        if (c0758t.m1706b() > 0 && !c0758t.f2644f) {
            boolean z8 = i8 == 1;
            int m10695Z0 = m10695Z0(c0790s.f2830c, c0753n, c0758t);
            if (z8) {
                while (m10695Z0 > 0) {
                    int i9 = c0790s.f2830c;
                    if (i9 <= 0) {
                        break;
                    }
                    int i10 = i9 - 1;
                    c0790s.f2830c = i10;
                    m10695Z0 = m10695Z0(i10, c0753n, c0758t);
                }
            } else {
                int m1706b = c0758t.m1706b() - 1;
                int i11 = c0790s.f2830c;
                while (i11 < m1706b) {
                    int i12 = i11 + 1;
                    int m10695Z02 = m10695Z0(i12, c0753n, c0758t);
                    if (m10695Z02 <= m10695Z0) {
                        break;
                    }
                    i11 = i12;
                    m10695Z0 = m10695Z02;
                }
                c0790s.f2830c = i11;
            }
        }
        m10692W0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0107, code lost:
    
        if (r13 == (r2 > r8)) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0021, code lost:
    
        if (((java.util.ArrayList) r22.f2603a.f24123p).contains(r3) != false) goto L10;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo1635N(View view, int i8, C0753N c0753n, C0758T c0758t) {
        View m10775y;
        int m1686u;
        int i9;
        int i10;
        View view2;
        View view3;
        int i11;
        int i12;
        C0753N c0753n2 = c0753n;
        C0758T c0758t2 = c0758t;
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView != null) {
            m10775y = recyclerView.m10775y(view);
            if (m10775y != null) {
            }
        }
        m10775y = null;
        if (m10775y != null) {
            C0788q c0788q = (C0788q) m10775y.getLayoutParams();
            int i13 = c0788q.f2817e;
            int i14 = c0788q.f2818f + i13;
            if (super.mo1635N(view, i8, c0753n, c0758t) != null) {
                if ((m10720x0(i8) == 1) != this.f25274t) {
                    i9 = m1686u() - 1;
                    m1686u = -1;
                    i10 = -1;
                } else {
                    m1686u = m1686u();
                    i9 = 0;
                    i10 = 1;
                }
                boolean z8 = this.f25269o == 1 && m10708J0();
                int m10694Y0 = m10694Y0(i9, c0753n2, c0758t2);
                View view4 = null;
                int i15 = i9;
                int i16 = -1;
                int i17 = 0;
                int i18 = -1;
                View view5 = null;
                int i19 = 0;
                while (true) {
                    view2 = view5;
                    if (i15 == m1686u) {
                        break;
                    }
                    int m10694Y02 = m10694Y0(i15, c0753n2, c0758t2);
                    View m1685t = m1685t(i15);
                    if (m1685t == m10775y) {
                        break;
                    }
                    if (!m1685t.hasFocusable() || m10694Y02 == m10694Y0) {
                        C0788q c0788q2 = (C0788q) m1685t.getLayoutParams();
                        int i20 = c0788q2.f2817e;
                        view3 = m10775y;
                        int i21 = c0788q2.f2818f + i20;
                        if (m1685t.hasFocusable() && i20 == i13 && i21 == i14) {
                            return m1685t;
                        }
                        if (!(m1685t.hasFocusable() && view4 == null) && (m1685t.hasFocusable() || view2 != null)) {
                            i11 = m1686u;
                            int min = Math.min(i21, i14) - Math.max(i20, i13);
                            if (m1685t.hasFocusable()) {
                                if (min <= i17) {
                                    if (min == i17) {
                                    }
                                    i12 = i17;
                                }
                                i12 = i17;
                            } else {
                                if (view4 == null) {
                                    i12 = i17;
                                    if (!this.f2605c.m5036A(m1685t) || !this.f2606d.m5036A(m1685t)) {
                                        if (min <= i19) {
                                            if (min == i19) {
                                            }
                                        }
                                    }
                                }
                                i12 = i17;
                            }
                        } else {
                            i12 = i17;
                            i11 = m1686u;
                        }
                        if (m1685t.hasFocusable()) {
                            int i22 = c0788q2.f2817e;
                            i17 = Math.min(i21, i14) - Math.max(i20, i13);
                            view4 = m1685t;
                            i18 = i22;
                            view5 = view2;
                        } else {
                            int i23 = c0788q2.f2817e;
                            view5 = m1685t;
                            i16 = i23;
                            i17 = i12;
                            i19 = Math.min(i21, i14) - Math.max(i20, i13);
                        }
                        i15 += i10;
                        c0753n2 = c0753n;
                        c0758t2 = c0758t;
                        m10775y = view3;
                        m1686u = i11;
                    } else {
                        if (view4 != null) {
                            break;
                        }
                        view3 = m10775y;
                        i12 = i17;
                        i11 = m1686u;
                    }
                    view5 = view2;
                    i17 = i12;
                    i15 += i10;
                    c0753n2 = c0753n;
                    c0758t2 = c0758t;
                    m10775y = view3;
                    m1686u = i11;
                }
                return view4 != null ? view4 : view2;
            }
        }
        return null;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: P */
    public final void mo1637P(C0753N c0753n, C0758T c0758t, C11212g c11212g) {
        super.mo1637P(c0753n, c0758t, c11212g);
        c11212g.m18434g("android.widget.GridView");
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: Q */
    public final void mo1638Q(C0753N c0753n, C0758T c0758t, View view, C11212g c11212g) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0788q)) {
            m1639R(view, c11212g);
            return;
        }
        C0788q c0788q = (C0788q) layoutParams;
        int m10694Y0 = m10694Y0(c0788q.f2617a.m1709b(), c0753n, c0758t);
        int i8 = this.f25269o;
        AccessibilityNodeInfo accessibilityNodeInfo = c11212g.f47666a;
        if (i8 == 0) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(c0788q.f2817e, c0788q.f2818f, m10694Y0, 1, false, false));
        } else {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(m10694Y0, 1, c0788q.f2817e, c0788q.f2818f, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: R0 */
    public final void mo10690R0(boolean z8) {
        if (z8) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo10690R0(false);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: S */
    public final void mo1640S(int i8, int i9) {
        C2770w c2770w = this.f25264J;
        c2770w.m5063y();
        ((SparseIntArray) c2770w.f9799o).clear();
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: T */
    public final void mo1641T() {
        C2770w c2770w = this.f25264J;
        c2770w.m5063y();
        ((SparseIntArray) c2770w.f9799o).clear();
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: U */
    public final void mo1642U(int i8, int i9) {
        C2770w c2770w = this.f25264J;
        c2770w.m5063y();
        ((SparseIntArray) c2770w.f9799o).clear();
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: V */
    public final void mo1643V(int i8, int i9) {
        C2770w c2770w = this.f25264J;
        c2770w.m5063y();
        ((SparseIntArray) c2770w.f9799o).clear();
    }

    /* renamed from: V0 */
    public final void m10691V0(int i8) {
        int i9;
        int[] iArr = this.f25260F;
        int i10 = this.f25259E;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i8) {
            iArr = new int[i10 + 1];
        }
        int i11 = 0;
        iArr[0] = 0;
        int i12 = i8 / i10;
        int i13 = i8 % i10;
        int i14 = 0;
        for (int i15 = 1; i15 <= i10; i15++) {
            i11 += i13;
            if (i11 <= 0 || i10 - i11 >= i13) {
                i9 = i12;
            } else {
                i9 = i12 + 1;
                i11 -= i10;
            }
            i14 += i9;
            iArr[i15] = i14;
        }
        this.f25260F = iArr;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: W */
    public final void mo1644W(int i8, int i9) {
        C2770w c2770w = this.f25264J;
        c2770w.m5063y();
        ((SparseIntArray) c2770w.f9799o).clear();
    }

    /* renamed from: W0 */
    public final void m10692W0() {
        View[] viewArr = this.f25261G;
        if (viewArr == null || viewArr.length != this.f25259E) {
            this.f25261G = new View[this.f25259E];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: X */
    public final void mo1645X(C0753N c0753n, C0758T c0758t) {
        boolean z8 = c0758t.f2644f;
        SparseIntArray sparseIntArray = this.f25263I;
        SparseIntArray sparseIntArray2 = this.f25262H;
        if (z8) {
            int m1686u = m1686u();
            for (int i8 = 0; i8 < m1686u; i8++) {
                C0788q c0788q = (C0788q) m1685t(i8).getLayoutParams();
                int m1709b = c0788q.f2617a.m1709b();
                sparseIntArray2.put(m1709b, c0788q.f2818f);
                sparseIntArray.put(m1709b, c0788q.f2817e);
            }
        }
        super.mo1645X(c0753n, c0758t);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    /* renamed from: X0 */
    public final int m10693X0(int i8, int i9) {
        if (this.f25269o != 1 || !m10708J0()) {
            int[] iArr = this.f25260F;
            return iArr[i9 + i8] - iArr[i8];
        }
        int[] iArr2 = this.f25260F;
        int i10 = this.f25259E;
        return iArr2[i10 - i8] - iArr2[(i10 - i8) - i9];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: Y */
    public final void mo1646Y(C0758T c0758t) {
        super.mo1646Y(c0758t);
        this.f25258D = false;
    }

    /* renamed from: Y0 */
    public final int m10694Y0(int i8, C0753N c0753n, C0758T c0758t) {
        boolean z8 = c0758t.f2644f;
        C2770w c2770w = this.f25264J;
        if (!z8) {
            int i9 = this.f25259E;
            c2770w.getClass();
            return C2770w.m5035w(i8, i9);
        }
        int m1693b = c0753n.m1693b(i8);
        if (m1693b != -1) {
            int i10 = this.f25259E;
            c2770w.getClass();
            return C2770w.m5035w(m1693b, i10);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i8);
        return 0;
    }

    /* renamed from: Z0 */
    public final int m10695Z0(int i8, C0753N c0753n, C0758T c0758t) {
        boolean z8 = c0758t.f2644f;
        C2770w c2770w = this.f25264J;
        if (!z8) {
            int i9 = this.f25259E;
            c2770w.getClass();
            return i8 % i9;
        }
        int i10 = this.f25263I.get(i8, -1);
        if (i10 != -1) {
            return i10;
        }
        int m1693b = c0753n.m1693b(i8);
        if (m1693b != -1) {
            int i11 = this.f25259E;
            c2770w.getClass();
            return m1693b % i11;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i8);
        return 0;
    }

    /* renamed from: a1 */
    public final int m10696a1(int i8, C0753N c0753n, C0758T c0758t) {
        boolean z8 = c0758t.f2644f;
        C2770w c2770w = this.f25264J;
        if (!z8) {
            c2770w.getClass();
            return 1;
        }
        int i9 = this.f25262H.get(i8, -1);
        if (i9 != -1) {
            return i9;
        }
        if (c0753n.m1693b(i8) != -1) {
            c2770w.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i8);
        return 1;
    }

    /* renamed from: b1 */
    public final void m10697b1(View view, int i8, boolean z8) {
        int i9;
        int i10;
        C0788q c0788q = (C0788q) view.getLayoutParams();
        Rect rect = c0788q.f2618b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0788q).topMargin + ((ViewGroup.MarginLayoutParams) c0788q).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0788q).leftMargin + ((ViewGroup.MarginLayoutParams) c0788q).rightMargin;
        int m10693X0 = m10693X0(c0788q.f2817e, c0788q.f2818f);
        if (this.f25269o == 1) {
            i10 = AbstractC0747H.m1624v(m10693X0, i8, i12, false, ((ViewGroup.MarginLayoutParams) c0788q).width);
            i9 = AbstractC0747H.m1624v(this.f25271q.m1815k(), this.f2614l, i11, true, ((ViewGroup.MarginLayoutParams) c0788q).height);
        } else {
            int m1624v = AbstractC0747H.m1624v(m10693X0, i8, i11, false, ((ViewGroup.MarginLayoutParams) c0788q).height);
            int m1624v2 = AbstractC0747H.m1624v(this.f25271q.m1815k(), this.f2613k, i12, true, ((ViewGroup.MarginLayoutParams) c0788q).width);
            i9 = m1624v;
            i10 = m1624v2;
        }
        C0748I c0748i = (C0748I) view.getLayoutParams();
        if (z8 ? m1682r0(view, i10, i9, c0748i) : m1678p0(view, i10, i9, c0748i)) {
            view.measure(i10, i9);
        }
    }

    /* renamed from: c1 */
    public final void m10698c1() {
        int m1688y;
        int m1627B;
        if (this.f25269o == 1) {
            m1688y = this.f2615m - m1626A();
            m1627B = m1689z();
        } else {
            m1688y = this.f2616n - m1688y();
            m1627B = m1627B();
        }
        m10691V0(m1688y - m1627B);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: e */
    public final boolean mo1656e(C0748I c0748i) {
        return c0748i instanceof C0788q;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: i0 */
    public final int mo1664i0(int i8, C0753N c0753n, C0758T c0758t) {
        m10698c1();
        m10692W0();
        return super.mo1664i0(i8, c0753n, c0758t);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: j */
    public final int mo1665j(C0758T c0758t) {
        return m10718v0(c0758t);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: j0 */
    public final int mo1666j0(int i8, C0753N c0753n, C0758T c0758t) {
        m10698c1();
        m10692W0();
        return super.mo1666j0(i8, c0753n, c0758t);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: k */
    public final int mo1667k(C0758T c0758t) {
        return m10719w0(c0758t);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: m */
    public final int mo1671m(C0758T c0758t) {
        return m10718v0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: m0 */
    public final void mo1672m0(Rect rect, int i8, int i9) {
        int m1623f;
        int m1623f2;
        if (this.f25260F == null) {
            super.mo1672m0(rect, i8, i9);
        }
        int m1626A = m1626A() + m1689z();
        int m1688y = m1688y() + m1627B();
        if (this.f25269o == 1) {
            int height = rect.height() + m1688y;
            RecyclerView recyclerView = this.f2604b;
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            m1623f2 = AbstractC0747H.m1623f(i9, height, recyclerView.getMinimumHeight());
            int[] iArr = this.f25260F;
            m1623f = AbstractC0747H.m1623f(i8, iArr[iArr.length - 1] + m1626A, this.f2604b.getMinimumWidth());
        } else {
            int width = rect.width() + m1626A;
            RecyclerView recyclerView2 = this.f2604b;
            WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
            m1623f = AbstractC0747H.m1623f(i8, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f25260F;
            m1623f2 = AbstractC0747H.m1623f(i9, iArr2[iArr2.length - 1] + m1688y, this.f2604b.getMinimumHeight());
        }
        this.f2604b.setMeasuredDimension(m1623f, m1623f2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: n */
    public final int mo1673n(C0758T c0758t) {
        return m10719w0(c0758t);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: q */
    public final C0748I mo1679q() {
        return this.f25269o == 0 ? new C0788q(-2, -1) : new C0788q(-1, -2);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: r */
    public final C0748I mo1681r(Context context, AttributeSet attributeSet) {
        C0788q c0788q = new C0788q(context, attributeSet);
        c0788q.f2817e = -1;
        c0788q.f2818f = 0;
        return c0788q;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: s */
    public final C0748I mo1683s(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C0788q c0788q = new C0788q((ViewGroup.MarginLayoutParams) layoutParams);
            c0788q.f2817e = -1;
            c0788q.f2818f = 0;
            return c0788q;
        }
        C0788q c0788q2 = new C0788q(layoutParams);
        c0788q2.f2817e = -1;
        c0788q2.f2818f = 0;
        return c0788q2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p038E3.AbstractC0747H
    /* renamed from: s0 */
    public final boolean mo1684s0() {
        return this.f25279y == null && !this.f25258D;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: t0 */
    public final void mo10699t0(C0758T c0758t, C0792u c0792u, C0785n c0785n) {
        int i8;
        int i9 = this.f25259E;
        for (int i10 = 0; i10 < this.f25259E && (i8 = c0792u.f2841d) >= 0 && i8 < c0758t.m1706b() && i9 > 0; i10++) {
            c0785n.m1790b(c0792u.f2841d, Math.max(0, c0792u.f2844g));
            this.f25264J.getClass();
            i9--;
            c0792u.f2841d += c0792u.f2842e;
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: w */
    public final int mo1687w(C0753N c0753n, C0758T c0758t) {
        if (this.f25269o == 1) {
            return this.f25259E;
        }
        if (c0758t.m1706b() < 1) {
            return 0;
        }
        return m10694Y0(c0758t.m1706b() - 1, c0753n, c0758t) + 1;
    }
}
