package p329l5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p241b7.AbstractC6437i;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.C9080J4;
import p320k5.C9089K4;
import p320k5.C9144Q5;
import p320k5.C9181U7;
import p320k5.C9196W4;
import p320k5.EnumC9266d8;
import p339m6.InterfaceFutureC10167G;
import p396t3.C11122w;

/* renamed from: l5.c6 */
/* loaded from: classes3.dex */
public final class C9848c6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C9181U7 f41913A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f41914B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f41915C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f41916D;

    /* renamed from: E */
    public final /* synthetic */ C5130d0 f41917E;

    /* renamed from: q */
    public C9144Q5 f41918q;

    /* renamed from: r */
    public int f41919r;

    /* renamed from: s */
    public /* synthetic */ Object f41920s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceFutureC10167G f41921t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41922u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41923v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f41924w;

    /* renamed from: x */
    public final /* synthetic */ C5132e0 f41925x;

    /* renamed from: y */
    public final /* synthetic */ C9196W4 f41926y;

    /* renamed from: z */
    public final /* synthetic */ C9080J4 f41927z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9848c6(InterfaceFutureC10167G interfaceFutureC10167G, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5132e0 c5132e0, C9196W4 c9196w4, C9080J4 c9080j4, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41921t = interfaceFutureC10167G;
        this.f41922u = interfaceC5122Z;
        this.f41923v = interfaceC5122Z2;
        this.f41924w = interfaceC5122Z3;
        this.f41925x = c5132e0;
        this.f41926y = c9196w4;
        this.f41927z = c9080j4;
        this.f41913A = c9181u7;
        this.f41914B = interfaceC5122Z4;
        this.f41915C = interfaceC5122Z5;
        this.f41916D = interfaceC5122Z6;
        this.f41917E = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9848c6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9848c6 c9848c6 = new C9848c6(this.f41921t, this.f41922u, this.f41923v, this.f41924w, this.f41925x, this.f41926y, this.f41927z, this.f41913A, this.f41914B, this.f41915C, this.f41916D, this.f41917E, interfaceC2717d);
        c9848c6.f41920s = obj;
        return c9848c6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x004f, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(6000, r21) == r2) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00f1  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9144Q5 c9144q5;
        C9144Q5 c9144q52;
        Object m7903z;
        C11122w c11122w;
        C9144Q5 c9144q53;
        C4662M mo5676O0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41919r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f41924w;
        InterfaceC5122Z interfaceC5122Z2 = this.f41922u;
        InterfaceC5122Z interfaceC5122Z3 = this.f41923v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f41920s;
            c9144q5 = (C9144Q5) interfaceC5122Z2.getValue();
            if (c9144q5 != null) {
                this.f41920s = interfaceC7631D;
                this.f41918q = c9144q5;
                this.f41919r = 1;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9144q53 = (C9144Q5) this.f41920s;
            AbstractC4759u.m7881Y(obj);
            c9144q52 = c9144q53;
            if (!AbstractC6437i.m11035k(interfaceC5122Z3)) {
                String url = c9144q52.m15279c().getUrl();
                long m8391f = this.f41925x.m8391f();
                AbstractC6437i.m11039o(this.f41926y, this.f41927z, this.f41913A, interfaceC5122Z2, this.f41923v, this.f41925x, this.f41914B, interfaceC5122Z, this.f41915C, this.f41916D, this.f41917E, c9144q52, url, m8391f < 0 ? 0L : m8391f, "Startup timed out", EnumC9266d8.f39059t);
            }
            return c0900b;
        }
        C9144Q5 c9144q54 = this.f41918q;
        AbstractC4759u.m7881Y(obj);
        c9144q5 = c9144q54;
        if (!AbstractC6437i.m11035k(interfaceC5122Z3) && c9144q5.m15279c().isProgressive()) {
            List list = ((C9089K4) interfaceC5122Z.getValue()).f38141a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!AbstractC5444k.m9023c(((C9144Q5) it.next()).f38432a.f39042a, c9144q5.f38432a.f39042a)) {
                        break;
                    }
                }
            }
            InterfaceFutureC10167G interfaceFutureC10167G = this.f41921t;
            if (interfaceFutureC10167G.isDone()) {
                try {
                    m7903z = (C11122w) interfaceFutureC10167G.get();
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                c11122w = (C11122w) m7903z;
            } else {
                c11122w = null;
            }
            if (AbstractC5444k.m9023c((c11122w == null || (mo5676O0 = c11122w.mo5676O0()) == null) ? null : mo5676O0.f18120a, c9144q5.m15279c().getUrl()) && c11122w.mo5700b() == 2) {
                this.f41920s = c9144q5;
                this.f41918q = null;
                this.f41919r = 2;
                if (AbstractC7635F.m13231l(4000L, this) != enumC2975a) {
                    c9144q53 = c9144q5;
                    c9144q52 = c9144q53;
                    if (!AbstractC6437i.m11035k(interfaceC5122Z3)) {
                    }
                    return c0900b;
                }
                return enumC2975a;
            }
        }
        c9144q52 = c9144q5;
        if (!AbstractC6437i.m11035k(interfaceC5122Z3)) {
        }
        return c0900b;
    }
}
