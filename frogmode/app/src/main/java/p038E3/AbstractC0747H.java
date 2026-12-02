package p038E3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.support.v4.media.session.C6062z;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p030D3.AbstractC0586a;
import p095L.C2770w;
import p384s.C10817H;
import p394t1.AbstractC10914J;
import p401u1.C11212g;

/* renamed from: E3.H */
/* loaded from: classes3.dex */
public abstract class AbstractC0747H {

    /* renamed from: a */
    public C6062z f2603a;

    /* renamed from: b */
    public RecyclerView f2604b;

    /* renamed from: c */
    public final C2770w f2605c;

    /* renamed from: d */
    public final C2770w f2606d;

    /* renamed from: e */
    public boolean f2607e;

    /* renamed from: f */
    public boolean f2608f;

    /* renamed from: g */
    public final boolean f2609g;

    /* renamed from: h */
    public final boolean f2610h;

    /* renamed from: i */
    public int f2611i;

    /* renamed from: j */
    public boolean f2612j;

    /* renamed from: k */
    public int f2613k;

    /* renamed from: l */
    public int f2614l;

    /* renamed from: m */
    public int f2615m;

    /* renamed from: n */
    public int f2616n;

    public AbstractC0747H() {
        C0745F c0745f = new C0745F(this, 0);
        C0745F c0745f2 = new C0745F(this, 1);
        this.f2605c = new C2770w(c0745f);
        this.f2606d = new C2770w(c0745f2);
        this.f2607e = false;
        this.f2608f = false;
        this.f2609g = true;
        this.f2610h = true;
    }

    /* renamed from: C */
    public static int m1619C(View view) {
        return ((C0748I) view.getLayoutParams()).f2617a.m1709b();
    }

