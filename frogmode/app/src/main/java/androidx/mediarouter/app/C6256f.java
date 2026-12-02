package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import com.frogmode.skeleton.R;
import p071I1.DialogInterfaceOnCancelListenerC1705p;
import p176U5.AbstractC4802a;
import p303j.AbstractDialogC8879w;
import p436y3.C12104p;

/* renamed from: androidx.mediarouter.app.f */
/* loaded from: classes3.dex */
public class C6256f extends DialogInterfaceOnCancelListenerC1705p {

    /* renamed from: v0 */
    public final boolean f25141v0 = false;

    /* renamed from: w0 */
    public AbstractDialogC8879w f25142w0;

    /* renamed from: x0 */
    public C12104p f25143x0;

    public C6256f() {
        this.f6017l0 = true;
        Dialog dialog = this.f6022q0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // p071I1.DialogInterfaceOnCancelListenerC1705p
    /* renamed from: E */
    public final Dialog mo3733E(Bundle bundle) {
        if (this.f25141v0) {
            DialogC6234A dialogC6234A = new DialogC6234A(m3750j());
            this.f25142w0 = dialogC6234A;
            m10655F();
            dialogC6234A.m10614j(this.f25143x0);
        } else {
            DialogC6255e mo10656G = mo10656G(m3750j());
            this.f25142w0 = mo10656G;
            m10655F();
            mo10656G.m10653k(this.f25143x0);
        }
        return this.f25142w0;
    }

    /* renamed from: F */
    public final void m10655F() {
        if (this.f25143x0 == null) {
            Bundle bundle = this.f6079r;
            if (bundle != null) {
                this.f25143x0 = C12104p.m19329b(bundle.getBundle("selector"));
            }
            if (this.f25143x0 == null) {
                this.f25143x0 = C12104p.f51059c;
            }
        }
    }

    /* renamed from: G */
    public DialogC6255e mo10656G(Context context) {
        return new DialogC6255e(context);
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f6058Q = true;
        AbstractDialogC8879w abstractDialogC8879w = this.f25142w0;
        if (abstractDialogC8879w == null) {
            return;
        }
        if (!this.f25141v0) {
            DialogC6255e dialogC6255e = (DialogC6255e) abstractDialogC8879w;
            dialogC6255e.getWindow().setLayout(AbstractC4802a.m7945p(dialogC6255e.getContext()), -2);
        } else {
            DialogC6234A dialogC6234A = (DialogC6234A) abstractDialogC8879w;
            Context context = dialogC6234A.f24974t;
            dialogC6234A.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : AbstractC4802a.m7945p(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
