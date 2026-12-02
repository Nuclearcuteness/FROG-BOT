package p070I0;

import android.graphics.Matrix;
import android.view.View;
import java.util.ArrayList;
import p359p0.AbstractC10513V;
import p359p0.C10506N;

/* renamed from: I0.q0 */
/* loaded from: classes3.dex */
public final class C1634q0 implements InterfaceC1631p0 {

    /* renamed from: a */
    public final int[] f5698a;

    /* renamed from: b */
    public final float[] f5699b;

    public C1634q0(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f5698a = new int[size];
        this.f5699b = new float[size];
        for (int i8 = 0; i8 < size; i8++) {
            this.f5698a[i8] = ((Integer) arrayList.get(i8)).intValue();
            this.f5699b[i8] = ((Float) arrayList2.get(i8)).floatValue();
        }
    }

    @Override // p070I0.InterfaceC1631p0
    /* renamed from: a */
    public void mo3557a(View view, float[] fArr) {
        C10506N.m16874d(fArr);
        m3559b(view, fArr);
    }

    /* renamed from: b */
    public void m3559b(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z8 = parent instanceof View;
        float[] fArr2 = this.f5699b;
        if (z8) {
            m3559b((View) parent, fArr);
            C10506N.m16874d(fArr2);
            C10506N.m16878h(fArr2, -view.getScrollX(), -view.getScrollY());
            AbstractC1577W.m3494y(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            C10506N.m16874d(fArr2);
            C10506N.m16878h(fArr2, left, top);
            AbstractC1577W.m3494y(fArr, fArr2);
        } else {
            int[] iArr = this.f5698a;
            view.getLocationInWindow(iArr);
            C10506N.m16874d(fArr2);
            C10506N.m16878h(fArr2, -view.getScrollX(), -view.getScrollY());
            AbstractC1577W.m3494y(fArr, fArr2);
            float f8 = iArr[0];
            float f9 = iArr[1];
            C10506N.m16874d(fArr2);
            C10506N.m16878h(fArr2, f8, f9);
            AbstractC1577W.m3494y(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        AbstractC10513V.m16881B(matrix, fArr2);
        AbstractC1577W.m3494y(fArr, fArr2);
    }

    public C1634q0(int i8, int i9) {
        this.f5698a = new int[]{i8, i9};
        this.f5699b = new float[]{0.0f, 1.0f};
    }

    public C1634q0(int i8, int i9, int i10) {
        this.f5698a = new int[]{i8, i9, i10};
        this.f5699b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public C1634q0(float[] fArr) {
        this.f5699b = fArr;
        this.f5698a = new int[2];
    }
}
