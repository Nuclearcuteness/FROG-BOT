package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: v.X */
/* loaded from: classes3.dex */
public final class C11356X extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f48167q;

    /* renamed from: r */
    public /* synthetic */ Object f48168r;

    /* renamed from: s */
    public final /* synthetic */ Object f48169s;

    /* renamed from: t */
    public final /* synthetic */ Object f48170t;

    /* renamed from: u */
    public final /* synthetic */ C11362b0 f48171u;

    /* renamed from: v */
    public final /* synthetic */ C11400u0 f48172v;

    /* renamed from: w */
    public final /* synthetic */ float f48173w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11356X(Object obj, Object obj2, C11362b0 c11362b0, C11400u0 c11400u0, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48169s = obj;
        this.f48170t = obj2;
        this.f48171u = c11362b0;
        this.f48172v = c11400u0;
        this.f48173w = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11356X) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11356X c11356x = new C11356X(this.f48169s, this.f48170t, this.f48171u, this.f48172v, this.f48173w, interfaceC2717d);
        c11356x.f48168r = obj;
        return c11356x;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48167q;
        C0900B c0900b = C0900B.f3255a;
        C11362b0 c11362b0 = this.f48171u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f48168r;
            Object obj2 = this.f48169s;
            Object obj3 = this.f48170t;
            if (AbstractC5444k.m9023c(obj2, obj3)) {
                c11362b0.f48214n = null;
                if (AbstractC5444k.m9023c(c11362b0.f48203c.getValue(), obj2)) {
                    return c0900b;
                }
            } else {
                C11362b0.m18554i(c11362b0);
            }
            boolean m9023c = AbstractC5444k.m9023c(obj2, obj3);
            float f8 = this.f48173w;
            if (!m9023c) {
                C11400u0 c11400u0 = this.f48172v;
                c11400u0.m18641q(obj2);
                c11400u0.m18639o(0L);
                c11362b0.f48202b.setValue(obj2);
                c11400u0.m18634j(f8);
            }
            c11362b0.m18563r(f8);
            if (c11362b0.f48213m.f46111b != 0) {
                AbstractC7635F.m13243x(interfaceC7631D, null, null, new C11355W(c11362b0, null), 3);
            } else {
                c11362b0.f48212l = Long.MIN_VALUE;
            }
            this.f48167q = 1;
            if (C11362b0.m18558m(c11362b0, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        c11362b0.m18562q();
        return c0900b;
    }
}
