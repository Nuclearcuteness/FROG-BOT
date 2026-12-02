package p004A3;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p407v.C11362b0;
import p445z3.C12391m;

/* renamed from: A3.G */
/* loaded from: classes3.dex */
public final class C0115G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f441q;

    /* renamed from: r */
    public final /* synthetic */ C11362b0 f442r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f443s;

    /* renamed from: t */
    public final /* synthetic */ C5128c0 f444t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0115G(C11362b0 c11362b0, InterfaceC5122Z interfaceC5122Z, C5128c0 c5128c0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f442r = c11362b0;
        this.f443s = interfaceC5122Z;
        this.f444t = c5128c0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0115G) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0115G(this.f442r, this.f443s, this.f444t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f441q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12391m c12391m = (C12391m) ((List) this.f443s.getValue()).get(((List) r4.getValue()).size() - 2);
            float m8386f = this.f444t.m8386f();
            this.f441q = 1;
            if (this.f442r.m18561p(m8386f, c12391m, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
