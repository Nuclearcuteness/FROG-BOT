package p331l7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p313j7.InterfaceC8960r;

/* renamed from: l7.f */
/* loaded from: classes.dex */
public final class C10074f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43202q;

    /* renamed from: r */
    public /* synthetic */ Object f43203r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC10075g f43204s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10074f(AbstractC10075g abstractC10075g, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43204s = abstractC10075g;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10074f) mo4m((InterfaceC2717d) obj2, (InterfaceC8960r) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10074f c10074f = new C10074f(this.f43204s, interfaceC2717d);
        c10074f.f43203r = obj;
        return c10074f;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43202q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC8960r interfaceC8960r = (InterfaceC8960r) this.f43203r;
            this.f43202q = 1;
            if (this.f43204s.mo15765d(interfaceC8960r, this) == enumC2975a) {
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
