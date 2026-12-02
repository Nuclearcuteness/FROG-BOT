package p437y4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.SourceVariant;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: y4.A0 */
/* loaded from: classes3.dex */
public final class C12116A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51125q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51126r;

    /* renamed from: s */
    public final /* synthetic */ EpisodeItem f51127s;

    /* renamed from: t */
    public final /* synthetic */ String f51128t;

    /* renamed from: u */
    public final /* synthetic */ SourceVariant f51129u;

    /* renamed from: v */
    public final /* synthetic */ int f51130v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12116A0(C12221l1 c12221l1, EpisodeItem episodeItem, String str, SourceVariant sourceVariant, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51126r = c12221l1;
        this.f51127s = episodeItem;
        this.f51128t = str;
        this.f51129u = sourceVariant;
        this.f51130v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12116A0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12116A0(this.f51126r, this.f51127s, this.f51128t, this.f51129u, this.f51130v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51125q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        String pipeId = this.f51127s.getPipeId();
        this.f51125q = 1;
        Object m19422a0 = this.f51126r.m19422a0(pipeId, this.f51128t, this.f51129u, this.f51130v, false, this);
        return m19422a0 == enumC2975a ? enumC2975a : m19422a0;
    }
}
