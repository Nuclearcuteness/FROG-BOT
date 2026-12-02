package p358p;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import p189W0.C5179E;
import p349o.C10319o;
import p349o.MenuC10317m;

/* renamed from: p.J0 */
/* loaded from: classes3.dex */
public final class C10398J0 extends AbstractC10388E0 implements InterfaceC10390F0 {

    /* renamed from: P */
    public static final Method f44337P;

    /* renamed from: O */
    public C5179E f44338O;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f44337P = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // p358p.InterfaceC10390F0
    /* renamed from: d */
    public final void mo8658d(MenuC10317m menuC10317m, C10319o c10319o) {
        C5179E c5179e = this.f44338O;
        if (c5179e != null) {
            c5179e.mo8658d(menuC10317m, c10319o);
        }
    }

    @Override // p358p.InterfaceC10390F0
    /* renamed from: n */
    public final void mo8664n(MenuC10317m menuC10317m, C10319o c10319o) {
        C5179E c5179e = this.f44338O;
        if (c5179e != null) {
            c5179e.mo8664n(menuC10317m, c10319o);
        }
    }

    @Override // p358p.AbstractC10388E0
    /* renamed from: q */
    public final C10476r0 mo16656q(Context context, boolean z8) {
        C10396I0 c10396i0 = new C10396I0(context, z8);
        c10396i0.setHoverListener(this);
        return c10396i0;
    }
}
