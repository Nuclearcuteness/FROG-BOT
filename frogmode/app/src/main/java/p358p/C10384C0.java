package p358p;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: p.C0 */
/* loaded from: classes3.dex */
public final class C10384C0 implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public final /* synthetic */ AbstractC10388E0 f44289a;

    public C10384C0(AbstractC10388E0 abstractC10388E0) {
        this.f44289a = abstractC10388E0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i8) {
        if (i8 == 1) {
            AbstractC10388E0 abstractC10388E0 = this.f44289a;
            if (abstractC10388E0.f44305K.getInputMethodMode() == 2 || abstractC10388E0.f44305K.getContentView() == null) {
                return;
            }
            Handler handler = abstractC10388E0.f44301G;
            RunnableC10380A0 runnableC10380A0 = abstractC10388E0.f44297C;
            handler.removeCallbacks(runnableC10380A0);
            runnableC10380A0.run();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i8, int i9, int i10) {
    }
}
