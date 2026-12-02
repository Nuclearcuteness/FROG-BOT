package p038E3;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* renamed from: E3.c */
/* loaded from: classes3.dex */
public final class RunnableC0769c implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f2696m;

    /* renamed from: n */
    public final /* synthetic */ ArrayList f2697n;

    /* renamed from: o */
    public final /* synthetic */ C0780i f2698o;

    public /* synthetic */ RunnableC0769c(C0780i c0780i, ArrayList arrayList, int i8) {
        this.f2696m = i8;
        this.f2698o = c0780i;
        this.f2697n = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2696m) {
            case 0:
                ArrayList arrayList = this.f2697n;
                int size = arrayList.size();
                int i8 = 0;
                while (true) {
                    C0780i c0780i = this.f2698o;
                    if (i8 >= size) {
                        arrayList.clear();
                        c0780i.f2762m.remove(arrayList);
                        break;
                    } else {
                        Object obj = arrayList.get(i8);
                        i8++;
                        C0779h c0779h = (C0779h) obj;
                        AbstractC0762X abstractC0762X = c0779h.f2750a;
                        c0780i.getClass();
                        View view = abstractC0762X.f2660a;
                        int i9 = c0779h.f2753d - c0779h.f2751b;
                        int i10 = c0779h.f2754e - c0779h.f2752c;
                        if (i9 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i10 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator animate = view.animate();
                        c0780i.f2765p.add(abstractC0762X);
                        animate.setDuration(c0780i.f2595e).setListener(new C0773e(c0780i, abstractC0762X, i9, view, i10, animate)).start();
                    }
                }
            case 1:
                ArrayList arrayList2 = this.f2697n;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    C0780i c0780i2 = this.f2698o;
                    if (i11 >= size2) {
                        arrayList2.clear();
                        c0780i2.f2763n.remove(arrayList2);
                        break;
                    } else {
                        Object obj2 = arrayList2.get(i11);
                        i11++;
                        C0777g c0777g = (C0777g) obj2;
                        c0780i2.getClass();
                        AbstractC0762X abstractC0762X2 = c0777g.f2740a;
                        View view2 = abstractC0762X2 == null ? null : abstractC0762X2.f2660a;
                        AbstractC0762X abstractC0762X3 = c0777g.f2741b;
                        View view3 = abstractC0762X3 != null ? abstractC0762X3.f2660a : null;
                        ArrayList arrayList3 = c0780i2.f2767r;
                        long j8 = c0780i2.f2596f;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j8);
                            arrayList3.add(c0777g.f2740a);
                            duration.translationX(c0777g.f2744e - c0777g.f2742c);
                            duration.translationY(c0777g.f2745f - c0777g.f2743d);
                            duration.alpha(0.0f).setListener(new C0775f(c0780i2, c0777g, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator animate2 = view3.animate();
                            arrayList3.add(c0777g.f2741b);
                            animate2.translationX(0.0f).translationY(0.0f).setDuration(j8).alpha(1.0f).setListener(new C0775f(c0780i2, c0777g, animate2, view3, 1)).start();
                        }
                    }
                }
            default:
                ArrayList arrayList4 = this.f2697n;
                int size3 = arrayList4.size();
                int i12 = 0;
                while (true) {
                    C0780i c0780i3 = this.f2698o;
                    if (i12 >= size3) {
                        arrayList4.clear();
                        c0780i3.f2761l.remove(arrayList4);
                        break;
                    } else {
                        Object obj3 = arrayList4.get(i12);
                        i12++;
                        AbstractC0762X abstractC0762X4 = (AbstractC0762X) obj3;
                        c0780i3.getClass();
                        View view4 = abstractC0762X4.f2660a;
                        ViewPropertyAnimator animate3 = view4.animate();
                        c0780i3.f2764o.add(abstractC0762X4);
                        animate3.alpha(1.0f).setDuration(c0780i3.f2593c).setListener(new C0771d(c0780i3, abstractC0762X4, view4, animate3)).start();
                    }
                }
        }
    }
}
