package p167T4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p302i7.AbstractC8384f;
import p342n0.C10257p;

/* renamed from: T4.J */
/* loaded from: classes3.dex */
public final class C4535J extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17548q;

    /* renamed from: r */
    public /* synthetic */ Object f17549r;

    /* renamed from: s */
    public final /* synthetic */ C10257p f17550s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4535J(C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17550s = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4535J) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4535J c4535j = new C4535J(this.f17550s, interfaceC2717d);
        c4535j.f17549r = obj;
        return c4535j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17548q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f17549r = (InterfaceC7631D) this.f17549r;
            this.f17548q = 1;
            if (AbstractC8384f.m14014c(this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        try {
            this.f17550s.m16366b();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        return C0900B.f3255a;
    }
}
