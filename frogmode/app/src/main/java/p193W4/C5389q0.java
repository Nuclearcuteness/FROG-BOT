package p193W4;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: W4.q0 */
/* loaded from: classes3.dex */
public final class C5389q0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21911q;

    /* renamed from: r */
    public /* synthetic */ Object f21912r;

    /* renamed from: s */
    public final /* synthetic */ long f21913s;

    /* renamed from: t */
    public final /* synthetic */ C0911j f21914t;

    /* renamed from: u */
    public final /* synthetic */ List f21915u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5389q0(long j8, C0911j c0911j, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21913s = j8;
        this.f21914t = c0911j;
        this.f21915u = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5389q0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5389q0 c5389q0 = new C5389q0(this.f21913s, this.f21914t, this.f21915u, interfaceC2717d);
        c5389q0.f21912r = obj;
        return c5389q0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r11 == r0) goto L15;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I m13224e;
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21911q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f21912r;
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5357i0(this.f21913s, this.f21914t, this.f21915u, null), 3);
            m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5385p0(2, null), 3);
            this.f21912r = m13224e;
            this.f21911q = 1;
            obj = m13224e2.m13329C(this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f21912r;
                AbstractC4759u.m7881Y(obj);
                return new C0911j(obj2, obj);
            }
            m13224e = (InterfaceC7641I) this.f21912r;
            AbstractC4759u.m7881Y(obj);
        }
        this.f21912r = obj;
        this.f21911q = 2;
        Object mo13253A = m13224e.mo13253A(this);
        if (mo13253A != enumC2975a) {
            obj2 = obj;
            obj = mo13253A;
            return new C0911j(obj2, obj);
        }
        return enumC2975a;
    }
}
