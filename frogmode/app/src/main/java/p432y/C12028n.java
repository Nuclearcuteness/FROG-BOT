package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: y.n */
/* loaded from: classes.dex */
public final class C12028n extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50773q;

    /* renamed from: r */
    public /* synthetic */ Object f50774r;

    /* renamed from: s */
    public final /* synthetic */ C12034q f50775s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5044e f50776t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12028n(C12034q c12034q, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50775s = c12034q;
        this.f50776t = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12028n) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12028n c12028n = new C12028n(this.f50775s, this.f50776t, interfaceC2717d);
        c12028n.f50774r = obj;
        return c12028n;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50773q;
        C12034q c12034q = this.f50775s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC12023l0 interfaceC12023l0 = (InterfaceC12023l0) this.f50774r;
                c12034q.f50785d.setValue(Boolean.TRUE);
                InterfaceC5044e interfaceC5044e = this.f50776t;
                this.f50773q = 1;
                if (interfaceC5044e.mo3i(interfaceC12023l0, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            c12034q.f50785d.setValue(Boolean.FALSE);
            return C0900B.f3255a;
        } catch (Throwable th) {
            c12034q.f50785d.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
