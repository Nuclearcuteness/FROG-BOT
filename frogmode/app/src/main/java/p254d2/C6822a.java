package p254d2;

import java.io.IOException;
import p042E7.C0937j;
import p279g2.C7439h0;
import p339m6.C10173M;
import p339m6.InterfaceC10200y;
import p449z7.C12476J;
import p449z7.InterfaceC12489j;

/* renamed from: d2.a */
/* loaded from: classes3.dex */
public final class C6822a implements InterfaceC12489j, InterfaceC10200y {

    /* renamed from: m */
    public final /* synthetic */ C10173M f27301m;

    public /* synthetic */ C6822a(C10173M c10173m) {
        this.f27301m = c10173m;
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: d */
    public void mo107d(Object obj) {
        this.f27301m.m16290n(((C7439h0) obj).f30625a);
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        this.f27301m.m16291o(iOException);
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: o */
    public void mo117o(Throwable th) {
        this.f27301m.m16291o(th);
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        this.f27301m.m16290n(c12476j);
    }
}
