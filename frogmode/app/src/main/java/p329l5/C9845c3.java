package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;

/* renamed from: l5.c3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9845c3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f41884m;

    /* renamed from: n */
    public final /* synthetic */ C9402s0 f41885n;

    /* renamed from: o */
    public final /* synthetic */ EnumC9062H4 f41886o;

    /* renamed from: p */
    public final /* synthetic */ int f41887p;

    public /* synthetic */ C9845c3(C9402s0 c9402s0, EnumC9062H4 enumC9062H4, int i8, int i9) {
        this.f41884m = i9;
        this.f41885n = c9402s0;
        this.f41886o = enumC9062H4;
        this.f41887p = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f41884m) {
            case 0:
                this.f41885n.m15640j(this.f41886o, this.f41887p - 1);
                break;
            case 1:
                this.f41885n.m15640j(this.f41886o, this.f41887p + 1);
                break;
            case 2:
                this.f41885n.m15640j(this.f41886o, this.f41887p + 1);
                break;
            default:
                this.f41885n.m15640j(this.f41886o, this.f41887p - 1);
                break;
        }
        return C0900B.f3255a;
    }
}
