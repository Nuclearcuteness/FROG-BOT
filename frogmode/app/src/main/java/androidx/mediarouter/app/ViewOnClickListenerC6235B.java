package androidx.mediarouter.app;

import android.view.View;
import p436y3.C12068C;

/* renamed from: androidx.mediarouter.app.B */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC6235B implements View.OnClickListener {

    /* renamed from: m */
    public final /* synthetic */ int f24981m;

    /* renamed from: n */
    public final /* synthetic */ DialogC6247N f24982n;

    public /* synthetic */ ViewOnClickListenerC6235B(DialogC6247N dialogC6247N, int i8) {
        this.f24981m = i8;
        this.f24982n = dialogC6247N;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24981m) {
            case 0:
                this.f24982n.dismiss();
                break;
            default:
                DialogC6247N dialogC6247N = this.f24982n;
                if (dialogC6247N.f25075u.m19230g()) {
                    dialogC6247N.f25072r.getClass();
                    C12068C.m19251k(2);
                }
                dialogC6247N.dismiss();
                break;
        }
    }
}
