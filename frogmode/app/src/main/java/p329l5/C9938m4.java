package p329l5;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: l5.m4 */
/* loaded from: classes3.dex */
public final class C9938m4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C9132P2 f42454A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f42455B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f42456C;

    /* renamed from: D */
    public final /* synthetic */ C9181U7 f42457D;

    /* renamed from: E */
    public final /* synthetic */ int f42458E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f42459F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f42460G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC5122Z f42461H;

    /* renamed from: q */
    public int f42462q;

    /* renamed from: r */
    public final /* synthetic */ C5359i2 f42463r;

    /* renamed from: s */
    public final /* synthetic */ C5411w f42464s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42465t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42466u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42467v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f42468w;

    /* renamed from: x */
    public final /* synthetic */ boolean f42469x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f42470y;

    /* renamed from: z */
    public final /* synthetic */ Context f42471z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9938m4(C5359i2 c5359i2, C5411w c5411w, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, boolean z8, InterfaceC5122Z interfaceC5122Z4, Context context, C9132P2 c9132p2, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, InterfaceC5122Z interfaceC5122Z9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42463r = c5359i2;
        this.f42464s = c5411w;
        this.f42465t = interfaceC5122Z;
        this.f42466u = interfaceC5122Z2;
        this.f42467v = interfaceC5122Z3;
        this.f42468w = c5130d0;
        this.f42469x = z8;
        this.f42470y = interfaceC5122Z4;
        this.f42471z = context;
        this.f42454A = c9132p2;
        this.f42455B = interfaceC5122Z5;
        this.f42456C = interfaceC5122Z6;
        this.f42457D = c9181u7;
        this.f42458E = i8;
        this.f42459F = interfaceC5122Z7;
        this.f42460G = interfaceC5122Z8;
        this.f42461H = interfaceC5122Z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9938m4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f42460G;
        return new C9938m4(this.f42463r, this.f42464s, this.f42465t, this.f42466u, this.f42467v, this.f42468w, this.f42469x, this.f42470y, this.f42471z, this.f42454A, this.f42455B, this.f42456C, this.f42457D, this.f42458E, this.f42459F, interfaceC5122Z, this.f42461H, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r1 == r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0085 A[Catch: all -> 0x001c, CancellationException -> 0x001f, Exception -> 0x00d0, TryCatch #3 {CancellationException -> 0x001f, Exception -> 0x00d0, blocks: (B:6:0x0015, B:8:0x0078, B:9:0x007a, B:11:0x0085, B:12:0x0089, B:14:0x0091, B:16:0x009b, B:17:0x009d, B:20:0x00a9, B:21:0x00af, B:29:0x002a, B:31:0x005b, B:33:0x005f, B:37:0x0041), top: B:2:0x000f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x001c, CancellationException -> 0x001f, Exception -> 0x00d0, TryCatch #3 {CancellationException -> 0x001f, Exception -> 0x00d0, blocks: (B:6:0x0015, B:8:0x0078, B:9:0x007a, B:11:0x0085, B:12:0x0089, B:14:0x0091, B:16:0x009b, B:17:0x009d, B:20:0x00a9, B:21:0x00af, B:29:0x002a, B:31:0x005b, B:33:0x005f, B:37:0x0041), top: B:2:0x000f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5359i2 c5359i2;
        Object m11936E;
        C0911j c0911j;
        Object m13218J;
        C5359i2 c5359i22;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42462q;
        C5359i2 c5359i23 = this.f42463r;
        C5130d0 c5130d0 = this.f42468w;
        InterfaceC5122Z interfaceC5122Z = this.f42466u;
        InterfaceC5122Z interfaceC5122Z2 = this.f42465t;
        try {
            try {
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception unused) {
                interfaceC5122Z.setValue("Another copy could not be checked. Try again.");
            }
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z2.setValue(Boolean.TRUE);
                interfaceC5122Z.setValue(null);
                this.f42467v.setValue(null);
                boolean z8 = this.f42469x;
                InterfaceC5122Z interfaceC5122Z3 = this.f42467v;
                InterfaceC5122Z interfaceC5122Z4 = this.f42470y;
                c5359i2 = c5359i23;
                Context context = this.f42471z;
                C5411w c5411w = this.f42464s;
                int m8389f = c5130d0.m8389f();
                this.f42462q = 1;
                m11936E = AbstractC6689e.m11936E(z8, interfaceC5122Z3, interfaceC5122Z4, context, c5359i2, c5411w, m8389f, this);
                if (m11936E == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    m13218J = obj;
                    c5359i2 = c5359i23;
                    c0911j = (C0911j) m13218J;
                    C0911j c0911j2 = c0911j;
                    c5359i22 = (C5359i2) this.f42455B.getValue();
                    if (AbstractC5444k.m9023c(c5359i22 == null ? c5359i22.f21756b : null, c5359i2.f21756b)) {
                        C5411w c5411w2 = (C5411w) this.f42456C.getValue();
                        if (AbstractC5444k.m9023c(c5411w2 != null ? c5411w2.f22018b : null, this.f42464s.f22018b)) {
                            if (c0911j2 == null) {
                                interfaceC5122Z.setValue("Another readable copy was not found.");
                            } else {
                                AbstractC6689e.m11937F(this.f42457D, this.f42458E, this.f42459F, this.f42460G, c0911j2, new Integer(c5130d0.m8389f()));
                                this.f42461H.setValue(Boolean.FALSE);
                            }
                        }
                    }
                    return C0900B.f3255a;
                }
                AbstractC4759u.m7881Y(obj);
                m11936E = obj;
                c5359i2 = c5359i23;
            }
            c0911j = (C0911j) m11936E;
            if (c0911j == null) {
                C5359i2 c5359i24 = c5359i2;
                C9929l4 c9929l4 = new C9929l4(this.f42471z, this.f42454A, c5359i24, this.f42464s, null);
                c5359i2 = c5359i24;
                this.f42462q = 2;
                m13218J = AbstractC7635F.m13218J(15000L, c9929l4, this);
            }
            C0911j c0911j22 = c0911j;
            c5359i22 = (C5359i2) this.f42455B.getValue();
            if (AbstractC5444k.m9023c(c5359i22 == null ? c5359i22.f21756b : null, c5359i2.f21756b)) {
            }
            return C0900B.f3255a;
        } finally {
            interfaceC5122Z2.setValue(Boolean.FALSE);
        }
    }
}
