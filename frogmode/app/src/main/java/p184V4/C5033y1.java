package p184V4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: V4.y1 */
/* loaded from: classes3.dex */
public final class C5033y1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Media f20429q;

    /* renamed from: r */
    public int f20430r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5113U0 f20431s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20432t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f20433u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f20434v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5033y1(InterfaceC5113U0 interfaceC5113U0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20431s = interfaceC5113U0;
        this.f20432t = interfaceC5122Z;
        this.f20433u = interfaceC5122Z2;
        this.f20434v = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5033y1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5033y1(this.f20431s, this.f20432t, this.f20433u, this.f20434v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Media media;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20430r;
        InterfaceC5122Z interfaceC5122Z = this.f20432t;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5113U0 interfaceC5113U0 = this.f20431s;
            float f8 = AbstractC4925I1.f19757a;
            if (!((Boolean) interfaceC5113U0.getValue()).booleanValue()) {
                interfaceC5122Z.setValue(null);
                return c0900b;
            }
            Media media2 = (Media) this.f20433u.getValue();
            if (media2 == null || ((Boolean) this.f20434v.getValue()).booleanValue()) {
                return c0900b;
            }
            this.f20429q = media2;
            this.f20430r = 1;
            if (AbstractC7635F.m13231l(220L, this) == enumC2975a) {
                return enumC2975a;
            }
            media = media2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            media = this.f20429q;
            AbstractC4759u.m7881Y(obj);
        }
        float f9 = AbstractC4925I1.f19757a;
        interfaceC5122Z.setValue(media);
        return c0900b;
    }
}
