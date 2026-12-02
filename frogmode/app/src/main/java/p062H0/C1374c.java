package p062H0;

import p041E6.C0900B;
import p053G0.InterfaceC1178c;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7736o;

/* renamed from: H0.c */
/* loaded from: classes.dex */
public final class C1374c extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f4815n;

    /* renamed from: o */
    public final /* synthetic */ C1376d f4816o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1374c(C1376d c1376d, int i8) {
        super(0);
        this.f4815n = i8;
        this.f4816o = c1376d;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f4815n) {
            case 0:
                this.f4816o.m2993A0();
                break;
            default:
                C1376d c1376d = this.f4816o;
                InterfaceC7736o interfaceC7736o = c1376d.f4819z;
                AbstractC5444k.m9026f(interfaceC7736o, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((InterfaceC1178c) interfaceC7736o).mo484k(c1376d);
                break;
        }
        return C0900B.f3255a;
    }
}
