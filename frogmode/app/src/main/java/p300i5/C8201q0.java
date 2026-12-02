package p300i5;

import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6230w;
import java.util.Set;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.q0 */
/* loaded from: classes3.dex */
public final class C8201q0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f35064A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f35065B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f35066C;

    /* renamed from: q */
    public AbstractC2997b f35067q;

    /* renamed from: r */
    public long f35068r;

    /* renamed from: s */
    public int f35069s;

    /* renamed from: t */
    public int f35070t;

    /* renamed from: u */
    public final /* synthetic */ String f35071u;

    /* renamed from: v */
    public final /* synthetic */ String f35072v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC6230w f35073w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f35074x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f35075y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f35076z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8201q0(String str, String str2, InterfaceC6230w interfaceC6230w, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35071u = str;
        this.f35072v = str2;
        this.f35073w = interfaceC6230w;
        this.f35074x = interfaceC5122Z;
        this.f35075y = interfaceC5122Z2;
        this.f35076z = interfaceC5122Z3;
        this.f35064A = interfaceC5122Z4;
        this.f35065B = interfaceC5122Z5;
        this.f35066C = interfaceC5122Z6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8201q0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f35065B;
        InterfaceC5122Z interfaceC5122Z2 = this.f35066C;
        return new C8201q0(this.f35071u, this.f35072v, this.f35073w, this.f35074x, this.f35075y, this.f35076z, this.f35064A, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005f -> B:5:0x0062). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        AbstractC2997b mo3697h;
        long j8;
        AbstractC2997b abstractC2997b;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f35070t;
        C0900B c0900b = C0900B.f3255a;
        String str = this.f35071u;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            AbstractC0165m.m381D("EmbedWebView composed urlHost=", str == null ? "unknown" : str, " refererHost=", AbstractC7979T1.m13643w(this.f35072v), C3057n0.f11008a);
            InterfaceC6230w interfaceC6230w = this.f35073w;
            if (interfaceC6230w != null && (mo3697h = interfaceC6230w.mo3697h()) != null) {
                j8 = 0;
                abstractC2997b = mo3697h;
                i8 = 0;
                if (j8 < 20000) {
                }
            }
            return c0900b;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i8 = this.f35069s;
        j8 = this.f35068r;
        abstractC2997b = this.f35067q;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        if (((String) this.f35074x.getValue()) == null && ((String) this.f35075y.getValue()) == null && !((Boolean) this.f35076z.getValue()).booleanValue()) {
            if (abstractC2997b.mo5283b().compareTo(EnumC6223p.f24879p) >= 0) {
                j8 += 500;
                if (i8 == 0 && j8 >= 10000) {
                    C3057n0.f11008a.m5415e("EmbedWebView still loading after 10000ms urlHost=".concat(str == null ? "unknown" : str));
                    i8 = 1;
                }
            }
            if (j8 < 20000) {
                this.f35067q = abstractC2997b;
                this.f35068r = j8;
                this.f35069s = i8;
                this.f35070t = 1;
                if (AbstractC7635F.m13231l(500L, this) == enumC2975a) {
                    return enumC2975a;
                }
                Set set2 = AbstractC7979T1.f33363a;
                if (((String) this.f35074x.getValue()) == null) {
                    if (abstractC2997b.mo5283b().compareTo(EnumC6223p.f24879p) >= 0) {
                    }
                    if (j8 < 20000) {
                        C3057n0.f11008a.m5415e("EmbedWebView load timed out after 20000ms urlHost=".concat(str == null ? "unknown" : str));
                        Set set3 = AbstractC7979T1.f33363a;
                        InterfaceC5045f interfaceC5045f = (InterfaceC5045f) this.f35064A.getValue();
                        if (interfaceC5045f != null) {
                            interfaceC5045f.mo360e(AbstractC3656a.m6791P(EnumC3170a.f11388P, new Object[0], "The embed showed nothing playable within 20000ms.", null, AbstractC1125G.m2226e0(new C0911j("urlHost", str != null ? str : "unknown"), new C0911j("timeoutMs", new Long(20000L))), 4), (String) this.f35065B.getValue(), new Long(AbstractC7979T1.m13638r(this.f35066C)));
                        }
                    }
                }
            }
        }
        return c0900b;
    }
}
