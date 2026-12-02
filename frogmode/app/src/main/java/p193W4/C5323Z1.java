package p193W4;

import android.content.Context;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0917p;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p357o7.ExecutorC10362d;

/* renamed from: W4.Z1 */
/* loaded from: classes3.dex */
public final class C5323Z1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f21548A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f21549B;

    /* renamed from: C */
    public final /* synthetic */ C5130d0 f21550C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f21551D;

    /* renamed from: E */
    public final /* synthetic */ InterfaceC5122Z f21552E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f21553F;

    /* renamed from: G */
    public final /* synthetic */ Context f21554G;

    /* renamed from: H */
    public final /* synthetic */ C5130d0 f21555H;

    /* renamed from: q */
    public Object f21556q;

    /* renamed from: r */
    public Object f21557r;

    /* renamed from: s */
    public C5379n2 f21558s;

    /* renamed from: t */
    public int f21559t;

    /* renamed from: u */
    public /* synthetic */ Object f21560u;

    /* renamed from: v */
    public final /* synthetic */ C5274J f21561v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f21562w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f21563x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f21564y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f21565z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5323Z1(C5274J c5274j, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, InterfaceC5122Z interfaceC5122Z9, Context context, C5130d0 c5130d02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21561v = c5274j;
        this.f21562w = interfaceC5122Z;
        this.f21563x = interfaceC5122Z2;
        this.f21564y = interfaceC5122Z3;
        this.f21565z = interfaceC5122Z4;
        this.f21548A = interfaceC5122Z5;
        this.f21549B = interfaceC5122Z6;
        this.f21550C = c5130d0;
        this.f21551D = interfaceC5122Z7;
        this.f21552E = interfaceC5122Z8;
        this.f21553F = interfaceC5122Z9;
        this.f21554G = context;
        this.f21555H = c5130d02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5323Z1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5323Z1 c5323z1 = new C5323Z1(this.f21561v, this.f21562w, this.f21563x, this.f21564y, this.f21565z, this.f21548A, this.f21549B, this.f21550C, this.f21551D, this.f21552E, this.f21553F, this.f21554G, this.f21555H, interfaceC2717d);
        c5323z1.f21560u = obj;
        return c5323z1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0160  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5379n2 c5379n2;
        C5379n2 c5379n22;
        Object m13216H;
        C5359i2 c5359i2;
        C5411w c5411w;
        C5379n2 c5379n23;
        C5359i2 c5359i22;
        C5411w c5411w2;
        Object m13216H2;
        Object m7903z;
        Throwable m1988a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21559t;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f21564y;
        InterfaceC5122Z interfaceC5122Z2 = this.f21563x;
        C5130d0 c5130d0 = this.f21555H;
        InterfaceC5122Z interfaceC5122Z3 = this.f21553F;
        C5274J c5274j = this.f21561v;
        InterfaceC5122Z interfaceC5122Z4 = this.f21562w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f21560u;
            C1157z c1157z = C1157z.f3959m;
            int i9 = AbstractC5343e2.f21676c;
            interfaceC5122Z4.setValue(c1157z);
            interfaceC5122Z2.setValue(null);
            interfaceC5122Z.setValue(Boolean.FALSE);
            if (((C0917p) this.f21565z.getValue()) == null) {
                this.f21548A.setValue(null);
            }
            C5411w c5411w3 = (C5411w) this.f21549B.getValue();
            if (c5411w3 != null) {
                c5274j.getClass();
                this.f21550C.m8390g(c5274j.f21300a.getInt(AbstractC5147m.m8427F("page_", AbstractC3487a.m6337i0(c5411w3.f22018b.hashCode(), 16)), 0));
                C5359i2 c5359i23 = (C5359i2) this.f21551D.getValue();
                if (c5359i23 != null && (c5379n2 = (C5379n2) this.f21552E.getValue()) != null) {
                    AbstractC5343e2.m8829n(interfaceC5122Z3, true);
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C5320Y1 c5320y1 = new C5320Y1(this.f21554G, c5379n2, c5359i23, c5411w3, null);
                    c5379n22 = c5379n2;
                    this.f21560u = interfaceC7631D;
                    this.f21556q = c5411w3;
                    this.f21557r = c5359i23;
                    this.f21558s = c5379n22;
                    this.f21559t = 1;
                    m13216H = AbstractC7635F.m13216H(executorC10362d, c5320y1, this);
                    if (m13216H != enumC2975a) {
                        c5359i2 = c5359i23;
                        c5411w = c5411w3;
                    }
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5379n23 = (C5379n2) this.f21557r;
            c5359i22 = (C5359i2) this.f21556q;
            c5411w2 = (C5411w) this.f21560u;
            try {
                AbstractC4759u.m7881Y(obj);
                c5359i2 = c5359i22;
                c5379n22 = c5379n23;
                m13216H2 = obj;
                try {
                    m7903z = (List) m13216H2;
                } catch (Throwable th) {
                    th = th;
                    c5379n23 = c5379n22;
                    c5359i22 = c5359i2;
                    c5359i2 = c5359i22;
                    c5379n22 = c5379n23;
                    m7903z = AbstractC4759u.m7903z(th);
                    if (!(m7903z instanceof C0913l)) {
                    }
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    AbstractC5343e2.m8829n(interfaceC5122Z3, false);
                    return c0900b;
                }
            } catch (Throwable th2) {
                th = th2;
                c5359i2 = c5359i22;
                c5379n22 = c5379n23;
                m7903z = AbstractC4759u.m7903z(th);
                if (!(m7903z instanceof C0913l)) {
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                AbstractC5343e2.m8829n(interfaceC5122Z3, false);
                return c0900b;
            }
            if (!(m7903z instanceof C0913l)) {
                int i10 = AbstractC5343e2.f21676c;
                interfaceC5122Z4.setValue((List) m7903z);
                c5274j.m8795i(c5379n22, c5359i2, c5411w2);
                AbstractC5343e2.m8830o(c5130d0, c5130d0.m8389f() + 1);
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                if (m1988a instanceof CancellationException) {
                    throw m1988a;
                }
                String message = m1988a.getMessage();
                if (message == null) {
                    message = "Pages unavailable";
                }
                int i11 = AbstractC5343e2.f21676c;
                interfaceC5122Z2.setValue(message);
            }
            AbstractC5343e2.m8829n(interfaceC5122Z3, false);
            return c0900b;
        }
        C5379n2 c5379n24 = this.f21558s;
        c5359i2 = (C5359i2) this.f21557r;
        c5411w = (C5411w) this.f21556q;
        AbstractC4759u.m7881Y(obj);
        c5379n22 = c5379n24;
        m13216H = obj;
        List list = (List) m13216H;
        if (!list.isEmpty()) {
            int i12 = AbstractC5343e2.f21676c;
            interfaceC5122Z4.setValue(list);
            interfaceC5122Z.setValue(Boolean.TRUE);
            AbstractC5343e2.m8829n(interfaceC5122Z3, false);
            c5274j.m8795i(c5379n22, c5359i2, c5411w);
            AbstractC5343e2.m8830o(c5130d0, c5130d0.m8389f() + 1);
            return c0900b;
        }
        try {
            C5257D0 c5257d0 = C5257D0.f21180a;
            this.f21560u = c5411w;
            this.f21556q = c5359i2;
            this.f21557r = c5379n22;
            this.f21558s = null;
            this.f21559t = 2;
            m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5397s0(c5359i2, c5411w, null), this);
        } catch (Throwable th3) {
            th = th3;
            c5379n23 = c5379n22;
            c5359i22 = c5359i2;
            c5411w2 = c5411w;
            c5359i2 = c5359i22;
            c5379n22 = c5379n23;
            m7903z = AbstractC4759u.m7903z(th);
            if (!(m7903z instanceof C0913l)) {
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
            }
            AbstractC5343e2.m8829n(interfaceC5122Z3, false);
            return c0900b;
        }
        if (m13216H2 != enumC2975a) {
            c5411w2 = c5411w;
            m7903z = (List) m13216H2;
            if (!(m7903z instanceof C0913l)) {
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
            }
            AbstractC5343e2.m8829n(interfaceC5122Z3, false);
            return c0900b;
        }
        return enumC2975a;
    }
}
