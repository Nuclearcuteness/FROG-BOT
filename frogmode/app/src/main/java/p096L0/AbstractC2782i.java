package p096L0;

import android.os.Bundle;
import android.view.ViewStructure;

/* renamed from: L0.i */
/* loaded from: classes3.dex */
public abstract class AbstractC2782i {
    /* renamed from: a */
    public static Bundle m5078a(ViewStructure viewStructure) {
        return viewStructure.getExtras();
    }

    /* renamed from: b */
    public static void m5079b(ViewStructure viewStructure, String str) {
        viewStructure.setClassName(str);
    }

    /* renamed from: c */
    public static void m5080c(ViewStructure viewStructure, CharSequence charSequence) {
        viewStructure.setContentDescription(charSequence);
    }

    /* renamed from: d */
    public static void m5081d(ViewStructure viewStructure, int i8, int i9, int i10, int i11, int i12, int i13) {
        viewStructure.setDimens(i8, i9, i10, i11, i12, i13);
    }

    /* renamed from: e */
    public static void m5082e(ViewStructure viewStructure, int i8, String str) {
        viewStructure.setId(i8, null, null, str);
    }

    /* renamed from: f */
    public static void m5083f(ViewStructure viewStructure, CharSequence charSequence) {
        viewStructure.setText(charSequence);
    }

    /* renamed from: g */
    public static void m5084g(ViewStructure viewStructure, float f8, int i8, int i9, int i10) {
        viewStructure.setTextStyle(f8, i8, i9, i10);
    }
}
