package androidx.mediarouter.app;

import android.view.animation.Animation;
import java.util.ArrayList;

/* renamed from: androidx.mediarouter.app.m */
/* loaded from: classes3.dex */
public final class AnimationAnimationListenerC6263m implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ int f25156a;

    /* renamed from: b */
    public final /* synthetic */ Object f25157b;

    public /* synthetic */ AnimationAnimationListenerC6263m(int i8, Object obj) {
        this.f25156a = i8;
        this.f25157b = obj;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        switch (this.f25156a) {
            case 0:
                break;
            case 1:
                ((DialogC6269s) this.f25157b).m10673m(true);
                break;
            default:
                DialogC6247N dialogC6247N = ((C6245L) this.f25157b).f25027l;
                dialogC6247N.f25051K = false;
                dialogC6247N.m10644q();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i8 = this.f25156a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.f25156a) {
            case 0:
                DialogC6269s dialogC6269s = (DialogC6269s) this.f25157b;
                OverlayListView overlayListView = dialogC6269s.f25192Q;
                ArrayList arrayList = overlayListView.f25093m;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    C6248O c6248o = (C6248O) obj;
                    if (!c6248o.f25090j) {
                        c6248o.f25089i = overlayListView.getDrawingTime();
                        c6248o.f25090j = true;
                    }
                }
                dialogC6269s.f25192Q.postDelayed(dialogC6269s.f25176A0, dialogC6269s.f25223t0);
                break;
            case 1:
                break;
            default:
                ((C6245L) this.f25157b).f25027l.f25051K = true;
                break;
        }
    }

    /* renamed from: a */
    private final void m10657a(Animation animation) {
    }

    /* renamed from: b */
    private final void m10658b(Animation animation) {
    }

    /* renamed from: c */
    private final void m10659c(Animation animation) {
    }

    /* renamed from: d */
    private final void m10660d(Animation animation) {
    }

    /* renamed from: e */
    private final void m10661e(Animation animation) {
    }
}
