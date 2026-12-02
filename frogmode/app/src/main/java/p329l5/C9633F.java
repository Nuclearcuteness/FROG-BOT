package p329l5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9375p0;
import p320k5.C8994A;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9237b;
import p320k5.C9278f0;

/* renamed from: l5.F */
/* loaded from: classes3.dex */
public final class C9633F extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f40627A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f40628B;

    /* renamed from: C */
    public final /* synthetic */ C5130d0 f40629C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f40630D;

    /* renamed from: E */
    public final /* synthetic */ C5130d0 f40631E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f40632F;

    /* renamed from: q */
    public int f40633q;

    /* renamed from: r */
    public /* synthetic */ Object f40634r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40635s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40636t;

    /* renamed from: u */
    public final /* synthetic */ C9132P2 f40637u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f40638v;

    /* renamed from: w */
    public final /* synthetic */ C9181U7 f40639w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f40640x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f40641y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f40642z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9633F(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C9132P2 c9132p2, C5130d0 c5130d0, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z8, C5130d0 c5130d03, InterfaceC5122Z interfaceC5122Z9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40635s = interfaceC5122Z;
        this.f40636t = interfaceC5122Z2;
        this.f40637u = c9132p2;
        this.f40638v = c5130d0;
        this.f40639w = c9181u7;
        this.f40640x = interfaceC5122Z3;
        this.f40641y = interfaceC5122Z4;
        this.f40642z = interfaceC5122Z5;
        this.f40627A = interfaceC5122Z6;
        this.f40628B = interfaceC5122Z7;
        this.f40629C = c5130d02;
        this.f40630D = interfaceC5122Z8;
        this.f40631E = c5130d03;
        this.f40632F = interfaceC5122Z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9633F) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9633F c9633f = new C9633F(this.f40635s, this.f40636t, this.f40637u, this.f40638v, this.f40639w, this.f40640x, this.f40641y, this.f40642z, this.f40627A, this.f40628B, this.f40629C, this.f40630D, this.f40631E, this.f40632F, interfaceC2717d);
        c9633f.f40634r = obj;
        return c9633f;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40633q;
        C9132P2 c9132p2 = this.f40637u;
        C5130d0 c5130d0 = this.f40638v;
        InterfaceC5122Z interfaceC5122Z = this.f40636t;
        InterfaceC5122Z interfaceC5122Z2 = this.f40635s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z2.setValue(Boolean.TRUE);
                interfaceC5122Z.setValue(null);
                C9278f0 c9278f0 = C9278f0.f39110a;
                int m8389f = c5130d0.m8389f();
                this.f40633q = 1;
                obj = AbstractC7635F.m13230k(new C8994A(c9132p2, m8389f, null), this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (C9237b) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            C9237b c9237b = (C9237b) m7903z;
            if (c5130d0.m8389f() == 0) {
                String str = c9237b.f38938a;
                boolean m12354c1 = AbstractC7049p.m12354c1(str);
                InterfaceC5122Z interfaceC5122Z3 = this.f40640x;
                if (m12354c1) {
                    str = (String) interfaceC5122Z3.getValue();
                }
                interfaceC5122Z3.setValue(str);
                String str2 = c9237b.f38939b;
                boolean m12354c12 = AbstractC7049p.m12354c1(str2);
                InterfaceC5122Z interfaceC5122Z4 = this.f40641y;
                if (m12354c12) {
                    str2 = (String) interfaceC5122Z4.getValue();
                }
                interfaceC5122Z4.setValue(str2);
                this.f40642z.setValue(c9237b.f38945h);
                this.f40627A.setValue(c9237b.f38946i);
                this.f40628B.setValue(c9237b.f38947j);
            }
            C5130d0 c5130d02 = this.f40629C;
            c5130d02.m8390g(Math.max(c5130d02.m8389f(), c9237b.f38941d));
            int m8389f2 = c5130d0.m8389f();
            ArrayList arrayList = c9237b.f38942e;
            InterfaceC5122Z interfaceC5122Z5 = this.f40630D;
            interfaceC5122Z5.setValue(AbstractC9375p0.m15596g(m8389f2 == 0 ? AbstractC1147p.m2318d1(arrayList, c9132p2) : AbstractC1147p.m2317c1((List) interfaceC5122Z5.getValue(), arrayList)));
            this.f40631E.m8390g(c9237b.f38943f);
            this.f40632F.setValue(Boolean.valueOf(c9237b.f38944g));
            this.f40639w.f38640b.m15342g(arrayList);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            String message = m1988a.getMessage();
            if (message == null) {
                message = "The creator page could not be loaded.";
            }
            interfaceC5122Z.setValue(message);
        }
        interfaceC5122Z2.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
