package p162T;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p385s0.C10870x;

/* renamed from: T.X0 */
/* loaded from: classes3.dex */
public final class C4318X0 extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f16410a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f16410a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            case 2:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            default:
                if ((view instanceof C10870x) && (outline2 = ((C10870x) view).f46262q) != null) {
                    outline.set(outline2);
                    break;
                }
                break;
        }
    }
}
