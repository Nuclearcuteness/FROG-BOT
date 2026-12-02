package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import p071I1.DialogInterfaceOnCancelListenerC1705p;
import p303j.AbstractDialogC8879w;
import p436y3.C12104p;

/* renamed from: androidx.mediarouter.app.t */
/* loaded from: classes3.dex */
public class C6270t extends DialogInterfaceOnCancelListenerC1705p {

    /* renamed from: v0 */
    public final boolean f25236v0 = false;

    /* renamed from: w0 */
    public AbstractDialogC8879w f25237w0;

    /* renamed from: x0 */
    public C12104p f25238x0;

    public C6270t() {
        this.f6017l0 = true;
        Dialog dialog = this.f6022q0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // p071I1.DialogInterfaceOnCancelListenerC1705p
    /* renamed from: E */
    public final Dialog mo3733E(Bundle bundle) {
        if (this.f25236v0) {
            DialogC6247N dialogC6247N = new DialogC6247N(m3750j());
            this.f25237w0 = dialogC6247N;
            dialogC6247N.m10639l(this.f25238x0);
        } else {
            this.f25237w0 = mo10683F(m3750j());
        }
        return this.f25237w0;
    }

    /* renamed from: F */
    public DialogC6269s mo10683F(Context context) {
        return new DialogC6269s(context);
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f6058Q = true;
        AbstractDialogC8879w abstractDialogC8879w = this.f25237w0;
        if (abstractDialogC8879w != null) {
            if (this.f25236v0) {
                ((DialogC6247N) abstractDialogC8879w).m10640m();
            } else {
                ((DialogC6269s) abstractDialogC8879w).m10680u();
            }
        }
    }

    @Override // p071I1.DialogInterfaceOnCancelListenerC1705p, p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: z */
    public final void mo3743z() {
        super.mo3743z();
        AbstractDialogC8879w abstractDialogC8879w = this.f25237w0;
        if (abstractDialogC8879w == null || this.f25236v0) {
            return;
        }
        ((DialogC6269s) abstractDialogC8879w).m10672l(false);
    }
}
