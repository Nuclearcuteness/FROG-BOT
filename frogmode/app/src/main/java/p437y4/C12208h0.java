package p437y4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: y4.h0 */
/* loaded from: classes3.dex */
public final class C12208h0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C12221l1 f51536q;

    /* renamed from: r */
    public final /* synthetic */ Media f51537r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12208h0(InterfaceC2717d interfaceC2717d, Media media, C12221l1 c12221l1) {
        super(2, interfaceC2717d);
        this.f51536q = c12221l1;
        this.f51537r = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12208h0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12208h0(interfaceC2717d, this.f51537r, this.f51536q);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        return this.f51536q.f51594g.m4377e(this.f51537r.getId());
    }
}
