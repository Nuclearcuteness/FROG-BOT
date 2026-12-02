package p219Z4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p057G4.C1249G;
import p057G4.C1259Q;
import p057G4.C1285n;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.C3172c;
import p140Q3.AbstractC3656a;
import p150R4.C3859a1;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p193W4.C5271I;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: Z4.v */
/* loaded from: classes3.dex */
public final class C5838v extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23026q;

    /* renamed from: r */
    public final /* synthetic */ C5841y f23027r;

    /* renamed from: s */
    public final /* synthetic */ C1285n f23028s;

    /* renamed from: t */
    public final /* synthetic */ String f23029t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5838v(C5841y c5841y, C1285n c1285n, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23027r = c5841y;
        this.f23028s = c1285n;
        this.f23029t = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5838v) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5838v(this.f23027r, this.f23028s, this.f23029t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23026q;
        C0900B c0900b = C0900B.f3255a;
        String str = this.f23029t;
        C1285n c1285n = this.f23028s;
        C5841y c5841y = this.f23027r;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    c5841y.m9625j();
                    String str2 = c1285n.f4405b;
                    int i9 = c1285n.f4406c;
                    String str3 = this.f23029t;
                    C3859a1 c3859a1 = new C3859a1(c5841y, 7, c1285n);
                    C5841y c5841y2 = this.f23027r;
                    C5271I c5271i = new C5271I(1, c5841y2, C5841y.class, "awaitLocalConfirm", "awaitLocalConfirm(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 6);
                    C5837u c5837u = new C5837u(c5841y2, str, null);
                    this.f23026q = 1;
                    Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C1249G(str2, i9, str3, c3859a1, c5271i, c5837u, null), this);
                    if (m13216H != enumC2975a) {
                        m13216H = c0900b;
                    }
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C9528m0 c9528m0 = c5841y.f23035b;
                C5831o c5831o = new C5831o(c1285n.f4404a, C5841y.m9622g(c5841y, str));
                c9528m0.getClass();
                c9528m0.m15773k(null, c5831o);
                C3057n0.m5402f(C3057n0.f11008a, "pairing", "pairing.phone_linked", AbstractC1125G.m2225d0(new C0911j("service", str)), 8);
                c5841y.f23039f = null;
                c5841y.f23040g = null;
                return c0900b;
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e8) {
                String str4 = c1285n.f4405b;
                int i10 = c1285n.f4406c;
                Integer num = new Integer(i10);
                List m7953x = AbstractC4802a.m7953x();
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m7953x, 10));
                Iterator it = m7953x.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((C0911j) it.next()).f3269n);
                }
                C1259Q m8109o = AbstractC4881d.m8109o(e8, str4, num, arrayList);
                C9528m0 c9528m02 = c5841y.f23035b;
                C3172c c3172c = m8109o.f4357a;
                AbstractC3656a.m6790O(c3172c, e8, AbstractC1125G.m2226e0(new C0911j("host", c1285n.f4405b), new C0911j("port", new Integer(i10)), new C0911j("name", c1285n.f4404a)));
                C5830n c5830n = new C5830n(c3172c);
                c9528m02.getClass();
                c9528m02.m15773k(null, c5830n);
                c5841y.f23039f = null;
                c5841y.f23040g = null;
                return c0900b;
            }
        } catch (Throwable th) {
            c5841y.f23039f = null;
            c5841y.f23040g = null;
            throw th;
        }
    }
}
