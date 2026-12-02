package p273f5;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p167T4.C4538M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p247c4.C6505n;
import p293h7.InterfaceC7631D;

/* renamed from: f5.T */
/* loaded from: classes3.dex */
public final class C7228T extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29363q;

    /* renamed from: r */
    public final /* synthetic */ C4538M f29364r;

    /* renamed from: s */
    public final /* synthetic */ int f29365s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f29366t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f29367u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7228T(C4538M c4538m, int i8, C0396I c0396i, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29364r = c4538m;
        this.f29365s = i8;
        this.f29366t = c0396i;
        this.f29367u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7228T) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7228T(this.f29364r, this.f29365s, this.f29366t, this.f29367u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f29363q;
        C0900B c0900b = C0900B.f3255a;
        C4538M c4538m = this.f29364r;
        InterfaceC5122Z interfaceC5122Z = this.f29367u;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC7277l1.f29576a;
            interfaceC5122Z.setValue(null);
            if (c4538m != null && (i8 = this.f29365s) >= 0) {
                this.f29363q = 1;
                C6505n c6505n = C0396I.f1340x;
                if (this.f29366t.m964f(i8, 0, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        String str = c4538m.f17556a;
        List list2 = AbstractC7277l1.f29576a;
        interfaceC5122Z.setValue(str);
        return c0900b;
    }
}
