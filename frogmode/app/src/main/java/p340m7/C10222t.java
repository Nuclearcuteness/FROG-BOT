package p340m7;

import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p111M6.InterfaceC3098d;
import p174U3.AbstractC4759u;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7669a;

/* renamed from: m7.t */
/* loaded from: classes.dex */
public class C10222t extends AbstractC7669a implements InterfaceC3098d {

    /* renamed from: p */
    public final InterfaceC2717d f43609p;

    public C10222t(InterfaceC2717d interfaceC2717d, InterfaceC2723j interfaceC2723j) {
        super(interfaceC2723j, true);
        this.f43609p = interfaceC2717d;
    }

    @Override // p293h7.C7716x0
    /* renamed from: b0 */
    public final boolean mo13343b0() {
        return true;
    }

    @Override // p111M6.InterfaceC3098d
    /* renamed from: f */
    public final InterfaceC3098d mo4915f() {
        InterfaceC2717d interfaceC2717d = this.f43609p;
        if (interfaceC2717d instanceof InterfaceC3098d) {
            return (InterfaceC3098d) interfaceC2717d;
        }
        return null;
    }

    @Override // p293h7.C7716x0
    /* renamed from: w */
    public void mo13260w(Object obj) {
        AbstractC10203a.m16306g(AbstractC4759u.m7870L(this.f43609p), AbstractC7635F.m13245z(obj));
    }

    @Override // p293h7.C7716x0
    /* renamed from: y */
    public void mo13261y(Object obj) {
        this.f43609p.mo623k(AbstractC7635F.m13245z(obj));
    }
}
