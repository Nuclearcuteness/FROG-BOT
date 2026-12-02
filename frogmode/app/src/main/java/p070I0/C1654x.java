package p070I0;

import android.os.SystemClock;
import android.view.MotionEvent;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: I0.x */
/* loaded from: classes.dex */
public final class C1654x extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f5742n;

    /* renamed from: o */
    public final /* synthetic */ C1660z f5743o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1654x(C1660z c1660z, int i8) {
        super(0);
        this.f5742n = i8;
        this.f5743o = c1660z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        int actionMasked;
        C1621m c1621m;
        switch (this.f5742n) {
            case 0:
                C1660z c1660z = this.f5743o;
                MotionEvent motionEvent = c1660z.f5828z0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c1660z.f5756A0 = SystemClock.uptimeMillis();
                    c1660z.post(c1660z.f5762D0);
                }
                return C0900B.f3255a;
            default:
                c1621m = this.f5743o.get_viewTreeOwners();
                return c1621m;
        }
    }
}
