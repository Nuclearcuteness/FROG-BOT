package p162T;

import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: T.k1 */
/* loaded from: classes3.dex */
public final class C4381k1 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f16862n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f16863o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4381k1(int i8, InterfaceC5040a interfaceC5040a) {
        super(0);
        this.f16862n = i8;
        this.f16863o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f16862n) {
            case 0:
                this.f16863o.mo15a();
                break;
            case 1:
                this.f16863o.mo15a();
                break;
        }
        return Float.valueOf(AbstractC3487a.m6300D(((Number) this.f16863o.mo15a()).floatValue(), 0.0f, 1.0f));
    }
}
