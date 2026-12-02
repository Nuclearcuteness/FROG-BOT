package p019C1;

import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: C1.i */
/* loaded from: classes.dex */
public final class C0439i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f1543q;

    /* renamed from: r */
    public /* synthetic */ Object f1544r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC3103i f1545s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0439i(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1545s = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0439i) mo4m((InterfaceC2717d) obj2, (C0433c) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0439i c0439i = new C0439i(this.f1545s, interfaceC2717d);
        c0439i.f1544r = obj;
        return c0439i;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f1543q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0433c c0433c = (C0433c) this.f1544r;
            AbstractC4759u.m7881Y(obj);
            return c0433c;
        }
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c2 = new C0433c(AbstractC1125G.m2235n0(((C0433c) this.f1544r).m1031a()), false);
        this.f1544r = c0433c2;
        this.f1543q = 1;
        return this.f1545s.mo3i(c0433c2, this) == enumC2975a ? enumC2975a : c0433c2;
    }
}
