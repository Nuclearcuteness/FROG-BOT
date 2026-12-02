package p264e5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5113U0;
import p293h7.InterfaceC7631D;

/* renamed from: e5.U */
/* loaded from: classes3.dex */
public final class C6974U extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ List f27994q;

    /* renamed from: r */
    public final /* synthetic */ int f27995r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f27996s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5113U0 f27997t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6974U(List list, int i8, InterfaceC5040a interfaceC5040a, InterfaceC5113U0 interfaceC5113U0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27994q = list;
        this.f27995r = i8;
        this.f27996s = interfaceC5040a;
        this.f27997t = interfaceC5113U0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6974U c6974u = (C6974U) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c6974u.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6974U(this.f27994q, this.f27995r, this.f27996s, this.f27997t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (((Number) this.f27997t.getValue()).intValue() >= this.f27994q.size() - (this.f27995r * 2)) {
            this.f27996s.mo15a();
        }
        return C0900B.f3255a;
    }
}
