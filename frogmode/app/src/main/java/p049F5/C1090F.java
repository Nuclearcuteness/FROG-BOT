package p049F5;

import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.internal.cast.C6642S1;
import com.google.android.gms.internal.cast.C6657W0;
import com.google.android.gms.internal.cast.C6671Z2;
import com.google.android.gms.internal.cast.C6719l1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p040E5.C0888p;
import p058G5.AbstractC1304g;
import p058G5.C1300c;
import p058G5.C1322y;
import p067H5.C1483j;
import p083J5.AbstractC1929a;
import p083J5.C1930b;

/* renamed from: F5.F */
/* loaded from: classes3.dex */
public final class C1090F extends AbstractC1304g {

    /* renamed from: m */
    public final /* synthetic */ int f3848m;

    /* renamed from: n */
    public final /* synthetic */ Object f3849n;

    public /* synthetic */ C1090F(int i8, Object obj) {
        this.f3848m = i8;
        this.f3849n = obj;
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: b */
    public void mo2179b() {
        switch (this.f3848m) {
            case 2:
                ((C1483j) this.f3849n).m3173b();
                break;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: d */
    public void mo2180d() {
        switch (this.f3848m) {
            case 2:
                ((C1483j) this.f3849n).m3173b();
                break;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: e */
    public void mo2181e() {
        switch (this.f3848m) {
            case 2:
                ((C1483j) this.f3849n).m3173b();
                break;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: f */
    public void mo2182f() {
        switch (this.f3848m) {
            case 2:
                ((C1483j) this.f3849n).m3173b();
                break;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: j */
    public void mo2183j() {
        switch (this.f3848m) {
            case 1:
                C1300c c1300c = (C1300c) this.f3849n;
                long m2689l = c1300c.m2689l();
                if (m2689l != c1300c.f4444a) {
                    c1300c.f4444a = m2689l;
                    c1300c.m2687j();
                    if (c1300c.f4444a != 0) {
                        c1300c.m2688k();
                        break;
                    }
                }
                break;
            case 2:
                ((C1483j) this.f3849n).m3173b();
                break;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: k */
    public void mo2184k(String str, long j8, int i8, long j9, long j10) {
        switch (this.f3848m) {
            case 0:
                C6642S1 c6642s1 = ((C1096d) this.f3849n).f3898l;
                if (c6642s1 != null) {
                    C6671Z2 m428B = c6642s1.f26882m.m428B();
                    C6657W0 c6657w0 = new C6657W0(str);
                    c6657w0.f26910b = j8;
                    c6657w0.f26911c = i8;
                    c6657w0.f26912d = j9;
                    c6657w0.f26913e = j10;
                    C6719l1 c6719l1 = new C6719l1(c6657w0);
                    c6719l1.f27125f = m428B.f26943h;
                    m428B.f26939d.add(c6719l1);
                    break;
                }
                break;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: l */
    public void mo2185l(int[] iArr) {
        switch (this.f3848m) {
            case 1:
                ArrayList m3973d = AbstractC1929a.m3973d(iArr);
                C1300c c1300c = (C1300c) this.f3849n;
                if (!((ArrayList) c1300c.f4447d).equals(m3973d)) {
                    c1300c.m2692o();
                    ((C1322y) c1300c.f4450g).evictAll();
                    ((ArrayList) c1300c.f4448e).clear();
                    c1300c.f4447d = m3973d;
                    C1300c.m2679i(c1300c);
                    c1300c.m2691n();
                    c1300c.m2690m();
                    break;
                }
                break;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: m */
    public void mo2186m(int[] iArr, int i8) {
        int i9;
        switch (this.f3848m) {
            case 1:
                if (i8 == 0) {
                    i9 = ((ArrayList) ((C1300c) this.f3849n).f4447d).size();
                } else {
                    i9 = ((SparseIntArray) ((C1300c) this.f3849n).f4449f).get(i8, -1);
                    if (i9 == -1) {
                        ((C1300c) this.f3849n).m2688k();
                        return;
                    }
                }
                ((C1300c) this.f3849n).m2692o();
                ((ArrayList) ((C1300c) this.f3849n).f4447d).addAll(i9, AbstractC1929a.m3973d(iArr));
                C1300c.m2679i((C1300c) this.f3849n);
                C1300c c1300c = (C1300c) this.f3849n;
                synchronized (((Set) c1300c.f4456m)) {
                    Iterator it = ((Set) c1300c.f4456m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((C1300c) this.f3849n).m2690m();
                return;
            default:
                return;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: n */
    public void mo2187n(C0888p[] c0888pArr) {
        switch (this.f3848m) {
            case 1:
                HashSet hashSet = new HashSet();
                C1300c c1300c = (C1300c) this.f3849n;
                ((ArrayList) c1300c.f4448e).clear();
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    int length = c0888pArr.length;
                    SparseIntArray sparseIntArray = (SparseIntArray) c1300c.f4449f;
                    if (i9 >= length) {
                        ArrayList arrayList = (ArrayList) c1300c.f4448e;
                        int size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            int i10 = sparseIntArray.get(((Integer) obj).intValue(), -1);
                            if (i10 != -1) {
                                hashSet.add(Integer.valueOf(i10));
                            }
                        }
                        arrayList.clear();
                        ArrayList arrayList2 = new ArrayList(hashSet);
                        Collections.sort(arrayList2);
                        c1300c.m2692o();
                        AbstractC1929a.m3975f(arrayList2);
                        C1300c.m2678h(c1300c);
                        c1300c.m2690m();
                        break;
                    } else {
                        C0888p c0888p = c0888pArr[i9];
                        int i11 = c0888p.f3188n;
                        ((C1322y) c1300c.f4450g).put(Integer.valueOf(i11), c0888p);
                        int i12 = sparseIntArray.get(i11, -1);
                        if (i12 == -1) {
                            c1300c.m2688k();
                            break;
                        } else {
                            hashSet.add(Integer.valueOf(i12));
                            i9++;
                        }
                    }
                }
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: q */
    public void mo2188q(int[] iArr) {
        switch (this.f3848m) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int i8 : iArr) {
                    ((C1322y) ((C1300c) this.f3849n).f4450g).remove(Integer.valueOf(i8));
                    int i9 = ((SparseIntArray) ((C1300c) this.f3849n).f4449f).get(i8, -1);
                    if (i9 == -1) {
                        ((C1300c) this.f3849n).m2688k();
                        return;
                    } else {
                        ((SparseIntArray) ((C1300c) this.f3849n).f4449f).delete(i8);
                        arrayList.add(Integer.valueOf(i9));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Collections.sort(arrayList);
                ((C1300c) this.f3849n).m2692o();
                ((ArrayList) ((C1300c) this.f3849n).f4447d).removeAll(AbstractC1929a.m3973d(iArr));
                C1300c.m2679i((C1300c) this.f3849n);
                C1300c c1300c = (C1300c) this.f3849n;
                AbstractC1929a.m3975f(arrayList);
                synchronized (((Set) c1300c.f4456m)) {
                    Iterator it = ((Set) c1300c.f4456m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((C1300c) this.f3849n).m2690m();
                return;
            default:
                return;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: s */
    public void mo2189s(ArrayList arrayList, ArrayList arrayList2, int i8) {
        switch (this.f3848m) {
            case 1:
                ArrayList arrayList3 = new ArrayList();
                int i9 = 0;
                if (i8 == 0) {
                    ((ArrayList) ((C1300c) this.f3849n).f4447d).size();
                } else if (arrayList2.isEmpty()) {
                    C1930b c1930b = (C1930b) ((C1300c) this.f3849n).f4445b;
                    Log.w(c1930b.f6967a, c1930b.m3979d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                } else if (((SparseIntArray) ((C1300c) this.f3849n).f4449f).get(i8, -1) == -1) {
                    C1300c c1300c = (C1300c) this.f3849n;
                    ((SparseIntArray) c1300c.f4449f).get(((Integer) arrayList2.get(0)).intValue(), -1);
                }
                int size = arrayList2.size();
                while (i9 < size) {
                    Object obj = arrayList2.get(i9);
                    i9++;
                    int i10 = ((SparseIntArray) ((C1300c) this.f3849n).f4449f).get(((Integer) obj).intValue(), -1);
                    if (i10 == -1) {
                        ((C1300c) this.f3849n).m2688k();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i10));
                }
                ((C1300c) this.f3849n).m2692o();
                C1300c c1300c2 = (C1300c) this.f3849n;
                c1300c2.f4447d = arrayList;
                C1300c.m2679i(c1300c2);
                C1300c c1300c3 = (C1300c) this.f3849n;
                synchronized (((Set) c1300c3.f4456m)) {
                    Iterator it = ((Set) c1300c3.f4456m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((C1300c) this.f3849n).m2690m();
                return;
            default:
                return;
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: u */
    public void mo2190u(int[] iArr) {
        switch (this.f3848m) {
            case 1:
                ArrayList arrayList = new ArrayList();
                int i8 = 0;
                while (true) {
                    int length = iArr.length;
                    C1300c c1300c = (C1300c) this.f3849n;
                    if (i8 >= length) {
                        Collections.sort(arrayList);
                        c1300c.m2692o();
                        AbstractC1929a.m3975f(arrayList);
                        C1300c.m2678h(c1300c);
                        c1300c.m2690m();
                        break;
                    } else {
                        int i9 = iArr[i8];
                        ((C1322y) c1300c.f4450g).remove(Integer.valueOf(i9));
                        int i10 = ((SparseIntArray) c1300c.f4449f).get(i9, -1);
                        if (i10 == -1) {
                            c1300c.m2688k();
                            break;
                        } else {
                            arrayList.add(Integer.valueOf(i10));
                            i8++;
                        }
                    }
                }
        }
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: v */
    public void mo2191v() {
        switch (this.f3848m) {
            case 1:
                ((C1300c) this.f3849n).m2688k();
                break;
        }
    }
}
