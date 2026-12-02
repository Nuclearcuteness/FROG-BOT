package p035E;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.TreeMap;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p047F3.C1066e;
import p047F3.C1073l;
import p047F3.C1077p;
import p047F3.C1078q;
import p050F6.AbstractC1145n;
import p050F6.C1157z;
import p056G3.AbstractC1242a;
import p059G6.C1325c;
import p059G6.C1326d;
import p090K3.C1985b;
import p129P.AbstractC3488b;
import p174U3.AbstractC4755q;
import p174U3.AbstractC4759u;
import p174U3.C4739a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p241b7.C6434f;
import p247c4.C6496e;
import p247c4.C6499h;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;
import p384s.AbstractC10813D;
import p384s.C10843w;
import p398t7.C11145i;
import p431x7.C11932u;
import p449z7.EnumC12471E;

/* renamed from: E.o0 */
/* loaded from: classes.dex */
public final class C0698o0 implements InterfaceC0660Q {

    /* renamed from: m */
    public final /* synthetic */ int f2456m;

    /* renamed from: n */
    public int f2457n;

    /* renamed from: o */
    public Object f2458o;

    /* renamed from: p */
    public Object f2459p;

    public /* synthetic */ C0698o0(int i8, byte b8) {
        this.f2456m = i8;
    }

