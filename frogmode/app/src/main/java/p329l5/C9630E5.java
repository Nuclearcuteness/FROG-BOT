package p329l5;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9223Z4;
import p320k5.C9273e5;
import p320k5.C9443w5;
import p320k5.EnumC9062H4;

/* renamed from: l5.E5 */
/* loaded from: classes3.dex */
public final class C9630E5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f40611q;

    /* renamed from: r */
    public int f40612r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f40613s;

    /* renamed from: t */
    public final /* synthetic */ C9132P2 f40614t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40615u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40616v;

    /* renamed from: w */
    public final /* synthetic */ boolean f40617w;

    /* renamed from: x */
    public final /* synthetic */ int f40618x;

    /* renamed from: y */
    public final /* synthetic */ C5130d0 f40619y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f40620z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9630E5(C9181U7 c9181u7, C9132P2 c9132p2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, boolean z8, int i8, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40613s = c9181u7;
        this.f40614t = c9132p2;
        this.f40615u = interfaceC5122Z;
        this.f40616v = interfaceC5122Z2;
        this.f40617w = z8;
        this.f40618x = i8;
        this.f40619y = c5130d0;
        this.f40620z = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9630E5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9630E5(this.f40613s, this.f40614t, this.f40615u, this.f40616v, this.f40617w, this.f40618x, this.f40619y, this.f40620z, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40612r;
        C9181U7 c9181u7 = this.f40613s;
        Integer num = null;
        InterfaceC5122Z interfaceC5122Z2 = this.f40616v;
        InterfaceC5122Z interfaceC5122Z3 = this.f40615u;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z3.setValue(Boolean.TRUE);
                interfaceC5122Z2.setValue(null);
                InterfaceC5122Z interfaceC5122Z4 = this.f40620z;
                C9443w5 c9443w5 = C9443w5.f39873a;
                EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
                C9132P2 c9132p2 = this.f40614t;
                this.f40611q = interfaceC5122Z4;
                this.f40612r = 1;
                Object m15677h = c9443w5.m15677h(enumC9062H4, c9132p2, this);
                if (m15677h == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC5122Z = interfaceC5122Z4;
                obj = m15677h;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5122Z = this.f40611q;
                AbstractC4759u.m7881Y(obj);
            }
            boolean z8 = this.f40617w;
            int i9 = this.f40618x;
            C5130d0 c5130d0 = this.f40619y;
            C9223Z4 c9223z4 = (C9223Z4) obj;
            c9181u7.f38640b.m15341f(c9223z4.f38871a);
            if (z8) {
                Object obj2 = c9181u7.f38641c.f37998f.get(new Integer(i9));
                Object obj3 = c9223z4.f38874d;
                if (obj2 != null) {
                    Iterable iterable = (Iterable) obj3;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            if (((C9273e5) it.next()).f39089a == c5130d0.m8389f()) {
                                break;
                            }
                        }
                    }
                }
                Iterator it2 = ((Iterable) obj3).iterator();
                if (it2.hasNext()) {
                    num = new Integer(((C9273e5) it2.next()).f39089a);
                    while (it2.hasNext()) {
                        Integer num2 = new Integer(((C9273e5) it2.next()).f39089a);
                        if (num.compareTo(num2) > 0) {
                            num = num2;
                        }
                    }
                }
                c5130d0.m8390g(num != null ? num.intValue() : 1);
            }
            interfaceC5122Z.setValue((C9223Z4) obj);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            String message = e8.getMessage();
            if (message == null) {
                message = "Movie/TV details are unavailable.";
            }
            interfaceC5122Z2.setValue(message);
        }
        interfaceC5122Z3.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
