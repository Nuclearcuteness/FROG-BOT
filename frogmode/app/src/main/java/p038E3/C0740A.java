package p038E3;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: E3.A */
/* loaded from: classes3.dex */
public final class C0740A extends Observable {
    /* renamed from: a */
    public final void m1603a() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            RecyclerView recyclerView = ((C0755P) ((Observable) this).mObservers.get(size)).f2636a;
            recyclerView.m10758f(null);
            recyclerView.f25338p0.f2643e = true;
            recyclerView.m10744P(true);
            if (!recyclerView.f25339q.m447r()) {
                recyclerView.requestLayout();
            }
        }
    }
}
