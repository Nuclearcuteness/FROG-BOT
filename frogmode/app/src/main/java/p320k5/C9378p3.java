package p320k5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;
import p449z7.C12470D;

/* renamed from: k5.p3 */
/* loaded from: classes3.dex */
public final class C9378p3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39569q;

    /* renamed from: r */
    public /* synthetic */ Object f39570r;

    /* renamed from: s */
    public final /* synthetic */ List f39571s;

    /* renamed from: t */
    public final /* synthetic */ LocalDate f39572t;

    /* renamed from: u */
    public final /* synthetic */ long f39573u;

    /* renamed from: v */
    public final /* synthetic */ C12470D f39574v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9378p3(List list, LocalDate localDate, long j8, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39571s = list;
        this.f39572t = localDate;
        this.f39573u = j8;
        this.f39574v = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9378p3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9378p3 c9378p3 = new C9378p3(this.f39571s, this.f39572t, this.f39573u, this.f39574v, interfaceC2717d);
        c9378p3.f39570r = obj;
        return c9378p3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8 = 0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f39569q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39570r;
            List<String> list = this.f39571s;
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                LocalDate localDate = this.f39572t;
                List m2345h0 = AbstractC1148q.m2345h0(localDate.minusDays(1L), localDate);
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
                Iterator it = m2345h0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9369o3(str, (LocalDate) it.next(), this.f39573u, this.f39574v, null), 3));
                }
                AbstractC1154w.m2361v0(arrayList, arrayList2);
            }
            this.f39569q = 1;
            obj = AbstractC7635F.m13225f(arrayList, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        ArrayList m2355r0 = AbstractC1149r.m2355r0((Iterable) obj);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size = m2355r0.size();
        while (i8 < size) {
            Object obj2 = m2355r0.get(i8);
            i8++;
            C9331k3 c9331k3 = (C9331k3) obj2;
            if (hashSet.add(new C0911j(c9331k3.f39309b, c9331k3.f39308a))) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }
}
