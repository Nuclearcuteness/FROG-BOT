package p358p;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: p.b */
/* loaded from: classes3.dex */
public final class RunnableC10433b implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f44412m;

    /* renamed from: n */
    public final /* synthetic */ ActionBarOverlayLayout f44413n;

    public /* synthetic */ RunnableC10433b(ActionBarOverlayLayout actionBarOverlayLayout, int i8) {
        this.f44412m = i8;
        this.f44413n = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44412m) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f44413n;
                actionBarOverlayLayout.m10132e();
                actionBarOverlayLayout.f24196I = actionBarOverlayLayout.f24205p.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f24197J);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f44413n;
                actionBarOverlayLayout2.m10132e();
                actionBarOverlayLayout2.f24196I = actionBarOverlayLayout2.f24205p.animate().translationY(-actionBarOverlayLayout2.f24205p.getHeight()).setListener(actionBarOverlayLayout2.f24197J);
                break;
        }
    }
}
