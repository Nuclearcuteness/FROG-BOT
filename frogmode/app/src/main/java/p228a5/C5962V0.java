package p228a5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p302i7.AbstractC8384f;
import p342n0.C10257p;

/* renamed from: a5.V0 */
/* loaded from: classes3.dex */
public final class C5962V0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23606q;

    /* renamed from: r */
    public /* synthetic */ Object f23607r;

    /* renamed from: s */
    public final /* synthetic */ boolean f23608s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f23609t;

    /* renamed from: u */
    public final /* synthetic */ C10257p f23610u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5962V0(boolean z8, InterfaceC5040a interfaceC5040a, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23608s = z8;
        this.f23609t = interfaceC5040a;
        this.f23610u = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5962V0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5962V0 c5962v0 = new C5962V0(this.f23608s, this.f23609t, this.f23610u, interfaceC2717d);
        c5962v0.f23607r = obj;
        return c5962v0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(1:(1:4)(2:15|16))(4:17|(2:19|(1:21))|9|10)|5|6|7|8|9|10) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        p174U3.AbstractC4759u.m7903z(r4);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23606q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f23607r;
            if (this.f23608s) {
                this.f23607r = interfaceC7631D;
                this.f23606q = 1;
                if (AbstractC8384f.m14014c(this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        this.f23610u.m16366b();
        this.f23609t.mo15a();
        return C0900B.f3255a;
    }
}
