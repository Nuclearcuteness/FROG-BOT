package p264e5;

import com.anilili.data.model.DiscoverFilters;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p442z0.AbstractC12295c;

/* renamed from: e5.h0 */
/* loaded from: classes3.dex */
public final class C6995h0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f28176q;

    /* renamed from: r */
    public final /* synthetic */ C6961I0 f28177r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6995h0(InterfaceC2717d interfaceC2717d, C6961I0 c6961i0, String str) {
        super(2, interfaceC2717d);
        this.f28176q = str;
        this.f28177r = c6961i0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6995h0 c6995h0 = (C6995h0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c6995h0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6995h0(interfaceC2717d, this.f28177r, this.f28176q);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String str = this.f28176q;
        if (str != null) {
            C6961I0 c6961i0 = this.f28177r;
            c6961i0.getClass();
            String obj2 = AbstractC7049p.m12333E1(str).toString();
            if (obj2.length() != 0 && !AbstractC5444k.m9023c(c6961i0.m12260k().getGenres(), AbstractC12295c.m19518M(obj2))) {
                c6961i0.m12254I(DiscoverFilters.copy$default(c6961i0.m12260k(), null, AbstractC12295c.m19518M(obj2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097149, null), 0L);
            }
        }
        return C0900B.f3255a;
    }
}
