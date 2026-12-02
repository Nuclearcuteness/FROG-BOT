package p331l7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p313j7.InterfaceC8962t;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9519i;

/* renamed from: l7.e */
/* loaded from: classes.dex */
public final class C10073e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43198q;

    /* renamed from: r */
    public /* synthetic */ Object f43199r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC9519i f43200s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC10075g f43201t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10073e(InterfaceC9519i interfaceC9519i, AbstractC10075g abstractC10075g, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43200s = interfaceC9519i;
        this.f43201t = abstractC10075g;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10073e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10073e c10073e = new C10073e(this.f43200s, this.f43201t, interfaceC2717d);
        c10073e.f43199r = obj;
        return c10073e;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43198q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC8962t mo15769g = this.f43201t.mo15769g((InterfaceC7631D) this.f43199r);
            this.f43198q = 1;
            Object m15755i = AbstractC9502Z.m15755i(this.f43200s, mo15769g, true, this);
            if (m15755i != enumC2975a) {
                m15755i = c0900b;
            }
            if (m15755i == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return c0900b;
    }
}
