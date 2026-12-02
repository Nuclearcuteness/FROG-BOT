package p074I4;

import android.content.Context;
import android.util.AtomicFile;
import com.anilili.MiruroApp;
import com.anilili.data.model.Media;
import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import p012B3.C0331a;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0854p0;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p059G6.C1332j;
import p068H7.C1497g;
import p085J7.AbstractC1957d;
import p091K4.C2211P7;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p357o7.C10363e;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p437y4.C12221l1;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12487h;

/* renamed from: I4.o */
/* loaded from: classes3.dex */
public final class C1777o {

    /* renamed from: b */
    public static Context f6340b;

    /* renamed from: c */
    public static C12470D f6341c;

    /* renamed from: d */
    public static C2211P7 f6342d;

    /* renamed from: f */
    public static volatile C1764b f6344f;

    /* renamed from: g */
    public static volatile long f6345g;

    /* renamed from: a */
    public static final C1777o f6339a = new C1777o();

    /* renamed from: e */
    public static final C10725c f6343e = new C10725c();

    /* renamed from: a */
    public static final void m3846a(AtomicFile atomicFile) {
        C12472F c12472f = new C12472F();
        if (f6342d == null) {
            AbstractC5444k.m9032l("konoha");
            throw null;
        }
        c12472f.m19719i("https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/".concat("recs/neighbours-v1.tsv.gz"));
        c12472f.m19713c(new C12487h(true, false, -1, -1, false, false, false, -1, -1, false, false, false, null));
        C1497g m19712b = c12472f.m19712b();
        C12470D c12470d = f6341c;
        if (c12470d == null) {
            AbstractC5444k.m9032l("client");
            throw null;
        }
        C12476J m2010f = c12470d.m19710b(m19712b).m2010f();
        try {
            if (m2010f.f52603p == 404) {
                m2010f.close();
                return;
            }
            if (!m2010f.m19739e()) {
                throw new IllegalStateException(("Neighbour graph HTTP " + m2010f.f52603p).toString());
            }
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            if (abstractC12477K == null) {
                throw new IllegalStateException("Required value was null.");
            }
            InterfaceC3590l mo2384l = abstractC12477K.mo2384l();
            if (mo2384l.mo6574j(25165825L)) {
                throw new IllegalArgumentException("Neighbour graph too large");
            }
            byte[] mo6577o = mo2384l.mo6577o();
            m2010f.close();
            C1764b m3849i = m3849i(mo6577o);
            FileOutputStream startWrite = atomicFile.startWrite();
            try {
                startWrite.write(mo6577o);
                atomicFile.finishWrite(startWrite);
                f6344f = m3849i;
                C3057n0 c3057n0 = C3057n0.f11008a;
                String str = m3849i.f6301g;
                AbstractC10303E.m16441E(AbstractC5147m.m8450u("Neighbour graph updated generated=", m3849i.f6295a.length, str, " titles=", " edges="), m3849i.f6299e.length, c3057n0);
            } catch (Throwable th) {
                atomicFile.failWrite(startWrite);
                throw th;
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static final C1332j m3847b() {
        C1332j c1332j = new C1332j();
        c1332j.addAll(((Map) ((C9528m0) C0812O.f2926n.f40064m).getValue()).keySet());
        Iterator it = ((Iterable) ((C9528m0) C0812O.f2922j.f40064m).getValue()).iterator();
        while (it.hasNext()) {
            c1332j.add(Integer.valueOf(((C0799B) it.next()).f2861a));
        }
        Iterator it2 = ((Iterable) ((C9528m0) C0812O.f2924l.f40064m).getValue()).iterator();
        while (it2.hasNext()) {
            c1332j.add(Integer.valueOf(((C0854p0) it2.next()).f3045a));
        }
        Iterator it3 = ((Iterable) ((C9528m0) AbstractC1787y.f6362d.f40064m).getValue()).iterator();
        while (it3.hasNext()) {
            c1332j.add(Integer.valueOf(((C1763a) it3.next()).f6291a));
        }
        return AbstractC12295c.m19531h(c1332j);
    }

    /* renamed from: c */
    public static void m3848c(MiruroApp miruroApp, C12470D c12470d, C2211P7 c2211p7) {
        f6340b = miruroApp.getApplicationContext();
        f6341c = c12470d;
        f6342d = c2211p7;
    }

    /* renamed from: i */
    public static C1764b m3849i(byte[] bArr) {
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        try {
            C1764b m4047H = AbstractC1957d.m4047H(gZIPInputStream);
            gZIPInputStream.close();
            return m4047H;
        } finally {
        }
    }

    /* renamed from: j */
    public static ArrayList m3850j() {
        Iterable iterable = (Iterable) ((C9528m0) C0812O.f2922j.f40064m).getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!((C0799B) obj).f2872l) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            C0799B c0799b = (C0799B) obj2;
            arrayList2.add(new C1765c(c0799b.f2861a, c0799b.f2870j, c0799b.f2871k.size()));
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x021d, code lost:
    
        if (r1 == r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x005d, code lost:
    
        if (r5 == r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0267, code lost:
    
        if (r1 == r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0269, code lost:
    
        return r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0065 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r23v0, types: [I4.o] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Object] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3851d(int i8, AbstractC3097c abstractC3097c) {
        C1768f c1768f;
        int i9;
        int i10;
        Object m3855h;
        C1764b c1764b;
        Object obj;
        int intValue;
        Integer num;
        Object obj2;
        if (abstractC3097c instanceof C1768f) {
            c1768f = (C1768f) abstractC3097c;
            int i11 = c1768f.f6313s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1768f.f6313s = i11 - Integer.MIN_VALUE;
                Object obj3 = c1768f.f6311q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c1768f.f6313s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    i10 = i8;
                    c1768f.f6310p = i10;
                    c1768f.f6313s = 1;
                    m3855h = m3855h(c1768f);
                } else if (i9 == 1) {
                    int i12 = c1768f.f6310p;
                    AbstractC4759u.m7881Y(obj3);
                    m3855h = obj3;
                    i10 = i12;
                } else {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        intValue = c1768f.f6310p;
                        AbstractC4759u.m7881Y(obj3);
                        List list = (List) obj3;
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            if (((Media) obj2).getId() == intValue) {
                                break;
                            }
                        }
                        Media media = (Media) obj2;
                        if (media == null) {
                            return null;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : list) {
                            if (((Media) obj4).getId() != intValue) {
                                arrayList.add(obj4);
                            }
                        }
                        C1767e c1767e = new C1767e(arrayList, media);
                        if (arrayList.isEmpty()) {
                            return null;
                        }
                        return c1767e;
                    }
                    intValue = c1768f.f6310p;
                    AbstractC4759u.m7881Y(obj3);
                    List list2 = (List) obj3;
                    if (list2.isEmpty()) {
                        return null;
                    }
                    List m7871M = AbstractC4759u.m7871M(new Integer(intValue));
                    List list3 = list2;
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new Integer(((C1766d) it2.next()).f6305a));
                    }
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(m7871M, arrayList2);
                    c1768f.f6310p = intValue;
                    c1768f.f6313s = 3;
                    obj3 = m3852e(m2317c1, c1768f);
                }
                c1764b = (C1764b) m3855h;
                if (c1764b != null) {
                    return null;
                }
                Set set = C1779q.f6350a;
                Collection collection = (Collection) ((C9528m0) AbstractC1787y.f6362d.f40064m).getValue();
                ArrayList m3850j = m3850j();
                long currentTimeMillis = System.currentTimeMillis();
                AbstractC5444k.m9028h(collection, "list");
                ArrayList m3858c = C1779q.m3858c(collection, m3850j, null, currentTimeMillis, 4);
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m3858c, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                int size = m3858c.size();
                int i13 = 0;
                while (i13 < size) {
                    Object obj5 = m3858c.get(i13);
                    i13++;
                    C1780r c1780r = (C1780r) obj5;
                    linkedHashMap.put(Integer.valueOf(c1780r.f6351a), Double.valueOf(c1780r.f6352b));
                    m3858c = m3858c;
                }
                Collection collection2 = collection;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj6 : collection2) {
                    C1763a c1763a = (C1763a) obj6;
                    String upperCase = c1763a.f6292b.toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    if (C1779q.f6350a.contains(upperCase)) {
                        Double d8 = (Double) linkedHashMap.get(Integer.valueOf(c1763a.f6291a));
                        if ((d8 != null ? d8.doubleValue() : 0.0d) > 0.0d) {
                            arrayList3.add(obj6);
                        }
                    }
                }
                List m2324j1 = AbstractC1147p.m2324j1(arrayList3, new C0331a(4));
                ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                Iterator it3 = m2324j1.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(Integer.valueOf(((C1763a) it3.next()).f6291a));
                }
                int size2 = arrayList4.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList4.get(i14);
                    i14++;
                    C6434f m3844b = c1764b.m3844b(((Integer) obj).intValue());
                    if (m3844b != null && !m3844b.isEmpty()) {
                        break;
                    }
                }
                Integer num2 = (Integer) obj;
                if (num2 == null) {
                    HashSet hashSet = new HashSet();
                    Iterator it4 = collection2.iterator();
                    while (it4.hasNext()) {
                        hashSet.add(Integer.valueOf(((C1763a) it4.next()).f6291a));
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size3 = m3850j.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj7 = m3850j.get(i15);
                        i15++;
                        C1765c c1765c = (C1765c) obj7;
                        if (!hashSet.contains(Integer.valueOf(c1765c.f6302a)) && c1765c.f6303b >= 3) {
                            arrayList5.add(obj7);
                        }
                    }
                    List m2324j12 = AbstractC1147p.m2324j1(arrayList5, new C0331a(5));
                    ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(m2324j12, 10));
                    Iterator it5 = m2324j12.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(Integer.valueOf(((C1765c) it5.next()).f6302a));
                    }
                    int size4 = arrayList6.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= size4) {
                            num = 0;
                            break;
                        }
                        num = arrayList6.get(i16);
                        i16++;
                        C6434f m3844b2 = c1764b.m3844b(((Integer) num).intValue());
                        if (m3844b2 != null && !m3844b2.isEmpty()) {
                            break;
                        }
                    }
                    num2 = num;
                }
                if (num2 == null) {
                    return null;
                }
                intValue = num2.intValue();
                C10363e c10363e = AbstractC7655P.f31475a;
                C1769g c1769g = new C1769g(c1764b, intValue, i10, null);
                c1768f.f6310p = intValue;
                c1768f.f6313s = 2;
                obj3 = AbstractC7635F.m13216H(c10363e, c1769g, c1768f);
            }
        }
        c1768f = new C1768f(this, abstractC3097c);
        Object obj32 = c1768f.f6311q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c1768f.f6313s;
        if (i9 != 0) {
        }
        c1764b = (C1764b) m3855h;
        if (c1764b != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068 A[LOOP:0: B:14:0x0062->B:16:0x0068, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m3852e(ArrayList arrayList, AbstractC3097c abstractC3097c) {
        C1770h c1770h;
        int i8;
        Collection collection;
        int m2224c0;
        Iterator it;
        int size;
        int i9;
        if (abstractC3097c instanceof C1770h) {
            c1770h = (C1770h) abstractC3097c;
            int i10 = c1770h.f6320s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1770h.f6320s = i10 - Integer.MIN_VALUE;
                Object obj = c1770h.f6318q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1770h.f6320s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12221l1 c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    c1770h.f6317p = arrayList;
                    c1770h.f6320s = 1;
                    Set set = C12221l1.f51585q;
                    obj = c12221l1.m19405C(arrayList, c1770h);
                    collection = arrayList;
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Collection collection2 = (List) c1770h.f6317p;
                    AbstractC4759u.m7881Y(obj);
                    collection = collection2;
                }
                Iterable iterable = (Iterable) obj;
                m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(iterable, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                for (Object obj2 : iterable) {
                    linkedHashMap.put(new Integer(((Media) obj2).getId()), obj2);
                }
                boolean booleanValue = ((Boolean) ((C9528m0) C2880c2.f10135L.f40064m).getValue()).booleanValue();
                ArrayList arrayList2 = new ArrayList();
                it = collection.iterator();
                while (it.hasNext()) {
                    Media media = (Media) linkedHashMap.get(new Integer(((Number) it.next()).intValue()));
                    if (media != null) {
                        arrayList2.add(media);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                size = arrayList2.size();
                i9 = 0;
                while (i9 < size) {
                    Object obj3 = arrayList2.get(i9);
                    i9++;
                    Media media2 = (Media) obj3;
                    if (!booleanValue || !media2.isAdult()) {
                        arrayList3.add(obj3);
                    }
                }
                return arrayList3;
            }
        }
        c1770h = new C1770h(this, abstractC3097c);
        Object obj4 = c1770h.f6318q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1770h.f6320s;
        if (i8 != 0) {
        }
        Iterable iterable2 = (Iterable) obj4;
        m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(iterable2, 10));
        if (m2224c0 < 16) {
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
        while (r8.hasNext()) {
        }
        boolean booleanValue2 = ((Boolean) ((C9528m0) C2880c2.f10135L.f40064m).getValue()).booleanValue();
        ArrayList arrayList22 = new ArrayList();
        it = collection.iterator();
        while (it.hasNext()) {
        }
        ArrayList arrayList32 = new ArrayList();
        size = arrayList22.size();
        i9 = 0;
        while (i9 < size) {
        }
        return arrayList32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        if (r14 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r14 == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3853f(int i8, AbstractC3097c abstractC3097c) {
        C1771i c1771i;
        int i9;
        C1764b c1764b;
        if (abstractC3097c instanceof C1771i) {
            c1771i = (C1771i) abstractC3097c;
            int i10 = c1771i.f6324s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1771i.f6324s = i10 - Integer.MIN_VALUE;
                Object obj = c1771i.f6322q;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c1771i.f6324s;
                C1157z c1157z = C1157z.f3959m;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c1771i.f6321p = i8;
                    c1771i.f6324s = 1;
                    obj = m3855h(c1771i);
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            return obj;
                        }
                        i8 = c1771i.f6321p;
                        AbstractC4759u.m7881Y(obj);
                        List list = (List) obj;
                        if (!list.isEmpty()) {
                            List m2335u1 = AbstractC1147p.m2335u1(list);
                            Collections.shuffle(m2335u1);
                            List m2326l1 = AbstractC1147p.m2326l1(m2335u1, i8);
                            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
                            Iterator it = m2326l1.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new Integer(((C1766d) it.next()).f6305a));
                            }
                            c1771i.f6324s = 3;
                            Object m3852e = m3852e(arrayList, c1771i);
                            return m3852e == obj2 ? obj2 : m3852e;
                        }
                        return c1157z;
                    }
                    i8 = c1771i.f6321p;
                    AbstractC4759u.m7881Y(obj);
                }
                c1764b = (C1764b) obj;
                if (c1764b != null) {
                    Set set = C1779q.f6350a;
                    ArrayList m3858c = C1779q.m3858c((Collection) ((C9528m0) AbstractC1787y.f6362d.f40064m).getValue(), m3850j(), (Map) ((C9528m0) AbstractC1787y.f6364f.f40064m).getValue(), 0L, 8);
                    C10363e c10363e = AbstractC7655P.f31475a;
                    C1772j c1772j = new C1772j(c1764b, m3858c, null);
                    c1771i.f6321p = i8;
                    c1771i.f6324s = 2;
                    obj = AbstractC7635F.m13216H(c10363e, c1772j, c1771i);
                }
                return c1157z;
            }
        }
        c1771i = new C1771i(this, abstractC3097c);
        Object obj3 = c1771i.f6322q;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c1771i.f6324s;
        C1157z c1157z2 = C1157z.f3959m;
        if (i9 != 0) {
        }
        c1764b = (C1764b) obj3;
        if (c1764b != null) {
        }
        return c1157z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
    
        if (r15 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c7, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
    
        if (r15 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x004c, code lost:
    
        if (r15 == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3854g(int i8, AbstractC3097c abstractC3097c) {
        C1773k c1773k;
        int i9;
        C1764b c1764b;
        if (abstractC3097c instanceof C1773k) {
            c1773k = (C1773k) abstractC3097c;
            int i10 = c1773k.f6330s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1773k.f6330s = i10 - Integer.MIN_VALUE;
                Object obj = c1773k.f6328q;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c1773k.f6330s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c1773k.f6327p = i8;
                    c1773k.f6330s = 1;
                    obj = m3855h(c1773k);
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            List list = (List) obj;
                            C1767e c1767e = new C1767e(list, null);
                            if (list.isEmpty()) {
                                return null;
                            }
                            return c1767e;
                        }
                        AbstractC4759u.m7881Y(obj);
                        List list2 = (List) obj;
                        if (!list2.isEmpty()) {
                            List list3 = list2;
                            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                            Iterator it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new Integer(((C1766d) it.next()).f6305a));
                            }
                            c1773k.f6330s = 3;
                            obj = m3852e(arrayList, c1773k);
                        }
                        return null;
                    }
                    i8 = c1773k.f6327p;
                    AbstractC4759u.m7881Y(obj);
                }
                c1764b = (C1764b) obj;
                if (c1764b != null) {
                    Set set = C1779q.f6350a;
                    ArrayList m3858c = C1779q.m3858c((Collection) ((C9528m0) AbstractC1787y.f6362d.f40064m).getValue(), m3850j(), (Map) ((C9528m0) AbstractC1787y.f6364f.f40064m).getValue(), 0L, 8);
                    C10363e c10363e = AbstractC7655P.f31475a;
                    C1774l c1774l = new C1774l(c1764b, m3858c, i8, null);
                    c1773k.f6330s = 2;
                    obj = AbstractC7635F.m13216H(c10363e, c1774l, c1773k);
                }
                return null;
            }
        }
        c1773k = new C1773k(this, abstractC3097c);
        Object obj3 = c1773k.f6328q;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c1773k.f6330s;
        if (i9 != 0) {
        }
        c1764b = (C1764b) obj3;
        if (c1764b != null) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x004b, code lost:
    
        if (r8.m17199d(r0) == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055 A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {all -> 0x0072, blocks: (B:25:0x004e, B:28:0x0055), top: B:24:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r2v4, types: [q7.a] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3855h(AbstractC3097c abstractC3097c) {
        C1775m c1775m;
        int i8;
        C10725c c10725c;
        InterfaceC10723a interfaceC10723a;
        Throwable th;
        C1764b c1764b;
        try {
            if (abstractC3097c instanceof C1775m) {
                c1775m = (C1775m) abstractC3097c;
                int i9 = c1775m.f6337s;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c1775m.f6337s = i9 - Integer.MIN_VALUE;
                    Object obj = c1775m.f6335q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c1775m.f6337s;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c10725c = f6343e;
                        c1775m.f6334p = c10725c;
                        c1775m.f6337s = 1;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC10723a = c1775m.f6334p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                c1764b = (C1764b) obj;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return c1764b;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                throw th;
                            }
                        }
                        ?? r22 = c1775m.f6334p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = r22;
                    }
                    if (f6340b != null) {
                        interfaceC10723a = c10725c;
                        c1764b = null;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return c1764b;
                    }
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C1776n c1776n = new C1776n(2, null);
                    c1775m.f6334p = c10725c;
                    c1775m.f6337s = 2;
                    Object m13216H = AbstractC7635F.m13216H(executorC10362d, c1776n, c1775m);
                    if (m13216H != enumC2975a) {
                        interfaceC10723a = c10725c;
                        obj = m13216H;
                        c1764b = (C1764b) obj;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return c1764b;
                    }
                    return enumC2975a;
                }
            }
            if (f6340b != null) {
            }
        } catch (Throwable th3) {
            interfaceC10723a = c10725c;
            th = th3;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
        c1775m = new C1775m(this, abstractC3097c);
        Object obj2 = c1775m.f6335q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1775m.f6337s;
        if (i8 != 0) {
        }
    }
}
