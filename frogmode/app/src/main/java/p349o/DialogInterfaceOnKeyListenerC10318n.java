package p349o;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import p303j.DialogInterfaceC8864h;

/* renamed from: o.n */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnKeyListenerC10318n implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC10328x {

    /* renamed from: m */
    public SubMenuC10304F f44072m;

    /* renamed from: n */
    public DialogInterfaceC8864h f44073n;

    /* renamed from: o */
    public C10313i f44074o;

    @Override // p349o.InterfaceC10328x
    /* renamed from: e */
    public final void mo14704e(MenuC10317m menuC10317m, boolean z8) {
        DialogInterfaceC8864h dialogInterfaceC8864h;
        if ((z8 || menuC10317m == this.f44072m) && (dialogInterfaceC8864h = this.f44073n) != null) {
            dialogInterfaceC8864h.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        C10313i c10313i = this.f44074o;
        if (c10313i.f44040r == null) {
            c10313i.f44040r = new C10312h(c10313i);
        }
        this.f44072m.m16505q(c10313i.f44040r.getItem(i8), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f44074o.mo16425e(this.f44072m, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i8, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC10304F subMenuC10304F = this.f44072m;
        if (i8 == 82 || i8 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f44073n.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f44073n.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC10304F.m16499c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC10304F.performShortcut(i8, keyEvent, 0);
    }

    @Override // p349o.InterfaceC10328x
    /* renamed from: v */
    public final boolean mo14705v(MenuC10317m menuC10317m) {
        return false;
    }
}
