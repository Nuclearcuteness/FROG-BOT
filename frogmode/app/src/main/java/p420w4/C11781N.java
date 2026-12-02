package p420w4;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: w4.N */
/* loaded from: classes3.dex */
public final class C11781N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49938q;

    /* renamed from: r */
    public final /* synthetic */ boolean f49939r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f49940s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f49941t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f49942u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11781N(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49939r = z8;
        this.f49940s = interfaceC5122Z;
        this.f49941t = interfaceC5122Z2;
        this.f49942u = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11781N) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11781N(this.f49939r, this.f49940s, this.f49941t, this.f49942u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49938q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f49940s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC11802e0.f50029a;
            interfaceC5122Z.setValue(Boolean.TRUE);
            if (!((Boolean) this.f49941t.getValue()).booleanValue() && !((Boolean) this.f49942u.getValue()).booleanValue() && !this.f49939r) {
                this.f49938q = 1;
                if (AbstractC7635F.m13231l(4000L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        List list2 = AbstractC11802e0.f50029a;
        interfaceC5122Z.setValue(Boolean.FALSE);
        return c0900b;
    }
}
