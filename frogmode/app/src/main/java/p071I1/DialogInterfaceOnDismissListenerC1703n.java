package p071I1;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: I1.n */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnDismissListenerC1703n implements DialogInterface.OnDismissListener {

    /* renamed from: m */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1705p f6010m;

    public DialogInterfaceOnDismissListenerC1703n(DialogInterfaceOnCancelListenerC1705p dialogInterfaceOnCancelListenerC1705p) {
        this.f6010m = dialogInterfaceOnCancelListenerC1705p;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC1705p dialogInterfaceOnCancelListenerC1705p = this.f6010m;
        Dialog dialog = dialogInterfaceOnCancelListenerC1705p.f6022q0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC1705p.onDismiss(dialog);
        }
    }
}
