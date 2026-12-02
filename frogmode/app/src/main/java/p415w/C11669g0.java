package p415w;

import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p350o0.C10333c;

/* renamed from: w.g0 */
/* loaded from: classes3.dex */
public final class C11669g0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f49404n;

    /* renamed from: o */
    public final /* synthetic */ C11673i0 f49405o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11669g0(C11673i0 c11673i0, int i8) {
        super(0);
        this.f49404n = i8;
        this.f49405o = c11673i0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f49404n) {
            case 0:
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) this.f49405o.f49415F.getValue();
                return new C10333c(interfaceC1041r != null ? interfaceC1041r.mo2085L(0L) : 9205357640488583168L);
            case 1:
                return new C10333c(this.f49405o.f49417H);
            default:
                this.f49405o.m18887A0();
                return C0900B.f3255a;
        }
    }
}
