package p101L5;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import p134P5.AbstractC3556s;

/* renamed from: L5.b */
/* loaded from: classes3.dex */
public class DialogFragmentC2960b extends DialogFragment {

    /* renamed from: m */
    public AlertDialog f10695m;

    /* renamed from: n */
    public DialogInterface.OnCancelListener f10696n;

    /* renamed from: o */
    public AlertDialog f10697o;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f10696n;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f10695m;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.f10697o == null) {
            Activity activity = getActivity();
            AbstractC3556s.m6544e(activity);
            this.f10697o = new AlertDialog.Builder(activity).create();
        }
        return this.f10697o;
    }
}
