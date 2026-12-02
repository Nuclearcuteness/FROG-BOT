package p329l5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5257D0;
import p193W4.C5274J;
import p193W4.C5359i2;
import p193W4.C5399s2;
import p193W4.C5411w;
import p193W4.C5414x;
import p195W6.AbstractC5444k;
import p277g0.C7368u;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9460y4;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p357o7.ExecutorC10362d;

/* renamed from: l5.b4 */
/* loaded from: classes3.dex */
public final class C9836b4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5130d0 f41815A;

    /* renamed from: B */
    public final /* synthetic */ int f41816B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f41817C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f41818D;

    /* renamed from: E */
    public final /* synthetic */ InterfaceC5122Z f41819E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f41820F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f41821G;

    /* renamed from: H */
    public final /* synthetic */ C5274J f41822H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f41823I;

    /* renamed from: J */
    public final /* synthetic */ InterfaceC5122Z f41824J;

    /* renamed from: K */
    public final /* synthetic */ C5130d0 f41825K;

    /* renamed from: L */
    public final /* synthetic */ InterfaceC5122Z f41826L;

    /* renamed from: M */
    public final /* synthetic */ InterfaceC5122Z f41827M;

    /* renamed from: q */
    public C5359i2 f41828q;

    /* renamed from: r */
    public String f41829r;

    /* renamed from: s */
    public List f41830s;

    /* renamed from: t */
    public int f41831t;

    /* renamed from: u */
    public final /* synthetic */ C9181U7 f41832u;

    /* renamed from: v */
    public final /* synthetic */ int f41833v;

    /* renamed from: w */
    public final /* synthetic */ C5411w f41834w;

    /* renamed from: x */
    public final /* synthetic */ C5399s2 f41835x;

    /* renamed from: y */
    public final /* synthetic */ boolean f41836y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f41837z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9836b4(C9181U7 c9181u7, int i8, C5411w c5411w, C5399s2 c5399s2, boolean z8, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, int i9, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5274J c5274j, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z9, InterfaceC5122Z interfaceC5122Z10, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41832u = c9181u7;
        this.f41833v = i8;
        this.f41834w = c5411w;
        this.f41835x = c5399s2;
        this.f41836y = z8;
        this.f41837z = interfaceC5122Z;
        this.f41815A = c5130d0;
        this.f41816B = i9;
        this.f41817C = interfaceC5122Z2;
        this.f41818D = interfaceC5122Z3;
        this.f41819E = interfaceC5122Z4;
        this.f41820F = interfaceC5122Z5;
        this.f41821G = interfaceC5122Z6;
        this.f41822H = c5274j;
        this.f41823I = interfaceC5122Z7;
        this.f41824J = interfaceC5122Z8;
        this.f41825K = c5130d02;
        this.f41826L = interfaceC5122Z9;
        this.f41827M = interfaceC5122Z10;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9836b4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9836b4(this.f41832u, this.f41833v, this.f41834w, this.f41835x, this.f41836y, this.f41837z, this.f41815A, this.f41816B, this.f41817C, this.f41818D, this.f41819E, this.f41820F, this.f41821G, this.f41822H, this.f41823I, this.f41824J, this.f41825K, this.f41826L, this.f41827M, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x01f9, code lost:
    
        if (r2 == r0) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01e0, code lost:
    
        if (r2 == null) goto L124;
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x021c A[Catch: CancellationException -> 0x0062, Exception -> 0x0218, TryCatch #3 {CancellationException -> 0x0062, blocks: (B:12:0x0212, B:35:0x021c, B:37:0x0223, B:40:0x023c, B:41:0x0241, B:43:0x0247, B:48:0x025c, B:51:0x0269, B:53:0x0271, B:54:0x0276, B:56:0x027c, B:58:0x0288, B:83:0x0290, B:62:0x0295, B:69:0x02a9, B:70:0x02b0, B:73:0x02b5, B:74:0x02d2, B:77:0x02bc, B:78:0x02c1, B:81:0x02ce, B:45:0x0256, B:94:0x0203, B:96:0x020b, B:97:0x020e, B:101:0x020f, B:108:0x0050, B:111:0x0130, B:114:0x0144, B:116:0x0157, B:121:0x0169, B:123:0x0172, B:132:0x017c, B:133:0x0180, B:135:0x0186, B:138:0x0194, B:140:0x01a4, B:142:0x01b5, B:144:0x01bc, B:147:0x01c6, B:148:0x01ca, B:150:0x01d0, B:180:0x0116, B:182:0x011c), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0271 A[Catch: CancellationException -> 0x0062, Exception -> 0x0218, TryCatch #3 {CancellationException -> 0x0062, blocks: (B:12:0x0212, B:35:0x021c, B:37:0x0223, B:40:0x023c, B:41:0x0241, B:43:0x0247, B:48:0x025c, B:51:0x0269, B:53:0x0271, B:54:0x0276, B:56:0x027c, B:58:0x0288, B:83:0x0290, B:62:0x0295, B:69:0x02a9, B:70:0x02b0, B:73:0x02b5, B:74:0x02d2, B:77:0x02bc, B:78:0x02c1, B:81:0x02ce, B:45:0x0256, B:94:0x0203, B:96:0x020b, B:97:0x020e, B:101:0x020f, B:108:0x0050, B:111:0x0130, B:114:0x0144, B:116:0x0157, B:121:0x0169, B:123:0x0172, B:132:0x017c, B:133:0x0180, B:135:0x0186, B:138:0x0194, B:140:0x01a4, B:142:0x01b5, B:144:0x01bc, B:147:0x01c6, B:148:0x01ca, B:150:0x01d0, B:180:0x0116, B:182:0x011c), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020b A[Catch: CancellationException -> 0x0062, Exception -> 0x0218, TryCatch #3 {CancellationException -> 0x0062, blocks: (B:12:0x0212, B:35:0x021c, B:37:0x0223, B:40:0x023c, B:41:0x0241, B:43:0x0247, B:48:0x025c, B:51:0x0269, B:53:0x0271, B:54:0x0276, B:56:0x027c, B:58:0x0288, B:83:0x0290, B:62:0x0295, B:69:0x02a9, B:70:0x02b0, B:73:0x02b5, B:74:0x02d2, B:77:0x02bc, B:78:0x02c1, B:81:0x02ce, B:45:0x0256, B:94:0x0203, B:96:0x020b, B:97:0x020e, B:101:0x020f, B:108:0x0050, B:111:0x0130, B:114:0x0144, B:116:0x0157, B:121:0x0169, B:123:0x0172, B:132:0x017c, B:133:0x0180, B:135:0x0186, B:138:0x0194, B:140:0x01a4, B:142:0x01b5, B:144:0x01bc, B:147:0x01c6, B:148:0x01ca, B:150:0x01d0, B:180:0x0116, B:182:0x011c), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020e A[Catch: CancellationException -> 0x0062, Exception -> 0x0218, TryCatch #3 {CancellationException -> 0x0062, blocks: (B:12:0x0212, B:35:0x021c, B:37:0x0223, B:40:0x023c, B:41:0x0241, B:43:0x0247, B:48:0x025c, B:51:0x0269, B:53:0x0271, B:54:0x0276, B:56:0x027c, B:58:0x0288, B:83:0x0290, B:62:0x0295, B:69:0x02a9, B:70:0x02b0, B:73:0x02b5, B:74:0x02d2, B:77:0x02bc, B:78:0x02c1, B:81:0x02ce, B:45:0x0256, B:94:0x0203, B:96:0x020b, B:97:0x020e, B:101:0x020f, B:108:0x0050, B:111:0x0130, B:114:0x0144, B:116:0x0157, B:121:0x0169, B:123:0x0172, B:132:0x017c, B:133:0x0180, B:135:0x0186, B:138:0x0194, B:140:0x01a4, B:142:0x01b5, B:144:0x01bc, B:147:0x01c6, B:148:0x01ca, B:150:0x01d0, B:180:0x0116, B:182:0x011c), top: B:2:0x001c }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0900B c0900b;
        C5359i2 c5359i2;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        C5411w c5411w;
        C9295g7 c9295g7;
        Object m13216H;
        String str2;
        List list;
        List list2;
        Object m8762j;
        Exception e3;
        List list3;
        Integer num;
        BigDecimal bigDecimal;
        Integer num2;
        int m8389f;
        InterfaceC5122Z interfaceC5122Z = this.f41824J;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41831t;
        InterfaceC5122Z interfaceC5122Z2 = this.f41837z;
        C0900B c0900b2 = C0900B.f3255a;
        boolean z8 = this.f41836y;
        InterfaceC5122Z interfaceC5122Z3 = this.f41821G;
        InterfaceC5122Z interfaceC5122Z4 = this.f41819E;
        InterfaceC5122Z interfaceC5122Z5 = this.f41818D;
        C9181U7 c9181u7 = this.f41832u;
        int i9 = this.f41833v;
        try {
            try {
            } catch (CancellationException e8) {
                throw e8;
            }
        } catch (Exception unused) {
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c5359i2 = (C5359i2) interfaceC5122Z2.getValue();
            if (c5359i2 == null) {
                return c0900b2;
            }
            c9181u7.f38643e.put(new Integer(i9), c5359i2);
            C5411w c5411w2 = (C5411w) c9181u7.f38647i.remove(new Integer(i9));
            C5130d0 c5130d0 = this.f41815A;
            String str3 = c5359i2.f21756b;
            try {
                if (c5411w2 == null || (str = c5411w2.f22018b) == null) {
                    C5411w c5411w3 = this.f41834w;
                    if (c5411w3 == null || (str = c5411w3.f22018b) == null || c5130d0.m8389f() != 0) {
                        str = null;
                    }
                    if (str == null) {
                        C5399s2 c5399s2 = this.f41835x;
                        c0900b = c0900b2;
                        if (c5399s2 != null) {
                            C5399s2 c5399s22 = (AbstractC5444k.m9023c(c5399s2.f21974b.f21756b, str3) && (c9295g7 = (C9295g7) c9181u7.f38641c.f37998f.get(new Integer(i9))) != null && this.f41816B == c9295g7.f39192a) ? c5399s2 : null;
                            if (c5399s22 != null && (c5411w = c5399s22.f21975c) != null) {
                                str = c5411w.f22018b;
                                if (c5130d0.m8389f() != 0 && str != null && AbstractC5444k.m9023c((C0911j) this.f41817C.getValue(), new C0911j(str3, str))) {
                                    return c0900b;
                                }
                                AbstractC6689e.m11979w(interfaceC5122Z5, true);
                                interfaceC5122Z4.setValue(null);
                                this.f41820F.setValue(new C5414x(3, (List) null));
                                interfaceC5122Z3.setValue(null);
                                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                obj4 = "Chapters could not be loaded.";
                                C9826a4 c9826a4 = new C9826a4(this.f41822H, i9, c5359i2, null);
                                this.f41828q = c5359i2;
                                this.f41829r = str;
                                this.f41831t = 1;
                                m13216H = AbstractC7635F.m13216H(executorC10362d, c9826a4, this);
                                if (m13216H == enumC2975a) {
                                    return enumC2975a;
                                }
                            }
                        }
                        str = null;
                        if (c5130d0.m8389f() != 0) {
                        }
                        AbstractC6689e.m11979w(interfaceC5122Z5, true);
                        interfaceC5122Z4.setValue(null);
                        this.f41820F.setValue(new C5414x(3, (List) null));
                        interfaceC5122Z3.setValue(null);
                        ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                        obj4 = "Chapters could not be loaded.";
                        C9826a4 c9826a42 = new C9826a4(this.f41822H, i9, c5359i2, null);
                        this.f41828q = c5359i2;
                        this.f41829r = str;
                        this.f41831t = 1;
                        m13216H = AbstractC7635F.m13216H(executorC10362d2, c9826a42, this);
                        if (m13216H == enumC2975a) {
                        }
                    }
                }
                ExecutorC10362d executorC10362d22 = AbstractC7655P.f31476b;
                obj4 = "Chapters could not be loaded.";
                C9826a4 c9826a422 = new C9826a4(this.f41822H, i9, c5359i2, null);
                this.f41828q = c5359i2;
                this.f41829r = str;
                this.f41831t = 1;
                m13216H = AbstractC7635F.m13216H(executorC10362d22, c9826a422, this);
                if (m13216H == enumC2975a) {
                }
            } catch (Exception unused2) {
                obj4 = "Chapters could not be loaded.";
                obj2 = obj4;
                InterfaceC5122Z interfaceC5122Z6 = this.f41826L;
                LinkedHashSet m2243V = AbstractC1130L.m2243V((Set) interfaceC5122Z6.getValue(), c5359i2.f21756b);
                interfaceC5122Z6.setValue(m2243V);
                if (obj2 == null) {
                }
            }
            c0900b = c0900b2;
            if (c5130d0.m8389f() != 0) {
            }
            AbstractC6689e.m11979w(interfaceC5122Z5, true);
            interfaceC5122Z4.setValue(null);
            this.f41820F.setValue(new C5414x(3, (List) null));
            interfaceC5122Z3.setValue(null);
        } else if (i8 == 1) {
            str = this.f41829r;
            c5359i2 = this.f41828q;
            try {
                AbstractC4759u.m7881Y(obj);
                m13216H = obj;
                c0900b = c0900b2;
                obj4 = "Chapters could not be loaded.";
            } catch (Exception unused3) {
                c0900b = c0900b2;
                obj4 = "Chapters could not be loaded.";
                obj2 = obj4;
                InterfaceC5122Z interfaceC5122Z62 = this.f41826L;
                LinkedHashSet m2243V2 = AbstractC1130L.m2243V((Set) interfaceC5122Z62.getValue(), c5359i2.f21756b);
                interfaceC5122Z62.setValue(m2243V2);
                if (obj2 == null) {
                }
            }
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = this.f41830s;
            str2 = this.f41829r;
            c5359i2 = this.f41828q;
            try {
                AbstractC4759u.m7881Y(obj);
                m8762j = obj;
                c0900b = c0900b2;
                obj4 = "Chapters could not be loaded.";
                list2 = (List) m8762j;
                list = list2;
            } catch (CancellationException e9) {
                throw e9;
            } catch (Exception e10) {
                e3 = e10;
                c0900b = c0900b2;
                obj4 = "Chapters could not be loaded.";
                list3 = list;
                if (!list3.isEmpty()) {
                }
            }
            if (!list.isEmpty()) {
                this.f41823I.setValue(list);
                if (!z8) {
                    c9181u7.f38645g.put(new Integer(i9), list);
                    c9181u7.f38646h.put(new Integer(i9), c5359i2.f21756b);
                }
                int i10 = -1;
                if (str2 != null) {
                    Iterator it = list.iterator();
                    int i11 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i11 = -1;
                            break;
                        }
                        if (AbstractC5444k.m9023c(((C5411w) it.next()).f22018b, str2)) {
                            break;
                        }
                        i11++;
                    }
                    num = new Integer(i11);
                    if (num.intValue() >= 0) {
                        bigDecimal = (BigDecimal) interfaceC5122Z.getValue();
                        if (bigDecimal != null) {
                            Iterator it2 = list.iterator();
                            int i12 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                BigDecimal m15694a = AbstractC9460y4.m15694a((C5411w) it2.next());
                                if (m15694a != null && m15694a.compareTo(bigDecimal) == 0) {
                                    i10 = i12;
                                    break;
                                }
                                i12++;
                            }
                            num2 = new Integer(i10);
                            if (num2.intValue() >= 0) {
                                if (bigDecimal != null && num == null && num2 == null) {
                                    throw new IllegalStateException("Requested chapter missing");
                                }
                                C5130d0 c5130d02 = this.f41825K;
                                if (num == null) {
                                    if (num2 != null) {
                                        m8389f = num2.intValue();
                                    } else {
                                        num = (Integer) AbstractC1147p.m2301M0(AbstractC9460y4.m15697d(list));
                                        if (num == null) {
                                            m8389f = c5130d02.m8389f();
                                        }
                                    }
                                    c5130d02.m8390g(AbstractC3487a.m6301E(m8389f, 0, AbstractC1148q.m2344g0(list)));
                                    interfaceC5122Z3.setValue(c5359i2.f21756b);
                                    interfaceC5122Z.setValue(AbstractC9460y4.m15694a((C5411w) list.get(c5130d02.m8389f())));
                                    obj2 = null;
                                    InterfaceC5122Z interfaceC5122Z622 = this.f41826L;
                                    LinkedHashSet m2243V22 = AbstractC1130L.m2243V((Set) interfaceC5122Z622.getValue(), c5359i2.f21756b);
                                    interfaceC5122Z622.setValue(m2243V22);
                                    if (obj2 == null) {
                                        return c0900b;
                                    }
                                    Iterator it3 = ((List) this.f41827M.getValue()).iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            obj3 = null;
                                            break;
                                        }
                                        Object next = it3.next();
                                        if (!m2243V22.contains(((C5359i2) next).f21756b)) {
                                            obj3 = next;
                                            break;
                                        }
                                    }
                                    C5359i2 c5359i22 = (C5359i2) obj3;
                                    if (c5359i22 != null) {
                                        interfaceC5122Z4.setValue(null);
                                        interfaceC5122Z2.setValue(c5359i22);
                                        return c0900b;
                                    }
                                    interfaceC5122Z4.setValue(obj2);
                                    AbstractC6689e.m11979w(interfaceC5122Z5, false);
                                    return c0900b;
                                }
                                m8389f = num.intValue();
                                c5130d02.m8390g(AbstractC3487a.m6301E(m8389f, 0, AbstractC1148q.m2344g0(list)));
                                interfaceC5122Z3.setValue(c5359i2.f21756b);
                                interfaceC5122Z.setValue(AbstractC9460y4.m15694a((C5411w) list.get(c5130d02.m8389f())));
                                obj2 = null;
                                InterfaceC5122Z interfaceC5122Z6222 = this.f41826L;
                                LinkedHashSet m2243V222 = AbstractC1130L.m2243V((Set) interfaceC5122Z6222.getValue(), c5359i2.f21756b);
                                interfaceC5122Z6222.setValue(m2243V222);
                                if (obj2 == null) {
                                }
                            }
                        }
                        num2 = null;
                        if (bigDecimal != null) {
                            throw new IllegalStateException("Requested chapter missing");
                        }
                        C5130d0 c5130d022 = this.f41825K;
                        if (num == null) {
                        }
                        m8389f = num.intValue();
                        c5130d022.m8390g(AbstractC3487a.m6301E(m8389f, 0, AbstractC1148q.m2344g0(list)));
                        interfaceC5122Z3.setValue(c5359i2.f21756b);
                        interfaceC5122Z.setValue(AbstractC9460y4.m15694a((C5411w) list.get(c5130d022.m8389f())));
                        obj2 = null;
                        InterfaceC5122Z interfaceC5122Z62222 = this.f41826L;
                        LinkedHashSet m2243V2222 = AbstractC1130L.m2243V((Set) interfaceC5122Z62222.getValue(), c5359i2.f21756b);
                        interfaceC5122Z62222.setValue(m2243V2222);
                        if (obj2 == null) {
                        }
                    }
                }
                num = null;
                bigDecimal = (BigDecimal) interfaceC5122Z.getValue();
                if (bigDecimal != null) {
                }
                num2 = null;
                if (bigDecimal != null) {
                }
                C5130d0 c5130d0222 = this.f41825K;
                if (num == null) {
                }
                m8389f = num.intValue();
                c5130d0222.m8390g(AbstractC3487a.m6301E(m8389f, 0, AbstractC1148q.m2344g0(list)));
                interfaceC5122Z3.setValue(c5359i2.f21756b);
                interfaceC5122Z.setValue(AbstractC9460y4.m15694a((C5411w) list.get(c5130d0222.m8389f())));
                obj2 = null;
                InterfaceC5122Z interfaceC5122Z622222 = this.f41826L;
                LinkedHashSet m2243V22222 = AbstractC1130L.m2243V((Set) interfaceC5122Z622222.getValue(), c5359i2.f21756b);
                interfaceC5122Z622222.setValue(m2243V22222);
                if (obj2 == null) {
                }
            }
            obj2 = obj4;
            InterfaceC5122Z interfaceC5122Z6222222 = this.f41826L;
            LinkedHashSet m2243V222222 = AbstractC1130L.m2243V((Set) interfaceC5122Z6222222.getValue(), c5359i2.f21756b);
            interfaceC5122Z6222222.setValue(m2243V222222);
            if (obj2 == null) {
            }
        }
        str2 = str;
        list = (List) m13216H;
        List list4 = (List) c9181u7.f38645g.get(new Integer(i9));
        C7368u c7368u = c9181u7.f38646h;
        List list5 = (list4 == null || !AbstractC5444k.m9023c(c7368u.get(new Integer(i9)), c5359i2.f21756b) || list4.isEmpty()) ? null : list4;
        if (!z8) {
            List list6 = list;
            List list7 = list5;
            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                Iterator it4 = list6.iterator();
                while (it4.hasNext()) {
                    if (AbstractC5444k.m9023c(((C5411w) it4.next()).f22018b, str2)) {
                        list2 = (List) c9181u7.f38645g.get(new Integer(i9));
                        if (list2 != null) {
                            if (AbstractC5444k.m9023c(c7368u.get(new Integer(i9)), c5359i2.f21756b)) {
                                List list8 = list2;
                                if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                                    Iterator it5 = list8.iterator();
                                    while (it5.hasNext()) {
                                        if (AbstractC5444k.m9023c(((C5411w) it5.next()).f22018b, str2)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            list2 = null;
                        }
                    }
                }
            }
            if (list7 == null) {
                try {
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    this.f41828q = c5359i2;
                    this.f41829r = str2;
                    this.f41830s = list;
                    this.f41831t = 2;
                    m8762j = C5257D0.m8762j(c5359i2, this);
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Exception e12) {
                    e3 = e12;
                    list3 = list;
                    if (!list3.isEmpty()) {
                        throw e3;
                    }
                    list = list3;
                    if (!list.isEmpty()) {
                    }
                    obj2 = obj4;
                    InterfaceC5122Z interfaceC5122Z62222222 = this.f41826L;
                    LinkedHashSet m2243V2222222 = AbstractC1130L.m2243V((Set) interfaceC5122Z62222222.getValue(), c5359i2.f21756b);
                    interfaceC5122Z62222222.setValue(m2243V2222222);
                    if (obj2 == null) {
                    }
                }
            } else {
                list = list7;
            }
        }
        if (!list.isEmpty()) {
        }
        obj2 = obj4;
        InterfaceC5122Z interfaceC5122Z622222222 = this.f41826L;
        LinkedHashSet m2243V22222222 = AbstractC1130L.m2243V((Set) interfaceC5122Z622222222.getValue(), c5359i2.f21756b);
        interfaceC5122Z622222222.setValue(m2243V22222222);
        if (obj2 == null) {
        }
    }
}
