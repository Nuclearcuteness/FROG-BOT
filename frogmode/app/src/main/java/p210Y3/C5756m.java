package p210Y3;

import p000A.C0003d;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5144k0;
import p247c4.C6510s;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9517h;

/* renamed from: Y3.m */
/* loaded from: classes.dex */
public final class C5756m extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22779q;

    /* renamed from: r */
    public final /* synthetic */ C5144k0 f22780r;

    /* renamed from: s */
    public final /* synthetic */ C6510s f22781s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5752i f22782t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5756m(C5144k0 c5144k0, C6510s c6510s, InterfaceC5752i interfaceC5752i, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22780r = c5144k0;
        this.f22781s = c6510s;
        this.f22782t = interfaceC5752i;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5756m) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5756m(this.f22780r, this.f22781s, this.f22782t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22779q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C6510s c6510s = this.f22781s;
            InterfaceC9517h m8419w = this.f22780r.m8419w(c6510s);
            C0003d c0003d = new C0003d(this.f22782t, 2, c6510s);
            this.f22779q = 1;
            if (m8419w.mo5838b(c0003d, this) == enumC2975a) {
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
