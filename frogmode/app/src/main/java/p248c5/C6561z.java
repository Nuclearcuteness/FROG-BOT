package p248c5;

import com.anilili.data.model.Media;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p432y.AbstractC12018j1;

/* renamed from: c5.z */
/* loaded from: classes3.dex */
public final class C6561z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26519q;

    /* renamed from: r */
    public /* synthetic */ Object f26520r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f26521s;

    /* renamed from: t */
    public final /* synthetic */ Media f26522t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6561z(InterfaceC5042c interfaceC5042c, Media media, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26521s = interfaceC5042c;
        this.f26522t = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6561z) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6561z c6561z = new C6561z(this.f26521s, this.f26522t, interfaceC2717d);
        c6561z.f26520r = obj;
        return c6561z;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f26519q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f26520r;
            C6554s c6554s = new C6554s(this.f26521s, 1, this.f26522t);
            this.f26519q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c6554s, this, 7) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
