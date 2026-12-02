package p300i5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3529t;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: i5.g8 */
/* loaded from: classes3.dex */
public final class C8109g8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34366q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC3103i f34367r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f34368s;

    /* renamed from: t */
    public final /* synthetic */ double f34369t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C8109g8(InterfaceC5042c interfaceC5042c, C7893J8 c7893j8, double d8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34367r = (AbstractC3103i) interfaceC5042c;
        this.f34368s = c7893j8;
        this.f34369t = d8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8109g8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8109g8(this.f34367r, this.f34368s, this.f34369t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (p300i5.C7893J8.m13502s(r7, r5, r13) == r3) goto L22;
     */
    /* JADX WARN: Type inference failed for: r14v5, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34366q;
        double d8 = this.f34369t;
        C7893J8 c7893j8 = this.f34368s;
        try {
        } catch (Exception e3) {
            if (e3 instanceof CancellationException) {
                throw e3;
            }
            c7893j8.f32591e.m15772i(null);
            C3529t c3529t = new C3529t(AbstractC3656a.m6793R(e3, EnumC3170a.f11370G, new Object[0], AbstractC1125G.m2226e0(new C0911j("anilistId", new Integer(c7893j8.f32595g)), new C0911j("episode", C7893J8.m13486N(d8)), new C0911j("stage", "resolve"))));
            C9528m0 c9528m0 = c7893j8.f32587c;
            c9528m0.getClass();
            c9528m0.m15773k(null, c3529t);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ?? r14 = this.f34367r;
            if (r14 != 0) {
                this.f34366q = 1;
                if (r14.mo350c(this) == enumC2975a) {
                    return enumC2975a;
                }
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f34366q = 2;
    }
}
