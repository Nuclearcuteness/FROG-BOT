package p026D;

import java.util.List;
import p154S.C4015h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;

/* renamed from: D.r */
/* loaded from: classes3.dex */
public final class C0510r extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f1799n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f1800o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0510r(int i8, InterfaceC5122Z interfaceC5122Z) {
        super(0);
        this.f1799n = i8;
        this.f1800o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f1799n) {
            case 0:
                return new C0507o((InterfaceC5042c) this.f1800o.getValue());
            case 1:
                InterfaceC5122Z interfaceC5122Z = this.f1800o;
                if (interfaceC5122Z != null) {
                    return (List) interfaceC5122Z.getValue();
                }
                return null;
            case 2:
                Boolean bool = (Boolean) this.f1800o.getValue();
                bool.booleanValue();
                return bool;
            default:
                return (C4015h) this.f1800o.getValue();
        }
    }
}
