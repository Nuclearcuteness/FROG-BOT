package p070I0;

import android.view.View;
import android.view.ViewStructure;

/* renamed from: I0.N */
/* loaded from: classes3.dex */
public final class C1560N {

    /* renamed from: a */
    public static final C1560N f5503a = new C1560N();

    /* renamed from: a */
    public final void m3364a(ViewStructure viewStructure, View view) {
        CharSequence accessibilityClassName;
        accessibilityClassName = view.getAccessibilityClassName();
        viewStructure.setClassName(accessibilityClassName.toString());
    }
}
