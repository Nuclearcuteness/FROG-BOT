package p184V4;

import com.anilili.data.model.Media;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: V4.r1 */
/* loaded from: classes3.dex */
public final class C5012r1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20298q;

    /* renamed from: r */
    public final /* synthetic */ List f20299r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f20300s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20301t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f20302u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5012r1(List list, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20299r = list;
        this.f20300s = interfaceC5122Z;
        this.f20301t = interfaceC5122Z2;
        this.f20302u = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5012r1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5012r1(this.f20299r, this.f20300s, this.f20301t, this.f20302u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20298q;
        C0900B c0900b = C0900B.f3255a;
        List list = this.f20299r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (list.size() > 1) {
                InterfaceC5122Z interfaceC5122Z = this.f20300s;
                float f8 = AbstractC4925I1.f19757a;
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue() && ((Media) this.f20301t.getValue()) == null) {
                    this.f20298q = 1;
                    if (AbstractC7635F.m13231l(7000L, this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        float f9 = AbstractC4925I1.f19757a;
        C5130d0 c5130d0 = this.f20302u;
        c5130d0.m8390g(AbstractC4912E0.m8178o(c5130d0.m8389f(), list.size()));
        return c0900b;
    }
}
