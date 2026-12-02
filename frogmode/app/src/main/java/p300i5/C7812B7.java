package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.B7 */
/* loaded from: classes3.dex */
public final class C7812B7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32005q;

    /* renamed from: r */
    public /* synthetic */ Object f32006r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f32007s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f32008t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7812B7(InterfaceC2717d interfaceC2717d, InterfaceC5122Z interfaceC5122Z, C10257p c10257p) {
        super(2, interfaceC2717d);
        this.f32007s = interfaceC5122Z;
        this.f32008t = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7812B7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7812B7 c7812b7 = new C7812B7(interfaceC2717d, this.f32007s, this.f32008t);
        c7812b7.f32006r = obj;
        return c7812b7;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(1:(1:4)(2:15|16))(4:17|(2:19|(1:21))|9|10)|5|6|7|8|9|10) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        p174U3.AbstractC4759u.m7903z(r6);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32005q;
        InterfaceC5122Z interfaceC5122Z = this.f32007s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f32006r;
            float f8 = AbstractC7985T7.f33415a;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                this.f32006r = interfaceC7631D;
                this.f32005q = 1;
                if (AbstractC7635F.m13231l(60L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        this.f32008t.m16366b();
        float f9 = AbstractC7985T7.f33415a;
        interfaceC5122Z.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
