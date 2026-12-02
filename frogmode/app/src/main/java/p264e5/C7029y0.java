package p264e5;

import com.anilili.data.model.DiscoverOptions;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12182Y;
import p437y4.C12221l1;

/* renamed from: e5.y0 */
/* loaded from: classes3.dex */
public final class C7029y0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f28341q;

    /* renamed from: r */
    public /* synthetic */ Object f28342r;

    /* renamed from: s */
    public final /* synthetic */ C6961I0 f28343s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7029y0(C6961I0 c6961i0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28343s = c6961i0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7029y0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7029y0 c7029y0 = new C7029y0(this.f28343s, interfaceC2717d);
        c7029y0.f28342r = obj;
        return c7029y0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m857f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f28341q;
        C6961I0 c6961i0 = this.f28343s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = c6961i0.f27923c;
                this.f28341q = 1;
                c12221l1.getClass();
                boolean m19401s = C12221l1.m19401s();
                m857f = c12221l1.f51596i.m857f("discover-options:".concat(m19401s ? "sfw" : "all"), DiscoverOptions.Companion.serializer(), 604800000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, new C12182Y(c12221l1, m19401s, null), this);
                if (m857f == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m857f = obj;
            }
            m7903z = (DiscoverOptions) m857f;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            DiscoverOptions discoverOptions = (DiscoverOptions) m7903z;
            c6961i0.f27944x.m15772i(DiscoverOptions.copy$default(discoverOptions, AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(C6961I0.f27900P, discoverOptions.getGenres())), null, 2, null));
        }
        return C0900B.f3255a;
    }
}
