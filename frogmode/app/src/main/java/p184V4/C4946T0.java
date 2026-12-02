package p184V4;

import android.os.SystemClock;
import com.anilili.data.model.HomeCollections;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.C1120B;
import p058G5.AbstractC1302e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.AbstractC3528s;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7628B0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p322k7.C9528m0;

/* renamed from: V4.T0 */
/* loaded from: classes.dex */
public final class C4946T0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f19865q;

    /* renamed from: r */
    public int f19866r;

    /* renamed from: s */
    public /* synthetic */ Object f19867s;

    /* renamed from: t */
    public final /* synthetic */ boolean f19868t;

    /* renamed from: u */
    public final /* synthetic */ C4954X0 f19869u;

    /* renamed from: v */
    public final /* synthetic */ int f19870v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4946T0(boolean z8, C4954X0 c4954x0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19868t = z8;
        this.f19869u = c4954x0;
        this.f19870v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4946T0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4946T0 c4946t0 = new C4946T0(this.f19868t, this.f19869u, this.f19870v, interfaceC2717d);
        c4946t0.f19867s = obj;
        return c4946t0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:152|(1:164)(1:156)|(1:158)(1:163)|(2:159|160)|(2:162|37)|69|70|71|(1:73)|74|75|(1:77)(1:134)|78|(3:(2:81|(1:83))|26|(5:28|29|(3:31|(1:35)|19)|20|21)(2:38|(1:40)(2:41|42)))(32:(1:85)|86|87|88|(2:91|89)|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|(1:114)|115|116|(4:118|(1:122)|17|13)|14|15)|37) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:152|(1:164)(1:156)|(1:158)(1:163)|159|160|(2:162|37)|69|70|71|(1:73)|74|75|(1:77)(1:134)|78|(3:(2:81|(1:83))|26|(5:28|29|(3:31|(1:35)|19)|20|21)(2:38|(1:40)(2:41|42)))(32:(1:85)|86|87|88|(2:91|89)|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|(1:114)|115|116|(4:118|(1:122)|17|13)|14|15)|37) */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x024a, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r0, r5, r21) == r2) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0273, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0274, code lost:
    
        r18 = r3;
        r19 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x026f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0270, code lost:
    
        r19 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0262, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x026c, code lost:
    
        r18 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x013b, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r0, r5, r21) == r2) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x02ce, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r0, r5, r21) == r2) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0308, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r5, r6, r21) == r2) goto L154;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010e A[Catch: all -> 0x00e0, Exception -> 0x00e3, TRY_LEAVE, TryCatch #0 {all -> 0x00e0, blocks: (B:26:0x0104, B:28:0x010e, B:38:0x014d, B:40:0x0153, B:41:0x0154, B:42:0x015b, B:46:0x0279, B:73:0x00dc, B:81:0x00f5, B:85:0x015e, B:91:0x017c, B:146:0x00d2), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014d A[Catch: all -> 0x00e0, Exception -> 0x00e3, TRY_ENTER, TryCatch #0 {all -> 0x00e0, blocks: (B:26:0x0104, B:28:0x010e, B:38:0x014d, B:40:0x0153, B:41:0x0154, B:42:0x015b, B:46:0x0279, B:73:0x00dc, B:81:0x00f5, B:85:0x015e, B:91:0x017c, B:146:0x00d2), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dc A[Catch: all -> 0x00e0, Exception -> 0x00e3, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e0, blocks: (B:26:0x0104, B:28:0x010e, B:38:0x014d, B:40:0x0153, B:41:0x0154, B:42:0x015b, B:46:0x0279, B:73:0x00dc, B:81:0x00f5, B:85:0x015e, B:91:0x017c, B:146:0x00d2), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015c  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long j8;
        long j9;
        InterfaceC7692l0 m13243x;
        Object m13218J;
        Throwable th;
        C0900B c0900b;
        Object m7903z;
        Throwable m1988a;
        long j10;
        HomeCollections homeCollections;
        StringBuilder sb;
        C9528m0 c9528m0;
        Boolean bool;
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19866r;
        C0900B c0900b2 = C0900B.f3255a;
        int i9 = this.f19870v;
        boolean z8 = this.f19868t;
        C4954X0 c4954x0 = this.f19869u;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        switch (i8) {
            case 0:
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f19867s;
                C3057n0.f11008a.m5415e("Home load start force=" + z8);
                j9 = SystemClock.elapsedRealtime();
                if (z8 && (c4954x0.f19909c.getValue() instanceof C3531v)) {
                    Boolean bool2 = Boolean.TRUE;
                    j8 = 550;
                    C9528m0 c9528m02 = c4954x0.f19915i;
                    c9528m02.getClass();
                    c9528m02.m15773k(null, bool2);
                } else {
                    j8 = 550;
                    C9528m0 c9528m03 = c4954x0.f19909c;
                    C3530u c3530u = C3530u.f12819a;
                    c9528m03.getClass();
                    c9528m03.m15773k(null, c3530u);
                }
                m13243x = !z8 ? AbstractC7635F.m13243x(interfaceC7631D, null, null, new C4942R0(i9, c4954x0, null), 3) : null;
                try {
                    C4944S0 c4944s0 = new C4944S0(c4954x0, z8, null);
                    this.f19867s = m13243x;
                    this.f19865q = j9;
                    this.f19866r = 1;
                    m13218J = AbstractC7635F.m13218J(15000L, c4944s0, this);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        homeCollections = (HomeCollections) (!(m7903z instanceof C0913l) ? null : m7903z);
                        if (homeCollections != null) {
                        }
                    } catch (Exception e3) {
                        e = e3;
                        c0900b = c0900b2;
                        AbstractC1302e.m2715Y(e);
                        C9528m0 c9528m04 = c4954x0.f19909c;
                        C3529t c3529t = new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11434v, new Object[0], AbstractC1125G.m2225d0(new C0911j("forced", Boolean.valueOf(z8)))));
                        c9528m04.getClass();
                        c9528m04.m15773k(null, c3529t);
                        if (i9 == c4954x0.f19918l) {
                        }
                        AbstractC3528s.m6509a();
                        return c0900b;
                    }
                    return enumC2975a;
                }
                if (m13218J == enumC2975a) {
                    return enumC2975a;
                }
                m7903z = (HomeCollections) m13218J;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC1302e.m2715Y(m1988a);
                }
                homeCollections = (HomeCollections) (!(m7903z instanceof C0913l) ? null : m7903z);
                if (homeCollections != null) {
                    if (m13243x != null) {
                        this.f19867s = m7903z;
                        this.f19865q = j9;
                        this.f19866r = 2;
                        if (m13243x.mo13201F(this) == enumC2975a) {
                        }
                    }
                    if (c4954x0.f19909c.getValue() instanceof C3531v) {
                        Throwable m1988a2 = C0914m.m1988a(m7903z);
                        if (m1988a2 != null) {
                            throw m1988a2;
                        }
                        throw new IllegalStateException("Home request timed out. Check the connection and try again.");
                    }
                    c4954x0.m8205h(false);
                    if (i9 == c4954x0.f19918l) {
                        long elapsedRealtime = SystemClock.elapsedRealtime() - j9;
                        if (((Boolean) c4954x0.f19915i.getValue()).booleanValue() && elapsedRealtime < j8) {
                            C7628B0 c7628b0 = C7628B0.f31440n;
                            C4939P0 c4939p0 = new C4939P0(elapsedRealtime, null);
                            this.f19867s = c0900b2;
                            this.f19866r = 3;
                            break;
                        }
                        C9528m0 c9528m05 = c4954x0.f19915i;
                        Boolean bool3 = Boolean.FALSE;
                        c9528m05.getClass();
                        c9528m05.m15773k(null, bool3);
                    }
                    AbstractC3528s.m6509a();
                    return c0900b2;
                }
                if (m13243x != null) {
                    m13243x.mo13203c(null);
                }
                C4974f m6808o = AbstractC3656a.m6808o(homeCollections);
                c4954x0.f19929w++;
                for (C4931L0 c4931l0 : c4954x0.f19919m.values()) {
                    c4931l0.f19794a = 1;
                    c4931l0.f19796c = true;
                }
                C9528m0 c9528m06 = c4954x0.f19922p;
                C1120B c1120b = C1120B.f3914m;
                c9528m06.getClass();
                c9528m06.m15773k(null, c1120b);
                C9528m0 c9528m07 = c4954x0.f19920n;
                c9528m07.getClass();
                c9528m07.m15773k(null, c1120b);
                C3057n0 c3057n0 = C3057n0.f11008a;
                int size = m6808o.f20030a.size();
                int size2 = m6808o.f20031b.size();
                int size3 = m6808o.f20032c.size();
                int size4 = m6808o.f20033d.size();
                int size5 = m6808o.f20034e.size();
                int size6 = m6808o.f20035f.size();
                c0900b = c0900b2;
                try {
                    sb = new StringBuilder();
                    j10 = j9;
                } catch (Exception e8) {
                    e = e8;
                    AbstractC1302e.m2715Y(e);
                    C9528m0 c9528m042 = c4954x0.f19909c;
                    C3529t c3529t2 = new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11434v, new Object[0], AbstractC1125G.m2225d0(new C0911j("forced", Boolean.valueOf(z8)))));
                    c9528m042.getClass();
                    c9528m042.m15773k(null, c3529t2);
                    if (i9 == c4954x0.f19918l) {
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - j9;
                        if (((Boolean) c4954x0.f19915i.getValue()).booleanValue() && elapsedRealtime2 < j8) {
                            C7628B0 c7628b02 = C7628B0.f31440n;
                            C4939P0 c4939p02 = new C4939P0(elapsedRealtime2, null);
                            this.f19867s = null;
                            this.f19866r = 5;
                            break;
                        }
                        c9528m0 = c4954x0.f19915i;
                        bool = Boolean.FALSE;
                        c9528m0.getClass();
                        obj2 = null;
                        c9528m0.m15773k(obj2, bool);
                    }
                    AbstractC3528s.m6509a();
                    return c0900b;
                }
                try {
                    sb.append("Home load success spotlight=");
                    sb.append(size);
                    sb.append(" newest=");
                    sb.append(size2);
                    sb.append(" popular=");
                    sb.append(size3);
                    sb.append(" movies=");
                    sb.append(size4);
                    sb.append(" topRated=");
                    sb.append(size5);
                    sb.append(" upcoming=");
                    sb.append(size6);
                    c3057n0.m5415e(sb.toString());
                    C9528m0 c9528m08 = c4954x0.f19909c;
                    C3531v c3531v = new C3531v(m6808o);
                    c9528m08.getClass();
                    c9528m08.m15773k(null, c3531v);
                    if (!z8) {
                        c4954x0.m8202e();
                    }
                    c4954x0.m8205h(z8);
                } catch (Exception e9) {
                    e = e9;
                    j9 = j10;
                    AbstractC1302e.m2715Y(e);
                    C9528m0 c9528m0422 = c4954x0.f19909c;
                    C3529t c3529t22 = new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11434v, new Object[0], AbstractC1125G.m2225d0(new C0911j("forced", Boolean.valueOf(z8)))));
                    c9528m0422.getClass();
                    c9528m0422.m15773k(null, c3529t22);
                    if (i9 == c4954x0.f19918l) {
                    }
                    AbstractC3528s.m6509a();
                    return c0900b;
                } catch (Throwable th4) {
                    th = th4;
                    j9 = j10;
                    if (i9 == c4954x0.f19918l) {
                    }
                    AbstractC3528s.m6509a();
                    throw th;
                }
                if (i9 == c4954x0.f19918l) {
                    long elapsedRealtime3 = SystemClock.elapsedRealtime() - j10;
                    if (((Boolean) c4954x0.f19915i.getValue()).booleanValue() && elapsedRealtime3 < j8) {
                        C7628B0 c7628b03 = C7628B0.f31440n;
                        C4939P0 c4939p03 = new C4939P0(elapsedRealtime3, null);
                        this.f19867s = null;
                        this.f19866r = 4;
                        break;
                    }
                    c9528m0 = c4954x0.f19915i;
                    bool = Boolean.FALSE;
                    c9528m0.getClass();
                    obj2 = null;
                    c9528m0.m15773k(obj2, bool);
                }
                AbstractC3528s.m6509a();
                return c0900b;
                return enumC2975a;
            case 1:
                j9 = this.f19865q;
                m13243x = (InterfaceC7692l0) this.f19867s;
                try {
                    AbstractC4759u.m7881Y(obj);
                    m13218J = obj;
                    j8 = 550;
                    m7903z = (HomeCollections) m13218J;
                } catch (Throwable th5) {
                    th = th5;
                    j8 = 550;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    homeCollections = (HomeCollections) (!(m7903z instanceof C0913l) ? null : m7903z);
                    if (homeCollections != null) {
                    }
                    return enumC2975a;
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                homeCollections = (HomeCollections) (!(m7903z instanceof C0913l) ? null : m7903z);
                if (homeCollections != null) {
                }
                return enumC2975a;
            case 2:
                j9 = this.f19865q;
                m7903z = this.f19867s;
                try {
                    AbstractC4759u.m7881Y(obj);
                    j8 = 550;
                    if (c4954x0.f19909c.getValue() instanceof C3531v) {
                    }
                } catch (Exception e10) {
                    e = e10;
                    c0900b = c0900b2;
                    j8 = 550;
                    AbstractC1302e.m2715Y(e);
                    C9528m0 c9528m04222 = c4954x0.f19909c;
                    C3529t c3529t222 = new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11434v, new Object[0], AbstractC1125G.m2225d0(new C0911j("forced", Boolean.valueOf(z8)))));
                    c9528m04222.getClass();
                    c9528m04222.m15773k(null, c3529t222);
                    if (i9 == c4954x0.f19918l) {
                    }
                    AbstractC3528s.m6509a();
                    return c0900b;
                } catch (Throwable th6) {
                    th = th6;
                    j8 = 550;
                    if (i9 == c4954x0.f19918l) {
                        long elapsedRealtime4 = SystemClock.elapsedRealtime() - j9;
                        if (((Boolean) c4954x0.f19915i.getValue()).booleanValue() && elapsedRealtime4 < j8) {
                            C7628B0 c7628b04 = C7628B0.f31440n;
                            C4939P0 c4939p04 = new C4939P0(elapsedRealtime4, null);
                            this.f19867s = th;
                            this.f19866r = 6;
                            break;
                        }
                        C9528m0 c9528m09 = c4954x0.f19915i;
                        Boolean bool4 = Boolean.FALSE;
                        c9528m09.getClass();
                        c9528m09.m15773k(null, bool4);
                    }
                    AbstractC3528s.m6509a();
                    throw th;
                }
                break;
            case 3:
                c0900b2 = (C0900B) this.f19867s;
                AbstractC4759u.m7881Y(obj);
                C9528m0 c9528m052 = c4954x0.f19915i;
                Boolean bool32 = Boolean.FALSE;
                c9528m052.getClass();
                c9528m052.m15773k(null, bool32);
                AbstractC3528s.m6509a();
                return c0900b2;
            case 4:
                AbstractC4759u.m7881Y(obj);
                c0900b = c0900b2;
                c9528m0 = c4954x0.f19915i;
                bool = Boolean.FALSE;
                c9528m0.getClass();
                obj2 = null;
                c9528m0.m15773k(obj2, bool);
                AbstractC3528s.m6509a();
                return c0900b;
            case 5:
                AbstractC4759u.m7881Y(obj);
                c0900b = c0900b2;
                c9528m0 = c4954x0.f19915i;
                bool = Boolean.FALSE;
                c9528m0.getClass();
                obj2 = null;
                c9528m0.m15773k(obj2, bool);
                AbstractC3528s.m6509a();
                return c0900b;
            case 6:
                th = (Throwable) this.f19867s;
                AbstractC4759u.m7881Y(obj);
                C9528m0 c9528m092 = c4954x0.f19915i;
                Boolean bool42 = Boolean.FALSE;
                c9528m092.getClass();
                c9528m092.m15773k(null, bool42);
                AbstractC3528s.m6509a();
                throw th;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
