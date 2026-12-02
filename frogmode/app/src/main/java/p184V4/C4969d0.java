package p184V4;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: V4.d0 */
/* loaded from: classes.dex */
public final class C4969d0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C4974f f19991q;

    /* renamed from: r */
    public final /* synthetic */ List f19992r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4969d0(C4974f c4974f, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19991q = c4974f;
        this.f19992r = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C4969d0 c4969d0 = (C4969d0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c4969d0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4969d0(this.f19991q, this.f19992r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0.f11008a.m5415e("HomeContent rendered spotlight=" + this.f19991q.f20030a.size() + " history=" + this.f19992r.size());
        return C0900B.f3255a;
    }
}
