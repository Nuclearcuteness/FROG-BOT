package p320k5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.C7640H0;
import p293h7.C7703r;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p414v7.C11588d;
import p423w7.C11862s;

/* renamed from: k5.d3 */
/* loaded from: classes3.dex */
public final class C9261d3 {

    /* renamed from: e */
    public static final C9005B1 f39033e = new C9005B1();

    /* renamed from: f */
    public static volatile C9261d3 f39034f;

    /* renamed from: a */
    public final C9528m0 f39035a;

    /* renamed from: b */
    public final Object f39036b;

    /* renamed from: c */
    public final Object f39037c;

    /* renamed from: d */
    public final Object f39038d;

    public C9261d3(Context context) {
        Object m7903z;
        String str = "[]";
        SharedPreferences sharedPreferences = context.getSharedPreferences("listening_playlists", 0);
        this.f39036b = sharedPreferences;
        C11862s m16041H = AbstractC10102f.m16041H(new C9023D1(8));
        this.f39037c = m16041H;
        try {
            String string = sharedPreferences.getString("lists", "[]");
            if (string != null) {
                str = string;
            }
            m7903z = (List) m16041H.m19038b(str, new C11588d(C9203X2.Companion.serializer(), 0));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C9528m0 m15748b = AbstractC9502Z.m15748b(C0914m.m1988a(m7903z) != null ? C1157z.f3959m : m7903z);
        this.f39035a = m15748b;
        this.f39038d = new C9497U(m15748b);
    }

    /* renamed from: a */
    public synchronized String m15404a(String str, C9137P7 c9137p7) {
        String uuid;
        AbstractC5444k.m9028h(str, "name");
        String m12332D1 = AbstractC7049p.m12332D1(80, AbstractC7049p.m12333E1(str).toString());
        if (m12332D1.length() <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        uuid = UUID.randomUUID().toString();
        AbstractC5444k.m9027g(uuid, "toString(...)");
        m15406c(AbstractC1147p.m2318d1((Collection) this.f39035a.getValue(), new C9203X2(uuid, m12332D1, AbstractC1148q.m2347j0(c9137p7))));
        return uuid;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x015d, code lost:
    
        if (r1 == r3) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x015f, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x015d -> B:11:0x0160). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m15405b(Context context, String str, AbstractC3097c abstractC3097c) {
        C9212Y2 c9212y2;
        int i8;
        Object obj;
        Map map;
        Iterator it;
        List list;
        Context context2;
        Collection arrayList;
        Iterator it2;
        Context context3;
        if (abstractC3097c instanceof C9212Y2) {
            c9212y2 = (C9212Y2) abstractC3097c;
            int i9 = c9212y2.f38831v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9212y2.f38831v = i9 - Integer.MIN_VALUE;
                Object obj2 = c9212y2.f38829t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9212y2.f38831v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    Iterator it3 = ((Iterable) this.f39035a.getValue()).iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        if (AbstractC5444k.m9023c(((C9203X2) obj).f38788a, str)) {
                            break;
                        }
                    }
                    C9203X2 c9203x2 = (C9203X2) obj;
                    List list2 = c9203x2 != null ? c9203x2.f38790c : null;
                    if (list2 == null) {
                        list2 = C1157z.f3959m;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List list3 = list2;
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(((C9137P7) it4.next()).f38384a);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList2.get(i11);
                        i11++;
                        if (!AbstractC7056w.m12391I0(((C9132P2) obj3).f38365p, "deezer:", false)) {
                            arrayList3.add(obj3);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    while (i10 < size2) {
                        Object obj4 = arrayList3.get(i10);
                        i10++;
                        if (AbstractC10303E.m16444H(((C9132P2) obj4).f38350a, hashSet)) {
                            arrayList4.add(obj4);
                        }
                    }
                    map = linkedHashMap;
                    it = AbstractC1147p.m2293E0(arrayList4, 4).iterator();
                    list = list2;
                    context2 = context;
                } else if (i8 == 1) {
                    it = c9212y2.f38828s;
                    map = (Map) c9212y2.f38827r;
                    list = (List) c9212y2.f38826q;
                    Context context4 = c9212y2.f38825p;
                    AbstractC4759u.m7881Y(obj2);
                    context2 = context4;
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it2 = c9212y2.f38828s;
                    arrayList = (Collection) c9212y2.f38827r;
                    map = (Map) c9212y2.f38826q;
                    context3 = c9212y2.f38825p;
                    AbstractC4759u.m7881Y(obj2);
                    AbstractC1154w.m2361v0(arrayList, (Iterable) obj2);
                    if (!it2.hasNext()) {
                        return (List) arrayList;
                    }
                    C9251c3 c9251c3 = new C9251c3((List) it2.next(), context3, map, null);
                    c9212y2.f38825p = context3;
                    c9212y2.f38826q = map;
                    c9212y2.f38827r = arrayList;
                    c9212y2.f38828s = it2;
                    c9212y2.f38831v = 2;
                    obj2 = AbstractC7635F.m13212D(c9251c3, c9212y2);
                }
                while (it.hasNext()) {
                    C9231a3 c9231a3 = new C9231a3((List) it.next(), context2, map, null);
                    c9212y2.f38825p = context2;
                    c9212y2.f38826q = list;
                    c9212y2.f38827r = map;
                    c9212y2.f38828s = it;
                    c9212y2.f38831v = 1;
                    if (AbstractC7635F.m13212D(c9231a3, c9212y2) == enumC2975a) {
                        break;
                    }
                }
                ArrayList m2293E0 = AbstractC1147p.m2293E0(list, 3);
                arrayList = new ArrayList();
                it2 = m2293E0.iterator();
                context3 = context2;
                if (!it2.hasNext()) {
                }
            }
        }
        c9212y2 = new C9212Y2(this, abstractC3097c);
        Object obj22 = c9212y2.f38829t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9212y2.f38831v;
        if (i8 != 0) {
        }
        while (it.hasNext()) {
        }
        ArrayList m2293E02 = AbstractC1147p.m2293E0(list, 3);
        arrayList = new ArrayList();
        it2 = m2293E02.iterator();
        context3 = context2;
        if (!it2.hasNext()) {
        }
    }

    /* renamed from: c */
    public void m15406c(ArrayList arrayList) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.f39036b).edit();
        C11862s c11862s = (C11862s) this.f39037c;
        c11862s.getClass();
        edit.putString("lists", c11862s.m19039c(new C11588d(C9203X2.Companion.serializer(), 0), arrayList)).apply();
        C9528m0 c9528m0 = this.f39035a;
        c9528m0.getClass();
        c9528m0.m15773k(null, arrayList);
    }

    /* renamed from: d */
    public synchronized void m15407d(InterfaceC5042c interfaceC5042c, String str) {
        try {
            AbstractC5444k.m9028h(str, "id");
            Iterable<C9203X2> iterable = (Iterable) this.f39035a.getValue();
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
            for (C9203X2 c9203x2 : iterable) {
                if (AbstractC5444k.m9023c(c9203x2.f38788a, str)) {
                    c9203x2 = (C9203X2) interfaceC5042c.mo350c(c9203x2);
                }
                arrayList.add(c9203x2);
            }
            m15406c(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    public C9261d3(C9528m0 c9528m0, C7636F0 c7636f0, C7640H0 c7640h0, C7703r c7703r) {
        this.f39035a = c9528m0;
        this.f39036b = c7636f0;
        this.f39037c = c7640h0;
        this.f39038d = c7703r;
    }
}
