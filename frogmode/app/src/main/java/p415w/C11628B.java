package p415w;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p350o0.C10333c;

/* renamed from: w.B */
/* loaded from: classes3.dex */
public final class C11628B extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f49291n;

    /* renamed from: o */
    public final /* synthetic */ C11630C f49292o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11628B(C11630C c11630c, int i8) {
        super(1);
        this.f49291n = i8;
        this.f49292o = c11630c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f49291n) {
            case 0:
                long j8 = ((C10333c) obj).f44133a;
                InterfaceC5040a interfaceC5040a = this.f49292o.f49295U;
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
                break;
            default:
                long j9 = ((C10333c) obj).f44133a;
                C11630C c11630c = this.f49292o;
                if (c11630c.f49430F) {
                    c11630c.f49431G.mo15a();
                }
                break;
        }
        return C0900B.f3255a;
    }
}
