package p074I4;

import java.util.Set;
import p041E6.C0900B;
import p059G6.C1332j;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: I4.g */
/* loaded from: classes3.dex */
public final class C1769g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C1764b f6314q;

    /* renamed from: r */
    public final /* synthetic */ int f6315r;

    /* renamed from: s */
    public final /* synthetic */ int f6316s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1769g(C1764b c1764b, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6314q = c1764b;
        this.f6315r = i8;
        this.f6316s = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1769g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1769g(this.f6314q, this.f6315r, this.f6316s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = C1779q.f6350a;
        C1332j m3847b = C1777o.m3847b();
        boolean booleanValue = ((Boolean) ((C9528m0) C2880c2.f10135L.f40064m).getValue()).booleanValue();
        C1764b c1764b = this.f6314q;
        AbstractC5444k.m9028h(m3847b, "exclude");
        return C1779q.m3857b(c1764b, AbstractC4759u.m7871M(new C1780r(1.0d, this.f6315r)), m3847b, booleanValue, this.f6316s);
    }
}
