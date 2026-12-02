package p038E3;

import android.support.v4.media.session.C6062z;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* renamed from: E3.E */
/* loaded from: classes3.dex */
public abstract class AbstractC0744E {

    /* renamed from: a */
    public C0796y f2591a;

    /* renamed from: b */
    public ArrayList f2592b;

    /* renamed from: c */
    public long f2593c;

    /* renamed from: d */
    public long f2594d;

    /* renamed from: e */
    public long f2595e;

    /* renamed from: f */
    public long f2596f;

    /* renamed from: b */
    public static void m1609b(AbstractC0762X abstractC0762X) {
        RecyclerView recyclerView;
        int i8 = abstractC0762X.f2668i;
        if (abstractC0762X.m1712e() || (i8 & 4) != 0 || (recyclerView = abstractC0762X.f2676q) == null) {
            return;
        }
        recyclerView.m10733D(abstractC0762X);
    }

    /* renamed from: a */
    public abstract boolean mo1610a(AbstractC0762X abstractC0762X, AbstractC0762X abstractC0762X2, C0743D c0743d, C0743D c0743d2);

    /* renamed from: c */
    public final void m1611c(AbstractC0762X abstractC0762X) {
        C0796y c0796y = this.f2591a;
        if (c0796y != null) {
            boolean z8 = true;
            abstractC0762X.m1720m(true);
            if (abstractC0762X.f2666g != null && abstractC0762X.f2667h == null) {
                abstractC0762X.f2666g = null;
            }
            abstractC0762X.f2667h = null;
            if ((abstractC0762X.f2668i & 16) != 0) {
                return;
            }
            RecyclerView recyclerView = c0796y.f2857a;
            recyclerView.m10754Z();
            C6062z c6062z = recyclerView.f25341r;
            C0796y c0796y2 = (C0796y) c6062z.f24121n;
            RecyclerView recyclerView2 = c0796y2.f2857a;
            View view = abstractC0762X.f2660a;
            int indexOfChild = recyclerView2.indexOfChild(view);
            if (indexOfChild == -1) {
                c6062z.m10094d0(view);
            } else {
                C0767b c0767b = (C0767b) c6062z.f24122o;
                if (c0767b.m1748V(indexOfChild)) {
                    c0767b.m1750X(indexOfChild);
                    c6062z.m10094d0(view);
                    c0796y2.m1826h(indexOfChild);
                } else {
                    z8 = false;
                }
            }
            if (z8) {
                AbstractC0762X m10724F = RecyclerView.m10724F(view);
                C0753N c0753n = recyclerView.f25335o;
                c0753n.m1703l(m10724F);
                c0753n.m1700i(m10724F);
            }
            recyclerView.m10755a0(!z8);
            if (z8 || !abstractC0762X.m1716i()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    /* renamed from: d */
    public abstract void mo1612d(AbstractC0762X abstractC0762X);

    /* renamed from: e */
    public abstract void mo1613e();

    /* renamed from: f */
    public abstract boolean mo1614f();
}
