package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.I3 */
/* loaded from: classes3.dex */
public final class C7878I3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32452q;

    /* renamed from: r */
    public /* synthetic */ Object f32453r;

    /* renamed from: s */
    public final /* synthetic */ boolean f32454s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f32455t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7878I3(boolean z8, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32454s = z8;
        this.f32455t = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7878I3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7878I3 c7878i3 = new C7878I3(this.f32454s, this.f32455t, interfaceC2717d);
        c7878i3.f32453r = obj;
        return c7878i3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32452q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f32453r;
            if (this.f32454s) {
                this.f32453r = interfaceC7631D;
                this.f32452q = 1;
                if (AbstractC7635F.m13231l(64L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        try {
            this.f32455t.m16366b();
            return c0900b;
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }
}
