package p095L;

import p008B.C0208P;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9501Y;
import p322k7.InterfaceC9494Q;

/* renamed from: L.c */
/* loaded from: classes3.dex */
public final class C2750c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9760q;

    /* renamed from: r */
    public final /* synthetic */ C2754g f9761r;

    /* renamed from: s */
    public final /* synthetic */ C2770w f9762s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2750c(C2754g c2754g, C2770w c2770w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9761r = c2754g;
        this.f9762s = c2770w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2750c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2750c(this.f9761r, this.f9762s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9760q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2748a c2748a = C2748a.f9754o;
            this.f9760q = 1;
            InterfaceC2723j interfaceC2723j = this.f11112n;
            AbstractC5444k.m9025e(interfaceC2723j);
            if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(new C0208P(c2748a), this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                throw new C0907f();
            }
            AbstractC4759u.m7881Y(obj);
        }
        InterfaceC9494Q m4937i = this.f9761r.m4937i();
        if (m4937i == null) {
            return C0900B.f3255a;
        }
        C2749b c2749b = new C2749b(0, this.f9762s);
        this.f9760q = 2;
        C9501Y.m15730k((C9501Y) m4937i, c2749b, this);
        return enumC2975a;
    }
}
