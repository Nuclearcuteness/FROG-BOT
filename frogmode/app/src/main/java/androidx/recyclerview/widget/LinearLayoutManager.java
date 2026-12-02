package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p038E3.AbstractC0747H;
import p038E3.AbstractC0762X;
import p038E3.C0746G;
import p038E3.C0748I;
import p038E3.C0753N;
import p038E3.C0758T;
import p038E3.C0785n;
import p038E3.C0790s;
import p038E3.C0791t;
import p038E3.C0792u;
import p038E3.C0793v;
import p038E3.C0794w;
import p169T7.AbstractC4587d;
import p349o.AbstractC10303E;
import p394t1.AbstractC10914J;

/* loaded from: classes3.dex */
public class LinearLayoutManager extends AbstractC0747H {

    /* renamed from: A */
    public final C0791t f25266A;

    /* renamed from: B */
    public final int f25267B;

    /* renamed from: C */
    public final int[] f25268C;

    /* renamed from: o */
    public int f25269o;

    /* renamed from: p */
    public C0792u f25270p;

    /* renamed from: q */
    public C0794w f25271q;

    /* renamed from: r */
    public boolean f25272r;

    /* renamed from: s */
    public final boolean f25273s;

    /* renamed from: t */
    public boolean f25274t;

    /* renamed from: u */
    public boolean f25275u;

    /* renamed from: v */
    public final boolean f25276v;

    /* renamed from: w */
    public int f25277w;

    /* renamed from: x */
    public int f25278x;

    /* renamed from: y */
    public C0793v f25279y;

    /* renamed from: z */
    public final C0790s f25280z;

    public LinearLayoutManager() {
        this.f25269o = 1;
        this.f25273s = false;
        this.f25274t = false;
        this.f25275u = false;
        this.f25276v = true;
        this.f25277w = -1;
        this.f25278x = Integer.MIN_VALUE;
        this.f25279y = null;
        this.f25280z = new C0790s();
        this.f25266A = new C0791t();
        this.f25267B = 2;
        this.f25268C = new int[2];
        m10713Q0(1);
        mo1650b(null);
        if (this.f25273s) {
            this.f25273s = false;
            m1662h0();
        }
    }

    /* renamed from: A0 */
    public final View m10700A0(boolean z8) {
        return this.f25274t ? m10703D0(0, m1686u(), z8) : m10703D0(m1686u() - 1, -1, z8);
    }

    /* renamed from: B0 */
    public final View m10701B0(boolean z8) {
        return this.f25274t ? m10703D0(m1686u() - 1, -1, z8) : m10703D0(0, m1686u(), z8);
    }

    /* renamed from: C0 */
    public final View m10702C0(int i8, int i9) {
        int i10;
        int i11;
        m10721y0();
        if (i9 <= i8 && i9 >= i8) {
            return m1685t(i8);
        }
        if (this.f25271q.m1809e(m1685t(i8)) < this.f25271q.m1814j()) {
            i10 = 16644;
            i11 = 16388;
        } else {
            i10 = 4161;
            i11 = 4097;
        }
        return this.f25269o == 0 ? this.f2605c.m5056n(i8, i9, i10, i11) : this.f2606d.m5056n(i8, i9, i10, i11);
    }

    /* renamed from: D0 */
    public final View m10703D0(int i8, int i9, boolean z8) {
        m10721y0();
        int i10 = z8 ? 24579 : 320;
        return this.f25269o == 0 ? this.f2605c.m5056n(i8, i9, i10, 320) : this.f2606d.m5056n(i8, i9, i10, 320);
    }

