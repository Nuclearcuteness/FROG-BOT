package p300i5;

import p041E6.C0900B;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5136g0;

/* renamed from: i5.j0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8131j0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34634m;

    /* renamed from: n */
    public final /* synthetic */ C3679c f34635n;

    /* renamed from: o */
    public final /* synthetic */ boolean f34636o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f34637p;

    /* renamed from: q */
    public final /* synthetic */ C5130d0 f34638q;

    /* renamed from: r */
    public final /* synthetic */ C5130d0 f34639r;

    public /* synthetic */ C8131j0(C3679c c3679c, boolean z8, C5136g0 c5136g0, C5130d0 c5130d0, C5130d0 c5130d02, int i8) {
        this.f34634m = i8;
        this.f34635n = c3679c;
        this.f34636o = z8;
        this.f34637p = c5136g0;
        this.f34638q = c5130d0;
        this.f34639r = c5130d02;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f34634m) {
            case 0:
                if (this.f34635n.m6847i() && this.f34636o) {
                    AbstractC7979T1.m13636p(this.f34637p, true);
                    AbstractC5147m.m8423B(this.f34638q, 1);
                    AbstractC5147m.m8423B(this.f34639r, 1);
                }
                break;
            default:
                if (this.f34635n.m6847i() && this.f34636o) {
                    AbstractC8276x5.m13829f(this.f34637p, true);
                    AbstractC5147m.m8423B(this.f34638q, 1);
                    AbstractC5147m.m8423B(this.f34639r, 1);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