    /* renamed from: D */
    public static C0746G m1620D(Context context, AttributeSet attributeSet, int i8, int i9) {
        C0746G c0746g = new C0746G();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0586a.f2101a, i8, i9);
        c0746g.f2599a = obtainStyledAttributes.getInt(0, 1);
        c0746g.f2600b = obtainStyledAttributes.getInt(10, 1);
        c0746g.f2601c = obtainStyledAttributes.getBoolean(9, false);
        c0746g.f2602d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return c0746g;
    }

    /* renamed from: H */
    public static boolean m1621H(int i8, int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (i10 > 0 && i8 != i10) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i8;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i8;
        }
        return true;
    }

    /* renamed from: I */
    public static void m1622I(View view, int i8, int i9, int i10, int i11) {
        C0748I c0748i = (C0748I) view.getLayoutParams();
        Rect rect = c0748i.f2618b;
        view.layout(i8 + rect.left + ((ViewGroup.MarginLayoutParams) c0748i).leftMargin, i9 + rect.top + ((ViewGroup.MarginLayoutParams) c0748i).topMargin, (i10 - rect.right) - ((ViewGroup.MarginLayoutParams) c0748i).rightMargin, (i11 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c0748i).bottomMargin);
    }

    /* renamed from: f */
    public static int m1623f(int i8, int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i9, i10) : size : Math.min(size, Math.max(i9, i10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r5 == 1073741824) goto L14;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m1624v(int i8, int i9, int i10, boolean z8, int i11) {
        int max = Math.max(0, i8 - i10);
        if (z8) {
            if (i11 < 0) {
                if (i11 == -1) {
                    if (i9 != Integer.MIN_VALUE) {
                        if (i9 != 0) {
                        }
                    }
                    i11 = max;
                }
                i9 = 0;
                i11 = 0;
            }
            i9 = 1073741824;
        } else {
            if (i11 < 0) {
                if (i11 != -1) {
                    if (i11 == -2) {
                        i9 = (i9 == Integer.MIN_VALUE || i9 == 1073741824) ? Integer.MIN_VALUE : 0;
                    }
                    i9 = 0;
                    i11 = 0;
                }
                i11 = max;
            }
            i9 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(i11, i9);
    }

    /* renamed from: x */
    public static void m1625x(View view, Rect rect) {
        int[] iArr = RecyclerView.f25281I0;
        C0748I c0748i = (C0748I) view.getLayoutParams();
        Rect rect2 = c0748i.f2618b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c0748i).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c0748i).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c0748i).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0748i).bottomMargin);
    }

    /* renamed from: A */
    public final int m1626A() {
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* renamed from: B */
    public final int m1627B() {
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* renamed from: E */
    public int mo1628E(C0753N c0753n, C0758T c0758t) {
        return -1;
    }

    /* renamed from: F */
    public final void m1629F(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((C0748I) view.getLayoutParams()).f2618b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f2604b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f2604b.f25351w;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    /* renamed from: G */
    public abstract boolean mo1630G();

    /* renamed from: J */
    public void mo1631J(int i8) {
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView != null) {
            int m10072F = recyclerView.f25341r.m10072F();
            for (int i9 = 0; i9 < m10072F; i9++) {
                recyclerView.f25341r.m10071E(i9).offsetLeftAndRight(i8);
            }
        }
    }

    /* renamed from: K */
    public void mo1632K(int i8) {
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView != null) {
            int m10072F = recyclerView.f25341r.m10072F();
            for (int i9 = 0; i9 < m10072F; i9++) {
                recyclerView.f25341r.m10071E(i9).offsetTopAndBottom(i8);
            }
        }
    }

    /* renamed from: M */
    public abstract void mo1634M(RecyclerView recyclerView);

    /* renamed from: N */
    public abstract View mo1635N(View view, int i8, C0753N c0753n, C0758T c0758t);

    /* renamed from: O */
    public void mo1636O(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f2604b;
        C0753N c0753n = recyclerView.f25335o;
        C0758T c0758t = recyclerView.f25338p0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z8 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f2604b.canScrollVertically(-1) && !this.f2604b.canScrollHorizontally(-1) && !this.f2604b.canScrollHorizontally(1)) {
            z8 = false;
        }
        accessibilityEvent.setScrollable(z8);
        AbstractC0797z abstractC0797z = this.f2604b.f25353x;
        if (abstractC0797z != null) {
            accessibilityEvent.setItemCount(abstractC0797z.mo1827a());
        }
    }

    /* renamed from: P */
    public void mo1637P(C0753N c0753n, C0758T c0758t, C11212g c11212g) {
        boolean canScrollVertically = this.f2604b.canScrollVertically(-1);
        AccessibilityNodeInfo accessibilityNodeInfo = c11212g.f47666a;
        if (canScrollVertically || this.f2604b.canScrollHorizontally(-1)) {
            c11212g.m18429a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.f2604b.canScrollVertically(1) || this.f2604b.canScrollHorizontally(1)) {
            c11212g.m18429a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(mo1628E(c0753n, c0758t), mo1687w(c0753n, c0758t), false, 0));
    }

    /* renamed from: R */
    public final void m1639R(View view, C11212g c11212g) {
        AbstractC0762X m10724F = RecyclerView.m10724F(view);
        if (m10724F == null || m10724F.m1714g() || ((ArrayList) this.f2603a.f24123p).contains(m10724F.f2660a)) {
            return;
        }
        RecyclerView recyclerView = this.f2604b;
        mo1638Q(recyclerView.f25335o, recyclerView.f25338p0, view, c11212g);
    }

    /* renamed from: X */
    public abstract void mo1645X(C0753N c0753n, C0758T c0758t);

    /* renamed from: Y */
    public abstract void mo1646Y(C0758T c0758t);

    /* renamed from: Z */
    public abstract void mo1647Z(Parcelable parcelable);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e9  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1648a(View view, int i8, boolean z8) {
        int m1745S;
        AbstractC0762X m10724F = RecyclerView.m10724F(view);
        if (z8 || m10724F.m1714g()) {
            C10817H c10817h = (C10817H) this.f2604b.f25343s.f47926n;
            C0778g0 c0778g0 = (C0778g0) c10817h.get(m10724F);
            if (c0778g0 == null) {
                c0778g0 = C0778g0.m1777a();
                c10817h.put(m10724F, c0778g0);
            }
            c0778g0.f2747a |= 1;
        } else {
            this.f2604b.f25343s.m18509P(m10724F);
        }
        C0748I c0748i = (C0748I) view.getLayoutParams();
        if (m10724F.m1722o() || m10724F.m1715h()) {
            if (m10724F.m1715h()) {
                m10724F.f2672m.m1703l(m10724F);
            } else {
                m10724F.f2668i &= -33;
            }
            this.f2603a.m10103q(view, i8, view.getLayoutParams(), false);
        } else if (view.getParent() == this.f2604b) {
            C6062z c6062z = this.f2603a;
            int indexOfChild = ((C0796y) c6062z.f24121n).f2857a.indexOfChild(view);
            if (indexOfChild != -1) {
                C0767b c0767b = (C0767b) c6062z.f24122o;
                if (!c0767b.m1748V(indexOfChild)) {
                    m1745S = indexOfChild - c0767b.m1745S(indexOfChild);
                    if (i8 == -1) {
                        i8 = this.f2603a.m10072F();
                    }
                    if (m1745S != -1) {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f2604b.indexOfChild(view) + this.f2604b.m10773w());
                    }
                    if (m1745S != i8) {
                        AbstractC0747H abstractC0747H = this.f2604b.f25355y;
                        View m1685t = abstractC0747H.m1685t(m1745S);
                        if (m1685t == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + m1745S + abstractC0747H.f2604b.toString());
                        }
                        abstractC0747H.m1685t(m1745S);
                        abstractC0747H.f2603a.m10111z(m1745S);
                        C0748I c0748i2 = (C0748I) m1685t.getLayoutParams();
                        AbstractC0762X m10724F2 = RecyclerView.m10724F(m1685t);
                        if (m10724F2.m1714g()) {
                            C10817H c10817h2 = (C10817H) abstractC0747H.f2604b.f25343s.f47926n;
                            C0778g0 c0778g02 = (C0778g0) c10817h2.get(m10724F2);
                            if (c0778g02 == null) {
                                c0778g02 = C0778g0.m1777a();
                                c10817h2.put(m10724F2, c0778g02);
                            }
                            c0778g02.f2747a = 1 | c0778g02.f2747a;
                        } else {
                            abstractC0747H.f2604b.f25343s.m18509P(m10724F2);
                        }
                        abstractC0747H.f2603a.m10103q(m1685t, i8, c0748i2, m10724F2.m1714g());
                    }
                }
            }
            m1745S = -1;
            if (i8 == -1) {
            }
            if (m1745S != -1) {
            }
        } else {
            this.f2603a.m10101n(view, i8, false);
            c0748i.f2619c = true;
        }
        if (c0748i.f2620d) {
            m10724F.f2660a.invalidate();
            c0748i.f2620d = false;
        }
    }

    /* renamed from: a0 */
    public abstract Parcelable mo1649a0();

    /* renamed from: b */
    public abstract void mo1650b(String str);

    /* renamed from: c */
    public abstract boolean mo1652c();

    /* renamed from: c0 */
    public final void m1653c0(C0753N c0753n) {
        for (int m1686u = m1686u() - 1; m1686u >= 0; m1686u--) {
            if (!RecyclerView.m10724F(m1685t(m1686u)).m1721n()) {
                View m1685t = m1685t(m1686u);
                m1658f0(m1686u);
                c0753n.m1699h(m1685t);
            }
        }
    }

    /* renamed from: d */
    public abstract boolean mo1654d();

    /* renamed from: d0 */
    public final void m1655d0(C0753N c0753n) {
        ArrayList arrayList;
        int size = ((ArrayList) c0753n.f2631d).size();
        int i8 = size - 1;
        while (true) {
            arrayList = (ArrayList) c0753n.f2631d;
            if (i8 < 0) {
                break;
            }
            View view = ((AbstractC0762X) arrayList.get(i8)).f2660a;
            AbstractC0762X m10724F = RecyclerView.m10724F(view);
            if (!m10724F.m1721n()) {
                m10724F.m1720m(false);
                if (m10724F.m1716i()) {
                    this.f2604b.removeDetachedView(view, false);
                }
                AbstractC0744E abstractC0744E = this.f2604b.f25317V;
                if (abstractC0744E != null) {
                    abstractC0744E.mo1612d(m10724F);
                }
                m10724F.m1720m(true);
                AbstractC0762X m10724F2 = RecyclerView.m10724F(view);
                m10724F2.f2672m = null;
                m10724F2.f2673n = false;
                m10724F2.f2668i &= -33;
                c0753n.m1700i(m10724F2);
            }
            i8--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) c0753n.f2632e;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f2604b.invalidate();
        }
    }

    /* renamed from: e */
    public boolean mo1656e(C0748I c0748i) {
        return c0748i != null;
    }

    /* renamed from: e0 */
    public final void m1657e0(View view, C0753N c0753n) {
        C6062z c6062z = this.f2603a;
        C0796y c0796y = (C0796y) c6062z.f24121n;
        int indexOfChild = c0796y.f2857a.indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((C0767b) c6062z.f24122o).m1750X(indexOfChild)) {
                c6062z.m10094d0(view);
            }
            c0796y.m1826h(indexOfChild);
        }
        c0753n.m1699h(view);
    }

    /* renamed from: f0 */
    public final void m1658f0(int i8) {
        if (m1685t(i8) != null) {
            C6062z c6062z = this.f2603a;
            int m10074H = c6062z.m10074H(i8);
            C0796y c0796y = (C0796y) c6062z.f24121n;
            View childAt = c0796y.f2857a.getChildAt(m10074H);
            if (childAt == null) {
                return;
            }
            if (((C0767b) c6062z.f24122o).m1750X(m10074H)) {
                c6062z.m10094d0(childAt);
            }
            c0796y.m1826h(m10074H);
        }
    }

    /* renamed from: g */
    public abstract void mo1659g(int i8, int i9, C0758T c0758t, C0785n c0785n);

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00af, code lost:
    
        if ((r5.bottom - r10) > r2) goto L28;
     */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m1660g0(RecyclerView recyclerView, View view, Rect rect, boolean z8, boolean z9) {
        int m1689z = m1689z();
        int m1627B = m1627B();
        int m1626A = this.f2615m - m1626A();
        int m1688y = this.f2616n - m1688y();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i8 = left - m1689z;
        int min = Math.min(0, i8);
        int i9 = top - m1627B;
        int min2 = Math.min(0, i9);
        int i10 = width - m1626A;
        int max = Math.max(0, i10);
        int max2 = Math.max(0, height - m1688y);
        RecyclerView recyclerView2 = this.f2604b;
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        if (recyclerView2.getLayoutDirection() != 1) {
            if (min == 0) {
                min = Math.min(i8, max);
            }
            max = min;
        } else if (max == 0) {
            max = Math.max(min, i10);
        }
        if (min2 == 0) {
            min2 = Math.min(i9, max2);
        }
        int[] iArr = {max, min2};
        int i11 = iArr[0];
        int i12 = iArr[1];
        if (z9) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int m1689z2 = m1689z();
                int m1627B2 = m1627B();
                int m1626A2 = this.f2615m - m1626A();
                int m1688y2 = this.f2616n - m1688y();
                Rect rect2 = this.f2604b.f25347u;
                m1625x(focusedChild, rect2);
                if (rect2.left - i11 < m1626A2) {
                    if (rect2.right - i11 > m1689z2) {
                        if (rect2.top - i12 < m1688y2) {
                        }
                    }
                }
            }
            return false;
        }
        if (i11 != 0 || i12 != 0) {
            if (z8) {
                recyclerView.scrollBy(i11, i12);
                return true;
            }
            recyclerView.m10753Y(i11, i12, false);
            return true;
        }
        return false;
    }

    /* renamed from: h0 */
    public final void m1662h0() {
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* renamed from: i */
    public abstract int mo1663i(C0758T c0758t);

    /* renamed from: i0 */
    public abstract int mo1664i0(int i8, C0753N c0753n, C0758T c0758t);

    /* renamed from: j */
    public abstract int mo1665j(C0758T c0758t);

    /* renamed from: j0 */
    public abstract int mo1666j0(int i8, C0753N c0753n, C0758T c0758t);

    /* renamed from: k */
    public abstract int mo1667k(C0758T c0758t);

    /* renamed from: k0 */
    public final void m1668k0(RecyclerView recyclerView) {
        m1670l0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    /* renamed from: l */
    public abstract int mo1669l(C0758T c0758t);

    /* renamed from: l0 */
    public final void m1670l0(int i8, int i9) {
        this.f2615m = View.MeasureSpec.getSize(i8);
        int mode = View.MeasureSpec.getMode(i8);
        this.f2613k = mode;
        if (mode == 0 && !RecyclerView.f25283K0) {
            this.f2615m = 0;
        }
        this.f2616n = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i9);
        this.f2614l = mode2;
        if (mode2 != 0 || RecyclerView.f25283K0) {
            return;
        }
        this.f2616n = 0;
    }

    /* renamed from: m */
    public abstract int mo1671m(C0758T c0758t);

    /* renamed from: m0 */
    public void mo1672m0(Rect rect, int i8, int i9) {
        int m1626A = m1626A() + m1689z() + rect.width();
        int m1688y = m1688y() + m1627B() + rect.height();
        RecyclerView recyclerView = this.f2604b;
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        this.f2604b.setMeasuredDimension(m1623f(i8, m1626A, recyclerView.getMinimumWidth()), m1623f(i9, m1688y, this.f2604b.getMinimumHeight()));
    }

    /* renamed from: n */
    public abstract int mo1673n(C0758T c0758t);

    /* renamed from: n0 */
    public final void m1674n0(int i8, int i9) {
        int m1686u = m1686u();
        if (m1686u == 0) {
            this.f2604b.m10762l(i8, i9);
            return;
        }
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MAX_VALUE;
        for (int i14 = 0; i14 < m1686u; i14++) {
            View m1685t = m1685t(i14);
            Rect rect = this.f2604b.f25347u;
            m1625x(m1685t, rect);
            int i15 = rect.left;
            if (i15 < i12) {
                i12 = i15;
            }
            int i16 = rect.right;
            if (i16 > i10) {
                i10 = i16;
            }
            int i17 = rect.top;
            if (i17 < i13) {
                i13 = i17;
            }
            int i18 = rect.bottom;
            if (i18 > i11) {
                i11 = i18;
            }
        }
        this.f2604b.f25347u.set(i12, i13, i10, i11);
        mo1672m0(this.f2604b.f25347u, i8, i9);
    }

    /* renamed from: o */
    public final void m1675o(C0753N c0753n) {
        for (int m1686u = m1686u() - 1; m1686u >= 0; m1686u--) {
            View m1685t = m1685t(m1686u);
            AbstractC0762X m10724F = RecyclerView.m10724F(m1685t);
            if (!m10724F.m1721n()) {
                if (!m10724F.m1712e() || m10724F.m1714g()) {
                    m1685t(m1686u);
                    this.f2603a.m10111z(m1686u);
                    c0753n.m1701j(m1685t);
                    this.f2604b.f25343s.m18509P(m10724F);
                } else {
                    this.f2604b.f25353x.getClass();
                    m1658f0(m1686u);
                    c0753n.m1700i(m10724F);
                }
            }
        }
    }

    /* renamed from: o0 */
    public final void m1676o0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f2604b = null;
            this.f2603a = null;
            this.f2615m = 0;
            this.f2616n = 0;
        } else {
            this.f2604b = recyclerView;
            this.f2603a = recyclerView.f25341r;
            this.f2615m = recyclerView.getWidth();
            this.f2616n = recyclerView.getHeight();
        }
        this.f2613k = 1073741824;
        this.f2614l = 1073741824;
    }

    /* renamed from: p */
    public View mo1677p(int i8) {
        int m1686u = m1686u();
        for (int i9 = 0; i9 < m1686u; i9++) {
            View m1685t = m1685t(i9);
            AbstractC0762X m10724F = RecyclerView.m10724F(m1685t);
            if (m10724F != null && m10724F.m1709b() == i8 && !m10724F.m1721n() && (this.f2604b.f25338p0.f2644f || !m10724F.m1714g())) {
                return m1685t;
            }
        }
        return null;
    }

    /* renamed from: p0 */
    public final boolean m1678p0(View view, int i8, int i9, C0748I c0748i) {
        return (!view.isLayoutRequested() && this.f2609g && m1621H(view.getWidth(), i8, ((ViewGroup.MarginLayoutParams) c0748i).width) && m1621H(view.getHeight(), i9, ((ViewGroup.MarginLayoutParams) c0748i).height)) ? false : true;
    }

    /* renamed from: q */
    public abstract C0748I mo1679q();

    /* renamed from: q0 */
    public boolean mo1680q0() {
        return false;
    }

    /* renamed from: r */
    public C0748I mo1681r(Context context, AttributeSet attributeSet) {
        return new C0748I(context, attributeSet);
    }

    /* renamed from: r0 */
    public final boolean m1682r0(View view, int i8, int i9, C0748I c0748i) {
        return (this.f2609g && m1621H(view.getMeasuredWidth(), i8, ((ViewGroup.MarginLayoutParams) c0748i).width) && m1621H(view.getMeasuredHeight(), i9, ((ViewGroup.MarginLayoutParams) c0748i).height)) ? false : true;
    }

    /* renamed from: s */
    public C0748I mo1683s(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0748I ? new C0748I((C0748I) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0748I((ViewGroup.MarginLayoutParams) layoutParams) : new C0748I(layoutParams);
    }

    /* renamed from: s0 */
    public abstract boolean mo1684s0();

    /* renamed from: t */
    public final View m1685t(int i8) {
        C6062z c6062z = this.f2603a;
        if (c6062z != null) {
            return c6062z.m10071E(i8);
        }
        return null;
    }

    /* renamed from: u */
    public final int m1686u() {
        C6062z c6062z = this.f2603a;
        if (c6062z != null) {
            return c6062z.m10072F();
        }
        return 0;
    }

    /* renamed from: w */
    public int mo1687w(C0753N c0753n, C0758T c0758t) {
        return -1;
    }

    /* renamed from: y */
    public final int m1688y() {
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* renamed from: z */
    public final int m1689z() {
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* renamed from: L */
    public void mo1633L() {
    }

    /* renamed from: T */
    public void mo1641T() {
    }

    /* renamed from: b0 */
    public void mo1651b0(int i8) {
    }

    /* renamed from: S */
    public void mo1640S(int i8, int i9) {
    }

    /* renamed from: U */
    public void mo1642U(int i8, int i9) {
    }

    /* renamed from: V */
    public void mo1643V(int i8, int i9) {
    }

    /* renamed from: W */
    public void mo1644W(int i8, int i9) {
    }

    /* renamed from: h */
    public void mo1661h(int i8, C0785n c0785n) {
    }

    /* renamed from: Q */
    public void mo1638Q(C0753N c0753n, C0758T c0758t, View view, C11212g c11212g) {
    }
}
