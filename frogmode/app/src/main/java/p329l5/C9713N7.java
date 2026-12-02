package p329l5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: l5.N7 */
/* loaded from: classes3.dex */
public final class C9713N7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ int f41039q;

    /* renamed from: r */
    public final /* synthetic */ List f41040r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9713N7(List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41040r = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9713N7) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9713N7 c9713n7 = new C9713N7(this.f41040r, interfaceC2717d);
        c9713n7.f41039q = ((Number) obj).intValue();
        return c9713n7;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        int i8 = this.f41039q;
        int size = this.f41040r.size() - 7;
        if (size < 0) {
            size = 0;
        }
        return Boolean.valueOf(i8 >= size);
    }
}
