package p358p;

import android.content.Context;
import android.view.View;
import android.view.Window;
import p349o.C10305a;

/* renamed from: p.b1 */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC10435b1 implements View.OnClickListener {

    /* renamed from: m */
    public final C10305a f44421m;

    /* renamed from: n */
    public final /* synthetic */ C10438c1 f44422n;

    public ViewOnClickListenerC10435b1(C10438c1 c10438c1) {
        this.f44422n = c10438c1;
        Context context = c10438c1.f44423a.getContext();
        CharSequence charSequence = c10438c1.f44430h;
        C10305a c10305a = new C10305a();
        c10305a.f43987e = 4096;
        c10305a.f43989g = 4096;
        c10305a.f43994l = null;
        c10305a.f43995m = null;
        c10305a.f43996n = false;
        c10305a.f43997o = false;
        c10305a.f43998p = 16;
        c10305a.f43991i = context;
        c10305a.f43983a = charSequence;
        this.f44421m = c10305a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C10438c1 c10438c1 = this.f44422n;
        Window.Callback callback = c10438c1.f44433k;
        if (callback == null || !c10438c1.f44434l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f44421m);
    }
}
