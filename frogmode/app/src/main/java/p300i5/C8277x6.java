package p300i5;

import com.anilili.data.model.Category;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.C7716x0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p322k7.C9528m0;
import p366p7.C10647a;
import p366p7.C10649c;

/* renamed from: i5.x6 */
/* loaded from: classes3.dex */
public final class C8277x6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35674q;

    /* renamed from: r */
    public /* synthetic */ Object f35675r;

    /* renamed from: s */
    public final /* synthetic */ C9528m0 f35676s;

    /* renamed from: t */
    public final /* synthetic */ Category f35677t;

    /* renamed from: u */
    public final /* synthetic */ Double f35678u;

    /* renamed from: v */
    public final /* synthetic */ boolean f35679v;

    /* renamed from: w */
    public final /* synthetic */ C7643J f35680w;

    /* renamed from: x */
    public final /* synthetic */ C7643J f35681x;

    /* renamed from: y */
    public final /* synthetic */ long f35682y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8277x6(C9528m0 c9528m0, Category category, Double d8, boolean z8, C7643J c7643j, C7643J c7643j2, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35676s = c9528m0;
        this.f35677t = category;
        this.f35678u = d8;
        this.f35679v = z8;
        this.f35680w = c7643j;
        this.f35681x = c7643j2;
        this.f35682y = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8277x6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8277x6 c8277x6 = new C8277x6(this.f35676s, this.f35677t, this.f35678u, this.f35679v, this.f35680w, this.f35681x, this.f35682y, interfaceC2717d);
        c8277x6.f35675r = obj;
        return c8277x6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [h7.I] */
    /* JADX WARN: Type inference failed for: r2v5, types: [h7.J, h7.x0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m17138b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r22 = this.f35674q;
        try {
            if (r22 == 0) {
                AbstractC4759u.m7881Y(obj);
                r22 = AbstractC7635F.m13224e((InterfaceC7631D) this.f35675r, null, null, new C8267w6(this.f35676s, this.f35677t, this.f35678u, this.f35679v, null), 3);
                C7643J c7643j = this.f35680w;
                C7643J c7643j2 = this.f35681x;
                C9528m0 c9528m0 = this.f35676s;
                Category category = this.f35677t;
                Double d8 = this.f35678u;
                boolean z8 = this.f35679v;
                long j8 = this.f35682y;
                InterfaceC2723j interfaceC2723j = this.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j);
                C10649c c10649c = new C10649c(interfaceC2723j);
                c10649c.m17141f(c7643j.m13337S(), new C8227s6(c9528m0, c7643j2, category, d8, z8, null));
                c10649c.m17141f(r22.m13337S(), new C8237t6(c9528m0, j8, c7643j, null));
                c10649c.m17141f(c7643j2.m13337S(), new C8247u6(c7643j, category, d8, z8, j8, null));
                this.f35675r = r22;
                this.f35674q = 1;
                m17138b = C10649c.f45384r.get(c10649c) instanceof C10647a ? c10649c.m17138b(this) : c10649c.m17139d(this);
                if (m17138b == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (r22 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r22 = (InterfaceC7641I) this.f35675r;
                AbstractC4759u.m7881Y(obj);
                m17138b = obj;
            }
            return (C8183o2) m17138b;
        } finally {
            ((C7716x0) r22).mo13203c(null);
        }
    }
}
