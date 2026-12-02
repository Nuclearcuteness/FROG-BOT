package p239b5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;

/* renamed from: b5.p */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6405p extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ int f25862u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f25863v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f25864w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6405p(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        super(0, AbstractC5443j.class, "backToPin", "PinGate$backToPin(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f25862u = i8;
        switch (i8) {
            case 1:
                this.f25863v = interfaceC5122Z;
                this.f25864w = interfaceC5122Z2;
                super(0, AbstractC5443j.class, "backToPin", "PinGate$backToPin(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            case 2:
                this.f25863v = interfaceC5122Z;
                this.f25864w = interfaceC5122Z2;
                super(0, AbstractC5443j.class, "backToPin", "PinGate$backToPin(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            default:
                this.f25863v = interfaceC5122Z;
                this.f25864w = interfaceC5122Z2;
                break;
        }
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f25863v;
        InterfaceC5122Z interfaceC5122Z2 = this.f25864w;
        switch (this.f25862u) {
            case 0:
                interfaceC5122Z.setValue(null);
                interfaceC5122Z2.setValue(EnumC6395k.f25820m);
                break;
            case 1:
                Object obj = AbstractC6419w.f25915a;
                interfaceC5122Z.setValue(null);
                interfaceC5122Z2.setValue(EnumC6395k.f25820m);
                break;
            default:
                interfaceC5122Z.setValue(null);
                interfaceC5122Z2.setValue(EnumC6395k.f25820m);
                break;
        }
        return c0900b;
    }
}
