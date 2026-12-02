package p329l5;

import android.content.Context;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p193W4.C5399s2;
import p193W4.C5411w;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9053G4;
import p320k5.AbstractC9460y4;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9245b7;
import p320k5.C9256c8;
import p320k5.C9285f7;
import p322k7.C9511e;

/* renamed from: l5.A3 */
/* loaded from: classes3.dex */
public final class C9592A3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f40428A;

    /* renamed from: B */
    public final /* synthetic */ int f40429B;

    /* renamed from: C */
    public final /* synthetic */ C9181U7 f40430C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f40431D;

    /* renamed from: q */
    public Object f40432q;

    /* renamed from: r */
    public C5359i2 f40433r;

    /* renamed from: s */
    public int f40434s;

    /* renamed from: t */
    public final /* synthetic */ boolean f40435t;

    /* renamed from: u */
    public final /* synthetic */ C5399s2 f40436u;

    /* renamed from: v */
    public final /* synthetic */ Context f40437v;

    /* renamed from: w */
    public final /* synthetic */ C9132P2 f40438w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f40439x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f40440y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f40441z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9592A3(boolean z8, C5399s2 c5399s2, Context context, C9132P2 c9132p2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, int i8, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z5, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40435t = z8;
        this.f40436u = c5399s2;
        this.f40437v = context;
        this.f40438w = c9132p2;
        this.f40439x = interfaceC5122Z;
        this.f40440y = interfaceC5122Z2;
        this.f40441z = interfaceC5122Z3;
        this.f40428A = interfaceC5122Z4;
        this.f40429B = i8;
        this.f40430C = c9181u7;
        this.f40431D = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9592A3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9592A3(this.f40435t, this.f40436u, this.f40437v, this.f40438w, this.f40439x, this.f40440y, this.f40441z, this.f40428A, this.f40429B, this.f40430C, this.f40431D, interfaceC2717d);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:(1:2)|(1:(1:(6:6|7|8|(1:12)|13|14)(2:16|17))(1:18))(3:51|(5:53|(1:55)(1:68)|56|(1:(1:59)(1:66))(1:67)|(16:65|20|21|22|23|24|25|(1:27)(1:45)|(2:29|30)(1:44)|31|32|33|34|35|(4:38|8|(2:10|12)|13)|37)(1:63))|14)|19|20|21|22|23|24|25|(0)(0)|(0)(0)|31|32|33|34|35|(0)|37) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:2|(1:(1:(6:6|7|8|(1:12)|13|14)(2:16|17))(1:18))(3:51|(5:53|(1:55)(1:68)|56|(1:(1:59)(1:66))(1:67)|(16:65|20|21|22|23|24|25|(1:27)(1:45)|(2:29|30)(1:44)|31|32|33|34|35|(4:38|8|(2:10|12)|13)|37)(1:63))|14)|19|20|21|22|23|24|25|(0)(0)|(0)(0)|31|32|33|34|35|(0)|37) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f9, code lost:
    
        p320k5.AbstractC9300h2.m15450a("reader", "discovery", p320k5.AbstractC9300h2.m15451b(r0));
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f7, code lost:
    
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0093, code lost:
    
        if (r3 == r0) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1 A[Catch: Exception -> 0x0023, CancellationException -> 0x0026, TRY_ENTER, TryCatch #2 {Exception -> 0x0023, blocks: (B:7:0x001e, B:27:0x00b1, B:29:0x00ba), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba A[Catch: Exception -> 0x0023, CancellationException -> 0x0026, TRY_LEAVE, TryCatch #2 {Exception -> 0x0023, blocks: (B:7:0x001e, B:27:0x00b1, B:29:0x00ba), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v15 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        List list;
        C5411w c5411w;
        C5359i2 c5359i2;
        String str;
        BigDecimal m15694a;
        Object m15446c;
        C9511e m15180k;
        C10054z3 c10054z3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r22 = this.f40434s;
        InterfaceC5122Z interfaceC5122Z = this.f40439x;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z2 = this.f40428A;
        InterfaceC5122Z interfaceC5122Z3 = this.f40441z;
        InterfaceC5122Z interfaceC5122Z4 = this.f40440y;
        try {
            try {
            } catch (Exception e3) {
                e = e3;
            }
            if (r22 == 0) {
                AbstractC4759u.m7881Y(obj);
                if (this.f40435t) {
                    interfaceC5122Z4.setValue(Boolean.valueOf(((List) interfaceC5122Z.getValue()).isEmpty()));
                    interfaceC5122Z3.setValue(null);
                    C5399s2 c5399s2 = this.f40436u;
                    c5411w = c5399s2 != null ? c5399s2.f21975c : null;
                    C5359i2 c5359i22 = (C5359i2) interfaceC5122Z2.getValue();
                    c5359i2 = c5359i22 == null ? c5399s2 != null ? c5399s2.f21974b : null : c5359i22;
                    if (c5411w == null || (m15694a = AbstractC9460y4.m15694a(c5411w)) == null) {
                        str = null;
                        C5359i2 c5359i23 = c5359i2;
                        r22 = new ArrayList();
                        Context context = this.f40437v;
                        C9256c8 c9256c8 = C9256c8.f39014a;
                        m15180k = AbstractC9053G4.m15180k(context, C9256c8.m15400j(this.f40438w), c5359i23, c5411w == null ? c5411w.f22018b : null, null, str, c5411w == null ? AbstractC9460y4.m15694a(c5411w) : null, 16);
                        ArrayList arrayList = r22;
                        c10054z3 = new C10054z3(arrayList, this.f40430C, this.f40429B, this.f40431D, interfaceC5122Z2, interfaceC5122Z, this.f40440y);
                        this.f40432q = arrayList;
                        this.f40433r = null;
                        this.f40434s = 2;
                        if (m15180k.mo5838b(c10054z3, this) != enumC2975a) {
                            list = arrayList;
                            if (list.isEmpty()) {
                                interfaceC5122Z3.setValue("Frog-Source couldn't find readable chapters.");
                            }
                            interfaceC5122Z4.setValue(Boolean.FALSE);
                        }
                        return enumC2975a;
                    }
                    C9285f7 m15102b = C9285f7.f39141n.m15102b(this.f40437v);
                    C9245b7 m15185p = AbstractC9053G4.m15185p(this.f40429B, m15694a);
                    this.f40432q = c5411w;
                    this.f40433r = c5359i2;
                    this.f40434s = 1;
                    m15446c = m15102b.m15446c(m15185p, this);
                }
                return c0900b;
            }
            if (r22 != 1) {
                if (r22 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list2 = (List) this.f40432q;
                AbstractC4759u.m7881Y(obj);
                list = list2;
                if (list.isEmpty() && ((List) interfaceC5122Z.getValue()).isEmpty()) {
                    interfaceC5122Z3.setValue("Frog-Source couldn't find readable chapters.");
                }
                interfaceC5122Z4.setValue(Boolean.FALSE);
                return c0900b;
            }
            c5359i2 = this.f40433r;
            C5411w c5411w2 = (C5411w) this.f40432q;
            AbstractC4759u.m7881Y(obj);
            c5411w = c5411w2;
            m15446c = obj;
            str = (String) m15446c;
            C5359i2 c5359i232 = c5359i2;
            r22 = new ArrayList();
            Context context2 = this.f40437v;
            C9256c8 c9256c82 = C9256c8.f39014a;
            m15180k = AbstractC9053G4.m15180k(context2, C9256c8.m15400j(this.f40438w), c5359i232, c5411w == null ? c5411w.f22018b : null, null, str, c5411w == null ? AbstractC9460y4.m15694a(c5411w) : null, 16);
            ArrayList arrayList2 = r22;
            c10054z3 = new C10054z3(arrayList2, this.f40430C, this.f40429B, this.f40431D, interfaceC5122Z2, interfaceC5122Z, this.f40440y);
            this.f40432q = arrayList2;
            this.f40433r = null;
            this.f40434s = 2;
            if (m15180k.mo5838b(c10054z3, this) != enumC2975a) {
            }
            return enumC2975a;
        } catch (CancellationException e8) {
            throw e8;
        }
    }
}