    /* renamed from: E0 */
    public View mo10687E0(C0753N c0753n, C0758T c0758t, boolean z8, boolean z9) {
        int i8;
        int i9;
        int i10;
        m10721y0();
        int m1686u = m1686u();
        if (z9) {
            i9 = m1686u() - 1;
            i8 = -1;
            i10 = -1;
        } else {
            i8 = m1686u;
            i9 = 0;
            i10 = 1;
        }
        int m1706b = c0758t.m1706b();
        int m1814j = this.f25271q.m1814j();
        int m1811g = this.f25271q.m1811g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i9 != i8) {
            View m1685t = m1685t(i9);
            int m1619C = AbstractC0747H.m1619C(m1685t);
            int m1809e = this.f25271q.m1809e(m1685t);
            int m1806b = this.f25271q.m1806b(m1685t);
            if (m1619C >= 0 && m1619C < m1706b) {
                if (!((C0748I) m1685t.getLayoutParams()).f2617a.m1714g()) {
                    boolean z10 = m1806b <= m1814j && m1809e < m1814j;
                    boolean z11 = m1809e >= m1811g && m1806b > m1811g;
                    if (!z10 && !z11) {
                        return m1685t;
                    }
                    if (z8) {
                        if (!z11) {
                            if (view != null) {
                            }
                            view = m1685t;
                        }
                        view2 = m1685t;
                    } else {
                        if (!z10) {
                            if (view != null) {
                            }
                            view = m1685t;
                        }
                        view2 = m1685t;
                    }
                } else if (view3 == null) {
                    view3 = m1685t;
                }
            }
            i9 += i10;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    /* renamed from: F0 */
    public final int m10704F0(int i8, C0753N c0753n, C0758T c0758t, boolean z8) {
        int m1811g;
        int m1811g2 = this.f25271q.m1811g() - i8;
        if (m1811g2 <= 0) {
            return 0;
        }
        int i9 = -m10712P0(-m1811g2, c0753n, c0758t);
        int i10 = i8 + i9;
        if (!z8 || (m1811g = this.f25271q.m1811g() - i10) <= 0) {
            return i9;
        }
        this.f25271q.m1818n(m1811g);
        return m1811g + i9;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: G */
    public final boolean mo1630G() {
        return true;
    }

    /* renamed from: G0 */
    public final int m10705G0(int i8, C0753N c0753n, C0758T c0758t, boolean z8) {
        int m1814j;
        int m1814j2 = i8 - this.f25271q.m1814j();
        if (m1814j2 <= 0) {
            return 0;
        }
        int i9 = -m10712P0(m1814j2, c0753n, c0758t);
        int i10 = i8 + i9;
        if (!z8 || (m1814j = i10 - this.f25271q.m1814j()) <= 0) {
            return i9;
        }
        this.f25271q.m1818n(-m1814j);
        return i9 - m1814j;
    }

    /* renamed from: H0 */
    public final View m10706H0() {
        return m1685t(this.f25274t ? 0 : m1686u() - 1);
    }

    /* renamed from: I0 */
    public final View m10707I0() {
        return m1685t(this.f25274t ? m1686u() - 1 : 0);
    }

    /* renamed from: J0 */
    public final boolean m10708J0() {
        RecyclerView recyclerView = this.f2604b;
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        return recyclerView.getLayoutDirection() == 1;
    }

    /* renamed from: K0 */
    public void mo10688K0(C0753N c0753n, C0758T c0758t, C0792u c0792u, C0791t c0791t) {
        int i8;
        int i9;
        int i10;
        int i11;
        View m1804b = c0792u.m1804b(c0753n);
        if (m1804b == null) {
            c0791t.f2835b = true;
            return;
        }
        C0748I c0748i = (C0748I) m1804b.getLayoutParams();
        if (c0792u.f2848k == null) {
            if (this.f25274t == (c0792u.f2843f == -1)) {
                m1648a(m1804b, -1, false);
            } else {
                m1648a(m1804b, 0, false);
            }
        } else {
            if (this.f25274t == (c0792u.f2843f == -1)) {
                m1648a(m1804b, -1, true);
            } else {
                m1648a(m1804b, 0, true);
            }
        }
        C0748I c0748i2 = (C0748I) m1804b.getLayoutParams();
        Rect m10735G = this.f2604b.m10735G(m1804b);
        int i12 = m10735G.left + m10735G.right;
        int i13 = m10735G.top + m10735G.bottom;
        int m1624v = AbstractC0747H.m1624v(this.f2615m, this.f2613k, m1626A() + m1689z() + ((ViewGroup.MarginLayoutParams) c0748i2).leftMargin + ((ViewGroup.MarginLayoutParams) c0748i2).rightMargin + i12, mo1652c(), ((ViewGroup.MarginLayoutParams) c0748i2).width);
        int m1624v2 = AbstractC0747H.m1624v(this.f2616n, this.f2614l, m1688y() + m1627B() + ((ViewGroup.MarginLayoutParams) c0748i2).topMargin + ((ViewGroup.MarginLayoutParams) c0748i2).bottomMargin + i13, mo1654d(), ((ViewGroup.MarginLayoutParams) c0748i2).height);
        if (m1678p0(m1804b, m1624v, m1624v2, c0748i2)) {
            m1804b.measure(m1624v, m1624v2);
        }
        c0791t.f2834a = this.f25271q.m1807c(m1804b);
        if (this.f25269o == 1) {
            if (m10708J0()) {
                i11 = this.f2615m - m1626A();
                i8 = i11 - this.f25271q.m1808d(m1804b);
            } else {
                i8 = m1689z();
                i11 = this.f25271q.m1808d(m1804b) + i8;
            }
            if (c0792u.f2843f == -1) {
                i9 = c0792u.f2839b;
                i10 = i9 - c0791t.f2834a;
            } else {
                i10 = c0792u.f2839b;
                i9 = c0791t.f2834a + i10;
            }
        } else {
            int m1627B = m1627B();
            int m1808d = this.f25271q.m1808d(m1804b) + m1627B;
            if (c0792u.f2843f == -1) {
                int i14 = c0792u.f2839b;
                int i15 = i14 - c0791t.f2834a;
                i11 = i14;
                i9 = m1808d;
                i8 = i15;
                i10 = m1627B;
            } else {
                int i16 = c0792u.f2839b;
                int i17 = c0791t.f2834a + i16;
                i8 = i16;
                i9 = m1808d;
                i10 = m1627B;
                i11 = i17;
            }
        }
        AbstractC0747H.m1622I(m1804b, i8, i10, i11, i9);
        if (c0748i.f2617a.m1714g() || c0748i.f2617a.m1717j()) {
            c0791t.f2836c = true;
        }
        c0791t.f2837d = m1804b.hasFocusable();
    }

    /* renamed from: M0 */
    public final void m10709M0(C0753N c0753n, C0792u c0792u) {
        if (!c0792u.f2838a || c0792u.f2849l) {
            return;
        }
        int i8 = c0792u.f2844g;
        int i9 = c0792u.f2846i;
        if (c0792u.f2843f == -1) {
            int m1686u = m1686u();
            if (i8 < 0) {
                return;
            }
            int m1810f = (this.f25271q.m1810f() - i8) + i9;
            if (this.f25274t) {
                for (int i10 = 0; i10 < m1686u; i10++) {
                    View m1685t = m1685t(i10);
                    if (this.f25271q.m1809e(m1685t) < m1810f || this.f25271q.m1817m(m1685t) < m1810f) {
                        m10710N0(c0753n, 0, i10);
                        return;
                    }
                }
                return;
            }
            int i11 = m1686u - 1;
            for (int i12 = i11; i12 >= 0; i12--) {
                View m1685t2 = m1685t(i12);
                if (this.f25271q.m1809e(m1685t2) < m1810f || this.f25271q.m1817m(m1685t2) < m1810f) {
                    m10710N0(c0753n, i11, i12);
                    return;
                }
            }
            return;
        }
        if (i8 < 0) {
            return;
        }
        int i13 = i8 - i9;
        int m1686u2 = m1686u();
        if (!this.f25274t) {
            for (int i14 = 0; i14 < m1686u2; i14++) {
                View m1685t3 = m1685t(i14);
                if (this.f25271q.m1806b(m1685t3) > i13 || this.f25271q.m1816l(m1685t3) > i13) {
                    m10710N0(c0753n, 0, i14);
                    return;
                }
            }
            return;
        }
        int i15 = m1686u2 - 1;
        for (int i16 = i15; i16 >= 0; i16--) {
            View m1685t4 = m1685t(i16);
            if (this.f25271q.m1806b(m1685t4) > i13 || this.f25271q.m1816l(m1685t4) > i13) {
                m10710N0(c0753n, i15, i16);
                return;
            }
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: N */
    public View mo1635N(View view, int i8, C0753N c0753n, C0758T c0758t) {
        int m10720x0;
        m10711O0();
        if (m1686u() != 0 && (m10720x0 = m10720x0(i8)) != Integer.MIN_VALUE) {
            m10721y0();
            m10714S0(m10720x0, (int) (this.f25271q.m1815k() * 0.33333334f), false, c0758t);
            C0792u c0792u = this.f25270p;
            c0792u.f2844g = Integer.MIN_VALUE;
            c0792u.f2838a = false;
            m10722z0(c0753n, c0792u, c0758t, true);
            View m10702C0 = m10720x0 == -1 ? this.f25274t ? m10702C0(m1686u() - 1, -1) : m10702C0(0, m1686u()) : this.f25274t ? m10702C0(0, m1686u()) : m10702C0(m1686u() - 1, -1);
            View m10707I0 = m10720x0 == -1 ? m10707I0() : m10706H0();
            if (!m10707I0.hasFocusable()) {
                return m10702C0;
            }
            if (m10702C0 != null) {
                return m10707I0;
            }
        }
        return null;
    }

    /* renamed from: N0 */
    public final void m10710N0(C0753N c0753n, int i8, int i9) {
        if (i8 == i9) {
            return;
        }
        if (i9 <= i8) {
            while (i8 > i9) {
                View m1685t = m1685t(i8);
                m1658f0(i8);
                c0753n.m1699h(m1685t);
                i8--;
            }
            return;
        }
        for (int i10 = i9 - 1; i10 >= i8; i10--) {
            View m1685t2 = m1685t(i10);
            m1658f0(i10);
            c0753n.m1699h(m1685t2);
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: O */
    public final void mo1636O(AccessibilityEvent accessibilityEvent) {
        super.mo1636O(accessibilityEvent);
        if (m1686u() > 0) {
            View m10703D0 = m10703D0(0, m1686u(), false);
            accessibilityEvent.setFromIndex(m10703D0 == null ? -1 : AbstractC0747H.m1619C(m10703D0));
            View m10703D02 = m10703D0(m1686u() - 1, -1, false);
            accessibilityEvent.setToIndex(m10703D02 != null ? AbstractC0747H.m1619C(m10703D02) : -1);
        }
    }

    /* renamed from: O0 */
    public final void m10711O0() {
        if (this.f25269o == 1 || !m10708J0()) {
            this.f25274t = this.f25273s;
        } else {
            this.f25274t = !this.f25273s;
        }
    }

    /* renamed from: P0 */
    public final int m10712P0(int i8, C0753N c0753n, C0758T c0758t) {
        if (m1686u() != 0 && i8 != 0) {
            m10721y0();
            this.f25270p.f2838a = true;
            int i9 = i8 > 0 ? 1 : -1;
            int abs = Math.abs(i8);
            m10714S0(i9, abs, true, c0758t);
            C0792u c0792u = this.f25270p;
            int m10722z0 = m10722z0(c0753n, c0792u, c0758t, false) + c0792u.f2844g;
            if (m10722z0 >= 0) {
                if (abs > m10722z0) {
                    i8 = i9 * m10722z0;
                }
                this.f25271q.m1818n(-i8);
                this.f25270p.f2847j = i8;
                return i8;
            }
        }
        return 0;
    }

    /* renamed from: Q0 */
    public final void m10713Q0(int i8) {
        if (i8 != 0 && i8 != 1) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "invalid orientation:"));
        }
        mo1650b(null);
        if (i8 != this.f25269o || this.f25271q == null) {
            C0794w m1805a = C0794w.m1805a(this, i8);
            this.f25271q = m1805a;
            this.f25280z.f2833f = m1805a;
            this.f25269o = i8;
            m1662h0();
        }
    }

    /* renamed from: R0 */
    public void mo10690R0(boolean z8) {
        mo1650b(null);
        if (this.f25275u == z8) {
            return;
        }
        this.f25275u = z8;
        m1662h0();
    }

    /* renamed from: S0 */
    public final void m10714S0(int i8, int i9, boolean z8, C0758T c0758t) {
        int m1814j;
        this.f25270p.f2849l = this.f25271q.m1813i() == 0 && this.f25271q.m1810f() == 0;
        this.f25270p.f2843f = i8;
        int[] iArr = this.f25268C;
        iArr[0] = 0;
        iArr[1] = 0;
        c0758t.getClass();
        int i10 = this.f25270p.f2843f;
        iArr[0] = 0;
        iArr[1] = 0;
        int max = Math.max(0, 0);
        int max2 = Math.max(0, iArr[1]);
        boolean z9 = i8 == 1;
        C0792u c0792u = this.f25270p;
        int i11 = z9 ? max2 : max;
        c0792u.f2845h = i11;
        if (!z9) {
            max = max2;
        }
        c0792u.f2846i = max;
        if (z9) {
            c0792u.f2845h = this.f25271q.m1812h() + i11;
            View m10706H0 = m10706H0();
            C0792u c0792u2 = this.f25270p;
            c0792u2.f2842e = this.f25274t ? -1 : 1;
            int m1619C = AbstractC0747H.m1619C(m10706H0);
            C0792u c0792u3 = this.f25270p;
            c0792u2.f2841d = m1619C + c0792u3.f2842e;
            c0792u3.f2839b = this.f25271q.m1806b(m10706H0);
            m1814j = this.f25271q.m1806b(m10706H0) - this.f25271q.m1811g();
        } else {
            View m10707I0 = m10707I0();
            C0792u c0792u4 = this.f25270p;
            c0792u4.f2845h = this.f25271q.m1814j() + c0792u4.f2845h;
            C0792u c0792u5 = this.f25270p;
            c0792u5.f2842e = this.f25274t ? 1 : -1;
            int m1619C2 = AbstractC0747H.m1619C(m10707I0);
            C0792u c0792u6 = this.f25270p;
            c0792u5.f2841d = m1619C2 + c0792u6.f2842e;
            c0792u6.f2839b = this.f25271q.m1809e(m10707I0);
            m1814j = (-this.f25271q.m1809e(m10707I0)) + this.f25271q.m1814j();
        }
        C0792u c0792u7 = this.f25270p;
        c0792u7.f2840c = i9;
        if (z8) {
            c0792u7.f2840c = i9 - m1814j;
        }
        c0792u7.f2844g = m1814j;
    }

    /* renamed from: T0 */
    public final void m10715T0(int i8, int i9) {
        this.f25270p.f2840c = this.f25271q.m1811g() - i9;
        C0792u c0792u = this.f25270p;
        c0792u.f2842e = this.f25274t ? -1 : 1;
        c0792u.f2841d = i8;
        c0792u.f2843f = 1;
        c0792u.f2839b = i9;
        c0792u.f2844g = Integer.MIN_VALUE;
    }

    /* renamed from: U0 */
    public final void m10716U0(int i8, int i9) {
        this.f25270p.f2840c = i9 - this.f25271q.m1814j();
        C0792u c0792u = this.f25270p;
        c0792u.f2841d = i8;
        c0792u.f2842e = this.f25274t ? 1 : -1;
        c0792u.f2843f = -1;
        c0792u.f2839b = i9;
        c0792u.f2844g = Integer.MIN_VALUE;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: X */
    public void mo1645X(C0753N c0753n, C0758T c0758t) {
        View view;
        View view2;
        View mo10687E0;
        int i8;
        int m1809e;
        int i9;
        int i10;
        List list;
        int i11;
        int i12;
        int m10704F0;
        int i13;
        View mo1677p;
        int m1809e2;
        int i14;
        int i15;
        int i16 = -1;
        if (!(this.f25279y == null && this.f25277w == -1) && c0758t.m1706b() == 0) {
            m1653c0(c0753n);
            return;
        }
        C0793v c0793v = this.f25279y;
        if (c0793v != null && (i15 = c0793v.f2850m) >= 0) {
            this.f25277w = i15;
        }
        m10721y0();
        this.f25270p.f2838a = false;
        m10711O0();
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) this.f2603a.f24123p).contains(view)) {
            view = null;
        }
        C0790s c0790s = this.f25280z;
        if (!c0790s.f2831d || this.f25277w != -1 || this.f25279y != null) {
            c0790s.m1801g();
            c0790s.f2829b = this.f25274t ^ this.f25275u;
            if (!c0758t.f2644f && (i8 = this.f25277w) != -1) {
                if (i8 < 0 || i8 >= c0758t.m1706b()) {
                    this.f25277w = -1;
                    this.f25278x = Integer.MIN_VALUE;
                } else {
                    int i17 = this.f25277w;
                    c0790s.f2830c = i17;
                    C0793v c0793v2 = this.f25279y;
                    if (c0793v2 != null && c0793v2.f2850m >= 0) {
                        boolean z8 = c0793v2.f2852o;
                        c0790s.f2829b = z8;
                        if (z8) {
                            c0790s.f2832e = this.f25271q.m1811g() - this.f25279y.f2851n;
                        } else {
                            c0790s.f2832e = this.f25271q.m1814j() + this.f25279y.f2851n;
                        }
                    } else if (this.f25278x == Integer.MIN_VALUE) {
                        View mo1677p2 = mo1677p(i17);
                        if (mo1677p2 == null) {
                            if (m1686u() > 0) {
                                c0790s.f2829b = (this.f25277w < AbstractC0747H.m1619C(m1685t(0))) == this.f25274t;
                            }
                            c0790s.m1796b();
                        } else if (this.f25271q.m1807c(mo1677p2) > this.f25271q.m1815k()) {
                            c0790s.m1796b();
                        } else if (this.f25271q.m1809e(mo1677p2) - this.f25271q.m1814j() < 0) {
                            c0790s.f2832e = this.f25271q.m1814j();
                            c0790s.f2829b = false;
                        } else if (this.f25271q.m1811g() - this.f25271q.m1806b(mo1677p2) < 0) {
                            c0790s.f2832e = this.f25271q.m1811g();
                            c0790s.f2829b = true;
                        } else {
                            if (c0790s.f2829b) {
                                int m1806b = this.f25271q.m1806b(mo1677p2);
                                C0794w c0794w = this.f25271q;
                                m1809e = (Integer.MIN_VALUE == c0794w.f2854b ? 0 : c0794w.m1815k() - c0794w.f2854b) + m1806b;
                            } else {
                                m1809e = this.f25271q.m1809e(mo1677p2);
                            }
                            c0790s.f2832e = m1809e;
                        }
                    } else {
                        boolean z9 = this.f25274t;
                        c0790s.f2829b = z9;
                        if (z9) {
                            c0790s.f2832e = this.f25271q.m1811g() - this.f25278x;
                        } else {
                            c0790s.f2832e = this.f25271q.m1814j() + this.f25278x;
                        }
                    }
                    c0790s.f2831d = true;
                }
            }
            if (m1686u() != 0) {
                RecyclerView recyclerView2 = this.f2604b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) this.f2603a.f24123p).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    C0748I c0748i = (C0748I) view2.getLayoutParams();
                    if (!c0748i.f2617a.m1714g() && c0748i.f2617a.m1709b() >= 0 && c0748i.f2617a.m1709b() < c0758t.m1706b()) {
                        c0790s.m1798d(view2, AbstractC0747H.m1619C(view2));
                        c0790s.f2831d = true;
                    }
                }
                boolean z10 = this.f25272r;
                boolean z11 = this.f25275u;
                if (z10 == z11 && (mo10687E0 = mo10687E0(c0753n, c0758t, c0790s.f2829b, z11)) != null) {
                    c0790s.m1797c(mo10687E0, AbstractC0747H.m1619C(mo10687E0));
                    if (!c0758t.f2644f && mo1684s0()) {
                        int m1809e3 = this.f25271q.m1809e(mo10687E0);
                        int m1806b2 = this.f25271q.m1806b(mo10687E0);
                        int m1814j = this.f25271q.m1814j();
                        int m1811g = this.f25271q.m1811g();
                        boolean z12 = m1806b2 <= m1814j && m1809e3 < m1814j;
                        boolean z13 = m1809e3 >= m1811g && m1806b2 > m1811g;
                        if (z12 || z13) {
                            if (c0790s.f2829b) {
                                m1814j = m1811g;
                            }
                            c0790s.f2832e = m1814j;
                        }
                    }
                    c0790s.f2831d = true;
                }
            }
            c0790s.m1796b();
            c0790s.f2830c = this.f25275u ? c0758t.m1706b() - 1 : 0;
            c0790s.f2831d = true;
        } else if (view != null && (this.f25271q.m1809e(view) >= this.f25271q.m1811g() || this.f25271q.m1806b(view) <= this.f25271q.m1814j())) {
            c0790s.m1798d(view, AbstractC0747H.m1619C(view));
        }
        C0792u c0792u = this.f25270p;
        c0792u.f2843f = c0792u.f2847j >= 0 ? 1 : -1;
        int[] iArr = this.f25268C;
        iArr[0] = 0;
        iArr[1] = 0;
        c0758t.getClass();
        int i18 = this.f25270p.f2843f;
        iArr[0] = 0;
        iArr[1] = 0;
        int m1814j2 = this.f25271q.m1814j() + Math.max(0, 0);
        int m1812h = this.f25271q.m1812h() + Math.max(0, iArr[1]);
        if (c0758t.f2644f && (i13 = this.f25277w) != -1 && this.f25278x != Integer.MIN_VALUE && (mo1677p = mo1677p(i13)) != null) {
            if (this.f25274t) {
                i14 = this.f25271q.m1811g() - this.f25271q.m1806b(mo1677p);
                m1809e2 = this.f25278x;
            } else {
                m1809e2 = this.f25271q.m1809e(mo1677p) - this.f25271q.m1814j();
                i14 = this.f25278x;
            }
            int i19 = i14 - m1809e2;
            if (i19 > 0) {
                m1814j2 += i19;
            } else {
                m1812h -= i19;
            }
        }
        if (!c0790s.f2829b ? !this.f25274t : this.f25274t) {
            i16 = 1;
        }
        mo10689L0(c0753n, c0758t, c0790s, i16);
        m1675o(c0753n);
        this.f25270p.f2849l = this.f25271q.m1813i() == 0 && this.f25271q.m1810f() == 0;
        this.f25270p.getClass();
        this.f25270p.f2846i = 0;
        if (c0790s.f2829b) {
            m10716U0(c0790s.f2830c, c0790s.f2832e);
            C0792u c0792u2 = this.f25270p;
            c0792u2.f2845h = m1814j2;
            m10722z0(c0753n, c0792u2, c0758t, false);
            C0792u c0792u3 = this.f25270p;
            i10 = c0792u3.f2839b;
            int i20 = c0792u3.f2841d;
            int i21 = c0792u3.f2840c;
            if (i21 > 0) {
                m1812h += i21;
            }
            m10715T0(c0790s.f2830c, c0790s.f2832e);
            C0792u c0792u4 = this.f25270p;
            c0792u4.f2845h = m1812h;
            c0792u4.f2841d += c0792u4.f2842e;
            m10722z0(c0753n, c0792u4, c0758t, false);
            C0792u c0792u5 = this.f25270p;
            i9 = c0792u5.f2839b;
            int i22 = c0792u5.f2840c;
            if (i22 > 0) {
                m10716U0(i20, i10);
                C0792u c0792u6 = this.f25270p;
                c0792u6.f2845h = i22;
                m10722z0(c0753n, c0792u6, c0758t, false);
                i10 = this.f25270p.f2839b;
            }
        } else {
            m10715T0(c0790s.f2830c, c0790s.f2832e);
            C0792u c0792u7 = this.f25270p;
            c0792u7.f2845h = m1812h;
            m10722z0(c0753n, c0792u7, c0758t, false);
            C0792u c0792u8 = this.f25270p;
            i9 = c0792u8.f2839b;
            int i23 = c0792u8.f2841d;
            int i24 = c0792u8.f2840c;
            if (i24 > 0) {
                m1814j2 += i24;
            }
            m10716U0(c0790s.f2830c, c0790s.f2832e);
            C0792u c0792u9 = this.f25270p;
            c0792u9.f2845h = m1814j2;
            c0792u9.f2841d += c0792u9.f2842e;
            m10722z0(c0753n, c0792u9, c0758t, false);
            C0792u c0792u10 = this.f25270p;
            int i25 = c0792u10.f2839b;
            int i26 = c0792u10.f2840c;
            if (i26 > 0) {
                m10715T0(i23, i9);
                C0792u c0792u11 = this.f25270p;
                c0792u11.f2845h = i26;
                m10722z0(c0753n, c0792u11, c0758t, false);
                i9 = this.f25270p.f2839b;
            }
            i10 = i25;
        }
        if (m1686u() > 0) {
            if (this.f25274t ^ this.f25275u) {
                int m10704F02 = m10704F0(i9, c0753n, c0758t, true);
                i11 = i10 + m10704F02;
                i12 = i9 + m10704F02;
                m10704F0 = m10705G0(i11, c0753n, c0758t, false);
            } else {
                int m10705G0 = m10705G0(i10, c0753n, c0758t, true);
                i11 = i10 + m10705G0;
                i12 = i9 + m10705G0;
                m10704F0 = m10704F0(i12, c0753n, c0758t, false);
            }
            i10 = i11 + m10704F0;
            i9 = i12 + m10704F0;
        }
        if (c0758t.f2648j && m1686u() != 0 && !c0758t.f2644f && mo1684s0()) {
            List list2 = c0753n.f2628a;
            int size = list2.size();
            int m1619C = AbstractC0747H.m1619C(m1685t(0));
            int i27 = 0;
            int i28 = 0;
            for (int i29 = 0; i29 < size; i29++) {
                AbstractC0762X abstractC0762X = (AbstractC0762X) list2.get(i29);
                if (!abstractC0762X.m1714g()) {
                    boolean z14 = abstractC0762X.m1709b() < m1619C;
                    boolean z15 = this.f25274t;
                    View view3 = abstractC0762X.f2660a;
                    if (z14 != z15) {
                        i27 += this.f25271q.m1807c(view3);
                    } else {
                        i28 += this.f25271q.m1807c(view3);
                    }
                }
            }
            this.f25270p.f2848k = list2;
            if (i27 > 0) {
                m10716U0(AbstractC0747H.m1619C(m10707I0()), i10);
                C0792u c0792u12 = this.f25270p;
                c0792u12.f2845h = i27;
                c0792u12.f2840c = 0;
                c0792u12.m1803a(null);
                m10722z0(c0753n, this.f25270p, c0758t, false);
            }
            if (i28 > 0) {
                m10715T0(AbstractC0747H.m1619C(m10706H0()), i9);
                C0792u c0792u13 = this.f25270p;
                c0792u13.f2845h = i28;
                c0792u13.f2840c = 0;
                list = null;
                c0792u13.m1803a(null);
                m10722z0(c0753n, this.f25270p, c0758t, false);
            } else {
                list = null;
            }
            this.f25270p.f2848k = list;
        }
        if (c0758t.f2644f) {
            c0790s.m1801g();
        } else {
            C0794w c0794w2 = this.f25271q;
            c0794w2.f2854b = c0794w2.m1815k();
        }
        this.f25272r = this.f25275u;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: Y */
    public void mo1646Y(C0758T c0758t) {
        this.f25279y = null;
        this.f25277w = -1;
        this.f25278x = Integer.MIN_VALUE;
        this.f25280z.m1801g();
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: Z */
    public final void mo1647Z(Parcelable parcelable) {
        if (parcelable instanceof C0793v) {
            C0793v c0793v = (C0793v) parcelable;
            this.f25279y = c0793v;
            if (this.f25277w != -1) {
                c0793v.f2850m = -1;
            }
            m1662h0();
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: a0 */
    public final Parcelable mo1649a0() {
        C0793v c0793v = this.f25279y;
        if (c0793v != null) {
            C0793v c0793v2 = new C0793v();
            c0793v2.f2850m = c0793v.f2850m;
            c0793v2.f2851n = c0793v.f2851n;
            c0793v2.f2852o = c0793v.f2852o;
            return c0793v2;
        }
        C0793v c0793v3 = new C0793v();
        if (m1686u() <= 0) {
            c0793v3.f2850m = -1;
            return c0793v3;
        }
        m10721y0();
        boolean z8 = this.f25272r ^ this.f25274t;
        c0793v3.f2852o = z8;
        if (z8) {
            View m10706H0 = m10706H0();
            c0793v3.f2851n = this.f25271q.m1811g() - this.f25271q.m1806b(m10706H0);
            c0793v3.f2850m = AbstractC0747H.m1619C(m10706H0);
            return c0793v3;
        }
        View m10707I0 = m10707I0();
        c0793v3.f2850m = AbstractC0747H.m1619C(m10707I0);
        c0793v3.f2851n = this.f25271q.m1809e(m10707I0) - this.f25271q.m1814j();
        return c0793v3;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: b */
    public final void mo1650b(String str) {
        RecyclerView recyclerView;
        if (this.f25279y != null || (recyclerView = this.f2604b) == null) {
            return;
        }
        recyclerView.m10758f(str);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: c */
    public final boolean mo1652c() {
        return this.f25269o == 0;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: d */
    public final boolean mo1654d() {
        return this.f25269o == 1;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: g */
    public final void mo1659g(int i8, int i9, C0758T c0758t, C0785n c0785n) {
        if (this.f25269o != 0) {
            i8 = i9;
        }
        if (m1686u() == 0 || i8 == 0) {
            return;
        }
        m10721y0();
        m10714S0(i8 > 0 ? 1 : -1, Math.abs(i8), true, c0758t);
        mo10699t0(c0758t, this.f25270p, c0785n);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: h */
    public final void mo1661h(int i8, C0785n c0785n) {
        boolean z8;
        int i9;
        C0793v c0793v = this.f25279y;
        if (c0793v == null || (i9 = c0793v.f2850m) < 0) {
            m10711O0();
            z8 = this.f25274t;
            i9 = this.f25277w;
            if (i9 == -1) {
                i9 = z8 ? i8 - 1 : 0;
            }
        } else {
            z8 = c0793v.f2852o;
        }
        int i10 = z8 ? -1 : 1;
        for (int i11 = 0; i11 < this.f25267B && i9 >= 0 && i9 < i8; i11++) {
            c0785n.m1790b(i9, 0);
            i9 += i10;
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: i */
    public final int mo1663i(C0758T c0758t) {
        return m10717u0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: i0 */
    public int mo1664i0(int i8, C0753N c0753n, C0758T c0758t) {
        if (this.f25269o == 1) {
            return 0;
        }
        return m10712P0(i8, c0753n, c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: j */
    public int mo1665j(C0758T c0758t) {
        return m10718v0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: j0 */
    public int mo1666j0(int i8, C0753N c0753n, C0758T c0758t) {
        if (this.f25269o == 0) {
            return 0;
        }
        return m10712P0(i8, c0753n, c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: k */
    public int mo1667k(C0758T c0758t) {
        return m10719w0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: l */
    public final int mo1669l(C0758T c0758t) {
        return m10717u0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: m */
    public int mo1671m(C0758T c0758t) {
        return m10718v0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: n */
    public int mo1673n(C0758T c0758t) {
        return m10719w0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: p */
    public final View mo1677p(int i8) {
        int m1686u = m1686u();
        if (m1686u == 0) {
            return null;
        }
        int m1619C = i8 - AbstractC0747H.m1619C(m1685t(0));
        if (m1619C >= 0 && m1619C < m1686u) {
            View m1685t = m1685t(m1619C);
            if (AbstractC0747H.m1619C(m1685t) == i8) {
                return m1685t;
            }
        }
        return super.mo1677p(i8);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: q */
    public C0748I mo1679q() {
        return new C0748I(-2, -2);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: q0 */
    public final boolean mo1680q0() {
        if (this.f2614l != 1073741824 && this.f2613k != 1073741824) {
            int m1686u = m1686u();
            for (int i8 = 0; i8 < m1686u; i8++) {
                ViewGroup.LayoutParams layoutParams = m1685t(i8).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: s0 */
    public boolean mo1684s0() {
        return this.f25279y == null && this.f25272r == this.f25275u;
    }

    /* renamed from: t0 */
    public void mo10699t0(C0758T c0758t, C0792u c0792u, C0785n c0785n) {
        int i8 = c0792u.f2841d;
        if (i8 < 0 || i8 >= c0758t.m1706b()) {
            return;
        }
        c0785n.m1790b(i8, Math.max(0, c0792u.f2844g));
    }

    /* renamed from: u0 */
    public final int m10717u0(C0758T c0758t) {
        if (m1686u() == 0) {
            return 0;
        }
        m10721y0();
        C0794w c0794w = this.f25271q;
        boolean z8 = !this.f25276v;
        return AbstractC4587d.m7642d(c0758t, c0794w, m10701B0(z8), m10700A0(z8), this, this.f25276v);
    }

    /* renamed from: v0 */
    public final int m10718v0(C0758T c0758t) {
        if (m1686u() == 0) {
            return 0;
        }
        m10721y0();
        C0794w c0794w = this.f25271q;
        boolean z8 = !this.f25276v;
        return AbstractC4587d.m7643e(c0758t, c0794w, m10701B0(z8), m10700A0(z8), this, this.f25276v, this.f25274t);
    }

    /* renamed from: w0 */
    public final int m10719w0(C0758T c0758t) {
        if (m1686u() == 0) {
            return 0;
        }
        m10721y0();
        C0794w c0794w = this.f25271q;
        boolean z8 = !this.f25276v;
        return AbstractC4587d.m7644f(c0758t, c0794w, m10701B0(z8), m10700A0(z8), this, this.f25276v);
    }

    /* renamed from: x0 */
    public final int m10720x0(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 17 ? i8 != 33 ? i8 != 66 ? (i8 == 130 && this.f25269o == 1) ? 1 : Integer.MIN_VALUE : this.f25269o == 0 ? 1 : Integer.MIN_VALUE : this.f25269o == 1 ? -1 : Integer.MIN_VALUE : this.f25269o == 0 ? -1 : Integer.MIN_VALUE : (this.f25269o != 1 && m10708J0()) ? -1 : 1 : (this.f25269o != 1 && m10708J0()) ? 1 : -1;
    }

    /* renamed from: y0 */
    public final void m10721y0() {
        if (this.f25270p == null) {
            C0792u c0792u = new C0792u();
            c0792u.f2838a = true;
            c0792u.f2845h = 0;
            c0792u.f2846i = 0;
            c0792u.f2848k = null;
            this.f25270p = c0792u;
        }
    }

    /* renamed from: z0 */
    public final int m10722z0(C0753N c0753n, C0792u c0792u, C0758T c0758t, boolean z8) {
        int i8;
        int i9 = c0792u.f2840c;
        int i10 = c0792u.f2844g;
        if (i10 != Integer.MIN_VALUE) {
            if (i9 < 0) {
                c0792u.f2844g = i10 + i9;
            }
            m10709M0(c0753n, c0792u);
        }
        int i11 = c0792u.f2840c + c0792u.f2845h;
        while (true) {
            if ((!c0792u.f2849l && i11 <= 0) || (i8 = c0792u.f2841d) < 0 || i8 >= c0758t.m1706b()) {
                break;
            }
            C0791t c0791t = this.f25266A;
            c0791t.f2834a = 0;
            c0791t.f2835b = false;
            c0791t.f2836c = false;
            c0791t.f2837d = false;
            mo10688K0(c0753n, c0758t, c0792u, c0791t);
            if (!c0791t.f2835b) {
                int i12 = c0792u.f2839b;
                int i13 = c0791t.f2834a;
                c0792u.f2839b = (c0792u.f2843f * i13) + i12;
                if (!c0791t.f2836c || c0792u.f2848k != null || !c0758t.f2644f) {
                    c0792u.f2840c -= i13;
                    i11 -= i13;
                }
                int i14 = c0792u.f2844g;
                if (i14 != Integer.MIN_VALUE) {
                    int i15 = i14 + i13;
                    c0792u.f2844g = i15;
                    int i16 = c0792u.f2840c;
                    if (i16 < 0) {
                        c0792u.f2844g = i15 + i16;
                    }
                    m10709M0(c0753n, c0792u);
                }
                if (z8 && c0791t.f2837d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i9 - c0792u.f2840c;
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f25269o = 1;
        this.f25273s = false;
        this.f25274t = false;
        this.f25275u = false;
        this.f25276v = true;
        this.f25277w = -1;
        this.f25278x = Integer.MIN_VALUE;
        this.f25279y = null;
        this.f25280z = new C0790s();
        this.f25266A = new C0791t();
        this.f25267B = 2;
        this.f25268C = new int[2];
        C0746G m1620D = AbstractC0747H.m1620D(context, attributeSet, i8, i9);
        m10713Q0(m1620D.f2599a);
        boolean z8 = m1620D.f2601c;
        mo1650b(null);
        if (z8 != this.f25273s) {
            this.f25273s = z8;
            m1662h0();
        }
        mo10690R0(m1620D.f2602d);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: M */
    public final void mo1634M(RecyclerView recyclerView) {
    }

    /* renamed from: L0 */
    public void mo10689L0(C0753N c0753n, C0758T c0758t, C0790s c0790s, int i8) {
    }
}
