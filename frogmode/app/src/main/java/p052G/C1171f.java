package p052G;

import java.util.concurrent.CancellationException;
import p004A3.C0113E;
import p009B0.C0292i;
import p041E6.C0900B;
import p062H0.AbstractC1383g0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p206Y.C5707d;
import p241b7.C6434f;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p350o0.C10334d;
import p432y.C12010h;
import p432y.C12019k;

/* renamed from: G.f */
/* loaded from: classes.dex */
public final class C1171f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3992q;

    /* renamed from: r */
    public final /* synthetic */ C1174i f3993r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC1383g0 f3994s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC5445l f3995t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1171f(C1174i c1174i, AbstractC1383g0 abstractC1383g0, InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3993r = c1174i;
        this.f3994s = abstractC1383g0;
        this.f3995t = (AbstractC5445l) interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1171f) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [V6.a, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1171f(this.f3993r, this.f3994s, this.f3995t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ce, code lost:
    
        if (r13 == p102L6.EnumC2975a.f10724m) goto L41;
     */
    /* JADX WARN: Type inference failed for: r6v0, types: [V6.a, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3992q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C1174i c1174i = this.f3993r;
        C12019k c12019k = c1174i.f4006z;
        C1170e c1170e = new C1170e(c1174i, this.f3994s, this.f3995t);
        this.f3992q = 1;
        c12019k.getClass();
        C10334d c10334d = (C10334d) c1170e.mo15a();
        if (c10334d != null && !c12019k.m19213A0(c10334d, c12019k.f50741H)) {
            C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(this));
            c7691l.m13310u();
            C12010h c12010h = new C12010h(c1170e, c7691l);
            C0292i c0292i = c12019k.f50737D;
            c0292i.getClass();
            C10334d c10334d2 = (C10334d) c1170e.mo15a();
            if (c10334d2 == null) {
                c7691l.mo623k(c0900b);
            } else {
                c7691l.m13312w(new C0113E(c0292i, 28, c12010h));
                C5707d c5707d = c0292i.f952a;
                int i9 = new C6434f(0, c5707d.f22632o - 1, 1).f25936n;
                if (i9 >= 0) {
                    while (true) {
                        C10334d c10334d3 = (C10334d) ((C12010h) c5707d.f22630m[i9]).f50698a.mo15a();
                        if (c10334d3 != null) {
                            C10334d m16544e = c10334d2.m16544e(c10334d3);
                            if (m16544e.equals(c10334d2)) {
                                c5707d.m9501a(i9 + 1, c12010h);
                                break;
                            }
                            if (!m16544e.equals(c10334d3)) {
                                CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                int i10 = c5707d.f22632o - 1;
                                if (i10 <= i9) {
                                    while (true) {
                                        ((C12010h) c5707d.f22630m[i9]).f50699b.mo13292o(cancellationException);
                                        if (i10 == i9) {
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                            }
                        }
                        if (i9 == 0) {
                            break;
                        }
                        i9--;
                    }
                }
                c5707d.m9501a(0, c12010h);
                if (!c12019k.f50742I) {
                    c12019k.m19214B0();
                }
            }
            obj2 = c7691l.m13309t();
        }
        obj2 = c0900b;
        return obj2 == enumC2975a ? enumC2975a : c0900b;
    }
}
