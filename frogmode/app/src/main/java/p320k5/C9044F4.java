package p320k5;

import android.content.Context;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5254C0;
import p193W4.C5257D0;
import p193W4.C5359i2;
import p193W4.C5363j2;
import p193W4.C5371l2;
import p193W4.C5379n2;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.util.concurrent.ConcurrentHashMap;
import p313j7.InterfaceC8960r;

/* renamed from: k5.F4 */
/* loaded from: classes3.dex */
public final class C9044F4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37845q;

    /* renamed from: r */
    public /* synthetic */ Object f37846r;

    /* renamed from: s */
    public final /* synthetic */ C5359i2 f37847s;

    /* renamed from: t */
    public final /* synthetic */ C5379n2 f37848t;

    /* renamed from: u */
    public final /* synthetic */ BigDecimal f37849u;

    /* renamed from: v */
    public final /* synthetic */ BigDecimal f37850v;

    /* renamed from: w */
    public final /* synthetic */ String f37851w;

    /* renamed from: x */
    public final /* synthetic */ String f37852x;

    /* renamed from: y */
    public final /* synthetic */ Context f37853y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9044F4(C5359i2 c5359i2, C5379n2 c5379n2, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str, String str2, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37847s = c5359i2;
        this.f37848t = c5379n2;
        this.f37849u = bigDecimal;
        this.f37850v = bigDecimal2;
        this.f37851w = str;
        this.f37852x = str2;
        this.f37853y = context;
    }

    /* renamed from: s */
    public static final void m15165s(ConcurrentHashMap concurrentHashMap, InterfaceC8960r interfaceC8960r, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str, Map map, String str2, Context context, C5359i2 c5359i2) {
        if (AbstractC5444k.m9023c(c5359i2.f21757c, "web")) {
            return;
        }
        if (concurrentHashMap.putIfAbsent(c5359i2.f21756b, Boolean.TRUE) != null) {
            return;
        }
        C5371l2 c5371l2 = C5371l2.f21793a;
        AbstractC7635F.m13243x(interfaceC8960r, null, null, new C9035E4(C5371l2.m8864d(c5359i2.f21757c), bigDecimal, bigDecimal2, interfaceC8960r, c5359i2, str, map, str2, context, null), 3);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9044F4) mo4m((InterfaceC2717d) obj2, (InterfaceC8960r) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9044F4 c9044f4 = new C9044F4(this.f37847s, this.f37848t, this.f37849u, this.f37850v, this.f37851w, this.f37852x, this.f37853y, interfaceC2717d);
        c9044f4.f37846r = obj;
        return c9044f4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37845q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC8960r interfaceC8960r = (InterfaceC8960r) this.f37846r;
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            C5371l2 c5371l2 = C5371l2.f21793a;
            ArrayList m2317c1 = AbstractC1147p.m2317c1(C5371l2.f21794b, C5371l2.f21796d);
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2317c1, 10));
            int size = m2317c1.size();
            int i9 = 0;
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = m2317c1.get(i10);
                i10++;
                int i11 = i9 + 1;
                if (i9 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                arrayList.add(new C0911j(((C5363j2) obj2).f21766a, new Integer(i9)));
                i9 = i11;
            }
            Map m2232k0 = AbstractC1125G.m2232k0(arrayList);
            C5359i2 c5359i2 = this.f37847s;
            if (c5359i2 != null) {
                C5371l2 c5371l22 = C5371l2.f21793a;
                C5359i2 c5359i22 = C5371l2.m8862b(c5359i2.f21757c) ? c5359i2 : null;
                if (c5359i22 != null) {
                    m15165s(concurrentHashMap, interfaceC8960r, this.f37849u, this.f37850v, this.f37851w, m2232k0, this.f37852x, this.f37853y, c5359i22);
                }
            }
            C5257D0 c5257d0 = C5257D0.f21180a;
            C9008B4 c9008b4 = new C9008B4(concurrentHashMap, interfaceC8960r, this.f37849u, this.f37850v, this.f37851w, m2232k0, this.f37852x, this.f37853y, null);
            this.f37845q = 1;
            if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5254C0(this.f37848t, c9008b4, null), this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
