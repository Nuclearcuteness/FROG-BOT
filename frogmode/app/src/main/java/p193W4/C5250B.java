package p193W4;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;
import p414v7.C11588d;
import p423w7.C11862s;

/* renamed from: W4.B */
/* loaded from: classes3.dex */
public final class C5250B extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5376n f21151q;

    /* renamed from: r */
    public int f21152r;

    /* renamed from: s */
    public final /* synthetic */ Context f21153s;

    /* renamed from: t */
    public final /* synthetic */ LocalDate f21154t;

    /* renamed from: u */
    public final /* synthetic */ boolean f21155u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5250B(Context context, LocalDate localDate, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21153s = context;
        this.f21154t = localDate;
        this.f21155u = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5250B) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5250B(this.f21153s, this.f21154t, this.f21155u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5376n c5376n;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21152r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5376n m8744b = C5253C.f21161a.m8744b(this.f21153s, this.f21154t);
            long currentTimeMillis = System.currentTimeMillis();
            long j8 = m8744b.f21824d > 0 ? 60000L : 600000L;
            if (!this.f21155u) {
                long j9 = m8744b.f21822b;
                if (j9 > 0) {
                    long j10 = currentTimeMillis - j9;
                    if (0 <= j10 && j10 < j8) {
                        return m8744b;
                    }
                }
            }
            C5247A c5247a = new C5247A(currentTimeMillis, this.f21153s.getSharedPreferences("frog_manga_community_schedule", 0), this.f21154t, this.f21153s, null);
            this.f21151q = m8744b;
            this.f21152r = 1;
            Object m13230k = AbstractC7635F.m13230k(c5247a, this);
            if (m13230k == enumC2975a) {
                return enumC2975a;
            }
            c5376n = m8744b;
            obj = m13230k;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5376n = this.f21151q;
            AbstractC4759u.m7881Y(obj);
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((C0914m) ((C0911j) obj2).f3269n).f3271m instanceof C0913l) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj3 = arrayList.get(i9);
            i9++;
            arrayList2.add((String) ((C0911j) obj3).f3268m);
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList2);
        if (m2337w1.size() == 2 && c5376n.f21822b == 0) {
            throw new IllegalStateException("Community chapter feeds are temporarily unavailable.");
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj4 = ((C0914m) ((C0911j) it.next()).f3269n).f3271m;
            C1157z c1157z = C1157z.f3959m;
            if (obj4 instanceof C0913l) {
                obj4 = c1157z;
            }
            AbstractC1154w.m2361v0(arrayList3, (Iterable) obj4);
        }
        String localDate = this.f21154t.toString();
        AbstractC5444k.m9027g(localDate, "toString(...)");
        long currentTimeMillis2 = System.currentTimeMillis();
        List list2 = c5376n.f21823c;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : list2) {
            if (m2337w1.contains(((C5318Y) obj5).f21514d)) {
                arrayList4.add(obj5);
            }
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList3, arrayList4);
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size2 = m2317c1.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj6 = m2317c1.get(i10);
            i10++;
            if (hashSet.add(((C5318Y) obj6).m8811c())) {
                arrayList5.add(obj6);
            }
        }
        C5376n c5376n2 = new C5376n(m2337w1.size(), currentTimeMillis2, localDate, arrayList5);
        Context context = this.f21153s;
        synchronized (C5253C.f21161a) {
            try {
                LinkedHashMap linkedHashMap = C5253C.f21164d;
                linkedHashMap.remove(localDate);
                linkedHashMap.put(localDate, c5376n2);
                while (true) {
                    LinkedHashMap linkedHashMap2 = C5253C.f21164d;
                    if (linkedHashMap2.size() > 10) {
                        Set keySet = linkedHashMap2.keySet();
                        AbstractC5444k.m9027g(keySet, "<get-keys>(...)");
                        linkedHashMap2.remove(AbstractC1147p.m2298J0(keySet));
                    } else {
                        SharedPreferences.Editor edit = context.getSharedPreferences("frog_manga_community_schedule", 0).edit();
                        C11862s c11862s = C5253C.f21162b;
                        Collection values = linkedHashMap2.values();
                        AbstractC5444k.m9027g(values, "<get-values>(...)");
                        List m2332r1 = AbstractC1147p.m2332r1(values);
                        c11862s.getClass();
                        edit.putString("days", c11862s.m19039c(new C11588d(C5376n.Companion.serializer(), 0), m2332r1)).apply();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5376n2;
    }
}
