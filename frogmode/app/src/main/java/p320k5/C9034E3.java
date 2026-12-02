package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;
import p449z7.C12470D;

/* renamed from: k5.E3 */
/* loaded from: classes3.dex */
public final class C9034E3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37795q;

    /* renamed from: r */
    public final /* synthetic */ C9186V3 f37796r;

    /* renamed from: s */
    public final /* synthetic */ C12470D f37797s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9034E3(C9186V3 c9186v3, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37796r = c9186v3;
        this.f37797s = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9034E3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9034E3(this.f37796r, this.f37797s, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009e A[EDGE_INSN: B:36:0x009e->B:37:0x009e BREAK  A[LOOP:1: B:25:0x006c->B:63:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[LOOP:1: B:25:0x006c->B:63:?, LOOP_END, SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0911j c0911j;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37795q;
        C9186V3 c9186v3 = this.f37796r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!AbstractC7056w.m12384B0(c9186v3.f38682h, "native-live-resolver", true)) {
                throw new IllegalStateException("Not a native live resolver source");
            }
            ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(c9186v3.f38678d), c9186v3.f38683i);
            ArrayList arrayList = new ArrayList();
            int size = m2317c1.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj2 = m2317c1.get(i9);
                i9++;
                if (AbstractC7056w.m12391I0((String) obj2, "https://", true)) {
                    arrayList.add(obj2);
                }
            }
            List m2295G0 = AbstractC1147p.m2295G0(arrayList);
            if (m2295G0.isEmpty()) {
                throw new IllegalStateException("No native live resolver targets");
            }
            long currentTimeMillis = System.currentTimeMillis();
            List list = m2295G0;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c0911j = null;
                    break;
                }
                String str = (String) it.next();
                C9414t3 c9414t3 = (C9414t3) C9115N3.f38261b.get(str);
                if (c9414t3 != null) {
                    if (currentTimeMillis - c9414t3.f39758b >= 20000) {
                        c9414t3 = null;
                    }
                    if (c9414t3 != null) {
                        c0911j = new C0911j(str, c9414t3.f39757a);
                        if (c0911j == null) {
                            break;
                        }
                    }
                }
                c0911j = null;
                if (c0911j == null) {
                }
            }
            if (c0911j != null) {
                String str2 = (String) c0911j.f3268m;
                C9423u3 c9423u3 = (C9423u3) c0911j.f3269n;
                ConcurrentHashMap concurrentHashMap = C9115N3.f38262c;
                C9115N3 c9115n3 = C9115N3.f38260a;
                concurrentHashMap.put(C9115N3.m15250w(c9186v3), str2);
                return C9115N3.m15234c(c9423u3, c9186v3);
            }
            ArrayList arrayList2 = new ArrayList();
            long j8 = Long.MAX_VALUE;
            for (Object obj3 : list) {
                Long l8 = (Long) C9115N3.f38263d.get((String) obj3);
                if (l8 != null) {
                    long longValue = l8.longValue();
                    if (longValue > currentTimeMillis) {
                        j8 = Math.min(j8, longValue);
                    }
                }
                arrayList2.add(obj3);
            }
            if (arrayList2.isEmpty()) {
                throw new C9432v3(j8 - currentTimeMillis);
            }
            C9115N3 c9115n32 = C9115N3.f38260a;
            this.f37795q = 1;
            obj = AbstractC7635F.m13212D(new C9070I3(arrayList2, c9186v3, this.f37797s, null), this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C9423u3 c9423u32 = (C9423u3) obj;
        C9115N3.f38261b.put(c9423u32.f39789c, new C9414t3(c9423u32, System.currentTimeMillis()));
        ConcurrentHashMap concurrentHashMap2 = C9115N3.f38262c;
        C9115N3 c9115n33 = C9115N3.f38260a;
        String m15250w = C9115N3.m15250w(c9186v3);
        String str3 = c9423u32.f39789c;
        concurrentHashMap2.put(m15250w, str3);
        C9115N3.f38263d.remove(str3);
        return C9115N3.m15234c(c9423u32, c9186v3);
    }
}
