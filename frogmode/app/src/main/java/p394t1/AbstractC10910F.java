package p394t1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: t1.F */
/* loaded from: classes3.dex */
public abstract class AbstractC10910F {
    /* renamed from: a */
    public static View.AccessibilityDelegate m17757a(View view) {
        return view.getAccessibilityDelegate();
    }

    /* renamed from: b */
    public static void m17758b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i8, int i9) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i8, i9);
    }
}
