package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;

/* renamed from: R4.f1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3884f1 extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ int f14141u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f14142v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f14143w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f14144x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3884f1(InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        super(0, AbstractC5443j.class, "save", "CustomListNameDialog$save(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f14141u = i8;
        switch (i8) {
            case 1:
                this.f14142v = interfaceC5042c;
                this.f14143w = interfaceC5122Z;
                this.f14144x = interfaceC5122Z2;
                super(0, AbstractC5443j.class, "save", "CustomListNameDialog$save(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            default:
                this.f14142v = interfaceC5042c;
                this.f14143w = interfaceC5122Z;
                this.f14144x = interfaceC5122Z2;
                break;
        }
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f14141u) {
            case 0:
                AbstractC3780G1.m7010Z(this.f14142v, this.f14143w, this.f14144x);
                break;
            default:
                AbstractC3780G1.m7010Z(this.f14142v, this.f14143w, this.f14144x);
                break;
        }
        return C0900B.f3255a;
    }
}
