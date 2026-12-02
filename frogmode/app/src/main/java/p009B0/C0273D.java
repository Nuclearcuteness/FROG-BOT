package p009B0;

import android.view.MotionEvent;
import p004A3.C0137k;
import p041E6.C0900B;
import p062H0.InterfaceC1395m0;
import p070I0.C1660z;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p206Y.C5707d;
import p269f1.AbstractC7080g;

/* renamed from: B0.D */
/* loaded from: classes3.dex */
public final class C0273D extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f895n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC7080g f896o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0273D(AbstractC7080g abstractC7080g, int i8) {
        super(1);
        this.f895n = i8;
        this.f896o = abstractC7080g;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean dispatchTouchEvent;
        switch (this.f895n) {
            case 0:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                AbstractC7080g abstractC7080g = this.f896o;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        dispatchTouchEvent = abstractC7080g.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        dispatchTouchEvent = abstractC7080g.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(dispatchTouchEvent);
            default:
                InterfaceC1395m0 interfaceC1395m0 = (InterfaceC1395m0) obj;
                C1660z c1660z = interfaceC1395m0 instanceof C1660z ? (C1660z) interfaceC1395m0 : null;
                AbstractC7080g abstractC7080g2 = this.f896o;
                if (c1660z != null) {
                    C0137k c0137k = new C0137k(c1660z, 4, abstractC7080g2);
                    C5707d c5707d = c1660z.f5760C0;
                    if (!c5707d.m9508h(c0137k)) {
                        c5707d.m9502b(c0137k);
                    }
                }
                abstractC7080g2.removeAllViewsInLayout();
                return C0900B.f3255a;
        }
    }
}
