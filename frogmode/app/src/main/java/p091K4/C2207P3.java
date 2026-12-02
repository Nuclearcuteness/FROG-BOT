package p091K4;

import com.anilili.data.model.Media;
import java.util.Collection;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p159S4.AbstractC4069E1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p357o7.ExecutorC10362d;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.P3 */
/* loaded from: classes3.dex */
public final class C2207P3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public ConcurrentHashMap f8024q;

    /* renamed from: r */
    public ConcurrentHashMap f8025r;

    /* renamed from: s */
    public int f8026s;

    /* renamed from: t */
    public int f8027t;

    /* renamed from: u */
    public /* synthetic */ Object f8028u;

    /* renamed from: v */
    public final /* synthetic */ Media f8029v;

    /* renamed from: w */
    public final /* synthetic */ C2382c4 f8030w;

    /* renamed from: x */
    public final /* synthetic */ int f8031x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2207P3(int i8, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d, Media media) {
        super(2, interfaceC2717d);
        this.f8029v = media;
        this.f8030w = c2382c4;
        this.f8031x = i8;
    }

    /* renamed from: s */
    public static InterfaceC7641I m4353s(C2095H3 c2095h3, Object obj) {
        return (InterfaceC7641I) c2095h3.mo350c(obj);
    }

    /* renamed from: t */
    public static InterfaceC7641I m4354t(C2067F3 c2067f3, Object obj) {
        return (InterfaceC7641I) c2067f3.mo350c(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0070, code lost:
    
        if (r14 == r1) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4355u(ConcurrentHashMap concurrentHashMap, InterfaceC7631D interfaceC7631D, C2382c4 c2382c4, int i8, ConcurrentHashMap concurrentHashMap2, String str, int i9, AbstractC3097c abstractC3097c) {
        C2109I3 c2109i3;
        int i10;
        Iterable iterable;
        Iterable<AbstractC11857n> iterable2;
        if (abstractC3097c instanceof C2109I3) {
            c2109i3 = (C2109I3) abstractC3097c;
            int i11 = c2109i3.f7652w;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2109i3.f7652w = i11 - Integer.MIN_VALUE;
                Object obj = c2109i3.f7651v;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c2109i3.f7652w;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2109i3.f7645p = interfaceC7631D;
                    c2109i3.f7646q = c2382c4;
                    c2109i3.f7647r = concurrentHashMap2;
                    c2109i3.f7648s = str;
                    c2109i3.f7649t = i8;
                    c2109i3.f7650u = i9;
                    c2109i3.f7652w = 1;
                    obj = ((InterfaceC7641I) ConcurrentMap$EL.computeIfAbsent(concurrentHashMap, new Integer(i9), new C2081G3(1, new C2095H3(interfaceC7631D, c2382c4, i8, i9)))).mo13253A(c2109i3);
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    i9 = c2109i3.f7650u;
                    i8 = c2109i3.f7649t;
                    str = c2109i3.f7648s;
                    concurrentHashMap2 = c2109i3.f7647r;
                    c2382c4 = c2109i3.f7646q;
                    interfaceC7631D = c2109i3.f7645p;
                    AbstractC4759u.m7881Y(obj);
                }
                int i12 = i9;
                ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                C11869z c11869z = (C11869z) obj;
                AbstractC11857n abstractC11857n = c11869z == null ? (AbstractC11857n) c11869z.get("servers") : null;
                iterable = !(abstractC11857n instanceof C11849f) ? (C11849f) abstractC11857n : null;
                if (iterable == null) {
                    iterable = C1157z.f3959m;
                }
                iterable2 = iterable;
                if ((iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                    for (AbstractC11857n abstractC11857n2 : iterable2) {
                        C11869z c11869z2 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                        AbstractC11857n abstractC11857n3 = c11869z2 != null ? (AbstractC11857n) c11869z2.get("dub") : null;
                        AbstractC11841E abstractC11841E = abstractC11857n3 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n3 : null;
                        if ((abstractC11841E != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E), Boolean.TRUE) : false) == AbstractC5444k.m9023c(str, "dub")) {
                            return Boolean.TRUE;
                        }
                    }
                }
                c2109i3.f7645p = null;
                c2109i3.f7646q = null;
                c2109i3.f7647r = null;
                c2109i3.f7648s = null;
                c2109i3.f7652w = 2;
                Object mo13253A = ((InterfaceC7641I) ConcurrentMap$EL.computeIfAbsent(concurrentHashMap3, AbstractC4069E1.m7231q(str, i12, ":"), new C2081G3(0, new C2067F3(interfaceC7631D, c2382c4, i8, i12, str)))).mo13253A(c2109i3);
                return mo13253A != enumC2975a ? enumC2975a : mo13253A;
            }
        }
        c2109i3 = new C2109I3(abstractC3097c);
        Object obj2 = c2109i3.f7651v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c2109i3.f7652w;
        if (i10 != 0) {
        }
        int i122 = i9;
        ConcurrentHashMap concurrentHashMap32 = concurrentHashMap2;
        C11869z c11869z3 = (C11869z) obj2;
        if (c11869z3 == null) {
        }
        if (!(abstractC11857n instanceof C11849f)) {
        }
        if (iterable == null) {
        }
        iterable2 = iterable;
        if (iterable2 instanceof Collection) {
        }
        while (r14.hasNext()) {
        }
        c2109i3.f7645p = null;
        c2109i3.f7646q = null;
        c2109i3.f7647r = null;
        c2109i3.f7648s = null;
        c2109i3.f7652w = 2;
        Object mo13253A2 = ((InterfaceC7641I) ConcurrentMap$EL.computeIfAbsent(concurrentHashMap32, AbstractC4069E1.m7231q(str, i122, ":"), new C2081G3(0, new C2067F3(interfaceC7631D, c2382c4, i8, i122, str)))).mo13253A(c2109i3);
        if (mo13253A2 != enumC2975a2) {
        }
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2207P3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2207P3 c2207p3 = new C2207P3(this.f8031x, this.f8030w, interfaceC2717d, this.f8029v);
        c2207p3.f8028u = obj;
        return c2207p3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
    
        if (r3 != r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0086, code lost:
    
        if (r8 == r2) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0112  */
    /* JADX WARN: Type inference failed for: r3v15, types: [h7.I] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        int intValue;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        Object mo13253A;
        int i8;
        C7643J m13224e;
        Object m13329C;
        Object mo13253A2;
        int i9;
        int intValue2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f8027t;
        C2382c4 c2382c4 = this.f8030w;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f8028u;
            Integer idMal = this.f8029v.getIdMal();
            if (idMal == null) {
                throw new IllegalStateException("2Dhive needs a MyAnimeList id");
            }
            intValue = idMal.intValue();
            concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap2 = new ConcurrentHashMap();
            this.f8028u = interfaceC7631D;
            this.f8024q = concurrentHashMap;
            this.f8025r = concurrentHashMap2;
            this.f8026s = intValue;
            this.f8027t = 1;
            mo13253A = ((InterfaceC7641I) ConcurrentMap$EL.computeIfAbsent(concurrentHashMap, new Integer(1), new C2081G3(1, new C2095H3(interfaceC7631D, c2382c4, intValue, 1)))).mo13253A(this);
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i9 = this.f8026s;
                    AbstractC4759u.m7881Y(obj);
                    mo13253A2 = obj;
                    intValue2 = ((Number) mo13253A2).intValue();
                    if (i9 != 0 && intValue2 == 0) {
                        throw new IllegalStateException("2Dhive returned no playable episode catalog");
                    }
                    Set set = C1120B.f3914m;
                    Set m2337w1 = i9 <= 0 ? AbstractC1147p.m2337w1(new C6434f(1, i9, 1)) : set;
                    if (intValue2 > 0) {
                        set = AbstractC1147p.m2337w1(new C6434f(1, intValue2, 1));
                    }
                    return new C2328Y4(m2337w1, set);
                }
                ?? r3 = (InterfaceC7641I) this.f8028u;
                AbstractC4759u.m7881Y(obj);
                m13224e = r3;
                m13329C = obj;
                int intValue3 = ((Number) m13329C).intValue();
                this.f8028u = null;
                this.f8026s = intValue3;
                this.f8027t = 3;
                mo13253A2 = m13224e.mo13253A(this);
                if (mo13253A2 != enumC2975a) {
                    i9 = intValue3;
                    intValue2 = ((Number) mo13253A2).intValue();
                    if (i9 != 0) {
                    }
                    Set set2 = C1120B.f3914m;
                    if (i9 <= 0) {
                    }
                    if (intValue2 > 0) {
                    }
                    return new C2328Y4(m2337w1, set2);
                }
                return enumC2975a;
            }
            intValue = this.f8026s;
            concurrentHashMap2 = this.f8025r;
            concurrentHashMap = this.f8024q;
            interfaceC7631D = (InterfaceC7631D) this.f8028u;
            AbstractC4759u.m7881Y(obj);
            mo13253A = obj;
        }
        int i11 = intValue;
        ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
        InterfaceC7631D interfaceC7631D2 = interfaceC7631D;
        ConcurrentHashMap concurrentHashMap4 = concurrentHashMap;
        C11869z c11869z = (C11869z) mo13253A;
        if (c11869z != null) {
            Set set3 = C2382c4.f8607J;
            Double m4530O = C2382c4.m4530O("totalEpisodes", c11869z);
            if (m4530O != null) {
                Integer num = new Integer((int) m4530O.doubleValue());
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    i8 = num.intValue();
                    int i12 = i8;
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D2, executorC10362d, null, new C2193O3(c2382c4, i12, concurrentHashMap4, interfaceC7631D2, i11, concurrentHashMap3, null), 2);
                    m13224e = AbstractC7635F.m13224e(interfaceC7631D2, executorC10362d, null, new C2137K3(c2382c4, i12, concurrentHashMap4, interfaceC7631D2, i11, concurrentHashMap3, null), 2);
                    this.f8028u = m13224e;
                    this.f8024q = null;
                    this.f8025r = null;
                    this.f8027t = 2;
                    m13329C = m13224e2.m13329C(this);
                }
            }
        }
        i8 = this.f8031x;
        int i122 = i8;
        ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
        C7643J m13224e22 = AbstractC7635F.m13224e(interfaceC7631D2, executorC10362d2, null, new C2193O3(c2382c4, i122, concurrentHashMap4, interfaceC7631D2, i11, concurrentHashMap3, null), 2);
        m13224e = AbstractC7635F.m13224e(interfaceC7631D2, executorC10362d2, null, new C2137K3(c2382c4, i122, concurrentHashMap4, interfaceC7631D2, i11, concurrentHashMap3, null), 2);
        this.f8028u = m13224e;
        this.f8024q = null;
        this.f8025r = null;
        this.f8027t = 2;
        m13329C = m13224e22.m13329C(this);
    }
}
