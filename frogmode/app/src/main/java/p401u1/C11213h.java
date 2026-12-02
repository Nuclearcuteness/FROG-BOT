package p401u1;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import p009B0.C0307x;

/* renamed from: u1.h */
/* loaded from: classes.dex */
public class C11213h extends AccessibilityNodeProvider {

    /* renamed from: a */
    public final C0307x f47669a;

    public C11213h(C0307x c0307x) {
        this.f47669a = c0307x;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i8) {
        C11212g mo742u = this.f47669a.mo742u(i8);
        if (mo742u == null) {
            return null;
        }
        return mo742u.f47666a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i8) {
        this.f47669a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i8) {
        C11212g mo743v = this.f47669a.mo743v();
        if (mo743v == null) {
            return null;
        }
        return mo743v.f47666a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i8, int i9, Bundle bundle) {
        return this.f47669a.mo717I(i8, i9, bundle);
    }
}
