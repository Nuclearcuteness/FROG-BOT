package p432y;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.concurrent.CancellationException;
import p004A3.C0140n;
import p009B0.C0283N;
import p041E6.C0900B;
import p078J.C1811I0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5456w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;
import p329l5.C9631E6;

/* renamed from: y.K */
/* loaded from: classes3.dex */
public final class C11958K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50517q;

    /* renamed from: r */
    public /* synthetic */ Object f50518r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC11975T f50519s;

    /* renamed from: t */
    public final /* synthetic */ C0283N f50520t;

    /* renamed from: u */
    public final /* synthetic */ C1811I0 f50521u;

    /* renamed from: v */
    public final /* synthetic */ C9631E6 f50522v;

    /* renamed from: w */
    public final /* synthetic */ C11960L f50523w;

    /* renamed from: x */
    public final /* synthetic */ C11960L f50524x;

    /* renamed from: y */
    public final /* synthetic */ C0140n f50525y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11958K(AbstractC11975T abstractC11975T, C0283N c0283n, C1811I0 c1811i0, C9631E6 c9631e6, C11960L c11960l, C11960L c11960l2, C0140n c0140n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50519s = abstractC11975T;
        this.f50520t = c0283n;
        this.f50521u = c1811i0;
        this.f50522v = c9631e6;
        this.f50523w = c11960l;
        this.f50524x = c11960l2;
        this.f50525y = c0140n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11958K) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11960L c11960l = this.f50524x;
        C0140n c0140n = this.f50525y;
        C11958K c11958k = new C11958K(this.f50519s, this.f50520t, this.f50521u, this.f50522v, this.f50523w, c11960l, c0140n, interfaceC2717d);
        c11958k.f50518r = obj;
        return c11958k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [h7.D] */
    /* JADX WARN: Type inference failed for: r1v3, types: [h7.D, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [h7.D] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r12 = this.f50517q;
        C0900B c0900b = C0900B.f3255a;
        AbstractC11975T abstractC11975T = this.f50519s;
        try {
            if (r12 == 0) {
                AbstractC4759u.m7881Y(obj);
                r12 = (InterfaceC7631D) this.f50518r;
                EnumC11999d0 enumC11999d0 = abstractC11975T.f50592B;
                C0283N c0283n = this.f50520t;
                C1811I0 c1811i0 = this.f50521u;
                C9631E6 c9631e6 = this.f50522v;
                C11960L c11960l = this.f50523w;
                C11960L c11960l2 = this.f50524x;
                C0140n c0140n = this.f50525y;
                this.f50518r = r12;
                this.f50517q = 1;
                float f8 = AbstractC11956J.f50512a;
                Object m11788m = AbstractC6581D.m11788m(c0283n, new C11942C(c11960l2, new C5456w(), enumC11999d0, c1811i0, c0140n, c11960l, c9631e6, null), this);
                if (m11788m != enumC2975a) {
                    m11788m = c0900b;
                }
                if (m11788m == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (r12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r12 = (InterfaceC7631D) this.f50518r;
                AbstractC4759u.m7881Y(obj);
            }
        } catch (CancellationException e3) {
            C8947e c8947e = abstractC11975T.f50596F;
            if (c8947e != null) {
                c8947e.mo14943s(C12036r.f50792a);
            }
            if (!AbstractC7635F.m13242w(r12)) {
                throw e3;
            }
        }
        return c0900b;
    }
}
