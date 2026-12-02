package p091K4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: K4.B2 */
/* loaded from: classes3.dex */
public final class C2010B2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7257q;

    /* renamed from: r */
    public /* synthetic */ int f7258r;

    /* renamed from: s */
    public final /* synthetic */ Media f7259s;

    /* renamed from: t */
    public final /* synthetic */ C2382c4 f7260t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2010B2(Media media, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7259s = media;
        this.f7260t = c2382c4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2010B2) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2010B2 c2010b2 = new C2010B2(this.f7259s, this.f7260t, interfaceC2717d);
        c2010b2.f7258r = ((Number) obj).intValue();
        return c2010b2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7257q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        int i9 = this.f7258r;
        this.f7257q = 1;
        Object m4230s = C2066F2.m4230s(i9, this.f7260t, this, this.f7259s, "dub");
        return m4230s == enumC2975a ? enumC2975a : m4230s;
    }
}
