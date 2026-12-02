package p055G2;

import android.hardware.display.DisplayManager;

/* renamed from: G2.J */
/* loaded from: classes3.dex */
public final class C1203J implements DisplayManager.DisplayListener {

    /* renamed from: a */
    public final DisplayManager f4127a;

    /* renamed from: b */
    public final /* synthetic */ C1205L f4128b;

    public C1203J(C1205L c1205l, DisplayManager displayManager) {
        this.f4128b = c1205l;
        this.f4127a = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i8) {
        if (i8 == 0) {
            C1205L.m2481a(this.f4128b, this.f4127a.getDisplay(0));
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i8) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i8) {
    }
}
