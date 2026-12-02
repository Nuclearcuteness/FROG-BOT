package p038E3;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* renamed from: E3.y */
/* loaded from: classes3.dex */
public final class C0796y {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView f2857a;

    public /* synthetic */ C0796y(RecyclerView recyclerView) {
        this.f2857a = recyclerView;
    }

    /* renamed from: a */
    public void m1819a(C0765a c0765a) {
        int i8 = c0765a.f2682a;
        RecyclerView recyclerView = this.f2857a;
        if (i8 == 1) {
            recyclerView.f25355y.mo1640S(c0765a.f2683b, c0765a.f2684c);
            return;
        }
        if (i8 == 2) {
            recyclerView.f25355y.mo1643V(c0765a.f2683b, c0765a.f2684c);
        } else if (i8 == 4) {
            recyclerView.f25355y.mo1644W(c0765a.f2683b, c0765a.f2684c);
        } else {
            if (i8 != 8) {
                return;
            }
            recyclerView.f25355y.mo1642U(c0765a.f2683b, c0765a.f2684c);
        }
    }

    /* renamed from: b */
    public AbstractC0762X m1820b(int i8) {
        RecyclerView recyclerView = this.f2857a;
        int m10077K = recyclerView.f25341r.m10077K();
        int i9 = 0;
        AbstractC0762X abstractC0762X = null;
        while (true) {
            if (i9 >= m10077K) {
                break;
            }
            AbstractC0762X m10724F = RecyclerView.m10724F(recyclerView.f25341r.m10076J(i9));
            if (m10724F != null && !m10724F.m1714g() && m10724F.f2662c == i8) {
                if (!((ArrayList) recyclerView.f25341r.f24123p).contains(m10724F.f2660a)) {
                    abstractC0762X = m10724F;
                    break;
                }
                abstractC0762X = m10724F;
            }
            i9++;
        }
        if (abstractC0762X == null || ((ArrayList) recyclerView.f25341r.f24123p).contains(abstractC0762X.f2660a)) {
            return null;
        }
        return abstractC0762X;
    }

