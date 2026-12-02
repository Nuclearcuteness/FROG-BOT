package p193W4;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0917p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;

/* renamed from: W4.D1 */
/* loaded from: classes3.dex */
public final class C5258D1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21197q;

    /* renamed from: r */
    public /* synthetic */ Object f21198r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21199s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f21200t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f21201u;

    /* renamed from: v */
    public final /* synthetic */ Context f21202v;

    /* renamed from: w */
    public final /* synthetic */ C5274J f21203w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f21204x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f21205y;

    /* renamed from: z */
    public final /* synthetic */ C5130d0 f21206z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258D1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, Context context, C5274J c5274j, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21199s = interfaceC5122Z;
        this.f21200t = interfaceC5122Z2;
        this.f21201u = interfaceC5122Z3;
        this.f21202v = context;
        this.f21203w = c5274j;
        this.f21204x = interfaceC5122Z4;
        this.f21205y = interfaceC5122Z5;
        this.f21206z = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5258D1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5258D1 c5258d1 = new C5258D1(this.f21199s, this.f21200t, this.f21201u, this.f21202v, this.f21203w, this.f21204x, this.f21205y, this.f21206z, interfaceC2717d);
        c5258d1.f21198r = obj;
        return c5258d1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [E6.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18, types: [E6.p] */
    /* JADX WARN: Type inference failed for: r2v2, types: [E6.p] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        ?? r22;
        Object m13216H;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21197q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f21199s;
        InterfaceC2717d interfaceC2717d = null;
        InterfaceC5122Z interfaceC5122Z2 = this.f21201u;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
            r22 = i8;
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i9 = AbstractC5343e2.f21676c;
            ?? r23 = (C0917p) interfaceC5122Z.getValue();
            if (r23 != 0) {
                InterfaceC5122Z interfaceC5122Z3 = this.f21200t;
                interfaceC5122Z2.setValue("SAVING 0/" + ((List) interfaceC5122Z3.getValue()).size());
                Context context = this.f21202v;
                C12470D c12470d = C5268H.f21283a;
                C5379n2 c5379n2 = (C5379n2) r23.f3278m;
                C5359i2 c5359i2 = (C5359i2) r23.f3279n;
                C5411w c5411w = (C5411w) r23.f3280o;
                List list = (List) interfaceC5122Z3.getValue();
                C5255C1 c5255c1 = new C5255C1(interfaceC5122Z2, interfaceC2717d, 0);
                this.f21198r = r23;
                this.f21197q = 1;
                m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5265G(list, context, c5379n2, c5359i2, c5411w, c5255c1, null), this);
                i8 = r23;
                if (m13216H == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r24 = (C0917p) this.f21198r;
        AbstractC4759u.m7881Y(obj);
        m13216H = obj;
        i8 = r24;
        m7903z = (List) m13216H;
        r22 = i8;
        if (!(m7903z instanceof C0913l)) {
            int i10 = AbstractC5343e2.f21676c;
            C5411w c5411w2 = (C5411w) this.f21204x.getValue();
            if (AbstractC5444k.m9023c(c5411w2 != null ? c5411w2.f22018b : null, ((C5411w) r22.f3280o).f22018b)) {
                this.f21205y.setValue(Boolean.TRUE);
            }
            C5379n2 c5379n22 = (C5379n2) r22.f3278m;
            C5359i2 c5359i22 = (C5359i2) r22.f3279n;
            C5411w c5411w3 = (C5411w) r22.f3280o;
            C5274J c5274j = this.f21203w;
            c5274j.m8794h(c5379n22, c5359i22, c5411w3);
            if (!c5274j.m8793g(c5379n22.f21844a)) {
                c5274j.m8800n(c5379n22);
            }
            C5130d0 c5130d0 = this.f21206z;
            AbstractC5343e2.m8830o(c5130d0, c5130d0.m8389f() + 1);
            interfaceC5122Z2.setValue("SAVED OFFLINE ✓");
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            String message = m1988a.getMessage();
            if (message == null) {
                message = "Download failed";
            }
            int i11 = AbstractC5343e2.f21676c;
            interfaceC5122Z2.setValue(message);
        }
        int i12 = AbstractC5343e2.f21676c;
        interfaceC5122Z.setValue(null);
        return c0900b;
    }
}
