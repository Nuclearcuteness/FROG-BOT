package p038E3;

import android.view.View;
import java.util.List;

/* renamed from: E3.u */
/* loaded from: classes3.dex */
public final class C0792u {

    /* renamed from: a */
    public boolean f2838a;

    /* renamed from: b */
    public int f2839b;

    /* renamed from: c */
    public int f2840c;

    /* renamed from: d */
    public int f2841d;

    /* renamed from: e */
    public int f2842e;

    /* renamed from: f */
    public int f2843f;

    /* renamed from: g */
    public int f2844g;

    /* renamed from: h */
    public int f2845h;

    /* renamed from: i */
    public int f2846i;

    /* renamed from: j */
    public int f2847j;

    /* renamed from: k */
    public List f2848k;

    /* renamed from: l */
    public boolean f2849l;

    /* renamed from: a */
    public final void m1803a(View view) {
        int m1709b;
        int size = this.f2848k.size();
        View view2 = null;
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < size; i9++) {
            View view3 = ((AbstractC0762X) this.f2848k.get(i9)).f2660a;
            C0748I c0748i = (C0748I) view3.getLayoutParams();
            if (view3 != view && !c0748i.f2617a.m1714g() && (m1709b = (c0748i.f2617a.m1709b() - this.f2841d) * this.f2842e) >= 0 && m1709b < i8) {
                view2 = view3;
                if (m1709b == 0) {
                    break;
                } else {
                    i8 = m1709b;
                }
            }
        }
        if (view2 == null) {
            this.f2841d = -1;
        } else {
            this.f2841d = ((C0748I) view2.getLayoutParams()).f2617a.m1709b();
        }
    }

    /* renamed from: b */
    public final View m1804b(C0753N c0753n) {
        List list = this.f2848k;
        if (list == null) {
            View view = c0753n.m1702k(this.f2841d, Long.MAX_VALUE).f2660a;
            this.f2841d += this.f2842e;
            return view;
        }
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = ((AbstractC0762X) this.f2848k.get(i8)).f2660a;
            C0748I c0748i = (C0748I) view2.getLayoutParams();
            if (!c0748i.f2617a.m1714g() && this.f2841d == c0748i.f2617a.m1709b()) {
                m1803a(view2);
                return view2;
            }
        }
        return null;
    }
}
