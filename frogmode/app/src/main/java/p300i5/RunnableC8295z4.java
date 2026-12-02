package p300i5;

import android.view.View;
import com.frogmode.skeleton.R;
import p419w3.C11729D;

/* renamed from: i5.z4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC8295z4 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f35827m;

    /* renamed from: n */
    public final /* synthetic */ C11729D f35828n;

    public /* synthetic */ RunnableC8295z4(C11729D c11729d, int i8) {
        this.f35827m = i8;
        this.f35828n = c11729d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35827m) {
            case 0:
                View findViewById = this.f35828n.findViewById(R.id.exo_play_pause);
                if (findViewById != null) {
                    findViewById.requestFocus();
                    break;
                }
                break;
            case 1:
                this.f35828n.requestFocus();
                break;
            default:
                this.f35828n.invalidate();
                break;
        }
    }
}
