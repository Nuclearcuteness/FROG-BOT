package p264e5;

import androidx.lifecycle.AbstractC6195S;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.MediaPage;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p446z4.C12438e;

/* renamed from: e5.G0 */
/* loaded from: classes3.dex */
public final class C6957G0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f27875q;

    /* renamed from: r */
    public /* synthetic */ Object f27876r;

    /* renamed from: s */
    public final /* synthetic */ long f27877s;

    /* renamed from: t */
    public final /* synthetic */ C6961I0 f27878t;

    /* renamed from: u */
    public final /* synthetic */ boolean f27879u;

    /* renamed from: v */
    public final /* synthetic */ int f27880v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6957G0(long j8, C6961I0 c6961i0, boolean z8, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27877s = j8;
        this.f27878t = c6961i0;
        this.f27879u = z8;
        this.f27880v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6957G0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6957G0 c6957g0 = new C6957G0(this.f27877s, this.f27878t, this.f27879u, this.f27880v, interfaceC2717d);
        c6957g0.f27876r = obj;
        return c6957g0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(1:(1:(12:5|6|7|8|9|(2:11|(2:13|(3:15|(2:19|(1:21))|22)))|23|(2:25|(2:27|(3:29|(1:31)(1:33)|32))(1:34))|36|(1:38)|39|40)(2:44|45))(1:46))(2:64|(1:66))|47|(3:49|(1:52)|53)(1:63)|54|55|56|(10:59|8|9|(0)|23|(0)|36|(0)|39|40)|58|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0088, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0084, code lost:
    
        r0 = r13;
        r13 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0042, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r9, r12) == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016a  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        DiscoverFilters discoverFilters;
        Object m7903z;
        boolean z8;
        int i8;
        Throwable m1988a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f27875q;
        boolean z9 = true;
        C6961I0 c6961i0 = this.f27878t;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f27876r;
            long j8 = this.f27877s;
            if (j8 > 0) {
                this.f27876r = interfaceC7631D;
                this.f27875q = 1;
            }
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                discoverFilters = (DiscoverFilters) this.f27876r;
                try {
                    AbstractC4759u.m7881Y(obj);
                    m7903z = (C6945A0) obj;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    m7903z = AbstractC4759u.m7903z(th2);
                    z8 = m7903z instanceof C0913l;
                    i8 = this.f27880v;
                    if (!z8) {
                    }
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    if (i8 == c6961i0.f27921M) {
                    }
                    return C0900B.f3255a;
                }
                z8 = m7903z instanceof C0913l;
                i8 = this.f27880v;
                if (!z8) {
                    C6945A0 c6945a0 = (C6945A0) m7903z;
                    if (i8 == c6961i0.f27921M) {
                        MediaPage mediaPage = c6945a0.f27811a;
                        c6961i0.f27919K = mediaPage.getPage();
                        c6961i0.f27920L = mediaPage.getHasNextPage();
                        Integer num = new Integer(mediaPage.getTotal());
                        C9528m0 c9528m0 = c6961i0.f27942v;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, num);
                        c6961i0.f27936p.m15772i(discoverFilters);
                        c6961i0.f27916H = c6945a0.f27812b;
                        c6961i0.f27931k.m15772i(c6945a0.f27813c);
                        C3531v c3531v = new C3531v(mediaPage.getItems());
                        C9528m0 c9528m02 = c6961i0.f27934n;
                        c9528m02.getClass();
                        c9528m02.m15773k(null, c3531v);
                        if (!c6961i0.f27922b) {
                            if (mediaPage.getItems().isEmpty() && !((Boolean) ((C9528m0) C2880c2.f10135L.f40064m).getValue()).booleanValue()) {
                                C12438e c12438e = C12438e.f52436a;
                                if (C12438e.m19668c() != null) {
                                    AbstractC7635F.m13243x(AbstractC6195S.m10581j(c6961i0), null, null, new C6955F0(c6961i0, null), 3);
                                }
                            }
                            Boolean bool = Boolean.FALSE;
                            C9528m0 c9528m03 = c6961i0.f27946z;
                            c9528m03.getClass();
                            c9528m03.m15773k(null, bool);
                        }
                    }
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    if (m1988a instanceof CancellationException) {
                        throw m1988a;
                    }
                    if (i8 == c6961i0.f27921M) {
                        c6961i0.f27931k.m15772i(null);
                        C3529t c3529t = new C3529t(AbstractC3656a.m6793R(m1988a, AbstractC7049p.m12354c1(discoverFilters.getQuery()) ? EnumC3170a.f11432u : EnumC3170a.f11440y, new Object[0], AbstractC1125G.m2225d0(new C0911j("filters", new Integer(discoverFilters.getActiveCount())))));
                        C9528m0 c9528m04 = c6961i0.f27934n;
                        c9528m04.getClass();
                        c9528m04.m15773k(null, c3529t);
                    }
                }
                if (i8 == c6961i0.f27921M) {
                    Boolean bool2 = Boolean.FALSE;
                    C9528m0 c9528m05 = c6961i0.f27938r;
                    c9528m05.getClass();
                    c9528m05.m15773k(null, bool2);
                }
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        boolean z10 = c6961i0.f27934n.getValue() instanceof C3531v;
        boolean z11 = this.f27879u;
        if (z10) {
            if (c6961i0.f27922b && !z11) {
                z9 = false;
            }
            Boolean valueOf = Boolean.valueOf(z9);
            C9528m0 c9528m06 = c6961i0.f27938r;
            c9528m06.getClass();
            c9528m06.m15773k(null, valueOf);
        } else {
            C3530u c3530u = C3530u.f12819a;
            C9528m0 c9528m07 = c6961i0.f27934n;
            c9528m07.getClass();
            c9528m07.m15773k(null, c3530u);
        }
        DiscoverFilters m12260k = c6961i0.m12260k();
        this.f27876r = m12260k;
        this.f27875q = 2;
        Object m12245e = C6961I0.m12245e(c6961i0, m12260k, z11, this);
        if (m12245e != enumC2975a) {
            discoverFilters = m12260k;
            obj = m12245e;
            m7903z = (C6945A0) obj;
            z8 = m7903z instanceof C0913l;
            i8 = this.f27880v;
            if (!z8) {
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
            }
            if (i8 == c6961i0.f27921M) {
            }
            return C0900B.f3255a;
        }
        return enumC2975a;
    }
}
