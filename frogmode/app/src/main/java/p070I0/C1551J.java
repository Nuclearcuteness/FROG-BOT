package p070I0;

import android.view.accessibility.AccessibilityEvent;
import p004A3.C0137k;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: I0.J */
/* loaded from: classes.dex */
public final class C1551J extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f5451n;

    /* renamed from: o */
    public final /* synthetic */ C1556L f5452o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1551J(C1556L c1556l, int i8) {
        super(1);
        this.f5451n = i8;
        this.f5452o = c1556l;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f5451n) {
            case 0:
                C1556L c1556l = this.f5452o;
                return Boolean.valueOf(c1556l.f5471d.getParent().requestSendAccessibilityEvent(c1556l.f5471d, (AccessibilityEvent) obj));
            default:
                C1590b1 c1590b1 = (C1590b1) obj;
                C1556L c1556l2 = this.f5452o;
                c1556l2.getClass();
                if (c1590b1.mo2886z()) {
                    c1556l2.f5471d.getSnapshotObserver().m3095a(c1590b1, c1556l2.f5470M, new C0137k(c1590b1, 5, c1556l2));
                }
                return C0900B.f3255a;
        }
    }
}
