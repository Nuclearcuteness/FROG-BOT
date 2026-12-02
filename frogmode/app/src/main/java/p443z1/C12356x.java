package p443z1;

import p041E6.C0900B;
import p070I0.C1656x1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;

/* renamed from: z1.x */
/* loaded from: classes.dex */
public final class C12356x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f52172q;

    /* renamed from: r */
    public final /* synthetic */ C12309L f52173r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12356x(C12309L c12309l, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52173r = c12309l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12356x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12356x(this.f52173r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r7 == r0) goto L19;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52172q;
        C0900B c0900b = C0900B.f3255a;
        C12309L c12309l = this.f52173r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f52172q = 1;
            Object m13329C = ((C7703r) c12309l.f52026u.f26250b).m13329C(this);
            if (m13329C != enumC2975a) {
                m13329C = c0900b;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
        }
        InterfaceC9517h m15751e = AbstractC9502Z.m15751e(c12309l.m19555g().f52094c, -1);
        C1656x1 c1656x1 = new C1656x1(6, c12309l);
        this.f52172q = 2;
        return m15751e.mo5838b(c1656x1, this) == enumC2975a ? enumC2975a : c0900b;
    }
}
