package p162T;

import android.window.OnBackInvokedCallback;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: T.P0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4287P0 implements OnBackInvokedCallback {

    /* renamed from: a */
    public final /* synthetic */ int f16247a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5040a f16248b;

    public /* synthetic */ C4287P0(int i8, InterfaceC5040a interfaceC5040a) {
        this.f16247a = i8;
        this.f16248b = interfaceC5040a;
    }

    public final void onBackInvoked() {
        switch (this.f16247a) {
            case 0:
                this.f16248b.mo15a();
                break;
            case 1:
                InterfaceC5040a interfaceC5040a = this.f16248b;
                AbstractC5444k.m9028h(interfaceC5040a, "$onBackInvoked");
                interfaceC5040a.mo15a();
                break;
            default:
                InterfaceC5040a interfaceC5040a2 = this.f16248b;
                if (interfaceC5040a2 != null) {
                    interfaceC5040a2.mo15a();
                    break;
                }
                break;
        }
    }
}
