package p358p;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p071I1.C1667E;
import p349o.InterfaceC10315k;
import p349o.MenuC10317m;

/* renamed from: p.V0 */
/* loaded from: classes3.dex */
public final class C10421V0 implements InterfaceC10467n, InterfaceC10315k {

    /* renamed from: m */
    public final /* synthetic */ Toolbar f44388m;

    public /* synthetic */ C10421V0(Toolbar toolbar) {
        this.f44388m = toolbar;
    }

    @Override // p349o.InterfaceC10315k
    /* renamed from: E */
    public void mo14676E(MenuC10317m menuC10317m) {
        Toolbar toolbar = this.f44388m;
        C10457j c10457j = toolbar.f24271m.f24220F;
        if (c10457j == null || !c10457j.m16756f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.f24260S.f26215o).iterator();
            while (it.hasNext()) {
                ((C1667E) it.next()).f5845a.m3659t();
            }
        }
    }

    @Override // p349o.InterfaceC10315k
    /* renamed from: r */
    public boolean mo14691r(MenuC10317m menuC10317m, MenuItem menuItem) {
        this.f44388m.getClass();
        return false;
    }
}
