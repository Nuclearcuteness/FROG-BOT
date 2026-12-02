package p070I0;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import p359p0.AbstractC10513V;

/* renamed from: I0.r0 */
/* loaded from: classes.dex */
public final class C1637r0 implements InterfaceC1631p0 {

    /* renamed from: a */
    public final Matrix f5701a = new Matrix();

    /* renamed from: b */
    public final int[] f5702b = new int[2];

    @Override // p070I0.InterfaceC1631p0
    /* renamed from: a */
    public void mo3557a(View view, float[] fArr) {
        Matrix matrix = this.f5701a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f5702b;
        view.getLocationOnScreen(iArr);
        int i8 = iArr[0];
        int i9 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i8, iArr[1] - i9);
        AbstractC10513V.m16881B(matrix, fArr);
    }
}
