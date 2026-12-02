package p358p;

import android.view.View;
import p349o.InterfaceC10315k;
import p349o.MenuC10317m;

/* renamed from: p.h */
/* loaded from: classes3.dex */
public final class RunnableC10451h implements Runnable {

    /* renamed from: m */
    public final C10445f f44475m;

    /* renamed from: n */
    public final /* synthetic */ C10457j f44476n;

    public RunnableC10451h(C10457j c10457j, C10445f c10445f) {
        this.f44476n = c10457j;
        this.f44475m = c10445f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC10315k interfaceC10315k;
        C10457j c10457j = this.f44476n;
        MenuC10317m menuC10317m = c10457j.f44493o;
        if (menuC10317m != null && (interfaceC10315k = menuC10317m.f44052e) != null) {
            interfaceC10315k.mo14676E(menuC10317m);
        }
        View view = (View) c10457j.f44498t;
        if (view != null && view.getWindowToken() != null) {
            C10445f c10445f = this.f44475m;
            if (!c10445f.m16519b()) {
                if (c10445f.f44120e != null) {
                    c10445f.m16521d(0, 0, false, false);
                }
            }
            c10457j.f44486E = c10445f;
        }
        c10457j.f44488G = null;
    }
}
