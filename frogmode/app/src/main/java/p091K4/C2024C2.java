package p091K4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.C2 */
/* loaded from: classes3.dex */
public final class C2024C2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7339q;

    /* renamed from: r */
    public final /* synthetic */ C2382c4 f7340r;

    /* renamed from: s */
    public final /* synthetic */ int f7341s;

    /* renamed from: t */
    public final /* synthetic */ Media f7342t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2024C2(int i8, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d, Media media) {
        super(2, interfaceC2717d);
        this.f7340r = c2382c4;
        this.f7341s = i8;
        this.f7342t = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2024C2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2024C2(this.f7341s, this.f7340r, interfaceC2717d, this.f7342t);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7339q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2382c4 c2382c4 = this.f7340r;
        C2010B2 c2010b2 = new C2010B2(this.f7342t, c2382c4, null);
        this.f7339q = 1;
        Object m4539b = C2382c4.m4539b(c2382c4, this.f7341s, c2010b2, this);
        return m4539b == enumC2975a ? enumC2975a : m4539b;
    }
}