    /* renamed from: d */
    public static void m1558d(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i8 = 0;
        boolean z8 = false;
        while (i8 <= length) {
            boolean z9 = AbstractC5444k.m9029i(str.charAt(!z8 ? i8 : length), 32) <= 0;
            if (z8) {
                if (!z9) {
                    break;
                } else {
                    length--;
                }
            } else if (z9) {
                i8++;
            } else {
                z8 = true;
            }
        }
        if (str.subSequence(i8, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e3) {
            Log.w("SupportSQLite", "delete failed: ", e3);
        }
    }

    /* renamed from: a */
    public void m1559a(int i8, InterfaceC0711v interfaceC0711v) {
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "size should be >=0, but was ").toString());
        }
        if (i8 == 0) {
            return;
        }
        C0683h c0683h = new C0683h(this.f2457n, i8, interfaceC0711v);
        this.f2457n += i8;
        ((C5707d) this.f2458o).m9502b(c0683h);
    }

    @Override // p035E.InterfaceC0660Q
    /* renamed from: b */
    public int mo1532b(Object obj) {
        C10843w c10843w = (C10843w) this.f2458o;
        int m17449c = c10843w.m17449c(obj);
        if (m17449c >= 0) {
            return c10843w.f46106c[m17449c];
        }
        return -1;
    }

    /* renamed from: c */
    public void m1560c(int i8) {
        if (i8 < 0 || i8 >= this.f2457n) {
            StringBuilder m16470x = AbstractC10303E.m16470x("Index ", i8, ", size ");
            m16470x.append(this.f2457n);
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
    }

    /* renamed from: e */
    public C0683h m1561e(int i8) {
        m1560c(i8);
        C0683h c0683h = (C0683h) this.f2459p;
        if (c0683h != null) {
            int i9 = c0683h.f2396b;
            int i10 = c0683h.f2395a;
            if (i8 < i9 + i10 && i10 <= i8) {
                return c0683h;
            }
        }
        C5707d c5707d = (C5707d) this.f2458o;
        C0683h c0683h2 = (C0683h) c5707d.f22630m[AbstractC0653J.m1521h(i8, c5707d)];
        this.f2459p = c0683h2;
        return c0683h2;
    }

    /* renamed from: f */
    public Object m1562f(int i8) {
        int i9 = i8 - this.f2457n;
        if (i9 < 0) {
            return null;
        }
        Object[] objArr = (Object[]) this.f2459p;
        if (i9 <= AbstractC1145n.m2278l0(objArr)) {
            return objArr[i9];
        }
        return null;
    }

    /* renamed from: g */
    public String m1563g() {
        StringBuilder sb = new StringBuilder("$");
        int i8 = this.f2457n + 1;
        for (int i9 = 0; i9 < i8; i9++) {
            Object obj = ((Object[]) this.f2458o)[i9];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (!AbstractC5444k.m9023c(serialDescriptor.mo15776c(), C11145i.f47446g)) {
                    int i10 = ((int[]) this.f2459p)[i9];
                    if (i10 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.mo15779f(i10));
                    }
                } else if (((int[]) this.f2459p)[i9] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.f2459p)[i9]);
                    sb.append("]");
                }
            } else if (obj != C11932u.f50398a) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[ORIG_RETURN, RETURN] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1565i(C1985b c1985b) {
        boolean z8;
        ArrayList arrayList;
        Cursor m4148z = c1985b.m4148z("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            int i8 = 0;
            if (m4148z.moveToFirst()) {
                if (m4148z.getInt(0) == 0) {
                    z8 = true;
                    m4148z.close();
                    C6499h c6499h = (C6499h) this.f2459p;
                    C6499h.m11346c(c1985b);
                    if (!z8) {
                        C1078q m11347d = C6499h.m11347d(c1985b);
                        if (!m11347d.f3820b) {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + m11347d.f3819a);
                        }
                    }
                    c1985b.m4143l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    c1985b.m4143l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                    arrayList = c6499h.f26232a.f25404g;
                    if (arrayList == null) {
                        int size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            ((C4739a) obj).getClass();
                        }
                        return;
                    }
                    return;
                }
            }
            z8 = false;
            m4148z.close();
            C6499h c6499h2 = (C6499h) this.f2459p;
            C6499h.m11346c(c1985b);
            if (!z8) {
            }
            c1985b.m4143l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            c1985b.m4143l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
            arrayList = c6499h2.f26232a.f25404g;
            if (arrayList == null) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m4148z, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1566j(C1985b c1985b) {
        boolean z8;
        C1073l c1073l;
        Cursor m4148z = c1985b.m4148z("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            int i8 = 0;
            if (m4148z.moveToFirst()) {
                if (m4148z.getInt(0) != 0) {
                    z8 = true;
                    m4148z.close();
                    if (z8) {
                        C1078q m11347d = C6499h.m11347d(c1985b);
                        if (!m11347d.f3820b) {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + m11347d.f3819a);
                        }
                        c1985b.m4143l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                        c1985b.m4143l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                    } else {
                        Cursor m4147u = c1985b.m4147u(new C6496e("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                        try {
                            String string = m4147u.moveToFirst() ? m4147u.getString(0) : null;
                            m4147u.close();
                            if (!"86254750241babac4b8d52996a675549".equals(string) && !"1cbd3130fa23b59692c061c594c16cc0".equals(string)) {
                                throw new IllegalStateException(AbstractC5147m.m8427F("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 86254750241babac4b8d52996a675549, found: ", string));
                            }
                        } finally {
                        }
                    }
                    C6499h c6499h = (C6499h) this.f2459p;
                    c6499h.f26232a.f25398a = c1985b;
                    c1985b.m4143l("PRAGMA foreign_keys = ON");
                    WorkDatabase_Impl workDatabase_Impl = c6499h.f26232a;
                    workDatabase_Impl.getClass();
                    c1073l = workDatabase_Impl.f25402e;
                    c1073l.getClass();
                    synchronized (c1073l.f3798l) {
                        if (c1073l.f3793g) {
                            Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                        } else {
                            c1985b.m4143l("PRAGMA temp_store = MEMORY;");
                            c1985b.m4143l("PRAGMA recursive_triggers='ON';");
                            c1985b.m4143l("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                            c1073l.m2153d(c1985b);
                            c1073l.f3794h = c1985b.m4141e("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                            c1073l.f3793g = true;
                        }
                    }
                    ArrayList arrayList = c6499h.f26232a.f25404g;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            C4739a c4739a = (C4739a) obj;
                            c4739a.getClass();
                            c1985b.m4139b();
                            try {
                                StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                                c4739a.f18754a.getClass();
                                sb.append(System.currentTimeMillis() - AbstractC4755q.f18812a);
                                sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                                c1985b.m4143l(sb.toString());
                                c1985b.m4138A();
                            } finally {
                                c1985b.m4142i();
                            }
                        }
                    }
                    this.f2458o = null;
                    return;
                }
            }
            z8 = false;
            m4148z.close();
            if (z8) {
            }
            C6499h c6499h2 = (C6499h) this.f2459p;
            c6499h2.f26232a.f25398a = c1985b;
            c1985b.m4143l("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl workDatabase_Impl2 = c6499h2.f26232a;
            workDatabase_Impl2.getClass();
            c1073l = workDatabase_Impl2.f25402e;
            c1073l.getClass();
            synchronized (c1073l.f3798l) {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0083 A[EDGE_INSN: B:86:0x0083->B:69:0x0083 BREAK  A[LOOP:3: B:48:0x0022->B:70:?], SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1567k(C1985b c1985b, int i8, int i9) {
        LinkedHashSet linkedHashSet;
        Iterable iterable;
        TreeMap treeMap;
        boolean z8;
        C1066e c1066e = (C1066e) this.f2458o;
        C6499h c6499h = (C6499h) this.f2459p;
        int i10 = 0;
        if (c1066e != null) {
            C1077p c1077p = c1066e.f3768d;
            c1077p.getClass();
            if (i8 == i9) {
                iterable = C1157z.f3959m;
            } else {
                boolean z9 = i9 > i8;
                ArrayList arrayList = new ArrayList();
                int i11 = i8;
                do {
                    if (z9) {
                        if (i11 >= i9) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) c1077p.f3818a.get(Integer.valueOf(i11));
                        if (treeMap == null) {
                            break;
                        }
                        for (Integer num : z9 ? treeMap.descendingKeySet() : treeMap.keySet()) {
                            if (z9) {
                                int i12 = i11 + 1;
                                AbstractC5444k.m9027g(num, "targetVersion");
                                int intValue = num.intValue();
                                if (i12 <= intValue && intValue <= i9) {
                                    Object obj = treeMap.get(num);
                                    AbstractC5444k.m9025e(obj);
                                    arrayList.add(obj);
                                    i11 = num.intValue();
                                    z8 = true;
                                    break;
                                }
                            } else {
                                AbstractC5444k.m9027g(num, "targetVersion");
                                int intValue2 = num.intValue();
                                if (i9 <= intValue2 && intValue2 < i11) {
                                    Object obj2 = treeMap.get(num);
                                    AbstractC5444k.m9025e(obj2);
                                    arrayList.add(obj2);
                                    i11 = num.intValue();
                                    z8 = true;
                                    break;
                                    break;
                                }
                            }
                        }
                        z8 = false;
                    } else {
                        if (i11 <= i9) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) c1077p.f3818a.get(Integer.valueOf(i11));
                        if (treeMap == null) {
                        }
                    }
                } while (z8);
                iterable = null;
            }
            if (iterable != null) {
                C1326d m7859A = AbstractC4759u.m7859A();
                Cursor m4148z = c1985b.m4148z("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (m4148z.moveToNext()) {
                    try {
                        m7859A.add(m4148z.getString(0));
                    } finally {
                    }
                }
                m4148z.close();
                ListIterator listIterator = AbstractC4759u.m7898t(m7859A).listIterator(0);
                while (true) {
                    C1325c c1325c = (C1325c) listIterator;
                    if (!c1325c.hasNext()) {
                        break;
                    }
                    String str = (String) c1325c.next();
                    AbstractC5444k.m9027g(str, "triggerName");
                    if (AbstractC7056w.m12391I0(str, "room_fts_content_sync_", false)) {
                        c1985b.m4143l("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((AbstractC1242a) it.next()).mo2628a(c1985b);
                }
                C1078q m11347d = C6499h.m11347d(c1985b);
                if (!m11347d.f3820b) {
                    throw new IllegalStateException("Migration didn't properly handle: " + m11347d.f3819a);
                }
                c1985b.m4143l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                c1985b.m4143l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                return;
            }
        }
        C1066e c1066e2 = (C1066e) this.f2458o;
        if (c1066e2 != null) {
            if (!((i8 <= i9 || !c1066e2.f3775k) && c1066e2.f3774j && ((linkedHashSet = c1066e2.f3776l) == null || !linkedHashSet.contains(Integer.valueOf(i8))))) {
                c1985b.m4143l("DROP TABLE IF EXISTS `Dependency`");
                c1985b.m4143l("DROP TABLE IF EXISTS `WorkSpec`");
                c1985b.m4143l("DROP TABLE IF EXISTS `WorkTag`");
                c1985b.m4143l("DROP TABLE IF EXISTS `SystemIdInfo`");
                c1985b.m4143l("DROP TABLE IF EXISTS `WorkName`");
                c1985b.m4143l("DROP TABLE IF EXISTS `WorkProgress`");
                c1985b.m4143l("DROP TABLE IF EXISTS `Preference`");
                ArrayList arrayList2 = c6499h.f26232a.f25404g;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (i10 < size) {
                        Object obj3 = arrayList2.get(i10);
                        i10++;
                        ((C4739a) obj3).getClass();
                    }
                }
                C6499h.m11346c(c1985b);
                return;
            }
        }
        throw new IllegalStateException(AbstractC0203L.m510k(i8, i9, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
    }

    public String toString() {
        switch (this.f2456m) {
            case 3:
                StringBuilder sb = new StringBuilder();
                if (((EnumC12471E) this.f2458o) == EnumC12471E.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.f2457n);
                sb.append(' ');
                sb.append((String) this.f2459p);
                String sb2 = sb.toString();
                AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            case 4:
            default:
                return super.toString();
            case 5:
                return m1563g();
        }
    }

    public C0698o0(EnumC12471E enumC12471E, int i8, String str) {
        this.f2456m = 3;
        this.f2458o = enumC12471E;
        this.f2457n = i8;
        this.f2459p = str;
    }

    public C0698o0(C1066e c1066e, C6499h c6499h) {
        this.f2456m = 2;
        this.f2456m = 2;
        this.f2457n = 23;
        this.f2458o = c1066e;
        this.f2459p = c6499h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007e, code lost:
    
        if (r9 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0698o0(C6434f c6434f, AbstractC0653J abstractC0653J) {
        Object c0679f;
        this.f2456m = 1;
        C0698o0 mo989m = abstractC0653J.mo989m();
        int i8 = c6434f.f25935m;
        if (i8 >= 0) {
            int min = Math.min(c6434f.f25936n, mo989m.f2457n - 1);
            if (min < i8) {
                C10843w c10843w = AbstractC10813D.f46019a;
                AbstractC5444k.m9026f(c10843w, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
                this.f2458o = c10843w;
                this.f2459p = new Object[0];
                this.f2457n = 0;
                return;
            }
            int i9 = (min - i8) + 1;
            this.f2459p = new Object[i9];
            this.f2457n = i8;
            C10843w c10843w2 = new C10843w(i9);
            mo989m.m1560c(i8);
            mo989m.m1560c(min);
            if (min >= i8) {
                C5707d c5707d = (C5707d) mo989m.f2458o;
                int m1521h = AbstractC0653J.m1521h(i8, c5707d);
                int i10 = ((C0683h) c5707d.f22630m[m1521h]).f2395a;
                while (i10 <= min) {
                    C0683h c0683h = (C0683h) c5707d.f22630m[m1521h];
                    InterfaceC5042c key = c0683h.f2397c.getKey();
                    int i11 = c0683h.f2395a;
                    int max = Math.max(i8, i11);
                    int min2 = Math.min(min, (c0683h.f2396b + i11) - 1);
                    if (max <= min2) {
                        while (true) {
                            if (key != null) {
                                c0679f = key.mo350c(Integer.valueOf(max - i11));
                            }
                            c0679f = new C0679f(max);
                            c10843w2.m17453g(max, c0679f);
                            ((Object[]) this.f2459p)[max - this.f2457n] = c0679f;
                            max = max != min2 ? max + 1 : max;
                        }
                    }
                    i10 += c0683h.f2396b;
                    m1521h++;
                }
                this.f2458o = c10843w2;
                return;
            }
            throw new IllegalArgumentException(("toIndex (" + min + ") should be not smaller than fromIndex (" + i8 + ')').toString());
        }
        throw new IllegalStateException("negative nearestRange.first");
    }

    public C0698o0() {
        this.f2456m = 0;
        this.f2458o = new C5707d(new C0683h[16]);
    }

    /* renamed from: h */
    public void m1564h(C1985b c1985b) {
    }
}
