package p300i5;

import com.anilili.data.model.Category;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;

/* renamed from: i5.w6 */
/* loaded from: classes3.dex */
public final class C8267w6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35589q;

    /* renamed from: r */
    public final /* synthetic */ C9528m0 f35590r;

    /* renamed from: s */
    public final /* synthetic */ Category f35591s;

    /* renamed from: t */
    public final /* synthetic */ Double f35592t;

    /* renamed from: u */
    public final /* synthetic */ boolean f35593u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8267w6(C9528m0 c9528m0, Category category, Double d8, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35590r = c9528m0;
        this.f35591s = category;
        this.f35592t = d8;
        this.f35593u = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8267w6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8267w6(this.f35590r, this.f35591s, this.f35592t, this.f35593u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35589q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C8257v6 c8257v6 = new C8257v6(this.f35591s, this.f35592t, this.f35593u);
        this.f35589q = 1;
        Object m15757k = AbstractC9502Z.m15757k(this.f35590r, c8257v6, this);
        return m15757k == enumC2975a ? enumC2975a : m15757k;
    }
}
