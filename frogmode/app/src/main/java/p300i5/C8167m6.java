package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5284M0;
import p432y.AbstractC12018j1;

/* renamed from: i5.m6 */
/* loaded from: classes3.dex */
public final class C8167m6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34829q;

    /* renamed from: r */
    public /* synthetic */ Object f34830r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f34831s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f34832t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f34833u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f34834v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f34835w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8167m6(InterfaceC2717d interfaceC2717d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d0) {
        super(2, interfaceC2717d);
        this.f34831s = interfaceC5122Z;
        this.f34832t = interfaceC5122Z2;
        this.f34833u = c5130d0;
        this.f34834v = interfaceC5122Z3;
        this.f34835w = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8167m6) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8167m6 c8167m6 = new C8167m6(interfaceC2717d, this.f34831s, this.f34832t, this.f34834v, this.f34835w, this.f34833u);
        c8167m6.f34830r = obj;
        return c8167m6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34829q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f34830r;
            C5284M0 c5284m0 = new C5284M0(c0283n, this.f34831s, this.f34832t, this.f34833u, this.f34834v, this.f34835w);
            this.f34829q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c5284m0, this, 7) == enumC2975a) {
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
