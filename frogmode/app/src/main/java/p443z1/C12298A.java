package p443z1;

import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: z1.A */
/* loaded from: classes3.dex */
public final class C12298A extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Throwable f51966q;

    /* renamed from: r */
    public int f51967r;

    /* renamed from: s */
    public /* synthetic */ boolean f51968s;

    /* renamed from: t */
    public final /* synthetic */ C12309L f51969t;

    /* renamed from: u */
    public final /* synthetic */ int f51970u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12298A(C12309L c12309l, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51969t = c12309l;
        this.f51970u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C12298A) mo4m((InterfaceC2717d) obj2, bool)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12298A c12298a = new C12298A(this.f51969t, this.f51970u, interfaceC2717d);
        c12298a.f51968s = ((Boolean) obj).booleanValue();
        return c12298a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Throwable th;
        int i8;
        boolean z8;
        AbstractC12334f0 abstractC12334f0;
        boolean z9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        boolean z10 = this.f51967r;
        C12309L c12309l = this.f51969t;
        try {
        } catch (Throwable th2) {
            if (z10 != 0) {
                C12332e0 m19555g = c12309l.m19555g();
                this.f51966q = th2;
                this.f51968s = z10;
                this.f51967r = 2;
                Integer m19567a = m19555g.m19567a();
                if (m19567a != enumC2975a) {
                    z8 = z10;
                    th = th2;
                    obj = m19567a;
                }
            } else {
                boolean z11 = z10;
                th = th2;
                i8 = this.f51970u;
                z8 = z11;
            }
        }
        if (z10 == 0) {
            AbstractC4759u.m7881Y(obj);
            boolean z12 = this.f51968s;
            this.f51968s = z12;
            this.f51967r = 1;
            obj = C12309L.m19554f(c12309l, z12, this);
            z10 = z12;
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (z10 != 1) {
                if (z10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z8 = this.f51968s;
                th = this.f51966q;
                AbstractC4759u.m7881Y(obj);
                i8 = ((Number) obj).intValue();
                C12321Y c12321y = new C12321Y(i8, th);
                z9 = z8;
                abstractC12334f0 = c12321y;
                return new C0911j(abstractC12334f0, Boolean.valueOf(z9));
            }
            boolean z13 = this.f51968s;
            AbstractC4759u.m7881Y(obj);
            z10 = z13;
        }
        abstractC12334f0 = (AbstractC12334f0) obj;
        z9 = z10;
        return new C0911j(abstractC12334f0, Boolean.valueOf(z9));
    }
}
