package p264e5;

import com.anilili.data.model.StudioNode;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;

/* renamed from: e5.j0 */
/* loaded from: classes3.dex */
public final class C6999j0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Integer f28184q;

    /* renamed from: r */
    public final /* synthetic */ String f28185r;

    /* renamed from: s */
    public final /* synthetic */ C6961I0 f28186s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6999j0(Integer num, String str, C6961I0 c6961i0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28184q = num;
        this.f28185r = str;
        this.f28186s = c6961i0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6999j0 c6999j0 = (C6999j0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c6999j0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6999j0(this.f28184q, this.f28185r, this.f28186s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0900B c0900b = C0900B.f3255a;
        Integer num = this.f28184q;
        if (num != null) {
            int intValue = num.intValue();
            String str = this.f28185r;
            if (str != null) {
                C6961I0 c6961i0 = this.f28186s;
                String obj2 = AbstractC7049p.m12333E1(str).toString();
                if (intValue > 0 && obj2.length() != 0) {
                    Integer studioId = c6961i0.m12260k().getStudioId();
                    if (studioId != null && studioId.intValue() == intValue && AbstractC5444k.m9023c(c6961i0.m12260k().getStudioName(), obj2)) {
                        c6961i0.m12249D(obj2);
                        return c0900b;
                    }
                    c6961i0.m12269t(new StudioNode(intValue, obj2, true));
                }
            }
        }
        return c0900b;
    }
}
