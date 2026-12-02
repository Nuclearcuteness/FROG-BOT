package p239b5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p266e7.AbstractC7049p;

/* renamed from: b5.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6415u extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f25897u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6415u(InterfaceC5122Z interfaceC5122Z) {
        super(0, AbstractC5443j.class, "back", "PinPad$back(Landroidx/compose/runtime/MutableState;)V", 0);
        this.f25897u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        InterfaceC5122Z interfaceC5122Z = this.f25897u;
        interfaceC5122Z.setValue(AbstractC7049p.m12344S0(1, (String) interfaceC5122Z.getValue()));
        return C0900B.f3255a;
    }
}
