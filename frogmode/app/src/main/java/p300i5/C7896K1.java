package p300i5;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p349o.AbstractC10303E;

/* renamed from: i5.K1 */
/* loaded from: classes3.dex */
public final class C7896K1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32657q;

    /* renamed from: r */
    public /* synthetic */ Object f32658r;

    /* renamed from: s */
    public final /* synthetic */ boolean f32659s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f32660t;

    /* renamed from: u */
    public final /* synthetic */ C10257p f32661u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7896K1(boolean z8, C5130d0 c5130d0, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32659s = z8;
        this.f32660t = c5130d0;
        this.f32661u = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7896K1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7896K1 c7896k1 = new C7896K1(this.f32659s, this.f32660t, this.f32661u, interfaceC2717d);
        c7896k1.f32658r = obj;
        return c7896k1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(1:(1:4)(2:14|15))(3:16|(2:20|(1:22))|9)|5|6|7|8|9) */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        p174U3.AbstractC4759u.m7903z(r7);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32657q;
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f32660t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f32658r;
            Set set = AbstractC7979T1.f33363a;
            if (c5130d0.m8389f() != 0 && this.f32659s) {
                this.f32658r = interfaceC7631D;
                this.f32657q = 1;
                if (AbstractC7635F.m13231l(64L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        this.f32661u.m16366b();
        C3057n0 c3057n0 = C3057n0.f11008a;
        Set set2 = AbstractC7979T1.f33363a;
        AbstractC10303E.m16439C("EmbedWebView TV controls focus restored request=", c5130d0.m8389f(), c3057n0);
        return c0900b;
    }
}
