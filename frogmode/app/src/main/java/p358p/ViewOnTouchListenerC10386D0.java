package p358p;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: p.D0 */
/* loaded from: classes3.dex */
public final class ViewOnTouchListenerC10386D0 implements View.OnTouchListener {

    /* renamed from: m */
    public final /* synthetic */ AbstractC10388E0 f44291m;

    public ViewOnTouchListenerC10386D0(AbstractC10388E0 abstractC10388E0) {
        this.f44291m = abstractC10388E0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C10379A c10379a;
        int action = motionEvent.getAction();
        int x4 = (int) motionEvent.getX();
        int y8 = (int) motionEvent.getY();
        AbstractC10388E0 abstractC10388E0 = this.f44291m;
        if (action == 0 && (c10379a = abstractC10388E0.f44305K) != null && c10379a.isShowing() && x4 >= 0 && x4 < abstractC10388E0.f44305K.getWidth() && y8 >= 0 && y8 < abstractC10388E0.f44305K.getHeight()) {
            abstractC10388E0.f44301G.postDelayed(abstractC10388E0.f44297C, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        abstractC10388E0.f44301G.removeCallbacks(abstractC10388E0.f44297C);
        return false;
    }
}
