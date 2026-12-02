package p070I0;

import android.view.ViewParent;

/* renamed from: I0.I1 */
/* loaded from: classes.dex */
public final class C1550I1 {

    /* renamed from: a */
    public static final C1550I1 f5450a = new C1550I1();

    /* renamed from: a */
    public final void m3290a(C1660z c1660z) {
        ViewParent parent = c1660z.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c1660z, c1660z);
        }
    }
}
