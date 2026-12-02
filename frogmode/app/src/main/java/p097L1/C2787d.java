package p097L1;

import androidx.lifecycle.EnumC6223p;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3103i;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p322k7.InterfaceC9524k0;

/* renamed from: L1.d */
/* loaded from: classes3.dex */
public final class C2787d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9837q;

    /* renamed from: r */
    public /* synthetic */ Object f9838r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC2997b f9839s;

    /* renamed from: t */
    public final /* synthetic */ EnumC6223p f9840t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC2723j f9841u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC9524k0 f9842v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2787d(AbstractC2997b abstractC2997b, EnumC6223p enumC6223p, InterfaceC2723j interfaceC2723j, InterfaceC9524k0 interfaceC9524k0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9839s = abstractC2997b;
        this.f9840t = enumC6223p;
        this.f9841u = interfaceC2723j;
        this.f9842v = interfaceC9524k0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2787d) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2787d c2787d = new C2787d(this.f9839s, this.f9840t, this.f9841u, this.f9842v, interfaceC2717d);
        c2787d.f9838r = obj;
        return c2787d;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9837q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2786c c2786c = new C2786c(this.f9841u, this.f9842v, (C5146l0) this.f9838r, null);
            this.f9837q = 1;
            if (AbstractC4002a.m7155F(this.f9839s, this.f9840t, c2786c, this) == enumC2975a) {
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
