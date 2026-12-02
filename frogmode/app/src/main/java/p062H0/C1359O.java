package p062H0;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p359p0.AbstractC10517Z;
import p359p0.AbstractC10543s;

/* renamed from: H0.O */
/* loaded from: classes3.dex */
public final class C1359O extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f4737n;

    /* renamed from: o */
    public final /* synthetic */ long f4738o;

    /* renamed from: p */
    public final /* synthetic */ Object f4739p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1359O(Object obj, long j8, int i8) {
        super(0);
        this.f4737n = i8;
        this.f4739p = obj;
        this.f4738o = j8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f4737n) {
            case 0:
                AbstractC1365V mo2824I0 = ((C1360P) this.f4739p).m2933a().mo2824I0();
                AbstractC5444k.m9025e(mo2824I0);
                mo2824I0.mo2100d(this.f4738o);
                return C0900B.f3255a;
            default:
                return ((AbstractC10517Z) ((AbstractC10543s) this.f4739p)).mo16870b(this.f4738o);
        }
    }
}
