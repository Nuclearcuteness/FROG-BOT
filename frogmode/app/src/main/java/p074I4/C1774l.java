package p074I4;

import java.util.ArrayList;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: I4.l */
/* loaded from: classes3.dex */
public final class C1774l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C1764b f6331q;

    /* renamed from: r */
    public final /* synthetic */ ArrayList f6332r;

    /* renamed from: s */
    public final /* synthetic */ int f6333s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1774l(C1764b c1764b, ArrayList arrayList, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6331q = c1764b;
        this.f6332r = arrayList;
        this.f6333s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1774l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1774l(this.f6331q, this.f6332r, this.f6333s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = C1779q.f6350a;
        return C1779q.m3857b(this.f6331q, this.f6332r, C1777o.m3847b(), ((Boolean) ((C9528m0) C2880c2.f10135L.f40064m).getValue()).booleanValue(), this.f6333s);
    }
}
