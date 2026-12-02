package p407v;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: v.z0 */
/* loaded from: classes.dex */
public final class C11410z0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f48429n;

    /* renamed from: o */
    public final /* synthetic */ C11400u0 f48430o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11410z0(C11400u0 c11400u0, int i8) {
        super(1);
        this.f48429n = i8;
        this.f48430o = c11400u0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f48429n) {
            case 0:
                return new C11408y0(this.f48430o, 0);
            default:
                return new C11408y0(this.f48430o, 1);
        }
    }
}
