package p442z0;

import android.view.KeyEvent;
import p186V6.InterfaceC5042c;
import p295i0.AbstractC7737p;

/* renamed from: z0.e */
/* loaded from: classes.dex */
public final class C12297e extends AbstractC7737p implements InterfaceC12296d {

    /* renamed from: A */
    public InterfaceC5042c f51964A;

    /* renamed from: z */
    public InterfaceC5042c f51965z;

    @Override // p442z0.InterfaceC12296d
    /* renamed from: O */
    public final boolean mo18895O(KeyEvent keyEvent) {
        InterfaceC5042c interfaceC5042c = this.f51965z;
        if (interfaceC5042c != null) {
            return ((Boolean) interfaceC5042c.mo350c(new C12294b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p442z0.InterfaceC12296d
    /* renamed from: n */
    public final boolean mo18896n(KeyEvent keyEvent) {
        InterfaceC5042c interfaceC5042c = this.f51964A;
        if (interfaceC5042c != null) {
            return ((Boolean) interfaceC5042c.mo350c(new C12294b(keyEvent))).booleanValue();
        }
        return false;
    }
}
