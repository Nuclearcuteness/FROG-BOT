package p342n0;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;

/* renamed from: n0.w */
/* loaded from: classes.dex */
public final class C10264w extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f43737n;

    /* renamed from: o */
    public final /* synthetic */ C10263v f43738o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10264w(C10263v c10263v, int i8) {
        super(0);
        this.f43737n = i8;
        this.f43738o = c10263v;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f43737n) {
            case 0:
                this.f43738o.m16373y0();
                break;
            default:
                C10263v c10263v = this.f43738o;
                if (c10263v.f31625m.f31637y) {
                    AbstractC10102f.m16073u0(c10263v);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
