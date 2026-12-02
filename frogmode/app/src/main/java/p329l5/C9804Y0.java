package p329l5;

import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p050F6.C1157z;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p152R6.AbstractC4000l;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5274J;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7056w;
import p277g0.C7362o;
import p277g0.C7368u;
import p277g0.C7373z;
import p293h7.AbstractC7635F;
import p320k5.C9002A7;
import p320k5.C9042F2;
import p320k5.C9071I4;
import p320k5.C9092K7;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9137P7;
import p320k5.C9167T2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.C9321j3;
import p320k5.C9370o4;
import p320k5.C9379p4;
import p320k5.C9402s0;
import p320k5.C9462y6;
import p320k5.EnumC8999A4;
import p320k5.EnumC9062H4;
import p320k5.EnumC9257d;
import p320k5.EnumC9336k8;
import p320k5.EnumC9348m0;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p383r7.C10806b;
import p383r7.C10807c;
import p398t7.C11139c;
import p414v7.C11620u;
import p414v7.C11621v;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;
import p442z0.AbstractC12295c;

/* renamed from: l5.Y0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9804Y0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f41591m;

    /* renamed from: n */
    public final /* synthetic */ Object f41592n;

    /* renamed from: o */
    public final /* synthetic */ Object f41593o;

    public /* synthetic */ C9804Y0(Object obj, int i8, Object obj2) {
        this.f41591m = i8;
        this.f41592n = obj;
        this.f41593o = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x0513 A[Catch: all -> 0x0474, TryCatch #0 {all -> 0x0474, blocks: (B:175:0x0450, B:176:0x045c, B:178:0x0462, B:182:0x0478, B:184:0x047c, B:185:0x0487, B:187:0x048f, B:190:0x04f4, B:191:0x04fc, B:192:0x050d, B:194:0x0513, B:197:0x0524, B:202:0x0528, B:207:0x0499, B:208:0x049d, B:210:0x04a3, B:212:0x04b9, B:215:0x04bf, B:216:0x04cc, B:218:0x04d2, B:221:0x04e9, B:224:0x04f0), top: B:174:0x0450 }] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        Object obj;
        ArrayList arrayList;
        C6491A m15602f;
        Integer num;
        Object obj2 = null;
        int i8 = 0;
        switch (this.f41591m) {
            case 0:
                ((ConnectivityManager) this.f41592n).unregisterNetworkCallback((C9813Z0) this.f41593o);
                return C0900B.f3255a;
            case 1:
                C9261d3 c9261d3 = (C9261d3) this.f41592n;
                C9137P7 c9137p7 = (C9137P7) this.f41593o;
                synchronized (c9261d3) {
                    try {
                        Iterator it = ((Iterable) c9261d3.f39035a.getValue()).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj = it.next();
                                if (AbstractC5444k.m9023c(((C9203X2) obj).f38788a, "liked-songs")) {
                                }
                            } else {
                                obj = null;
                            }
                        }
                        C9203X2 c9203x2 = (C9203X2) obj;
                        if (c9203x2 == null) {
                            c9203x2 = new C9203X2("liked-songs", "Liked songs", C1157z.f3959m);
                        }
                        List<C9137P7> list = c9203x2.f38790c;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            for (C9137P7 c9137p72 : list) {
                                C9042F2 c9042f2 = C9042F2.f37831a;
                                if (C9042F2.m15153p(c9137p72.f38386c, c9137p72.f38387d, c9137p7.f38386c, c9137p7.f38387d) || c9137p72.equals(c9137p7)) {
                                    List list2 = c9203x2.f38790c;
                                    arrayList = new ArrayList();
                                    for (Object obj3 : list2) {
                                        C9137P7 c9137p73 = (C9137P7) obj3;
                                        C9042F2 c9042f22 = C9042F2.f37831a;
                                        if (!C9042F2.m15153p(c9137p73.f38386c, c9137p73.f38387d, c9137p7.f38386c, c9137p7.f38387d) && !c9137p73.equals(c9137p7)) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    Iterable iterable = (Iterable) c9261d3.f39035a.getValue();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj4 : iterable) {
                                        if (!AbstractC5444k.m9023c(((C9203X2) obj4).f38788a, "liked-songs")) {
                                            arrayList2.add(obj4);
                                        }
                                    }
                                    c9261d3.m15406c(AbstractC1147p.m2318d1(arrayList2, C9203X2.m15362a(c9203x2, null, arrayList, 3)));
                                }
                            }
                        }
                        arrayList = AbstractC1147p.m2318d1(c9203x2.f38790c, c9137p7);
                        Iterable iterable2 = (Iterable) c9261d3.f39035a.getValue();
                        ArrayList arrayList22 = new ArrayList();
                        while (r3.hasNext()) {
                        }
                        c9261d3.m15406c(AbstractC1147p.m2318d1(arrayList22, C9203X2.m15362a(c9203x2, null, arrayList, 3)));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return C0900B.f3255a;
            case 2:
                C9042F2 c9042f23 = C9042F2.f37831a;
                C9132P2 m15155s = C9042F2.m15155s((C9321j3) this.f41592n, true);
                if (m15155s != null) {
                    C9181U7 c9181u7 = (C9181U7) this.f41593o;
                    c9181u7.f38640b.m15341f(m15155s);
                    c9181u7.m15318o(new C9101L7(m15155s.f38350a, 1));
                }
                return C0900B.f3255a;
            case 3:
                ((C11885b) ((InterfaceC11884a) this.f41592n)).m19065a(0);
                ((InterfaceC5040a) this.f41593o).mo15a();
                return C0900B.f3255a;
            case 4:
                C9379p4 c9379p4 = C9379p4.f39575a;
                String str = ((C9370o4) this.f41592n).f39535a;
                AbstractC5444k.m9028h(str, "id");
                List list3 = C9379p4.f39580f;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it2 = list3.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (AbstractC5444k.m9023c(((C9370o4) it2.next()).f39535a, str)) {
                                Iterator it3 = C9379p4.f39580f.iterator();
                                while (true) {
                                    boolean hasNext = it3.hasNext();
                                    C9379p4 c9379p42 = C9379p4.f39575a;
                                    if (hasNext) {
                                        Object next = it3.next();
                                        C9370o4 c9370o4 = (C9370o4) next;
                                        if (AbstractC5444k.m9023c(c9370o4.f39535a, str) && C9379p4.m15601e(c9370o4)) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                if (((C9370o4) obj2) != null && (m15602f = C9379p4.m15602f(str)) != null) {
                                    m15602f.m11295g();
                                }
                                List list4 = C9379p4.f39580f;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj5 : list4) {
                                    if (!AbstractC5444k.m9023c(((C9370o4) obj5).f39535a, str)) {
                                        arrayList3.add(obj5);
                                    }
                                }
                                C9379p4.f39580f = arrayList3;
                                C9379p4.f39581g = AbstractC1130L.m2240S(C9379p4.f39581g, str);
                                File file = C9379p4.f39579e;
                                if (file != null) {
                                    Pattern compile = Pattern.compile("[^a-zA-Z0-9._-]");
                                    AbstractC5444k.m9027g(compile, "compile(...)");
                                    String replaceAll = compile.matcher(str).replaceAll("_");
                                    AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
                                    AbstractC4000l.m7149z0(file, replaceAll.concat(".m3u")).delete();
                                }
                                C9379p4.m15603g();
                            }
                        }
                    }
                }
                ((C9181U7) this.f41593o).f38640b.m15353w(false);
                return C0900B.f3255a;
            case 5:
                ((C9181U7) this.f41592n).m15318o(new C9092K7(((C9644G1) this.f41593o).f40694a));
                return C0900B.f3255a;
            case 6:
                C9071I4 c9071i4 = (C9071I4) this.f41592n;
                c9071i4.f37999g.clear();
                c9071i4.f38002j.clear();
                SharedPreferences sharedPreferences = c9071i4.f37995c;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                Set<String> keySet = sharedPreferences.getAll().keySet();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj6 : keySet) {
                    String str2 = (String) obj6;
                    AbstractC5444k.m9025e(str2);
                    if (AbstractC7056w.m12391I0(str2, "tv_watched_", false) || AbstractC7056w.m12391I0(str2, "search_", false)) {
                        arrayList4.add(obj6);
                    }
                }
                int size = arrayList4.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj7 = arrayList4.get(i9);
                    i9++;
                    edit.remove((String) obj7);
                }
                edit.apply();
                c9071i4.f37997e.clear();
                c9071i4.f37998f.clear();
                c9071i4.f38000h.clear();
                c9071i4.f38001i.clear();
                c9071i4.f38004l.clear();
                c9071i4.f38007o.clear();
                c9071i4.f38008p.m8390g(0);
                c9071i4.f38005m.setValue(C1120B.f3914m);
                sharedPreferences.edit().remove("spins").remove("reminders").remove("read").apply();
                c9071i4.m15205d();
                C5274J c5274j = c9071i4.f37996d;
                if (c5274j != null) {
                    SharedPreferences sharedPreferences2 = c5274j.f21300a;
                    SharedPreferences.Editor remove = sharedPreferences2.edit().remove("history");
                    Set<String> keySet2 = sharedPreferences2.getAll().keySet();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj8 : keySet2) {
                        String str3 = (String) obj8;
                        AbstractC5444k.m9025e(str3);
                        if (AbstractC7056w.m12391I0(str3, "page_", false)) {
                            arrayList5.add(obj8);
                        }
                    }
                    int size2 = arrayList5.size();
                    while (i8 < size2) {
                        Object obj9 = arrayList5.get(i8);
                        i8++;
                        remove.remove((String) obj9);
                    }
                    remove.apply();
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f41593o;
                List list5 = AbstractC9761T2.f41287a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                return C0900B.f3255a;
            case 7:
                ((InterfaceC5122Z) this.f41593o).setValue(Boolean.TRUE);
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5170j0(((EnumC2941u) this.f41592n).m5225a());
                return C0900B.f3255a;
            case 8:
                C9181U7 c9181u72 = (C9181U7) this.f41592n;
                EnumC9062H4 enumC9062H4 = EnumC9062H4.f37941v;
                EnumC9062H4 enumC9062H42 = c9181u72.f38639a;
                C9765T6 c9765t6 = (C9765T6) this.f41593o;
                if (enumC9062H42 == enumC9062H4 && (num = c9765t6.f41345e) != null) {
                    c9181u72.m15318o(new C9101L7(num.intValue(), 1));
                } else if (enumC9062H42 != enumC9062H4) {
                    Integer num2 = c9765t6.f41345e;
                    if (num2 != null) {
                        c9181u72.m15318o(new C9002A7(num2.intValue()));
                    } else {
                        c9181u72.m15305b();
                        c9181u72.m15325v(EnumC9336k8.f39328o);
                        c9181u72.m15322s(c9765t6.f41346f);
                    }
                }
                return C0900B.f3255a;
            case 9:
                List list6 = AbstractC9674J4.f40847a;
                ((C5130d0) this.f41593o).m8390g(-3);
                ((C9181U7) this.f41592n).f38633B.m8390g(0);
                return C0900B.f3255a;
            case 10:
                ((C9402s0) this.f41592n).m15645o((EnumC8999A4) this.f41593o);
                return C0900B.f3255a;
            case 11:
                C9071I4 c9071i42 = ((C9181U7) this.f41592n).f38641c;
                C9462y6 c9462y6 = (C9462y6) this.f41593o;
                c9071i42.m15212k(c9462y6.f39948b, c9462y6.f39949c, 1.0f, false);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((InterfaceC5122Z) this.f41593o).setValue((C9167T2) this.f41592n);
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C9181U7 c9181u73 = (C9181U7) this.f41592n;
                c9181u73.getClass();
                EnumC9348m0 enumC9348m0 = (EnumC9348m0) this.f41593o;
                if (enumC9348m0 != c9181u73.m15309f()) {
                    String m15304a = C9181U7.m15304a(c9181u73);
                    String m15314k = c9181u73.m15314k();
                    C7368u c7368u = c9181u73.f38637F;
                    c7368u.put(m15304a, m15314k);
                    c9181u73.f38634C.setValue(enumC9348m0);
                    String str4 = (String) c7368u.get(C9181U7.m15304a(c9181u73));
                    if (str4 == null) {
                        str4 = "";
                    }
                    c9181u73.m15322s(str4);
                    c9181u73.f38636E.setValue(null);
                    c9181u73.m15324u(null);
                    c9181u73.f38663y.m8390g(0);
                    c9181u73.f38654p.clear();
                    c9181u73.f38655q.m8390g(0);
                    c9181u73.f38656r.m8390g(0);
                }
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C9071I4 c9071i43 = (C9071I4) this.f41592n;
                C7362o c7362o = c9071i43.f37998f.f30205n;
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = c7362o.iterator();
                while (((C7373z) it4).hasNext()) {
                    Object next2 = ((C7373z) it4).next();
                    if (!c9071i43.f38000h.contains(((Map.Entry) next2).getKey())) {
                        arrayList6.add(next2);
                    }
                }
                List<Map.Entry> m2324j1 = AbstractC1147p.m2324j1(arrayList6, new C9661I0(14));
                ArrayList arrayList7 = new ArrayList();
                for (Map.Entry entry : m2324j1) {
                    C9132P2 m15345m = ((C9193W1) this.f41593o).m15345m(((Number) entry.getKey()).intValue());
                    C0911j c0911j = m15345m != null ? new C0911j(m15345m, entry.getValue()) : null;
                    if (c0911j != null) {
                        arrayList7.add(c0911j);
                    }
                }
                return arrayList7;
            case AbstractC12295c.f51960e /* 15 */:
                C9181U7 c9181u74 = (C9181U7) this.f41592n;
                c9181u74.getClass();
                EnumC9257d enumC9257d = (EnumC9257d) this.f41593o;
                AbstractC5444k.m9028h(enumC9257d, "value");
                if (enumC9257d != c9181u74.m15308e()) {
                    String m15304a2 = C9181U7.m15304a(c9181u74);
                    String m15314k2 = c9181u74.m15314k();
                    C7368u c7368u2 = c9181u74.f38637F;
                    c7368u2.put(m15304a2, m15314k2);
                    c9181u74.f38635D.setValue(enumC9257d);
                    String str5 = (String) c7368u2.get(C9181U7.m15304a(c9181u74));
                    if (str5 == null) {
                        str5 = "";
                    }
                    c9181u74.m15322s(str5);
                    c9181u74.f38636E.setValue(null);
                    c9181u74.m15324u(null);
                    c9181u74.f38663y.m8390g(0);
                    c9181u74.f38654p.clear();
                    c9181u74.f38655q.m8390g(0);
                    c9181u74.f38656r.m8390g(0);
                }
                return C0900B.f3255a;
            case 16:
                AbstractC7635F.m13243x((C10207e) this.f41592n, null, null, new C9748R7((C9181U7) this.f41593o, null), 3);
                return C0900B.f3255a;
            case 17:
                return AbstractC10108l.m16112O((String) this.f41592n, C11139c.f47421f, new SerialDescriptor[0], new C10806b((C10807c) this.f41593o, i8));
            default:
                C11621v c11621v = (C11621v) this.f41592n;
                c11621v.getClass();
                Enum[] enumArr = c11621v.f49279a;
                C11620u c11620u = new C11620u((String) this.f41593o, enumArr.length);
                for (Enum r02 : enumArr) {
                    c11620u.m18855m(r02.name(), false);
                }
                return c11620u;
        }
    }
}
