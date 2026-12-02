package p320k5;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3369d0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p449z7.C12470D;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.T5 */
/* loaded from: classes3.dex */
public final class C9170T5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f38567q;

    /* renamed from: r */
    public C12470D f38568r;

    /* renamed from: s */
    public EnumC9062H4 f38569s;

    /* renamed from: t */
    public int f38570t;

    /* renamed from: u */
    public int f38571u;

    /* renamed from: v */
    public final /* synthetic */ C9263d5 f38572v;

    /* renamed from: w */
    public final /* synthetic */ EnumC9062H4 f38573w;

    /* renamed from: x */
    public final /* synthetic */ int f38574x;

    /* renamed from: y */
    public final /* synthetic */ int f38575y;

    /* renamed from: z */
    public final /* synthetic */ Set f38576z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9170T5(C9263d5 c9263d5, EnumC9062H4 enumC9062H4, int i8, int i9, Set set, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38572v = c9263d5;
        this.f38573w = enumC9062H4;
        this.f38574x = i8;
        this.f38575y = i9;
        this.f38576z = set;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9170T5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9170T5(this.f38572v, this.f38573w, this.f38574x, this.f38575y, this.f38576z, interfaceC2717d);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:123|(2:125|(3:133|(2:135|(2:137|39))(2:138|(1:158)(2:142|(1:144)(2:146|(1:148)(2:150|(3:152|(1:154)|25)(2:156|157)))))|27))|160|(1:162)|104|105|106|107|(5:109|110|111|(5:113|49|(2:50|(2:52|(2:54|55)(1:92))(2:93|94))|56|(1:(6:63|(1:69)|89|71|72|(2:(1:75)|76)(6:78|(1:80)(1:88)|81|(1:83)(1:87)|84|85)))(2:60|61))|27)|90|72|(0)(0)|27) */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01ff, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x012f, code lost:
    
        if (r0 == r8) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0155, code lost:
    
        if (r0 == r8) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0174, code lost:
    
        if (r0 == r8) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01bf, code lost:
    
        if (r0 == r8) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01d6, code lost:
    
        if (r0 == r8) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x019d, code lost:
    
        if (r0 != r8) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0102, code lost:
    
        if (r0 != r8) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0299, code lost:
    
        if (r7.equals("Episode " + r2) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02cc, code lost:
    
        if (r0 == r8) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0316, code lost:
    
        if (r0 == r8) goto L162;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0337 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0243 A[Catch: Exception -> 0x007f, CancellationException -> 0x0082, TryCatch #0 {Exception -> 0x007f, blocks: (B:47:0x0078, B:49:0x0237, B:50:0x023d, B:52:0x0243, B:56:0x0250), top: B:46:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02a1  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        Object m15679k;
        Object m13230k;
        Object m15679k2;
        Object m15364a;
        Object m15365b;
        Object m15684w;
        C9445w7 c9445w7;
        EnumC9062H4 enumC9062H4;
        C12470D c12470d;
        C12504y m19791f;
        int i8;
        Object m15678j;
        C9243b5 c9243b5;
        String str2;
        C0911j c0911j;
        C12470D m15370g;
        C9144Q5 c9144q5;
        Object m13230k2;
        Object m15381l;
        Iterator it;
        Object obj2;
        C9144Q5 c9144q52;
        Object m15690c;
        Object m15377o;
        C9144Q5 m15276a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f38571u;
        EnumC9062H4 enumC9062H42 = this.f38573w;
        int i10 = this.f38574x;
        int i11 = this.f38575y;
        Set set = this.f38576z;
        C9263d5 c9263d5 = this.f38572v;
        try {
            switch (i9) {
                case 0:
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC10102f.f43269a == null) {
                        throw new IllegalStateException("Media engine is not initialized");
                    }
                    boolean m9023c = AbstractC5444k.m9023c(c9263d5.f39042a, "primeflix-downloads");
                    str = c9263d5.f39044c;
                    if (!m9023c) {
                        String str3 = c9263d5.f39042a;
                        if (!AbstractC5444k.m9023c(str3, "1tube-downloads") && !AbstractC5444k.m9023c(str3, "1tube-hosted") && !AbstractC7056w.m12391I0(str3, "1tube-http-", false) && !AbstractC7056w.m12391I0(str3, "addon-", false)) {
                            if (AbstractC5444k.m9023c(str3, "purstream")) {
                                C9445w7 c9445w72 = C9445w7.f39885a;
                                C9215Y5 c9215y5 = C9215Y5.f38841a;
                                C12470D m15370g2 = C9215Y5.m15370g();
                                C9443w5 c9443w5 = C9443w5.f39873a;
                                this.f38567q = c9445w72;
                                this.f38568r = m15370g2;
                                this.f38569s = enumC9062H42;
                                this.f38571u = 5;
                                m15684w = c9443w5.m15684w(enumC9062H42, i10, this);
                                if (m15684w != enumC2975a) {
                                    c9445w7 = c9445w72;
                                    enumC9062H4 = enumC9062H42;
                                    c12470d = m15370g2;
                                    this.f38567q = null;
                                    this.f38568r = null;
                                    this.f38569s = null;
                                    this.f38571u = 6;
                                    m15690c = c9445w7.m15690c(c12470d, enumC9062H4, (C9132P2) m15684w, this.f38575y, this.f38572v, set, this);
                                    break;
                                }
                            } else if (AbstractC5444k.m9023c(str3, "vidbolt") || AbstractC5444k.m9023c(str3, "willow")) {
                                C9215Y5 c9215y52 = C9215Y5.f38841a;
                                this.f38571u = 7;
                                m13230k = AbstractC7635F.m13230k(new C9188V5(c9263d5, C9215Y5.m15370g(), set, null), this);
                                break;
                            } else if (AbstractC5444k.m9023c(str3, "vidrock")) {
                                C9215Y5 c9215y53 = C9215Y5.f38841a;
                                this.f38571u = 8;
                                m15365b = C9215Y5.m15365b(enumC9062H42, i10, i11, c9263d5, this);
                                break;
                            } else if (AbstractC7056w.m12391I0(str3, "vidnest-", false)) {
                                C9215Y5 c9215y54 = C9215Y5.f38841a;
                                String m12363l1 = AbstractC7049p.m12363l1(c9263d5.f39042a, "vidnest-");
                                this.f38571u = 9;
                                m15364a = C9215Y5.m15364a(this.f38573w, this.f38574x, this.f38575y, c9263d5, m12363l1, this);
                                break;
                            } else {
                                if (!AbstractC7056w.m12391I0(str3, "custom-", false)) {
                                    throw new IllegalStateException("Unsupported playback source");
                                }
                                if (AbstractC7049p.m12340O0(str, "{imdb}", false)) {
                                    C9443w5 c9443w52 = C9443w5.f39873a;
                                    this.f38571u = 10;
                                    m15679k2 = c9443w52.m15679k(enumC9062H42, i10, this);
                                    break;
                                }
                                C9215Y5 c9215y55 = C9215Y5.f38841a;
                                this.f38571u = 11;
                                m15377o = C9215Y5.m15377o(c9263d5, C9215Y5.m15370g(), this);
                                break;
                            }
                            return enumC2975a;
                        }
                    }
                    if (AbstractC7049p.m12340O0(str, "{imdb}", false)) {
                        C9443w5 c9443w53 = C9443w5.f39873a;
                        this.f38571u = 1;
                        m15679k = c9443w53.m15679k(enumC9062H42, i10, this);
                        break;
                    }
                    AbstractC5444k.m9028h(str, "<this>");
                    C12504y c12504y = new C12504y();
                    c12504y.m19782i(null, str);
                    C12505z c12505z = c12504y.m19777d();
                    AbstractC5444k.m9025e(c12505z);
                    m19791f = c12505z.m19791f();
                    if (enumC9062H42 == EnumC9062H4.f37940u) {
                        C9443w5 c9443w54 = C9443w5.f39873a;
                        C0911j m15665g = C9443w5.m15665g(i11);
                        int intValue = ((Number) m15665g.f3268m).intValue();
                        int intValue2 = ((Number) m15665g.f3269n).intValue();
                        try {
                            this.f38567q = m19791f;
                            this.f38570t = intValue2;
                            this.f38571u = 2;
                            m15678j = c9443w54.m15678j(i10 % 10000000, intValue, this);
                        } catch (Exception e3) {
                            e = e3;
                            i8 = intValue2;
                            if (AbstractC7056w.m12391I0(c9263d5.f39042a, "addon-", false)) {
                            }
                        }
                        if (m15678j != enumC2975a) {
                            i8 = intValue2;
                            it = ((Iterable) m15678j).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj2 = null;
                                } else {
                                    Object next = it.next();
                                    if (((C9243b5) next).f38964a == i8) {
                                        obj2 = next;
                                    }
                                }
                            }
                            c9243b5 = (C9243b5) obj2;
                            if (c9243b5 != null && !AbstractC7056w.m12391I0(c9263d5.f39042a, "addon-", false)) {
                                throw new IllegalStateException("Episode metadata unavailable");
                            }
                            if (c9243b5 != null) {
                                String str4 = c9243b5.f38965b;
                                int i12 = c9243b5.f38969f;
                                if (1 <= i12 && i12 < 17 && !AbstractC7049p.m12354c1(str4)) {
                                    break;
                                }
                                str4 = null;
                                str2 = str4;
                                if (!AbstractC5444k.m9023c(c9263d5.f39042a, "1tube-hosted")) {
                                    if (enumC9062H42 == EnumC9062H4.f37940u) {
                                        C9443w5 c9443w55 = C9443w5.f39873a;
                                        c0911j = C9443w5.m15665g(i11);
                                    } else {
                                        c0911j = null;
                                    }
                                    if (AbstractC5444k.m9023c(c9263d5.f39042a, "primeflix-downloads")) {
                                        m15370g = (C12470D) C9215Y5.f38843c.getValue();
                                    } else {
                                        C9215Y5 c9215y56 = C9215Y5.f38841a;
                                        m15370g = C9215Y5.m15370g();
                                    }
                                    C12470D c12470d2 = m15370g;
                                    C9263d5 m15408a = C9263d5.m15408a(c9263d5, m19791f.m19777d().f52740i);
                                    c9144q5 = null;
                                    this.f38567q = null;
                                    this.f38571u = 4;
                                    C7047n c7047n = AbstractC9391q7.f39635a;
                                    m13230k2 = AbstractC7635F.m13230k(new C9382p7(m15408a, c12470d2, c0911j, str2, set, null), this);
                                    break;
                                } else {
                                    if (str2 != null) {
                                        m19791f.m19776c("story", str2);
                                    }
                                    C9215Y5 c9215y57 = C9215Y5.f38841a;
                                    C9263d5 m15408a2 = C9263d5.m15408a(c9263d5, m19791f.m19777d().f52740i);
                                    this.f38567q = null;
                                    this.f38571u = 3;
                                    m15381l = c9215y57.m15381l(m15408a2, C9215Y5.m15370g(), this);
                                    break;
                                }
                            }
                        }
                        return enumC2975a;
                    }
                    str2 = null;
                    if (!AbstractC5444k.m9023c(c9263d5.f39042a, "1tube-hosted")) {
                    }
                    return enumC2975a;
                case 1:
                    AbstractC4759u.m7881Y(obj);
                    m15679k = obj;
                    String str5 = (String) m15679k;
                    if (str5 == null) {
                        throw new IllegalStateException("No IMDb ID is available");
                    }
                    str = AbstractC7056w.m12388F0(c9263d5.f39044c, "{imdb}", str5, false);
                    AbstractC5444k.m9028h(str, "<this>");
                    C12504y c12504y2 = new C12504y();
                    c12504y2.m19782i(null, str);
                    C12505z c12505z2 = c12504y2.m19777d();
                    AbstractC5444k.m9025e(c12505z2);
                    m19791f = c12505z2.m19791f();
                    if (enumC9062H42 == EnumC9062H4.f37940u) {
                    }
                    str2 = null;
                    if (!AbstractC5444k.m9023c(c9263d5.f39042a, "1tube-hosted")) {
                    }
                    return enumC2975a;
                case 2:
                    i8 = this.f38570t;
                    m19791f = (C12504y) this.f38567q;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        m15678j = obj;
                        it = ((Iterable) m15678j).iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        c9243b5 = (C9243b5) obj2;
                    } catch (Exception e8) {
                        e = e8;
                        if (AbstractC7056w.m12391I0(c9263d5.f39042a, "addon-", false)) {
                            throw e;
                        }
                        c9243b5 = null;
                        if (c9243b5 != null) {
                        }
                        if (c9243b5 != null) {
                        }
                        str2 = null;
                        if (!AbstractC5444k.m9023c(c9263d5.f39042a, "1tube-hosted")) {
                        }
                        return enumC2975a;
                    }
                    if (c9243b5 != null) {
                        break;
                    }
                    if (c9243b5 != null) {
                    }
                    str2 = null;
                    if (!AbstractC5444k.m9023c(c9263d5.f39042a, "1tube-hosted")) {
                    }
                    return enumC2975a;
                case 3:
                    AbstractC4759u.m7881Y(obj);
                    m15381l = obj;
                    c9144q52 = (C9144Q5) m15381l;
                    c9144q5 = null;
                    List list = c9144q52.f38433b;
                    List m6018a = AbstractC3369d0.m6018a(list);
                    m15276a = m6018a.isEmpty() ? c9144q5 : m6018a.equals(list) ? c9144q52 : C9144Q5.m15276a(c9144q52, m6018a);
                    if (m15276a != null) {
                        return m15276a;
                    }
                    throw new IOException("No verified English audio is available.");
                case 4:
                    AbstractC4759u.m7881Y(obj);
                    m13230k2 = obj;
                    c9144q5 = null;
                    c9144q52 = (C9144Q5) m13230k2;
                    List list2 = c9144q52.f38433b;
                    List m6018a2 = AbstractC3369d0.m6018a(list2);
                    if (m6018a2.isEmpty()) {
                    }
                    if (m15276a != null) {
                    }
                    break;
                case 5:
                    EnumC9062H4 enumC9062H43 = this.f38569s;
                    C12470D c12470d3 = this.f38568r;
                    C9445w7 c9445w73 = (C9445w7) this.f38567q;
                    AbstractC4759u.m7881Y(obj);
                    c12470d = c12470d3;
                    enumC9062H4 = enumC9062H43;
                    c9445w7 = c9445w73;
                    m15684w = obj;
                    this.f38567q = null;
                    this.f38568r = null;
                    this.f38569s = null;
                    this.f38571u = 6;
                    m15690c = c9445w7.m15690c(c12470d, enumC9062H4, (C9132P2) m15684w, this.f38575y, this.f38572v, set, this);
                    break;
                case 6:
                    AbstractC4759u.m7881Y(obj);
                    m15690c = obj;
                    c9144q52 = (C9144Q5) m15690c;
                    c9144q5 = null;
                    List list22 = c9144q52.f38433b;
                    List m6018a22 = AbstractC3369d0.m6018a(list22);
                    if (m6018a22.isEmpty()) {
                    }
                    if (m15276a != null) {
                    }
                    break;
                case 7:
                    AbstractC4759u.m7881Y(obj);
                    m13230k = obj;
                    c9144q52 = (C9144Q5) m13230k;
                    c9144q5 = null;
                    List list222 = c9144q52.f38433b;
                    List m6018a222 = AbstractC3369d0.m6018a(list222);
                    if (m6018a222.isEmpty()) {
                    }
                    if (m15276a != null) {
                    }
                    break;
                case 8:
                    AbstractC4759u.m7881Y(obj);
                    m15365b = obj;
                    c9144q52 = (C9144Q5) m15365b;
                    c9144q5 = null;
                    List list2222 = c9144q52.f38433b;
                    List m6018a2222 = AbstractC3369d0.m6018a(list2222);
                    if (m6018a2222.isEmpty()) {
                    }
                    if (m15276a != null) {
                    }
                    break;
                case 9:
                    AbstractC4759u.m7881Y(obj);
                    m15364a = obj;
                    c9144q52 = (C9144Q5) m15364a;
                    c9144q5 = null;
                    List list22222 = c9144q52.f38433b;
                    List m6018a22222 = AbstractC3369d0.m6018a(list22222);
                    if (m6018a22222.isEmpty()) {
                    }
                    if (m15276a != null) {
                    }
                    break;
                case 10:
                    AbstractC4759u.m7881Y(obj);
                    m15679k2 = obj;
                    String str6 = (String) m15679k2;
                    if (str6 == null) {
                        throw new IllegalStateException("No IMDb ID is available for this title");
                    }
                    c9263d5 = C9263d5.m15408a(c9263d5, AbstractC7056w.m12388F0(c9263d5.f39044c, "{imdb}", str6, false));
                    C9215Y5 c9215y552 = C9215Y5.f38841a;
                    this.f38571u = 11;
                    m15377o = C9215Y5.m15377o(c9263d5, C9215Y5.m15370g(), this);
                    break;
                case 11:
                    AbstractC4759u.m7881Y(obj);
                    m15377o = obj;
                    c9144q52 = (C9144Q5) m15377o;
                    c9144q5 = null;
                    List list222222 = c9144q52.f38433b;
                    List m6018a222222 = AbstractC3369d0.m6018a(list222222);
                    if (m6018a222222.isEmpty()) {
                    }
                    if (m15276a != null) {
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e9) {
            throw e9;
        }
    }
}
