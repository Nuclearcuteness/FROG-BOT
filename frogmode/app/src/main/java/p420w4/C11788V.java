package p420w4;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: w4.V */
/* loaded from: classes.dex */
public final class C11788V extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49955q;

    /* renamed from: r */
    public final /* synthetic */ C3679c f49956r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f49957s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11788V(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49956r = c3679c;
        this.f49957s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11788V) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11788V(this.f49956r, this.f49957s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49955q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            long j8 = this.f49956r.m6847i() ? 6000L : 2500L;
            this.f49955q = 1;
            if (AbstractC7635F.m13231l(j8, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        List list = AbstractC11802e0.f50029a;
        this.f49957s.setValue(Boolean.TRUE);
        return C0900B.f3255a;
    }
}
