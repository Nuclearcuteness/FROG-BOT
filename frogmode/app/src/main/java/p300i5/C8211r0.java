package p300i5;

import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.r0 */
/* loaded from: classes3.dex */
public final class C8211r0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f35164q;

    /* renamed from: r */
    public int f35165r;

    /* renamed from: s */
    public final /* synthetic */ String f35166s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35167t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f35168u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35169v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f35170w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f35171x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8211r0(String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35166s = str;
        this.f35167t = interfaceC5122Z;
        this.f35168u = interfaceC5122Z2;
        this.f35169v = interfaceC5122Z3;
        this.f35170w = interfaceC5122Z4;
        this.f35171x = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8211r0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f35170w;
        InterfaceC5122Z interfaceC5122Z2 = this.f35171x;
        return new C8211r0(this.f35166s, this.f35167t, this.f35168u, this.f35169v, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        InterfaceC5045f interfaceC5045f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35165r;
        InterfaceC5122Z interfaceC5122Z = this.f35168u;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Set set = AbstractC7979T1.f33363a;
            String str2 = (String) this.f35167t.getValue();
            if (str2 != null && !((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                this.f35164q = str2;
                this.f35165r = 1;
                if (AbstractC7635F.m13231l(6000L, this) == enumC2975a) {
                    return enumC2975a;
                }
                str = str2;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str3 = this.f35164q;
        AbstractC4759u.m7881Y(obj);
        str = str3;
        Set set2 = AbstractC7979T1.f33363a;
        if (!((Boolean) interfaceC5122Z.getValue()).booleanValue() && (interfaceC5045f = (InterfaceC5045f) this.f35169v.getValue()) != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11388P;
            Object[] objArr = new Object[0];
            String str4 = this.f35166s;
            if (str4 == null) {
                str4 = "unknown";
            }
            interfaceC5045f.mo360e(AbstractC3656a.m6791P(enumC3170a, objArr, str, null, AbstractC1125G.m2226e0(new C0911j("urlHost", str4), new C0911j("graceMs", new Long(6000L)), new C0911j("stage", "dead_page")), 4), (String) this.f35170w.getValue(), new Long(AbstractC7979T1.m13638r(this.f35171x)));
        }
        return c0900b;
    }
}
