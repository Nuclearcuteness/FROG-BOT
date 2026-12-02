package p139Q2;

import p038E3.C0767b;
import p072I2.AbstractC1750v;
import p072I2.C1717B;
import p072I2.C1719D;
import p072I2.InterfaceC1718C;

/* renamed from: Q2.c */
/* loaded from: classes3.dex */
public final class C3654c extends AbstractC1750v {

    /* renamed from: b */
    public final /* synthetic */ InterfaceC1718C f13255b;

    /* renamed from: c */
    public final /* synthetic */ C0767b f13256c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3654c(C0767b c0767b, InterfaceC1718C interfaceC1718C, InterfaceC1718C interfaceC1718C2) {
        super(interfaceC1718C);
        this.f13256c = c0767b;
        this.f13255b = interfaceC1718C2;
    }

    @Override // p072I2.AbstractC1750v, p072I2.InterfaceC1718C
    /* renamed from: j */
    public final C1717B mo3764j(long j8) {
        C1717B mo3764j = this.f13255b.mo3764j(j8);
        C1719D c1719d = mo3764j.f6112a;
        long j9 = c1719d.f6115a;
        long j10 = this.f13256c.f2693n;
        C1719D c1719d2 = new C1719D(j9, c1719d.f6116b + j10);
        C1719D c1719d3 = mo3764j.f6113b;
        return new C1717B(c1719d2, new C1719D(c1719d3.f6115a, c1719d3.f6116b + j10));
    }
}
