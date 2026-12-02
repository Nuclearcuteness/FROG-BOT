package p256d4;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import p047F3.C1079r;
import p129P.AbstractC3489c;
import p166T3.AbstractC4497M;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p174U3.AbstractC4748j;
import p174U3.C4754p;
import p174U3.C4757s;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p247c4.C6492a;
import p247c4.C6493b;
import p247c4.C6494c;
import p247c4.C6504m;
import p247c4.C6505n;
import p247c4.C6508q;
import p247c4.C6510s;
import p247c4.C6516y;
import p442z0.AbstractC12295c;

/* renamed from: d4.c */
/* loaded from: classes.dex */
public abstract class AbstractC6836c {

    /* renamed from: a */
    public static final String f27370a = C4521v.m7576g("EnqueueRunnable");

    /* renamed from: a */
    public static void m12154a(C4754p c4754p) {
        boolean z8;
        c4754p.getClass();
        HashSet hashSet = new HashSet();
        hashSet.addAll(c4754p.f18808i);
        HashSet m7846u0 = C4754p.m7846u0(c4754p);
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                hashSet.removeAll(c4754p.f18808i);
                z8 = false;
                break;
            } else if (m7846u0.contains((String) it.next())) {
                z8 = true;
                break;
            }
        }
        if (z8) {
            throw new IllegalStateException("WorkContinuation has cycles (" + c4754p + ")");
        }
        C4757s c4757s = c4754p.f18804e;
        WorkDatabase workDatabase = c4757s.f18820c;
        workDatabase.m10813c();
        try {
            AbstractC3489c.m6421A(workDatabase, c4757s.f18819b, c4754p);
            boolean m12155b = m12155b(c4754p);
            workDatabase.m10827q();
            if (m12155b) {
                AbstractC4748j.m7845b(c4757s.f18819b, c4757s.f18820c, c4757s.f18822e);
            }
        } finally {
            workDatabase.m10821k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d0  */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.List] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m12155b(C4754p c4754p) {
        boolean z8;
        boolean z9;
        boolean z10;
        C4757s c4757s;
        boolean z11;
        WorkDatabase workDatabase;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        String[] strArr;
        ArrayList arrayList;
        c4754p.getClass();
        String[] strArr2 = (String[]) C4754p.m7846u0(c4754p).toArray(new String[0]);
        C4757s c4757s2 = c4754p.f18804e;
        c4757s2.f18819b.f17421d.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        boolean z16 = strArr2 != null && strArr2.length > 0;
        EnumC4493I enumC4493I = EnumC4493I.f17391o;
        EnumC4493I enumC4493I2 = EnumC4493I.f17394r;
        EnumC4493I enumC4493I3 = EnumC4493I.f17392p;
        WorkDatabase workDatabase2 = c4757s2.f18820c;
        if (z16) {
            z8 = true;
            z9 = false;
            z10 = false;
            for (String str : strArr2) {
                C6510s m11448j = workDatabase2.mo10831v().m11448j(str);
                if (m11448j == null) {
                    C4521v.m7575e().m7579c(f27370a, "Prerequisite " + str + " doesn't exist; not enqueuing");
                    break;
                }
                EnumC4493I enumC4493I4 = m11448j.f26275b;
                z8 &= enumC4493I4 == enumC4493I;
                if (enumC4493I4 == enumC4493I3) {
                    z10 = true;
                } else if (enumC4493I4 == enumC4493I2) {
                    z9 = true;
                }
            }
        } else {
            z8 = true;
            z9 = false;
            z10 = false;
        }
        String str2 = c4754p.f18805f;
        boolean isEmpty = TextUtils.isEmpty(str2);
        EnumC4493I enumC4493I5 = EnumC4493I.f17389m;
        if (!isEmpty && !z16) {
            ArrayList m11449k = workDatabase2.mo10831v().m11449k(str2);
            if (!m11449k.isEmpty()) {
                z11 = isEmpty;
                boolean z17 = z16;
                workDatabase = workDatabase2;
                int i8 = c4754p.f18806g;
                if (i8 != 3 && i8 != 4) {
                    if (i8 == 2) {
                        int size = m11449k.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = m11449k.get(i9);
                            i9++;
                            EnumC4493I enumC4493I6 = ((C6508q) obj).f26254b;
                            if (enumC4493I6 != enumC4493I5 && enumC4493I6 != EnumC4493I.f17390n) {
                            }
                            z15 = false;
                        }
                    }
                    WorkDatabase workDatabase3 = c4757s2.f18820c;
                    AbstractC5444k.m9027g(workDatabase3, "workManagerImpl.workDatabase");
                    workDatabase3.m10826p(new RunnableC6834a(workDatabase3, str2, c4757s2, 0));
                    C6516y mo10831v = workDatabase.mo10831v();
                    int size2 = m11449k.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = m11449k.get(i10);
                        i10++;
                        mo10831v.m11441c(((C6508q) obj2).f26253a);
                    }
                    c4757s = c4757s2;
                    z12 = z8;
                    z13 = z17;
                    z14 = true;
                    while (r6.hasNext()) {
                    }
                    z15 = z14;
                    c4754p.f18810k = true;
                    return z15;
                }
                C6494c mo10816f = workDatabase.mo10816f();
                ArrayList arrayList2 = new ArrayList();
                z12 = z8;
                int size3 = m11449k.size();
                boolean z18 = z9;
                int i11 = 0;
                while (i11 < size3) {
                    Object obj3 = m11449k.get(i11);
                    int i12 = i11 + 1;
                    ArrayList arrayList3 = m11449k;
                    C6508q c6508q = (C6508q) obj3;
                    int i13 = size3;
                    String str3 = c6508q.f26253a;
                    mo10816f.getClass();
                    C4757s c4757s3 = c4757s2;
                    C1079r m2161c = C1079r.m2161c(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                    m2161c.mo2166h(1, str3);
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) mo10816f.f26220m;
                    workDatabase_Impl.m10812b();
                    Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
                    try {
                        if (!(m19516K.moveToFirst() && m19516K.getInt(0) != 0)) {
                            EnumC4493I enumC4493I7 = c6508q.f26254b;
                            boolean z19 = z12 & (enumC4493I7 == enumC4493I);
                            if (enumC4493I7 == enumC4493I3) {
                                z10 = true;
                            } else if (enumC4493I7 == enumC4493I2) {
                                z18 = true;
                            }
                            arrayList2.add(c6508q.f26253a);
                            z12 = z19;
                        }
                        size3 = i13;
                        m11449k = arrayList3;
                        i11 = i12;
                        c4757s2 = c4757s3;
                    } finally {
                        m19516K.close();
                        m2161c.m2167i();
                    }
                }
                c4757s = c4757s2;
                if (i8 == 4 && (z18 || z10)) {
                    C6516y mo10831v2 = workDatabase.mo10831v();
                    ArrayList m11449k2 = mo10831v2.m11449k(str2);
                    int size4 = m11449k2.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj4 = m11449k2.get(i14);
                        i14++;
                        mo10831v2.m11441c(((C6508q) obj4).f26253a);
                    }
                    z9 = false;
                    z10 = false;
                    arrayList = Collections.EMPTY_LIST;
                } else {
                    z9 = z18;
                    arrayList = arrayList2;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z13 = strArr2.length > 0;
                z14 = false;
                for (AbstractC4497M abstractC4497M : c4754p.f18807h) {
                    C6510s c6510s = abstractC4497M.f17413b;
                    if (!z13 || z12) {
                        c6510s.f26287n = currentTimeMillis;
                    } else if (z10) {
                        c6510s.f26275b = enumC4493I3;
                    } else if (z9) {
                        c6510s.f26275b = enumC4493I2;
                    } else {
                        c6510s.f26275b = EnumC4493I.f17393q;
                    }
                    if (c6510s.f26275b == enumC4493I5) {
                        z14 = true;
                    }
                    C6516y mo10831v3 = workDatabase.mo10831v();
                    boolean z20 = z14;
                    C4757s c4757s4 = c4757s;
                    C6510s m6482s0 = AbstractC3489c.m6482s0(c4757s4.f18822e, c6510s);
                    WorkDatabase_Impl workDatabase_Impl2 = mo10831v3.f26307a;
                    workDatabase_Impl2.m10812b();
                    workDatabase_Impl2.m10813c();
                    try {
                        mo10831v3.f26308b.m11312f(m6482s0);
                        workDatabase_Impl2.m10827q();
                        workDatabase_Impl2.m10821k();
                        UUID uuid = abstractC4497M.f17412a;
                        if (z13) {
                            int length = strArr2.length;
                            strArr = strArr2;
                            int i15 = 0;
                            while (i15 < length) {
                                int i16 = i15;
                                String str4 = strArr[i16];
                                long j8 = currentTimeMillis;
                                String uuid2 = uuid.toString();
                                AbstractC5444k.m9027g(uuid2, "id.toString()");
                                C6492a c6492a = new C6492a(uuid2, str4);
                                C6494c mo10816f2 = workDatabase.mo10816f();
                                WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) mo10816f2.f26220m;
                                workDatabase_Impl3.m10812b();
                                workDatabase_Impl3.m10813c();
                                try {
                                    ((C6493b) mo10816f2.f26221n).m11312f(c6492a);
                                    workDatabase_Impl3.m10827q();
                                    workDatabase_Impl3.m10821k();
                                    i15 = i16 + 1;
                                    currentTimeMillis = j8;
                                } finally {
                                }
                            }
                        } else {
                            strArr = strArr2;
                        }
                        long j9 = currentTimeMillis;
                        C6491A mo10832w = workDatabase.mo10832w();
                        String uuid3 = uuid.toString();
                        AbstractC5444k.m9027g(uuid3, "id.toString()");
                        mo10832w.m11274G(uuid3, abstractC4497M.f17414c);
                        if (!z11) {
                            C6505n mo10829t = workDatabase.mo10829t();
                            String uuid4 = uuid.toString();
                            AbstractC5444k.m9027g(uuid4, "id.toString()");
                            C6504m c6504m = new C6504m(str2, uuid4);
                            WorkDatabase_Impl workDatabase_Impl4 = (WorkDatabase_Impl) mo10829t.f26245m;
                            workDatabase_Impl4.m10812b();
                            workDatabase_Impl4.m10813c();
                            try {
                                ((C6493b) mo10829t.f26246n).m11312f(c6504m);
                                workDatabase_Impl4.m10827q();
                            } finally {
                            }
                        }
                        c4757s = c4757s4;
                        z14 = z20;
                        strArr2 = strArr;
                        currentTimeMillis = j9;
                    } catch (Throwable th) {
                        workDatabase_Impl2.m10821k();
                        throw th;
                    }
                }
                z15 = z14;
                c4754p.f18810k = true;
                return z15;
            }
        }
        c4757s = c4757s2;
        z11 = isEmpty;
        workDatabase = workDatabase2;
        z12 = z8;
        z13 = z16;
        z14 = false;
        while (r6.hasNext()) {
        }
        z15 = z14;
        c4754p.f18810k = true;
        return z15;
    }
}
