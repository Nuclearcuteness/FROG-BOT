package androidx.work.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p035E.C0698o0;
import p047F3.C1066e;
import p047F3.C1073l;
import p081J3.C1902a;
import p081J3.InterfaceC1904c;
import p174U3.C4741c;
import p247c4.C6491A;
import p247c4.C6494c;
import p247c4.C6496e;
import p247c4.C6499h;
import p247c4.C6502k;
import p247c4.C6505n;
import p247c4.C6507p;
import p247c4.C6516y;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: m */
    public volatile C6516y f25410m;

    /* renamed from: n */
    public volatile C6494c f25411n;

    /* renamed from: o */
    public volatile C6491A f25412o;

    /* renamed from: p */
    public volatile C6502k f25413p;

    /* renamed from: q */
    public volatile C6505n f25414q;

    /* renamed from: r */
    public volatile C6507p f25415r;

    /* renamed from: s */
    public volatile C6496e f25416s;

    /* renamed from: t */
    public volatile C6499h f25417t;

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: d */
    public final C1073l mo10814d() {
        return new C1073l(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: e */
    public final InterfaceC1904c mo10815e(C1066e c1066e) {
        return c1066e.f3767c.mo33a(new C1902a(c1066e.f3765a, c1066e.f3766b, new C0698o0(c1066e, new C6499h(this)), false, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: f */
    public final C6494c mo10816f() {
        C6494c c6494c;
        if (this.f25411n != null) {
            return this.f25411n;
        }
        synchronized (this) {
            try {
                if (this.f25411n == null) {
                    this.f25411n = new C6494c(this);
                }
                c6494c = this.f25411n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6494c;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: g */
    public final List mo10817g(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C4741c(13, 14, 10));
        arrayList.add(new C4741c(11));
        int i8 = 17;
        arrayList.add(new C4741c(16, i8, 12));
        int i9 = 18;
        arrayList.add(new C4741c(i8, i9, 13));
        arrayList.add(new C4741c(i9, 19, 14));
        arrayList.add(new C4741c(15));
        arrayList.add(new C4741c(20, 21, 16));
        arrayList.add(new C4741c(22, 23, 17));
        return arrayList;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: i */
    public final Set mo10819i() {
        return new HashSet();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: j */
    public final Map mo10820j() {
        HashMap hashMap = new HashMap();
        List list = Collections.EMPTY_LIST;
        hashMap.put(C6516y.class, list);
        hashMap.put(C6494c.class, list);
        hashMap.put(C6491A.class, list);
        hashMap.put(C6502k.class, list);
        hashMap.put(C6505n.class, list);
        hashMap.put(C6507p.class, list);
        hashMap.put(C6496e.class, list);
        hashMap.put(C6499h.class, list);
        return hashMap;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: l */
    public final C6496e mo10822l() {
        C6496e c6496e;
        if (this.f25416s != null) {
            return this.f25416s;
        }
        synchronized (this) {
            try {
                if (this.f25416s == null) {
                    this.f25416s = new C6496e(this);
                }
                c6496e = this.f25416s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6496e;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: n */
    public final C6499h mo10824n() {
        C6499h c6499h;
        if (this.f25417t != null) {
            return this.f25417t;
        }
        synchronized (this) {
            try {
                if (this.f25417t == null) {
                    this.f25417t = new C6499h(this);
                }
                c6499h = this.f25417t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6499h;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: r */
    public final C6502k mo10828r() {
        C6502k c6502k;
        if (this.f25413p != null) {
            return this.f25413p;
        }
        synchronized (this) {
            try {
                if (this.f25413p == null) {
                    this.f25413p = new C6502k(this);
                }
                c6502k = this.f25413p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6502k;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: t */
    public final C6505n mo10829t() {
        C6505n c6505n;
        if (this.f25414q != null) {
            return this.f25414q;
        }
        synchronized (this) {
            try {
                if (this.f25414q == null) {
                    this.f25414q = new C6505n(this);
                }
                c6505n = this.f25414q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6505n;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: u */
    public final C6507p mo10830u() {
        C6507p c6507p;
        if (this.f25415r != null) {
            return this.f25415r;
        }
        synchronized (this) {
            try {
                if (this.f25415r == null) {
                    this.f25415r = new C6507p(this);
                }
                c6507p = this.f25415r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6507p;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: v */
    public final C6516y mo10831v() {
        C6516y c6516y;
        if (this.f25410m != null) {
            return this.f25410m;
        }
        synchronized (this) {
            try {
                if (this.f25410m == null) {
                    this.f25410m = new C6516y(this);
                }
                c6516y = this.f25410m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6516y;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: w */
    public final C6491A mo10832w() {
        C6491A c6491a;
        if (this.f25412o != null) {
            return this.f25412o;
        }
        synchronized (this) {
            try {
                if (this.f25412o == null) {
                    this.f25412o = new C6491A(this);
                }
                c6491a = this.f25412o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6491a;
    }
}
