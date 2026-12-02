package p070I0;

import android.view.MotionEvent;

/* renamed from: I0.N0 */
/* loaded from: classes3.dex */
public final class C1561N0 {

    /* renamed from: a */
    public static final C1561N0 f5504a = new C1561N0();

    /* renamed from: a */
    public final boolean m3365a(MotionEvent motionEvent, int i8) {
        float rawX;
        float rawY;
        rawX = motionEvent.getRawX(i8);
        if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
            return false;
        }
        rawY = motionEvent.getRawY(i8);
        return (Float.isInfinite(rawY) || Float.isNaN(rawY)) ? false : true;
    }
}
