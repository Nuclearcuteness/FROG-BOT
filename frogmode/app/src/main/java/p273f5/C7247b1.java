package p273f5;

import java.util.List;
import p039E4.C0817U;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1119A;
import p085J7.AbstractC1965l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p228a5.C5931F0;
import p228a5.C5945M0;
import p228a5.C5990j;
import p260e.C6922j;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: f5.b1 */
/* loaded from: classes3.dex */
public final class C7247b1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29466q;

    /* renamed from: r */
    public /* synthetic */ Object f29467r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f29468s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f29469t;

    /* renamed from: u */
    public final /* synthetic */ C5945M0 f29470u;

    /* renamed from: v */
    public final /* synthetic */ C5990j f29471v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f29472w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f29473x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f29474y;

    /* renamed from: z */
    public final /* synthetic */ C6922j f29475z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7247b1(C5136g0 c5136g0, C5136g0 c5136g02, C5945M0 c5945m0, C5990j c5990j, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g03, C6922j c6922j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29468s = c5136g0;
        this.f29469t = c5136g02;
        this.f29470u = c5945m0;
        this.f29471v = c5990j;
        this.f29472w = interfaceC5122Z;
        this.f29473x = interfaceC5122Z2;
        this.f29474y = c5136g03;
        this.f29475z = c6922j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7247b1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7247b1 c7247b1 = new C7247b1(this.f29468s, this.f29469t, this.f29470u, this.f29471v, this.f29472w, this.f29473x, this.f29474y, this.f29475z, interfaceC2717d);
        c7247b1.f29467r = obj;
        return c7247b1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29466q;
        C5136g0 c5136g0 = this.f29468s;
        C5136g0 c5136g02 = this.f29469t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f29467r;
                List list = AbstractC7277l1.f29576a;
                c5136g0.setValue(Boolean.TRUE);
                c5136g02.setValue(null);
                C5945M0 c5945m0 = this.f29470u;
                C5990j c5990j = this.f29471v;
                InterfaceC5122Z interfaceC5122Z = this.f29472w;
                InterfaceC5122Z interfaceC5122Z2 = this.f29473x;
                List list2 = (List) interfaceC5122Z.getValue();
                List list3 = (List) interfaceC5122Z2.getValue();
                this.f29467r = interfaceC7631D;
                this.f29466q = 1;
                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5931F0(c5990j, list3, list2, c5945m0, null), this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (C0817U) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C6922j c6922j = this.f29475z;
        boolean z8 = m7903z instanceof C0913l;
        C0900B c0900b = C0900B.f3255a;
        if (!z8) {
            C0817U c0817u = (C0817U) m7903z;
            if (c0817u.f2958c == 0) {
                String m5556e = AbstractC1965l.m4113g(EnumC3170a.f11377J0, new Object[0], null, 6).m5556e("MyAnimeList only accepts titles with a MAL id.");
                List list4 = AbstractC7277l1.f29576a;
                c5136g02.setValue(m5556e);
            } else {
                List list5 = AbstractC7277l1.f29576a;
                C5136g0 c5136g03 = this.f29474y;
                c5136g03.setValue(c0817u);
                try {
                    c6922j.m12217t0(c0817u.f2956a);
                    m7903z2 = c0900b;
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                Throwable m1988a = C0914m.m1988a(m7903z2);
                if (m1988a != null) {
                    c5136g03.setValue(null);
                    c5136g02.setValue(AbstractC3656a.m6791P(EnumC3170a.f11379K0, new Object[0], null, m1988a, null, 10).m5556e(null));
                }
            }
        }
        Throwable m1988a2 = C0914m.m1988a(m7903z);
        if (m1988a2 != null) {
            String m5556e2 = AbstractC3656a.m6793R(m1988a2, EnumC3170a.f11369F0, new Object[0], C1119A.f3913m).m5556e(null);
            List list6 = AbstractC7277l1.f29576a;
            c5136g02.setValue(m5556e2);
        }
        List list7 = AbstractC7277l1.f29576a;
        c5136g0.setValue(Boolean.FALSE);
        return c0900b;
    }
}
