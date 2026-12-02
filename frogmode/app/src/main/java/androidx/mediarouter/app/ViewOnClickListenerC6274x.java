package androidx.mediarouter.app;

import android.view.View;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.x */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC6274x implements View.OnClickListener {

    /* renamed from: m */
    public final /* synthetic */ C12066A f25243m;

    /* renamed from: n */
    public final /* synthetic */ C6275y f25244n;

    public ViewOnClickListenerC6274x(C6275y c6275y, C12066A c12066a) {
        this.f25244n = c6275y;
        this.f25243m = c12066a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C6275y c6275y = this.f25244n;
        DialogC6234A dialogC6234A = c6275y.f25249x.f25256i;
        C12066A c12066a = this.f25243m;
        dialogC6234A.f24980z = c12066a;
        c12066a.m19235l();
        c6275y.f25246u.setVisibility(4);
        c6275y.f25247v.setVisibility(0);
    }
}
