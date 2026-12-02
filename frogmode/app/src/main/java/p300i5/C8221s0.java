package p300i5;

import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.s0 */
/* loaded from: classes3.dex */
public final class C8221s0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f35218q;

    /* renamed from: r */
    public long f35219r;

    /* renamed from: s */
    public int f35220s;

    /* renamed from: t */
    public final /* synthetic */ String f35221t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f35222u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f35223v;

    /* renamed from: w */
    public final /* synthetic */ C5132e0 f35224w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f35225x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f35226y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f35227z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8221s0(String str, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35221t = str;
        this.f35222u = interfaceC5122Z;
        this.f35223v = c5136g0;
        this.f35224w = c5132e0;
        this.f35225x = interfaceC5122Z2;
        this.f35226y = interfaceC5122Z3;
        this.f35227z = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8221s0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f35226y;
        InterfaceC5122Z interfaceC5122Z2 = this.f35227z;
        return new C8221s0(this.f35221t, this.f35222u, this.f35223v, this.f35224w, this.f35225x, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35220s;
        C0900B c0900b = C0900B.f3255a;
        C5132e0 c5132e0 = this.f35224w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Set set = AbstractC7979T1.f33363a;
            C0911j c0911j = (C0911j) this.f35222u.getValue();
            if (c0911j != null) {
                String str2 = (String) c0911j.f3268m;
                str = (String) c0911j.f3269n;
                if (AbstractC5444k.m9023c(str2, (String) this.f35223v.getValue())) {
                    long m8391f = c5132e0.m8391f();
                    this.f35218q = str;
                    this.f35219r = m8391f;
                    this.f35220s = 1;
                    if (AbstractC7635F.m13231l(3000L, this) == enumC2975a) {
                        return enumC2975a;
                    }
                    j8 = m8391f;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j8 = this.f35219r;
        str = this.f35218q;
        AbstractC4759u.m7881Y(obj);
        String str3 = str;
        Set set2 = AbstractC7979T1.f33363a;
        if (c5132e0.m8391f() > j8 + 1000) {
            C3057n0.f11008a.m5415e("EmbedWebView page player recovered after its error positionMs=" + c5132e0.m8391f());
            return c0900b;
        }
        InterfaceC5045f interfaceC5045f = (InterfaceC5045f) this.f35225x.getValue();
        if (interfaceC5045f != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11388P;
            Object[] objArr = new Object[0];
            String str4 = this.f35221t;
            if (str4 == null) {
                str4 = "unknown";
            }
            interfaceC5045f.mo360e(AbstractC3656a.m6791P(enumC3170a, objArr, str3, null, AbstractC1125G.m2226e0(new C0911j("urlHost", str4), new C0911j("graceMs", new Long(3000L)), new C0911j("stage", "page_player_error")), 4), (String) this.f35226y.getValue(), new Long(AbstractC7979T1.m13638r(this.f35227z)));
        }
        return c0900b;
    }
}
