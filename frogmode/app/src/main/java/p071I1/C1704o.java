package p071I1;

import android.app.Dialog;
import android.view.View;
import p174U3.AbstractC4759u;

/* renamed from: I1.o */
/* loaded from: classes3.dex */
public final class C1704o extends AbstractC4759u {

    /* renamed from: n */
    public final /* synthetic */ C1707r f6011n;

    /* renamed from: o */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1705p f6012o;

    public C1704o(DialogInterfaceOnCancelListenerC1705p dialogInterfaceOnCancelListenerC1705p, C1707r c1707r) {
        this.f6012o = dialogInterfaceOnCancelListenerC1705p;
        this.f6011n = c1707r;
    }

    @Override // p174U3.AbstractC4759u
    /* renamed from: O */
    public final View mo3730O(int i8) {
        this.f6011n.mo3731P();
        Dialog dialog = this.f6012o.f6022q0;
        if (dialog != null) {
            return dialog.findViewById(i8);
        }
        return null;
    }

    @Override // p174U3.AbstractC4759u
    /* renamed from: P */
    public final boolean mo3731P() {
        this.f6011n.mo3731P();
        return this.f6012o.f6026u0;
    }
}
