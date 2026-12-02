package p399u;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p407v.C11400u0;

/* renamed from: u.q */
/* loaded from: classes.dex */
public final class C11194q extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f47601n;

    /* renamed from: o */
    public final /* synthetic */ C11400u0 f47602o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11194q(C11400u0 c11400u0, int i8) {
        super(0);
        this.f47601n = i8;
        this.f47602o = c11400u0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f47601n) {
            case 0:
                C11400u0 c11400u0 = this.f47602o;
                Object mo5284c = c11400u0.f48374a.mo5284c();
                EnumC11149C enumC11149C = EnumC11149C.f47458o;
                return Boolean.valueOf(mo5284c == enumC11149C && c11400u0.f48377d.getValue() == enumC11149C);
            default:
                return Long.valueOf(this.f47602o.m18626b());
        }
    }
}
