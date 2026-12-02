package p320k5;

import java.util.Map;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.p5 */
/* loaded from: classes3.dex */
public final class C9380p5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39583q;

    /* renamed from: r */
    public final /* synthetic */ EnumC9062H4 f39584r;

    /* renamed from: s */
    public final /* synthetic */ String f39585s;

    /* renamed from: t */
    public final /* synthetic */ int f39586t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9380p5(EnumC9062H4 enumC9062H4, String str, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39584r = enumC9062H4;
        this.f39585s = str;
        this.f39586t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9380p5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9380p5(this.f39584r, this.f39585s, this.f39586t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39583q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9443w5 c9443w5 = C9443w5.f39873a;
        String str = "discover/" + this.f39585s;
        Map m2226e0 = AbstractC1125G.m2226e0(new C0911j("with_genres", String.valueOf(this.f39586t)), new C0911j("sort_by", "popularity.desc"), new C0911j("include_adult", "false"));
        this.f39583q = 1;
        Object m15686y = c9443w5.m15686y(this.f39584r, str, m2226e0, this);
        return m15686y == enumC2975a ? enumC2975a : m15686y;
    }
}
