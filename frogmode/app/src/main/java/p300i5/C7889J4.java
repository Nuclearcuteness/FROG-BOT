package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3856Z2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5136g0;
import p342n0.C10257p;
import p432y.AbstractC12018j1;
import p433y0.InterfaceC12055b;

/* renamed from: i5.J4 */
/* loaded from: classes3.dex */
public final class C7889J4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32532q;

    /* renamed from: r */
    public /* synthetic */ Object f32533r;

    /* renamed from: s */
    public final /* synthetic */ boolean f32534s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC12055b f32535t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f32536u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f32537v;

    /* renamed from: w */
    public final /* synthetic */ C10257p f32538w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7889J4(boolean z8, InterfaceC12055b interfaceC12055b, C5130d0 c5130d0, C5136g0 c5136g0, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32534s = z8;
        this.f32535t = interfaceC12055b;
        this.f32536u = c5130d0;
        this.f32537v = c5136g0;
        this.f32538w = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7889J4) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5136g0 c5136g0 = this.f32537v;
        C7889J4 c7889j4 = new C7889J4(this.f32534s, this.f32535t, this.f32536u, c5136g0, this.f32538w, interfaceC2717d);
        c7889j4.f32533r = obj;
        return c7889j4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32532q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f32533r;
            C3856Z2 c3856z2 = new C3856Z2(c0283n, this.f32534s, this.f32535t, this.f32536u, this.f32537v, this.f32538w);
            this.f32532q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c3856z2, this, 7) == enumC2975a) {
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
