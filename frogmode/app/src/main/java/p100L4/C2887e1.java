package p100L4;

import java.util.Map;
import p012B3.C0331a;
import p019C1.C0433c;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p091K4.C2171M9;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.C3998j;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p259d7.AbstractC6904o;

/* renamed from: L4.e1 */
/* loaded from: classes3.dex */
public final class C2887e1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10375q;

    /* renamed from: r */
    public final /* synthetic */ Map f10376r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2887e1(Map map, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10376r = map;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2887e1 c2887e1 = (C2887e1) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2887e1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2887e1 c2887e1 = new C2887e1(this.f10376r, interfaceC2717d);
        c2887e1.f10375q = obj;
        return c2887e1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ((C0433c) this.f10375q).m1035e(C2880c2.f10256h3, AbstractC6904o.m12208u0(new C3998j(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(this.f10376r.entrySet()), new C2171M9(24)), new C0331a(9), 1), ",", new C2171M9(25), 30));
        return C0900B.f3255a;
    }
}
