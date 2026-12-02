package p078J;

import p000A.C0013n;
import p000A.C0014o;
import p000A.C0015p;
import p000A.C0016q;
import p000A.InterfaceC0011l;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: J.F0 */
/* loaded from: classes3.dex */
public final class C1805F0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f6459q;

    /* renamed from: r */
    public int f6460r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f6461s;

    /* renamed from: t */
    public final /* synthetic */ boolean f6462t;

    /* renamed from: u */
    public final /* synthetic */ C0013n f6463u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1805F0(InterfaceC5122Z interfaceC5122Z, boolean z8, C0013n c0013n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6461s = interfaceC5122Z;
        this.f6462t = z8;
        this.f6463u = c0013n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1805F0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1805F0(this.f6461s, this.f6462t, this.f6463u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6460r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC5122Z = this.f6461s;
            C0015p c0015p = (C0015p) interfaceC5122Z.getValue();
            if (c0015p != null) {
                InterfaceC0011l c0016q = this.f6462t ? new C0016q(c0015p) : new C0014o(c0015p);
                C0013n c0013n = this.f6463u;
                if (c0013n != null) {
                    this.f6459q = interfaceC5122Z;
                    this.f6460r = 1;
                    if (c0013n.m7b(c0016q, this) == enumC2975a) {
                        return enumC2975a;
                    }
                    interfaceC5122Z2 = interfaceC5122Z;
                }
                interfaceC5122Z.setValue(null);
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC5122Z2 = this.f6459q;
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z = interfaceC5122Z2;
        interfaceC5122Z.setValue(null);
        return C0900B.f3255a;
    }
}
