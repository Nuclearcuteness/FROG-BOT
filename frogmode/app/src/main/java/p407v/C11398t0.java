package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: v.t0 */
/* loaded from: classes.dex */
public final class C11398t0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public float f48368q;

    /* renamed from: r */
    public int f48369r;

    /* renamed from: s */
    public /* synthetic */ Object f48370s;

    /* renamed from: t */
    public final /* synthetic */ C11400u0 f48371t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11398t0(C11400u0 c11400u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48371t = c11400u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11398t0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11398t0 c11398t0 = new C11398t0(this.f48371t, interfaceC2717d);
        c11398t0.f48370s = obj;
        return c11398t0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        float m18583n;
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48369r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f48370s;
            m18583n = AbstractC11365d.m18583n(interfaceC7631D2.mo3532l());
            interfaceC7631D = interfaceC7631D2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m18583n = this.f48368q;
            interfaceC7631D = (InterfaceC7631D) this.f48370s;
            AbstractC4759u.m7881Y(obj);
        }
        while (AbstractC7635F.m13242w(interfaceC7631D)) {
            C11396s0 c11396s0 = new C11396s0(this.f48371t, m18583n);
            this.f48370s = interfaceC7631D;
            this.f48368q = m18583n;
            this.f48369r = 1;
            InterfaceC2723j interfaceC2723j = this.f11112n;
            AbstractC5444k.m9025e(interfaceC2723j);
            if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c11396s0, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return C0900B.f3255a;
    }
}
