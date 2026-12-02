package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p415w.C11683n0;
import p415w.C11685o0;
import p415w.EnumC11677k0;

/* renamed from: y.o */
/* loaded from: classes.dex */
public final class C12030o extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50777q;

    /* renamed from: r */
    public final /* synthetic */ C12034q f50778r;

    /* renamed from: s */
    public final /* synthetic */ EnumC11677k0 f50779s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5044e f50780t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12030o(C12034q c12034q, EnumC11677k0 enumC11677k0, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50778r = c12034q;
        this.f50779s = enumC11677k0;
        this.f50780t = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12030o) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12030o(this.f50778r, this.f50779s, this.f50780t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50777q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12034q c12034q = this.f50778r;
            C11685o0 c11685o0 = c12034q.f50784c;
            C12032p c12032p = c12034q.f50783b;
            C12028n c12028n = new C12028n(c12034q, this.f50780t, null);
            this.f50777q = 1;
            c11685o0.getClass();
            if (AbstractC7635F.m13230k(new C11683n0(this.f50779s, c11685o0, c12028n, c12032p, null), this) == enumC2975a) {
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
