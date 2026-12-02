package p100L4;

import java.util.TreeSet;
import p019C1.C0433c;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.U0 */
/* loaded from: classes3.dex */
public final class C2852U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10013q;

    /* renamed from: r */
    public final /* synthetic */ TreeSet f10014r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2852U0(TreeSet treeSet, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10014r = treeSet;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2852U0 c2852u0 = (C2852U0) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2852u0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2852U0 c2852u0 = new C2852U0(this.f10014r, interfaceC2717d);
        c2852u0.f10013q = obj;
        return c2852u0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ((C0433c) this.f10013q).m1035e(C2880c2.f10199X3, AbstractC1147p.m2306R0(this.f10014r, ",", null, null, 0, null, null, 62));
        return C0900B.f3255a;
    }
}
