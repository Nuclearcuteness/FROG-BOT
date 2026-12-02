package p045F1;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import p085J7.AbstractC1965l;

/* renamed from: F1.f */
/* loaded from: classes3.dex */
public final class C1055f extends AbstractC1965l {

    /* renamed from: l */
    public final TextView f3730l;

    /* renamed from: m */
    public final C1053d f3731m;

    /* renamed from: n */
    public boolean f3732n = true;

    public C1055f(TextView textView) {
        this.f3730l = textView;
        this.f3731m = new C1053d(textView);
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: I */
    public final void mo2136I(boolean z8) {
        if (z8) {
            m2138L();
        }
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: J */
    public final void mo2137J(boolean z8) {
        this.f3732n = z8;
        m2138L();
        TextView textView = this.f3730l;
        textView.setFilters(mo2139t(textView.getFilters()));
    }

    /* renamed from: L */
    public final void m2138L() {
        TextView textView = this.f3730l;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.f3732n) {
            if (!(transformationMethod instanceof C1059j) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new C1059j(transformationMethod);
            }
        } else if (transformationMethod instanceof C1059j) {
            transformationMethod = ((C1059j) transformationMethod).f3738a;
        }
        textView.setTransformationMethod(transformationMethod);
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: t */
    public final InputFilter[] mo2139t(InputFilter[] inputFilterArr) {
        if (!this.f3732n) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i8 = 0; i8 < inputFilterArr.length; i8++) {
                InputFilter inputFilter = inputFilterArr[i8];
                if (inputFilter instanceof C1053d) {
                    sparseArray.put(i8, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (sparseArray.indexOfKey(i10) < 0) {
                    inputFilterArr2[i9] = inputFilterArr[i10];
                    i9++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i11 = 0;
        while (true) {
            C1053d c1053d = this.f3731m;
            if (i11 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c1053d;
                return inputFilterArr3;
            }
            if (inputFilterArr[i11] == c1053d) {
                return inputFilterArr;
            }
            i11++;
        }
    }
}
