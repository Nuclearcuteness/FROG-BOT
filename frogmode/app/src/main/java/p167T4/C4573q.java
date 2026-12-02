package p167T4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p241b7.AbstractC6437i;
import p247c4.C6505n;
import p293h7.InterfaceC7631D;
import p407v.C11368e0;
import p415w.C11633D0;

/* renamed from: T4.q */
/* loaded from: classes3.dex */
public final class C4573q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17746q;

    /* renamed from: r */
    public final /* synthetic */ C11633D0 f17747r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4573q(C11633D0 c11633d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17747r = c11633d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4573q) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4573q(this.f17747r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17746q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f17746q = 1;
            C6505n c6505n = C11633D0.f49300i;
            C11368e0 c11368e0 = new C11368e0(7, null);
            Object m11047w = AbstractC6437i.m11047w(this.f17747r, 0 - r1.f49301a.m8389f(), c11368e0, this);
            if (m11047w != enumC2975a) {
                m11047w = c0900b;
            }
            if (m11047w == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return c0900b;
    }
}
