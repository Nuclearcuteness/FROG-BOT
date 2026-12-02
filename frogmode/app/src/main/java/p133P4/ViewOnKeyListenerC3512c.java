package p133P4;

import android.view.KeyEvent;
import android.view.View;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: P4.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ViewOnKeyListenerC3512c implements View.OnKeyListener {

    /* renamed from: m */
    public final /* synthetic */ int f12772m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f12773n;

    public /* synthetic */ ViewOnKeyListenerC3512c(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f12772m = i8;
        this.f12773n = interfaceC5122Z;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i8, KeyEvent keyEvent) {
        switch (this.f12772m) {
            case 0:
                if (i8 == 4 && keyEvent.getAction() == 1) {
                    ((InterfaceC5040a) this.f12773n.getValue()).mo15a();
                    break;
                }
                break;
            default:
                if (i8 == 4 && keyEvent.getAction() == 1) {
                    ((InterfaceC5040a) this.f12773n.getValue()).mo15a();
                    break;
                }
                break;
        }
        return true;
    }
}
