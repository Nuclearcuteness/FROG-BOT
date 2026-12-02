package p071I1;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: I1.m */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnCancelListenerC1702m implements DialogInterface.OnCancelListener {

    /* renamed from: m */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1705p f6009m;

    public DialogInterfaceOnCancelListenerC1702m(DialogInterfaceOnCancelListenerC1705p dialogInterfaceOnCancelListenerC1705p) {
        this.f6009m = dialogInterfaceOnCancelListenerC1705p;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC1705p dialogInterfaceOnCancelListenerC1705p = this.f6009m;
        Dialog dialog = dialogInterfaceOnCancelListenerC1705p.f6022q0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC1705p.onCancel(dialog);
        }
    }
}
