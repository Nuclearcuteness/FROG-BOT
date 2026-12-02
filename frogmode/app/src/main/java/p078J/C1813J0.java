package p078J;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: J.J0 */
/* loaded from: classes3.dex */
public final class C1813J0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f6501n;

    /* renamed from: o */
    public final /* synthetic */ C1821N0 f6502o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1813J0(C1821N0 c1821n0, int i8) {
        super(0);
        this.f6501n = i8;
        this.f6502o = c1821n0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f6501n) {
            case 0:
                return Boolean.valueOf(this.f6502o.f6524a.m8386f() > 0.0f);
            default:
                C1821N0 c1821n0 = this.f6502o;
                return Boolean.valueOf(c1821n0.f6524a.m8386f() < c1821n0.f6525b.m8386f());
        }
    }
}
