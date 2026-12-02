package p349o;

import android.view.ActionProvider;
import p189W0.C5179E;

/* renamed from: o.p */
/* loaded from: classes3.dex */
public final class ActionProviderVisibilityListenerC10320p implements ActionProvider.VisibilityListener {

    /* renamed from: a */
    public C5179E f44104a;

    /* renamed from: b */
    public final ActionProvider f44105b;

    /* renamed from: c */
    public final /* synthetic */ MenuItemC10324t f44106c;

    public ActionProviderVisibilityListenerC10320p(MenuItemC10324t menuItemC10324t, ActionProvider actionProvider) {
        this.f44106c = menuItemC10324t;
        this.f44105b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z8) {
        C5179E c5179e = this.f44104a;
        if (c5179e != null) {
            MenuC10317m menuC10317m = ((C10319o) c5179e.f20878n).f44091n;
            menuC10317m.f44055h = true;
            menuC10317m.m16504p(true);
        }
    }
}
