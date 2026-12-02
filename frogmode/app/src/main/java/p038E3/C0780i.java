package p038E3;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* renamed from: E3.i */
/* loaded from: classes3.dex */
public final class C0780i extends AbstractC0744E {

    /* renamed from: s */
    public static TimeInterpolator f2755s;

    /* renamed from: g */
    public boolean f2756g;

    /* renamed from: h */
    public ArrayList f2757h;

    /* renamed from: i */
    public ArrayList f2758i;

    /* renamed from: j */
    public ArrayList f2759j;

    /* renamed from: k */
    public ArrayList f2760k;

    /* renamed from: l */
    public ArrayList f2761l;

    /* renamed from: m */
    public ArrayList f2762m;

    /* renamed from: n */
    public ArrayList f2763n;

    /* renamed from: o */
    public ArrayList f2764o;

    /* renamed from: p */
    public ArrayList f2765p;

    /* renamed from: q */
    public ArrayList f2766q;

    /* renamed from: r */
    public ArrayList f2767r;

    /* renamed from: h */
    public static void m1778h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((AbstractC0762X) arrayList.get(size)).f2660a.animate().cancel();
        }
    }

    @Override // p038E3.AbstractC0744E
    /* renamed from: a */
    public final boolean mo1610a(AbstractC0762X abstractC0762X, AbstractC0762X abstractC0762X2, C0743D c0743d, C0743D c0743d2) {
        int i8;
        int i9;
        int i10 = c0743d.f2589a;
        int i11 = c0743d.f2590b;
        if (abstractC0762X2.m1721n()) {
            int i12 = c0743d.f2589a;
            i9 = c0743d.f2590b;
            i8 = i12;
        } else {
            i8 = c0743d2.f2589a;
            i9 = c0743d2.f2590b;
        }
        if (abstractC0762X == abstractC0762X2) {
            return m1779g(abstractC0762X, i10, i11, i8, i9);
        }
        View view = abstractC0762X.f2660a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        m1783l(abstractC0762X);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        m1783l(abstractC0762X2);
        float f8 = -((int) ((i8 - i10) - translationX));
        View view2 = abstractC0762X2.f2660a;
        view2.setTranslationX(f8);
        view2.setTranslationY(-((int) ((i9 - i11) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f2760k;
        C0777g c0777g = new C0777g();
        c0777g.f2740a = abstractC0762X;
        c0777g.f2741b = abstractC0762X2;
        c0777g.f2742c = i10;
        c0777g.f2743d = i11;
        c0777g.f2744e = i8;
        c0777g.f2745f = i9;
        arrayList.add(c0777g);
        return true;
    }

    @Override // p038E3.AbstractC0744E
    /* renamed from: d */
    public final void mo1612d(AbstractC0762X abstractC0762X) {
        View view = abstractC0762X.f2660a;
        view.animate().cancel();
        ArrayList arrayList = this.f2759j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C0779h) arrayList.get(size)).f2750a == abstractC0762X) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m1611c(abstractC0762X);
                arrayList.remove(size);
            }
        }
        m1781j(this.f2760k, abstractC0762X);
        if (this.f2757h.remove(abstractC0762X)) {
            view.setAlpha(1.0f);
            m1611c(abstractC0762X);
        }
        if (this.f2758i.remove(abstractC0762X)) {
            view.setAlpha(1.0f);
            m1611c(abstractC0762X);
        }
        ArrayList arrayList2 = this.f2763n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            m1781j(arrayList3, abstractC0762X);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f2762m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((C0779h) arrayList5.get(size4)).f2750a == abstractC0762X) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m1611c(abstractC0762X);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.f2761l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(abstractC0762X)) {
                view.setAlpha(1.0f);
                m1611c(abstractC0762X);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f2766q.remove(abstractC0762X);
        this.f2764o.remove(abstractC0762X);
        this.f2767r.remove(abstractC0762X);
        this.f2765p.remove(abstractC0762X);
        m1780i();
    }

    @Override // p038E3.AbstractC0744E
    /* renamed from: e */
    public final void mo1613e() {
        ArrayList arrayList = this.f2759j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0779h c0779h = (C0779h) arrayList.get(size);
            View view = c0779h.f2750a.f2660a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m1611c(c0779h.f2750a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f2757h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            m1611c((AbstractC0762X) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f2758i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            AbstractC0762X abstractC0762X = (AbstractC0762X) arrayList3.get(size3);
            abstractC0762X.f2660a.setAlpha(1.0f);
            m1611c(abstractC0762X);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f2760k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0777g c0777g = (C0777g) arrayList4.get(size4);
            AbstractC0762X abstractC0762X2 = c0777g.f2740a;
            if (abstractC0762X2 != null) {
                m1782k(c0777g, abstractC0762X2);
            }
            AbstractC0762X abstractC0762X3 = c0777g.f2741b;
            if (abstractC0762X3 != null) {
                m1782k(c0777g, abstractC0762X3);
            }
        }
        arrayList4.clear();
        if (mo1614f()) {
            ArrayList arrayList5 = this.f2762m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C0779h c0779h2 = (C0779h) arrayList6.get(size6);
                    View view2 = c0779h2.f2750a.f2660a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m1611c(c0779h2.f2750a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f2761l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    AbstractC0762X abstractC0762X4 = (AbstractC0762X) arrayList8.get(size8);
                    abstractC0762X4.f2660a.setAlpha(1.0f);
                    m1611c(abstractC0762X4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f2763n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0777g c0777g2 = (C0777g) arrayList10.get(size10);
                    AbstractC0762X abstractC0762X5 = c0777g2.f2740a;
                    if (abstractC0762X5 != null) {
                        m1782k(c0777g2, abstractC0762X5);
                    }
                    AbstractC0762X abstractC0762X6 = c0777g2.f2741b;
                    if (abstractC0762X6 != null) {
                        m1782k(c0777g2, abstractC0762X6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            m1778h(this.f2766q);
            m1778h(this.f2765p);
            m1778h(this.f2764o);
            m1778h(this.f2767r);
            ArrayList arrayList11 = this.f2592b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // p038E3.AbstractC0744E
    /* renamed from: f */
    public final boolean mo1614f() {
        return (this.f2758i.isEmpty() && this.f2760k.isEmpty() && this.f2759j.isEmpty() && this.f2757h.isEmpty() && this.f2765p.isEmpty() && this.f2766q.isEmpty() && this.f2764o.isEmpty() && this.f2767r.isEmpty() && this.f2762m.isEmpty() && this.f2761l.isEmpty() && this.f2763n.isEmpty()) ? false : true;
    }

    /* renamed from: g */
    public final boolean m1779g(AbstractC0762X abstractC0762X, int i8, int i9, int i10, int i11) {
        View view = abstractC0762X.f2660a;
        int translationX = i8 + ((int) view.getTranslationX());
        int translationY = i9 + ((int) abstractC0762X.f2660a.getTranslationY());
        m1783l(abstractC0762X);
        int i12 = i10 - translationX;
        int i13 = i11 - translationY;
        if (i12 == 0 && i13 == 0) {
            m1611c(abstractC0762X);
            return false;
        }
        if (i12 != 0) {
            view.setTranslationX(-i12);
        }
        if (i13 != 0) {
            view.setTranslationY(-i13);
        }
        ArrayList arrayList = this.f2759j;
        C0779h c0779h = new C0779h();
        c0779h.f2750a = abstractC0762X;
        c0779h.f2751b = translationX;
        c0779h.f2752c = translationY;
        c0779h.f2753d = i10;
        c0779h.f2754e = i11;
        arrayList.add(c0779h);
        return true;
    }

    /* renamed from: i */
    public final void m1780i() {
        if (mo1614f()) {
            return;
        }
        ArrayList arrayList = this.f2592b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    /* renamed from: j */
    public final void m1781j(ArrayList arrayList, AbstractC0762X abstractC0762X) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0777g c0777g = (C0777g) arrayList.get(size);
            if (m1782k(c0777g, abstractC0762X) && c0777g.f2740a == null && c0777g.f2741b == null) {
                arrayList.remove(c0777g);
            }
        }
    }

    /* renamed from: k */
    public final boolean m1782k(C0777g c0777g, AbstractC0762X abstractC0762X) {
        if (c0777g.f2741b == abstractC0762X) {
            c0777g.f2741b = null;
        } else {
            if (c0777g.f2740a != abstractC0762X) {
                return false;
            }
            c0777g.f2740a = null;
        }
        abstractC0762X.f2660a.setAlpha(1.0f);
        View view = abstractC0762X.f2660a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        m1611c(abstractC0762X);
        return true;
    }

    /* renamed from: l */
    public final void m1783l(AbstractC0762X abstractC0762X) {
        if (f2755s == null) {
            f2755s = new ValueAnimator().getInterpolator();
        }
        abstractC0762X.f2660a.animate().setInterpolator(f2755s);
        mo1612d(abstractC0762X);
    }
}
