package p112N;

import p186V6.InterfaceC5040a;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5445l;
import p350o0.C10333c;
import p407v.C11387o;

/* renamed from: N.C */
/* loaded from: classes3.dex */
public final class C3106C extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f11125n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5113U0 f11126o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3106C(InterfaceC5113U0 interfaceC5113U0, int i8) {
        super(0);
        this.f11125n = i8;
        this.f11126o = interfaceC5113U0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        InterfaceC5113U0 interfaceC5113U0 = this.f11126o;
        switch (this.f11125n) {
            case 0:
                C11387o c11387o = AbstractC3109F.f11134a;
                return new C10333c(((C10333c) interfaceC5113U0.getValue()).f44133a);
            default:
                return (Float) interfaceC5113U0.getValue();
        }
    }
}
