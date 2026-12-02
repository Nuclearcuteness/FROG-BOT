package p300i5;

import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6230w;
import java.util.Set;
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

/* renamed from: i5.t0 */
/* loaded from: classes3.dex */
public final class C8231t0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f35306A;

    /* renamed from: q */
    public AbstractC2997b f35307q;

    /* renamed from: r */
    public long f35308r;

    /* renamed from: s */
    public int f35309s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC6230w f35310t;

    /* renamed from: u */
    public final /* synthetic */ String f35311u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35312v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f35313w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f35314x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f35315y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f35316z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8231t0(InterfaceC6230w interfaceC6230w, String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35310t = interfaceC6230w;
        this.f35311u = str;
        this.f35312v = interfaceC5122Z;
        this.f35313w = interfaceC5122Z2;
        this.f35314x = interfaceC5122Z3;
        this.f35315y = interfaceC5122Z4;
        this.f35316z = interfaceC5122Z5;
        this.f35306A = interfaceC5122Z6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8231t0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f35316z;
        InterfaceC5122Z interfaceC5122Z2 = this.f35306A;
        return new C8231t0(this.f35310t, this.f35311u, this.f35312v, this.f35313w, this.f35314x, this.f35315y, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00fc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ef -> B:5:0x00f2). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long j8;
        boolean z8;
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35309s;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z2 = this.f35312v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC6230w interfaceC6230w = this.f35310t;
            if (interfaceC6230w != null && (r4 = interfaceC6230w.mo3697h()) != null) {
                j8 = 0;
                Set set = AbstractC7979T1.f33363a;
                if (((String) interfaceC5122Z2.getValue()) == null) {
                }
                interfaceC5122Z = this.f35313w;
                boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                InterfaceC5122Z interfaceC5122Z3 = this.f35314x;
                String str = (String) interfaceC5122Z3.getValue();
                if (!z8) {
                }
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j8 = this.f35308r;
        AbstractC2997b mo3697h = this.f35307q;
        AbstractC4759u.m7881Y(obj);
        Set set2 = AbstractC7979T1.f33363a;
        if (((String) interfaceC5122Z2.getValue()) == null && mo3697h.mo5283b().compareTo(EnumC6223p.f24879p) >= 0) {
            j8 += 500;
        }
        Set set3 = AbstractC7979T1.f33363a;
        z8 = ((String) interfaceC5122Z2.getValue()) == null;
        interfaceC5122Z = this.f35313w;
        boolean booleanValue2 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
        InterfaceC5122Z interfaceC5122Z32 = this.f35314x;
        String str2 = (String) interfaceC5122Z32.getValue();
        if (!z8 && !booleanValue2 && str2 == null && j8 >= 20000) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            String str3 = this.f35311u;
            c3057n0.m5415e("EmbedWebView loaded but silent after 20000ms urlHost=".concat(str3 == null ? "unknown" : str3));
            InterfaceC5045f interfaceC5045f = (InterfaceC5045f) this.f35315y.getValue();
            if (interfaceC5045f != null) {
                interfaceC5045f.mo360e(AbstractC3656a.m6791P(EnumC3170a.f11388P, new Object[0], "The embed loaded but never showed a video within 20000ms.", null, AbstractC1125G.m2226e0(new C0911j("urlHost", str3 != null ? str3 : "unknown"), new C0911j("timeoutMs", new Long(20000L)), new C0911j("stage", "silent_page")), 4), (String) this.f35316z.getValue(), new Long(AbstractC7979T1.m13638r(this.f35306A)));
                return c0900b;
            }
        } else if (!((Boolean) interfaceC5122Z.getValue()).booleanValue() && ((String) interfaceC5122Z32.getValue()) == null) {
            this.f35307q = mo3697h;
            this.f35308r = j8;
            this.f35309s = 1;
            if (AbstractC7635F.m13231l(500L, this) == enumC2975a) {
                return enumC2975a;
            }
            Set set22 = AbstractC7979T1.f33363a;
            if (((String) interfaceC5122Z2.getValue()) == null) {
            }
            Set set32 = AbstractC7979T1.f33363a;
            if (((String) interfaceC5122Z2.getValue()) == null) {
            }
            interfaceC5122Z = this.f35313w;
            boolean booleanValue22 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            InterfaceC5122Z interfaceC5122Z322 = this.f35314x;
            String str22 = (String) interfaceC5122Z322.getValue();
            if (!z8) {
            }
            if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                this.f35307q = mo3697h;
                this.f35308r = j8;
                this.f35309s = 1;
                if (AbstractC7635F.m13231l(500L, this) == enumC2975a) {
                }
                Set set222 = AbstractC7979T1.f33363a;
                if (((String) interfaceC5122Z2.getValue()) == null) {
                }
                Set set322 = AbstractC7979T1.f33363a;
                if (((String) interfaceC5122Z2.getValue()) == null) {
                }
                interfaceC5122Z = this.f35313w;
                boolean booleanValue222 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                InterfaceC5122Z interfaceC5122Z3222 = this.f35314x;
                String str222 = (String) interfaceC5122Z3222.getValue();
                if (!z8) {
                }
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                }
            }
        }
        return c0900b;
    }
}
