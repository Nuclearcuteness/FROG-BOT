package p248c5;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4161k0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: c5.B */
/* loaded from: classes3.dex */
public final class C6519B extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26327q;

    /* renamed from: r */
    public final /* synthetic */ C6535S f26328r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f26329s;

    /* renamed from: t */
    public final /* synthetic */ Media f26330t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6519B(C6535S c6535s, InterfaceC5042c interfaceC5042c, Media media, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26328r = c6535s;
        this.f26329s = interfaceC5042c;
        this.f26330t = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6519B) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6519B(this.f26328r, this.f26329s, this.f26330t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f26327q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C4161k0 c4161k0 = new C4161k0(this.f26329s, this.f26330t, 8);
            this.f26327q = 1;
            if (this.f26328r.m11480d(1, c4161k0, this) == enumC2975a) {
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
