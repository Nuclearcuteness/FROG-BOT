package p091K4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: K4.D2 */
/* loaded from: classes3.dex */
public final class C2038D2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7381q;

    /* renamed from: r */
    public /* synthetic */ int f7382r;

    /* renamed from: s */
    public final /* synthetic */ Media f7383s;

    /* renamed from: t */
    public final /* synthetic */ C2382c4 f7384t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2038D2(Media media, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7383s = media;
        this.f7384t = c2382c4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2038D2) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2038D2 c2038d2 = new C2038D2(this.f7383s, this.f7384t, interfaceC2717d);
        c2038d2.f7382r = ((Number) obj).intValue();
        return c2038d2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7381q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        int i9 = this.f7382r;
        this.f7381q = 1;
        Object m4230s = C2066F2.m4230s(i9, this.f7384t, this, this.f7383s, "sub");
        return m4230s == enumC2975a ? enumC2975a : m4230s;
    }
}
