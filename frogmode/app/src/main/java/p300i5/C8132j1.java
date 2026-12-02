package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;

/* renamed from: i5.j1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8132j1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34640m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5044e f34641n;

    /* renamed from: o */
    public final /* synthetic */ Long f34642o;

    public /* synthetic */ C8132j1(InterfaceC5044e interfaceC5044e, Long l8, int i8) {
        this.f34640m = i8;
        this.f34641n = interfaceC5044e;
        this.f34642o = l8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f34640m) {
            case 0:
                this.f34641n.mo3i(this.f34642o, "manual-recap");
                break;
            case 1:
                this.f34641n.mo3i(this.f34642o, "manual-intro");
                break;
            case 2:
                this.f34641n.mo3i(this.f34642o, "manual-recap");
                break;
            default:
                this.f34641n.mo3i(this.f34642o, "manual-intro");
                break;
        }
        return C0900B.f3255a;
    }
}
