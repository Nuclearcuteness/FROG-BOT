package p045F1;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import p028D1.C0539k;

/* renamed from: F1.j */
/* loaded from: classes3.dex */
public final class C1059j implements TransformationMethod {

    /* renamed from: a */
    public final TransformationMethod f3738a;

    public C1059j(TransformationMethod transformationMethod) {
        this.f3738a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f3738a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || C0539k.m1335a().m1337b() != 1) {
            return charSequence;
        }
        C0539k m1335a = C0539k.m1335a();
        m1335a.getClass();
        return m1335a.m1340f(0, charSequence.length(), 0, charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z8, int i8, Rect rect) {
        TransformationMethod transformationMethod = this.f3738a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z8, i8, rect);
        }
    }
}
