package p070I0;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import p062H0.C1351G;
import p269f1.AbstractC7080g;
import p394t1.C10932b;
import p401u1.C11212g;

/* renamed from: I0.o */
/* loaded from: classes3.dex */
public final class C1627o extends C10932b {

    /* renamed from: d */
    public final /* synthetic */ C1660z f5687d;

    /* renamed from: e */
    public final /* synthetic */ C1351G f5688e;

    /* renamed from: f */
    public final /* synthetic */ C1660z f5689f;

    public C1627o(C1660z c1660z, C1351G c1351g, C1660z c1660z2) {
        this.f5687d = c1660z;
        this.f5688e = c1351g;
        this.f5689f = c1660z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r4.intValue() == r8.getSemanticsOwner().m5629a().f11634g) goto L19;
     */
    @Override // p394t1.C10932b
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo1726d(View view, C11212g c11212g) {
        View.AccessibilityDelegate accessibilityDelegate = this.f46546a;
        AccessibilityNodeInfo accessibilityNodeInfo = c11212g.f47666a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        C1660z c1660z = this.f5687d;
        C1556L c1556l = c1660z.f5825y;
        if (c1556l.m3323x()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        C1351G c1351g = this.f5688e;
        C1351G m2879s = c1351g.m2879s();
        while (true) {
            if (m2879s == null) {
                m2879s = null;
                break;
            } else if (m2879s.f4651J.m2986f(8)) {
                break;
            } else {
                m2879s = m2879s.m2879s();
            }
        }
        Integer valueOf = m2879s != null ? Integer.valueOf(m2879s.f4665n) : null;
        if (valueOf != null) {
        }
        valueOf = -1;
        int intValue = valueOf.intValue();
        C1660z c1660z2 = this.f5689f;
        c11212g.f47667b = intValue;
        accessibilityNodeInfo.setParent(c1660z2, intValue);
        int i8 = c1351g.f4665n;
        int m17410e = c1556l.f5460C.m17410e(i8);
        if (m17410e != -1) {
            AbstractC7080g m3495z = AbstractC1577W.m3495z(c1660z.getAndroidViewsHandler$ui_release(), m17410e);
            if (m3495z != null) {
                accessibilityNodeInfo.setTraversalBefore(m3495z);
            } else {
                accessibilityNodeInfo.setTraversalBefore(c1660z2, m17410e);
            }
            C1660z.m3565a(c1660z, i8, accessibilityNodeInfo, c1556l.f5462E);
        }
        int m17410e2 = c1556l.f5461D.m17410e(i8);
        if (m17410e2 != -1) {
            AbstractC7080g m3495z2 = AbstractC1577W.m3495z(c1660z.getAndroidViewsHandler$ui_release(), m17410e2);
            if (m3495z2 != null) {
                accessibilityNodeInfo.setTraversalAfter(m3495z2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(c1660z2, m17410e2);
            }
            C1660z.m3565a(c1660z, i8, accessibilityNodeInfo, c1556l.f5463F);
        }
    }
}
