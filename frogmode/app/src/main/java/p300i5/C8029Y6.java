package p300i5;

import android.view.KeyEvent;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;
import p442z0.C12294b;

/* renamed from: i5.Y6 */
/* loaded from: classes3.dex */
public final class C8029Y6 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ boolean f33753m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f33754n;

    public C8029Y6(InterfaceC5040a interfaceC5040a, boolean z8) {
        this.f33753m = z8;
        this.f33754n = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        int keyCode = keyEvent.getKeyCode();
        boolean z8 = false;
        boolean z9 = keyCode == 23 || keyCode == 66 || keyCode == 160;
        if (this.f33753m && z9) {
            if (AbstractC12295c.m19546w(keyEvent) == 1) {
                this.f33754n.mo15a();
            }
            z8 = true;
        }
        return Boolean.valueOf(z8);
    }
}
