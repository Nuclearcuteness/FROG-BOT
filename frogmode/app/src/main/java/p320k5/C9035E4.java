package p320k5;

import android.content.Context;
import android.os.SystemClock;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5295Q;
import p193W4.C5359i2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8959q;
import p313j7.InterfaceC8960r;

/* renamed from: k5.E4 */
/* loaded from: classes3.dex */
public final class C9035E4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ Map f37798A;

    /* renamed from: B */
    public final /* synthetic */ String f37799B;

    /* renamed from: C */
    public final /* synthetic */ Context f37800C;

    /* renamed from: q */
    public long f37801q;

    /* renamed from: r */
    public List f37802r;

    /* renamed from: s */
    public C5411w f37803s;

    /* renamed from: t */
    public int f37804t;

    /* renamed from: u */
    public final /* synthetic */ String f37805u;

    /* renamed from: v */
    public final /* synthetic */ BigDecimal f37806v;

    /* renamed from: w */
    public final /* synthetic */ BigDecimal f37807w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC8960r f37808x;

    /* renamed from: y */
    public final /* synthetic */ C5359i2 f37809y;

    /* renamed from: z */
    public final /* synthetic */ String f37810z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9035E4(String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, InterfaceC8960r interfaceC8960r, C5359i2 c5359i2, String str2, Map map, String str3, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37805u = str;
        this.f37806v = bigDecimal;
        this.f37807w = bigDecimal2;
        this.f37808x = interfaceC8960r;
        this.f37809y = c5359i2;
        this.f37810z = str2;
        this.f37798A = map;
        this.f37799B = str3;
        this.f37800C = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9035E4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9035E4(this.f37805u, this.f37806v, this.f37807w, this.f37808x, this.f37809y, this.f37810z, this.f37798A, this.f37799B, this.f37800C, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5 A[Catch: Exception -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, Exception -> 0x001e, blocks: (B:7:0x001a, B:13:0x0034, B:15:0x0151, B:17:0x0155, B:19:0x015a, B:22:0x017d, B:24:0x018c, B:27:0x019c, B:32:0x016b, B:34:0x0175, B:37:0x01b3, B:39:0x01b9, B:41:0x01b7, B:43:0x0040, B:45:0x0060, B:47:0x0064, B:51:0x006e, B:52:0x0075, B:54:0x007b, B:56:0x0089, B:60:0x0093, B:62:0x0099, B:64:0x00af, B:66:0x00b5, B:69:0x00bd, B:70:0x00c6, B:72:0x00cc, B:76:0x00dd, B:78:0x00e1, B:80:0x00e5, B:81:0x00ec, B:83:0x00f2, B:86:0x00ff, B:90:0x0107, B:96:0x010c, B:98:0x0118, B:100:0x0126, B:109:0x00a2, B:113:0x00ac, B:121:0x004d), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long elapsedRealtime;
        Object m13218J;
        C5411w c5411w;
        List list;
        List list2;
        C5411w c5411w2;
        long j8;
        Object m13218J2;
        List list3;
        C5411w c5411w3;
        Object obj2;
        Object obj3;
        Object obj4;
        C5295Q c5295q;
        int intValue;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37804t;
        C0900B c0900b = C0900B.f3255a;
        String str = this.f37805u;
        C5359i2 c5359i2 = this.f37809y;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            AbstractC9300h2.m15450a("reader", str, AbstractC9300h2.m15451b(e8));
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            elapsedRealtime = SystemClock.elapsedRealtime();
            C9017C4 c9017c4 = new C9017C4(c5359i2, null);
            this.f37801q = elapsedRealtime;
            this.f37804t = 1;
            m13218J = AbstractC7635F.m13218J(7000L, c9017c4, this);
            if (m13218J == enumC2975a) {
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                long j9 = this.f37801q;
                c5411w3 = this.f37803s;
                List list4 = this.f37802r;
                AbstractC4759u.m7881Y(obj);
                m13218J2 = obj;
                j8 = j9;
                list3 = list4;
                c5295q = (C5295Q) m13218J2;
                if (c5295q != null || !c5295q.f21428a) {
                    if (c5295q != null || (r0 = c5295q.f21431d) == null) {
                        EnumC9266d8 enumC9266d8 = EnumC9266d8.f39059t;
                    }
                    AbstractC9300h2.m15450a("reader", str, enumC9266d8);
                    return c0900b;
                }
                InterfaceC8960r interfaceC8960r = this.f37808x;
                if (AbstractC5444k.m9023c(this.f37810z, c5359i2.f21757c)) {
                    intValue = -1;
                } else {
                    Integer num = (Integer) this.f37798A.get(str);
                    intValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                }
                C9406s4 c9406s4 = new C9406s4(c5359i2, list3, intValue, SystemClock.elapsedRealtime() - j8, c5295q.f21429b, c5411w3 != null && AbstractC5444k.m9023c(c5411w3.f22018b, c5295q.f21430c));
                this.f37802r = null;
                this.f37803s = null;
                this.f37804t = 3;
                return ((C8959q) interfaceC8960r).f37523p.mo14928a(this, c9406s4) == enumC2975a ? enumC2975a : c0900b;
            }
            elapsedRealtime = this.f37801q;
            AbstractC4759u.m7881Y(obj);
            m13218J = obj;
        }
        List list5 = (List) m13218J;
        if (list5 == null) {
            AbstractC9300h2.m15450a("reader", str, EnumC9266d8.f39059t);
            return c0900b;
        }
        BigDecimal bigDecimal = this.f37806v;
        if (bigDecimal != null) {
            Iterator it = list5.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj4 = null;
                    break;
                }
                obj4 = it.next();
                BigDecimal m15694a = AbstractC9460y4.m15694a((C5411w) obj4);
                if (m15694a != null && m15694a.compareTo(bigDecimal) == 0) {
                    break;
                }
            }
            c5411w = (C5411w) obj4;
        } else {
            c5411w = null;
        }
        if (c5411w != null) {
            list = AbstractC4759u.m7871M(c5411w);
        } else {
            if (bigDecimal == null && !list5.isEmpty()) {
                list2 = list5;
                if (!list2.isEmpty()) {
                    AbstractC9300h2.m15450a("reader", str, EnumC9266d8.f39053n);
                    return c0900b;
                }
                if (c5411w == null) {
                    String str2 = this.f37799B;
                    Iterator it2 = list5.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it2.next();
                        if (AbstractC5444k.m9023c(((C5411w) obj2).f22018b, str2)) {
                            break;
                        }
                    }
                    c5411w = (C5411w) obj2;
                    if (c5411w == null) {
                        BigDecimal bigDecimal2 = this.f37807w;
                        if (bigDecimal2 != null) {
                            Iterator it3 = list5.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = it3.next();
                                BigDecimal m15694a2 = AbstractC9460y4.m15694a((C5411w) obj3);
                                if (m15694a2 != null && m15694a2.compareTo(bigDecimal2) == 0) {
                                    break;
                                }
                            }
                            c5411w = (C5411w) obj3;
                        } else {
                            Integer num2 = (Integer) AbstractC1147p.m2301M0(AbstractC9460y4.m15697d(list5));
                            if (num2 == null) {
                                c5411w2 = null;
                                C9026D4 c9026d4 = new C9026D4(this.f37800C, this.f37809y, list2, c5411w2, null);
                                C5411w c5411w4 = c5411w2;
                                this.f37802r = list5;
                                this.f37803s = c5411w4;
                                this.f37801q = elapsedRealtime;
                                this.f37804t = 2;
                                j8 = elapsedRealtime;
                                m13218J2 = AbstractC7635F.m13218J(5000L, c9026d4, this);
                                if (m13218J2 == enumC2975a) {
                                    list3 = list5;
                                    c5411w3 = c5411w4;
                                    c5295q = (C5295Q) m13218J2;
                                    if (c5295q != null) {
                                    }
                                    if (c5295q != null) {
                                    }
                                    EnumC9266d8 enumC9266d82 = EnumC9266d8.f39059t;
                                    AbstractC9300h2.m15450a("reader", str, enumC9266d82);
                                    return c0900b;
                                }
                            }
                            c5411w = (C5411w) list5.get(num2.intValue());
                        }
                    }
                }
                c5411w2 = c5411w;
                C9026D4 c9026d42 = new C9026D4(this.f37800C, this.f37809y, list2, c5411w2, null);
                C5411w c5411w42 = c5411w2;
                this.f37802r = list5;
                this.f37803s = c5411w42;
                this.f37801q = elapsedRealtime;
                this.f37804t = 2;
                j8 = elapsedRealtime;
                m13218J2 = AbstractC7635F.m13218J(5000L, c9026d42, this);
                if (m13218J2 == enumC2975a) {
                }
            }
            list = C1157z.f3959m;
        }
        list2 = list;
        if (!list2.isEmpty()) {
        }
    }
}
