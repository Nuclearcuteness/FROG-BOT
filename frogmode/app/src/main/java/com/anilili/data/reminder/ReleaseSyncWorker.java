package com.anilili.data.reminder;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListCollection;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.MediaListGroup;
import com.anilili.data.model.Viewer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p039E4.C0812O;
import p039E4.C0854p0;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p082J4.AbstractC1913g;
import p082J4.AbstractC1922p;
import p082J4.C1923q;
import p082J4.C1924r;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p166T3.C4503d;
import p166T3.C4517r;
import p166T3.C4518s;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p423w7.C11862s;
import p437y4.C12221l1;
import p446z4.AbstractC12440f;
import p446z4.C12438e;

/* loaded from: classes.dex */
public final class ReleaseSyncWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReleaseSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0114 A[Catch: Exception -> 0x0212, LOOP:0: B:14:0x010e->B:16:0x0114, LOOP_END, TryCatch #0 {Exception -> 0x0212, blocks: (B:12:0x0031, B:13:0x0101, B:14:0x010e, B:16:0x0114, B:18:0x0127, B:19:0x0135, B:21:0x013b, B:24:0x0151, B:29:0x0155, B:30:0x0191, B:33:0x01e9, B:39:0x0046, B:40:0x00df, B:44:0x00ee, B:48:0x015b, B:49:0x016e, B:51:0x0174, B:54:0x018a, B:59:0x018e, B:65:0x0069, B:67:0x006d, B:68:0x0088, B:70:0x008e, B:72:0x009f, B:74:0x00ab, B:77:0x00b9, B:82:0x00bd, B:86:0x020b, B:87:0x0211), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x013b A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:12:0x0031, B:13:0x0101, B:14:0x010e, B:16:0x0114, B:18:0x0127, B:19:0x0135, B:21:0x013b, B:24:0x0151, B:29:0x0155, B:30:0x0191, B:33:0x01e9, B:39:0x0046, B:40:0x00df, B:44:0x00ee, B:48:0x015b, B:49:0x016e, B:51:0x0174, B:54:0x018a, B:59:0x018e, B:65:0x0069, B:67:0x006d, B:68:0x0088, B:70:0x008e, B:72:0x009f, B:74:0x00ab, B:77:0x00b9, B:82:0x00bd, B:86:0x020b, B:87:0x0211), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:12:0x0031, B:13:0x0101, B:14:0x010e, B:16:0x0114, B:18:0x0127, B:19:0x0135, B:21:0x013b, B:24:0x0151, B:29:0x0155, B:30:0x0191, B:33:0x01e9, B:39:0x0046, B:40:0x00df, B:44:0x00ee, B:48:0x015b, B:49:0x016e, B:51:0x0174, B:54:0x018a, B:59:0x018e, B:65:0x0069, B:67:0x006d, B:68:0x0088, B:70:0x008e, B:72:0x009f, B:74:0x00ab, B:77:0x00b9, B:82:0x00bd, B:86:0x020b, B:87:0x0211), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015b A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:12:0x0031, B:13:0x0101, B:14:0x010e, B:16:0x0114, B:18:0x0127, B:19:0x0135, B:21:0x013b, B:24:0x0151, B:29:0x0155, B:30:0x0191, B:33:0x01e9, B:39:0x0046, B:40:0x00df, B:44:0x00ee, B:48:0x015b, B:49:0x016e, B:51:0x0174, B:54:0x018a, B:59:0x018e, B:65:0x0069, B:67:0x006d, B:68:0x0088, B:70:0x008e, B:72:0x009f, B:74:0x00ab, B:77:0x00b9, B:82:0x00bd, B:86:0x020b, B:87:0x0211), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10806d(InterfaceC2717d interfaceC2717d) {
        C1924r c1924r;
        int i8;
        C12221l1 c12221l1;
        List list;
        List list2;
        List list3;
        List list4;
        int size;
        Iterator it;
        try {
            if (interfaceC2717d instanceof C1924r) {
                c1924r = (C1924r) interfaceC2717d;
                int i9 = c1924r.f6953t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c1924r.f6953t = i9 - Integer.MIN_VALUE;
                    Object obj = c1924r.f6951r;
                    Serializable serializable = EnumC2975a.f10724m;
                    i8 = c1924r.f6953t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (!((Boolean) ((C9528m0) C2880c2.f10329v.f40064m).getValue()).booleanValue()) {
                            AbstractC1913g.m3949a();
                            return new C4518s();
                        }
                        c12221l1 = AbstractC10102f.f43269a;
                        if (c12221l1 == null) {
                            AbstractC5444k.m9032l("repository");
                            throw null;
                        }
                        Iterable iterable = (Iterable) ((C9528m0) C0812O.f2924l.f40064m).getValue();
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                        Iterator it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new Integer(((C0854p0) it2.next()).f3045a));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = arrayList.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj2 = arrayList.get(i10);
                            i10++;
                            if (((Number) obj2).intValue() > 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        List m2323i1 = AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(arrayList2));
                        c1924r.f6949p = c12221l1;
                        c1924r.f6950q = m2323i1;
                        c1924r.f6953t = 1;
                        Set set = C12221l1.f51585q;
                        Object m19405C = c12221l1.m19405C(m2323i1, c1924r);
                        if (m19405C == serializable) {
                            return serializable;
                        }
                        list = m2323i1;
                        obj = m19405C;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            list3 = c1924r.f6950q;
                            list4 = (List) c1924r.f6949p;
                            AbstractC4759u.m7881Y(obj);
                            HashSet hashSet = new HashSet();
                            it = ((List) obj).iterator();
                            while (it.hasNext()) {
                                hashSet.add(new Integer(((Media) it.next()).getId()));
                            }
                            C11862s c11862s = AbstractC1913g.f6917a;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj3 : list3) {
                                if (!hashSet.contains(new Integer(((Media) obj3).getId()))) {
                                    arrayList3.add(obj3);
                                }
                            }
                            AbstractC1913g.m3955g(arrayList3);
                            list = list4;
                            list2 = list3;
                            C4503d c4503d = AbstractC1922p.f6944a;
                            Context context = this.f17472a;
                            AbstractC5444k.m9027g(context, "getApplicationContext(...)");
                            context.getApplicationContext().getSharedPreferences("automatic-release-sync-state", 0).edit().putLong("last-success-utc-ms", System.currentTimeMillis()).apply();
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            C0911j c0911j = new C0911j("requestedItems", new Integer(list.size()));
                            C0911j c0911j2 = new C0911j("savedItems", new Integer(list2.size()));
                            size = list.size() - list2.size();
                            if (size < 0) {
                                size = 0;
                            }
                            C3057n0.m5402f(c3057n0, "release_sync", "work.succeeded", AbstractC1125G.m2226e0(c0911j, c0911j2, new C0911j("missingItems", new Integer(size))), 8);
                            return new C4518s();
                        }
                        list = c1924r.f6950q;
                        c12221l1 = (C12221l1) c1924r.f6949p;
                        AbstractC4759u.m7881Y(obj);
                    }
                    list2 = (List) obj;
                    C12438e c12438e = C12438e.f52436a;
                    if (C12438e.m19668c() == null) {
                        C11862s c11862s2 = AbstractC1913g.f6917a;
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : list2) {
                            if (hashSet2.add(new Integer(((Media) obj4).getId()))) {
                                arrayList4.add(obj4);
                            }
                        }
                        AbstractC1913g.m3955g(arrayList4);
                        C4503d c4503d2 = AbstractC1922p.f6944a;
                        Context context2 = this.f17472a;
                        AbstractC5444k.m9027g(context2, "getApplicationContext(...)");
                        context2.getApplicationContext().getSharedPreferences("automatic-release-sync-state", 0).edit().putLong("last-success-utc-ms", System.currentTimeMillis()).apply();
                        C3057n0 c3057n02 = C3057n0.f11008a;
                        C0911j c0911j3 = new C0911j("requestedItems", new Integer(list.size()));
                        C0911j c0911j22 = new C0911j("savedItems", new Integer(list2.size()));
                        size = list.size() - list2.size();
                        if (size < 0) {
                        }
                        C3057n0.m5402f(c3057n02, "release_sync", "work.succeeded", AbstractC1125G.m2226e0(c0911j3, c0911j22, new C0911j("missingItems", new Integer(size))), 8);
                        return new C4518s();
                    }
                    c1924r.f6949p = list;
                    c1924r.f6950q = list2;
                    c1924r.f6953t = 2;
                    Serializable m11580g = m11580g(c12221l1, c1924r);
                    if (m11580g != serializable) {
                        list3 = list2;
                        obj = m11580g;
                        list4 = list;
                        HashSet hashSet3 = new HashSet();
                        it = ((List) obj).iterator();
                        while (it.hasNext()) {
                        }
                        C11862s c11862s3 = AbstractC1913g.f6917a;
                        ArrayList arrayList32 = new ArrayList();
                        while (r13.hasNext()) {
                        }
                        AbstractC1913g.m3955g(arrayList32);
                        list = list4;
                        list2 = list3;
                        C4503d c4503d22 = AbstractC1922p.f6944a;
                        Context context22 = this.f17472a;
                        AbstractC5444k.m9027g(context22, "getApplicationContext(...)");
                        context22.getApplicationContext().getSharedPreferences("automatic-release-sync-state", 0).edit().putLong("last-success-utc-ms", System.currentTimeMillis()).apply();
                        C3057n0 c3057n022 = C3057n0.f11008a;
                        C0911j c0911j32 = new C0911j("requestedItems", new Integer(list.size()));
                        C0911j c0911j222 = new C0911j("savedItems", new Integer(list2.size()));
                        size = list.size() - list2.size();
                        if (size < 0) {
                        }
                        C3057n0.m5402f(c3057n022, "release_sync", "work.succeeded", AbstractC1125G.m2226e0(c0911j32, c0911j222, new C0911j("missingItems", new Integer(size))), 8);
                        return new C4518s();
                    }
                    return serializable;
                }
            }
            if (i8 != 0) {
            }
            list2 = (List) obj;
            C12438e c12438e2 = C12438e.f52436a;
            if (C12438e.m19668c() == null) {
            }
        } catch (Exception unused) {
            return new C4517r();
        }
        c1924r = new C1924r(this, (AbstractC3097c) interfaceC2717d);
        Object obj5 = c1924r.f6951r;
        Serializable serializable2 = EnumC2975a.f10724m;
        i8 = c1924r.f6953t;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|7|(1:(1:(25:11|12|13|14|15|(1:17)|18|(1:20)|(1:22)|23|(2:26|24)|27|28|(3:30|(3:32|33|34)(1:36)|35)|37|38|(3:40|(3:42|43|44)(1:46)|45)|47|48|(3:50|(3:52|53|54)(1:56)|55)|57|58|(3:60|(3:62|63|64)(1:66)|65)|67|68)(2:73|74))(2:75|76))(3:103|(1:105)(1:111)|(8:107|86|87|88|90|91|(23:94|14|15|(0)|18|(0)|(0)|23|(1:24)|27|28|(0)|37|38|(0)|47|48|(0)|57|58|(0)|67|68)|93)(2:108|(2:110|93)))|77|78|(1:80)|81|(1:83)(1:101)|(8:85|86|87|88|90|91|(0)|93)(1:100)))|114|6|7|(0)(0)|77|78|(0)|81|(0)(0)|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0045, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x006f, code lost:
    
        r10 = p174U3.AbstractC4759u.m7903z(r10);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d8 A[LOOP:0: B:24:0x00d2->B:26:0x00d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.List] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m11580g(C12221l1 c12221l1, AbstractC3097c abstractC3097c) {
        C1923q c1923q;
        int i8;
        Object m7903z;
        int i9;
        Set m2244W;
        Set set;
        Integer num;
        Object m7903z2;
        C1157z lists;
        Iterator it;
        int size;
        int i10;
        int i11;
        int size2;
        int i12;
        int size3;
        int i13;
        int size4;
        if (abstractC3097c instanceof C1923q) {
            c1923q = (C1923q) abstractC3097c;
            int i14 = c1923q.f6948s;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c1923q.f6948s = i14 - Integer.MIN_VALUE;
                Object obj = c1923q.f6946q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1923q.f6948s;
                C1157z c1157z = C1157z.f3959m;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12438e c12438e = C12438e.f52436a;
                    String m19668c = C12438e.m19668c();
                    Integer m19676c = m19668c != null ? AbstractC12440f.m19676c(m19668c) : null;
                    if (m19676c != null) {
                        i9 = m19676c.intValue();
                        m2244W = AbstractC1130L.m2244W("CURRENT", "REPEATING");
                        try {
                            c1923q.f6945p = m2244W;
                            c1923q.f6948s = 2;
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            obj = c12221l1.f51588a.m4517l(i9, c1923q);
                        } catch (Throwable th2) {
                            th = th2;
                            set = m2244W;
                            m7903z2 = AbstractC4759u.m7903z(th);
                            if (m7903z2 instanceof C0913l) {
                            }
                            MediaListCollection mediaListCollection = (MediaListCollection) m7903z2;
                            if (mediaListCollection != null) {
                            }
                            if (lists != null) {
                            }
                            ArrayList arrayList = new ArrayList();
                            it = c1157z.iterator();
                            while (it.hasNext()) {
                            }
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList2 = new ArrayList();
                            size = arrayList.size();
                            i10 = 0;
                            i11 = 0;
                            while (i11 < size) {
                            }
                            ArrayList arrayList3 = new ArrayList();
                            size2 = arrayList2.size();
                            i12 = 0;
                            while (i12 < size2) {
                            }
                            ArrayList arrayList4 = new ArrayList();
                            size3 = arrayList3.size();
                            i13 = 0;
                            while (i13 < size3) {
                            }
                            HashSet hashSet2 = new HashSet();
                            ArrayList arrayList5 = new ArrayList();
                            size4 = arrayList4.size();
                            while (i10 < size4) {
                            }
                            return arrayList5;
                        }
                        if (obj != enumC2975a) {
                            set = m2244W;
                            m7903z2 = (MediaListCollection) obj;
                            if (m7903z2 instanceof C0913l) {
                            }
                            MediaListCollection mediaListCollection2 = (MediaListCollection) m7903z2;
                            if (mediaListCollection2 != null) {
                            }
                            if (lists != null) {
                            }
                            ArrayList arrayList6 = new ArrayList();
                            it = c1157z.iterator();
                            while (it.hasNext()) {
                            }
                            HashSet hashSet3 = new HashSet();
                            ArrayList arrayList22 = new ArrayList();
                            size = arrayList6.size();
                            i10 = 0;
                            i11 = 0;
                            while (i11 < size) {
                            }
                            ArrayList arrayList32 = new ArrayList();
                            size2 = arrayList22.size();
                            i12 = 0;
                            while (i12 < size2) {
                            }
                            ArrayList arrayList42 = new ArrayList();
                            size3 = arrayList32.size();
                            i13 = 0;
                            while (i13 < size3) {
                            }
                            HashSet hashSet22 = new HashSet();
                            ArrayList arrayList52 = new ArrayList();
                            size4 = arrayList42.size();
                            while (i10 < size4) {
                            }
                            return arrayList52;
                        }
                        return enumC2975a;
                    }
                    c1923q.f6945p = c12221l1;
                    c1923q.f6948s = 1;
                    obj = c12221l1.f51588a.m4518m(c1923q);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        set = (Set) c1923q.f6945p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            m7903z2 = (MediaListCollection) obj;
                        } catch (Throwable th3) {
                            th = th3;
                            m7903z2 = AbstractC4759u.m7903z(th);
                            if (m7903z2 instanceof C0913l) {
                            }
                            MediaListCollection mediaListCollection22 = (MediaListCollection) m7903z2;
                            if (mediaListCollection22 != null) {
                            }
                            if (lists != null) {
                            }
                            ArrayList arrayList62 = new ArrayList();
                            it = c1157z.iterator();
                            while (it.hasNext()) {
                            }
                            HashSet hashSet32 = new HashSet();
                            ArrayList arrayList222 = new ArrayList();
                            size = arrayList62.size();
                            i10 = 0;
                            i11 = 0;
                            while (i11 < size) {
                            }
                            ArrayList arrayList322 = new ArrayList();
                            size2 = arrayList222.size();
                            i12 = 0;
                            while (i12 < size2) {
                            }
                            ArrayList arrayList422 = new ArrayList();
                            size3 = arrayList322.size();
                            i13 = 0;
                            while (i13 < size3) {
                            }
                            HashSet hashSet222 = new HashSet();
                            ArrayList arrayList522 = new ArrayList();
                            size4 = arrayList422.size();
                            while (i10 < size4) {
                            }
                            return arrayList522;
                        }
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = null;
                        }
                        MediaListCollection mediaListCollection222 = (MediaListCollection) m7903z2;
                        lists = mediaListCollection222 != null ? mediaListCollection222.getLists() : null;
                        if (lists != null) {
                            c1157z = lists;
                        }
                        ArrayList arrayList622 = new ArrayList();
                        it = c1157z.iterator();
                        while (it.hasNext()) {
                            AbstractC1154w.m2361v0(arrayList622, ((MediaListGroup) it.next()).getEntries());
                        }
                        HashSet hashSet322 = new HashSet();
                        ArrayList arrayList2222 = new ArrayList();
                        size = arrayList622.size();
                        i10 = 0;
                        i11 = 0;
                        while (i11 < size) {
                            Object obj2 = arrayList622.get(i11);
                            i11++;
                            if (AbstractC10303E.m16444H(((MediaListEntry) obj2).getId(), hashSet322)) {
                                arrayList2222.add(obj2);
                            }
                        }
                        ArrayList arrayList3222 = new ArrayList();
                        size2 = arrayList2222.size();
                        i12 = 0;
                        while (i12 < size2) {
                            Object obj3 = arrayList2222.get(i12);
                            i12++;
                            if (AbstractC1147p.m2294F0(set, ((MediaListEntry) obj3).getStatus())) {
                                arrayList3222.add(obj3);
                            }
                        }
                        ArrayList arrayList4222 = new ArrayList();
                        size3 = arrayList3222.size();
                        i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList3222.get(i13);
                            i13++;
                            Media media = ((MediaListEntry) obj4).getMedia();
                            if (media != null) {
                                arrayList4222.add(media);
                            }
                        }
                        HashSet hashSet2222 = new HashSet();
                        ArrayList arrayList5222 = new ArrayList();
                        size4 = arrayList4222.size();
                        while (i10 < size4) {
                            Object obj5 = arrayList4222.get(i10);
                            i10++;
                            if (AbstractC10303E.m16444H(((Media) obj5).getId(), hashSet2222)) {
                                arrayList5222.add(obj5);
                            }
                        }
                        return arrayList5222;
                    }
                    c12221l1 = (C12221l1) c1923q.f6945p;
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z = (Viewer) obj;
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                Viewer viewer = (Viewer) m7903z;
                num = viewer == null ? new Integer(viewer.getId()) : null;
                if (num != null) {
                    return c1157z;
                }
                i9 = num.intValue();
                m2244W = AbstractC1130L.m2244W("CURRENT", "REPEATING");
                c1923q.f6945p = m2244W;
                c1923q.f6948s = 2;
                obj = c12221l1.f51588a.m4517l(i9, c1923q);
                if (obj != enumC2975a) {
                }
                return enumC2975a;
            }
        }
        c1923q = new C1923q(this, abstractC3097c);
        Object obj6 = c1923q.f6946q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1923q.f6948s;
        C1157z c1157z2 = C1157z.f3959m;
        if (i8 != 0) {
        }
        m7903z = (Viewer) obj6;
        if (m7903z instanceof C0913l) {
        }
        Viewer viewer2 = (Viewer) m7903z;
        if (viewer2 == null) {
        }
        if (num != null) {
        }
    }
}
