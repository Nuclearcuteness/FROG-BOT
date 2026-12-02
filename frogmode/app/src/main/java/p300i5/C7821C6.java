package p300i5;

import com.anilili.data.model.EpisodesResult;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: i5.C6 */
/* loaded from: classes3.dex */
public final class C7821C6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f32053q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7821C6) mo4m((InterfaceC2717d) obj2, new C0914m(((C0914m) obj).f3271m))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7821C6 c7821c6 = new C7821C6(2, interfaceC2717d);
        c7821c6.f32053q = obj;
        return c7821c6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        return new C8183o2(new C0914m(((C0914m) this.f32053q).f3271m), (EpisodesResult) null, 6);
    }
}
