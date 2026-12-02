package p038E3;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import p188W.AbstractC5147m;

/* renamed from: E3.e0 */
/* loaded from: classes3.dex */
public final class C0774e0 {

    /* renamed from: a */
    public final ArrayList f2724a = new ArrayList();

    /* renamed from: b */
    public int f2725b = Integer.MIN_VALUE;

    /* renamed from: c */
    public int f2726c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f2727d = 0;

    /* renamed from: e */
    public final int f2728e;

    /* renamed from: f */
    public final /* synthetic */ StaggeredGridLayoutManager f2729f;

    public C0774e0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i8) {
        this.f2729f = staggeredGridLayoutManager;
        this.f2728e = i8;
    }

    /* renamed from: a */
    public final void m1768a() {
        View view = (View) AbstractC5147m.m8441l(1, this.f2724a);
        C0768b0 c0768b0 = (C0768b0) view.getLayoutParams();
        this.f2726c = this.f2729f.f25371q.m1806b(view);
        c0768b0.getClass();
    }

    /* renamed from: b */
    public final void m1769b() {
        this.f2724a.clear();
        this.f2725b = Integer.MIN_VALUE;
        this.f2726c = Integer.MIN_VALUE;
        this.f2727d = 0;
    }

    /* renamed from: c */
    public final int m1770c() {
        return this.f2729f.f25376v ? m1772e(r1.size() - 1, -1) : m1772e(0, this.f2724a.size());
    }

    /* renamed from: d */
    public final int m1771d() {
        return this.f2729f.f25376v ? m1772e(0, this.f2724a.size()) : m1772e(r1.size() - 1, -1);
    }

    /* renamed from: e */
    public final int m1772e(int i8, int i9) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f2729f;
        int m1814j = staggeredGridLayoutManager.f25371q.m1814j();
        int m1811g = staggeredGridLayoutManager.f25371q.m1811g();
        int i10 = i9 > i8 ? 1 : -1;
        while (i8 != i9) {
            View view = (View) this.f2724a.get(i8);
            int m1809e = staggeredGridLayoutManager.f25371q.m1809e(view);
            int m1806b = staggeredGridLayoutManager.f25371q.m1806b(view);
            boolean z8 = m1809e <= m1811g;
            boolean z9 = m1806b >= m1814j;
            if (z8 && z9 && (m1809e < m1814j || m1806b > m1811g)) {
                return AbstractC0747H.m1619C(view);
            }
            i8 += i10;
        }
        return -1;
    }

    /* renamed from: f */
    public final int m1773f(int i8) {
        int i9 = this.f2726c;
        if (i9 != Integer.MIN_VALUE) {
            return i9;
        }
        if (this.f2724a.size() == 0) {
            return i8;
        }
        m1768a();
        return this.f2726c;
    }

    /* renamed from: g */
    public final View m1774g(int i8, int i9) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f2729f;
        ArrayList arrayList = this.f2724a;
        View view = null;
        if (i9 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f25376v && AbstractC0747H.m1619C(view2) >= i8) || ((!staggeredGridLayoutManager.f25376v && AbstractC0747H.m1619C(view2) <= i8) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            View view3 = (View) arrayList.get(i10);
            if ((staggeredGridLayoutManager.f25376v && AbstractC0747H.m1619C(view3) <= i8) || ((!staggeredGridLayoutManager.f25376v && AbstractC0747H.m1619C(view3) >= i8) || !view3.hasFocusable())) {
                break;
            }
            i10++;
            view = view3;
        }
        return view;
    }

    /* renamed from: h */
    public final int m1775h(int i8) {
        int i9 = this.f2725b;
        if (i9 != Integer.MIN_VALUE) {
            return i9;
        }
        if (this.f2724a.size() == 0) {
            return i8;
        }
        View view = (View) this.f2724a.get(0);
        C0768b0 c0768b0 = (C0768b0) view.getLayoutParams();
        this.f2725b = this.f2729f.f25371q.m1809e(view);
        c0768b0.getClass();
        return this.f2725b;
    }
}