    /* renamed from: c */
    public void m1821c(int i8, int i9) {
        int i10;
        int i11;
        RecyclerView recyclerView = this.f2857a;
        int m10077K = recyclerView.f25341r.m10077K();
        int i12 = i9 + i8;
        for (int i13 = 0; i13 < m10077K; i13++) {
            View m10076J = recyclerView.f25341r.m10076J(i13);
            AbstractC0762X m10724F = RecyclerView.m10724F(m10076J);
            if (m10724F != null && !m10724F.m1721n() && (i11 = m10724F.f2662c) >= i8 && i11 < i12) {
                m10724F.m1708a(2);
                m10724F.m1708a(1024);
                ((C0748I) m10076J.getLayoutParams()).f2619c = true;
            }
        }
        C0753N c0753n = recyclerView.f25335o;
        ArrayList arrayList = (ArrayList) c0753n.f2633f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC0762X abstractC0762X = (AbstractC0762X) arrayList.get(size);
            if (abstractC0762X != null && (i10 = abstractC0762X.f2662c) >= i8 && i10 < i12) {
                abstractC0762X.m1708a(2);
                c0753n.m1698g(size);
            }
        }
        recyclerView.f25346t0 = true;
    }

    /* renamed from: d */
    public void m1822d(int i8, int i9) {
        RecyclerView recyclerView = this.f2857a;
        int m10077K = recyclerView.f25341r.m10077K();
        for (int i10 = 0; i10 < m10077K; i10++) {
            AbstractC0762X m10724F = RecyclerView.m10724F(recyclerView.f25341r.m10076J(i10));
            if (m10724F != null && !m10724F.m1721n() && m10724F.f2662c >= i8) {
                m10724F.m1718k(i9, false);
                recyclerView.f25338p0.f2643e = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.f25335o.f2633f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC0762X abstractC0762X = (AbstractC0762X) arrayList.get(i11);
            if (abstractC0762X != null && abstractC0762X.f2662c >= i8) {
                abstractC0762X.m1718k(i9, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f25344s0 = true;
    }

    /* renamed from: e */
    public void m1823e(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        RecyclerView recyclerView = this.f2857a;
        int m10077K = recyclerView.f25341r.m10077K();
        int i17 = -1;
        if (i8 < i9) {
            i11 = i8;
            i10 = i9;
            i12 = -1;
        } else {
            i10 = i8;
            i11 = i9;
            i12 = 1;
        }
        for (int i18 = 0; i18 < m10077K; i18++) {
            AbstractC0762X m10724F = RecyclerView.m10724F(recyclerView.f25341r.m10076J(i18));
            if (m10724F != null && (i16 = m10724F.f2662c) >= i11 && i16 <= i10) {
                if (i16 == i8) {
                    m10724F.m1718k(i9 - i8, false);
                } else {
                    m10724F.m1718k(i12, false);
                }
                recyclerView.f25338p0.f2643e = true;
            }
        }
        C0753N c0753n = recyclerView.f25335o;
        c0753n.getClass();
        if (i8 < i9) {
            i14 = i8;
            i13 = i9;
        } else {
            i13 = i8;
            i14 = i9;
            i17 = 1;
        }
        ArrayList arrayList = (ArrayList) c0753n.f2633f;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            AbstractC0762X abstractC0762X = (AbstractC0762X) arrayList.get(i19);
            if (abstractC0762X != null && (i15 = abstractC0762X.f2662c) >= i14 && i15 <= i13) {
                if (i15 == i8) {
                    abstractC0762X.m1718k(i9 - i8, false);
                } else {
                    abstractC0762X.m1718k(i17, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f25344s0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1824f(AbstractC0762X abstractC0762X, C0743D c0743d, C0743D c0743d2) {
        boolean z8;
        RecyclerView recyclerView = this.f2857a;
        recyclerView.getClass();
        abstractC0762X.m1720m(false);
        C0780i c0780i = (C0780i) recyclerView.f25317V;
        if (c0743d != null) {
            c0780i.getClass();
            int i8 = c0743d.f2589a;
            int i9 = c0743d2.f2589a;
            if (i8 != i9 || c0743d.f2590b != c0743d2.f2590b) {
                z8 = c0780i.m1779g(abstractC0762X, i8, c0743d.f2590b, i9, c0743d2.f2590b);
                if (z8) {
                    return;
                }
                recyclerView.m10743O();
                return;
            }
        }
        c0780i.m1783l(abstractC0762X);
        abstractC0762X.f2660a.setAlpha(0.0f);
        c0780i.f2758i.add(abstractC0762X);
        z8 = true;
        if (z8) {
        }
    }

    /* renamed from: g */
    public void m1825g(AbstractC0762X abstractC0762X, C0743D c0743d, C0743D c0743d2) {
        boolean z8;
        RecyclerView recyclerView = this.f2857a;
        recyclerView.f25335o.m1703l(abstractC0762X);
        recyclerView.m10757e(abstractC0762X);
        abstractC0762X.m1720m(false);
        C0780i c0780i = (C0780i) recyclerView.f25317V;
        c0780i.getClass();
        int i8 = c0743d.f2589a;
        int i9 = c0743d.f2590b;
        View view = abstractC0762X.f2660a;
        int left = c0743d2 == null ? view.getLeft() : c0743d2.f2589a;
        int top = c0743d2 == null ? view.getTop() : c0743d2.f2590b;
        if (abstractC0762X.m1714g() || (i8 == left && i9 == top)) {
            c0780i.m1783l(abstractC0762X);
            c0780i.f2757h.add(abstractC0762X);
            z8 = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z8 = c0780i.m1779g(abstractC0762X, i8, i9, left, top);
        }
        if (z8) {
            recyclerView.m10743O();
        }
    }

    /* renamed from: h */
    public void m1826h(int i8) {
        RecyclerView recyclerView = this.f2857a;
        View childAt = recyclerView.getChildAt(i8);
        if (childAt != null) {
            RecyclerView.m10724F(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i8);
    }
}
