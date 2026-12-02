package p101L5;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import p071I1.DialogInterfaceOnCancelListenerC1705p;
import p134P5.AbstractC3556s;

/* renamed from: L5.j */
/* loaded from: classes3.dex */
public class C2968j extends DialogInterfaceOnCancelListenerC1705p {

    /* renamed from: v0 */
    public AlertDialog f10710v0;

    /* renamed from: w0 */
    public DialogInterface.OnCancelListener f10711w0;

    /* renamed from: x0 */
    public AlertDialog f10712x0;

    @Override // p071I1.DialogInterfaceOnCancelListenerC1705p
    /* renamed from: E */
    public final Dialog mo3733E(Bundle bundle) {
        AlertDialog alertDialog = this.f10710v0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.f6018m0 = false;
        if (this.f10712x0 == null) {
            Context m3750j = m3750j();
            AbstractC3556s.m6544e(m3750j);
            this.f10712x0 = new AlertDialog.Builder(m3750j).create();
        }
        return this.f10712x0;
    }

    @Override // p071I1.DialogInterfaceOnCancelListenerC1705p, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f10711w0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
