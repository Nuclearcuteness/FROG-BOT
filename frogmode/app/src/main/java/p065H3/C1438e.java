package p065H3;

import android.database.Cursor;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p050F6.C1119A;
import p059G6.C1329g;
import p059G6.C1332j;
import p090K3.C1985b;
import p181V1.AbstractC4881d;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: H3.e */
/* loaded from: classes3.dex */
public final class C1438e {

    /* renamed from: a */
    public final String f5036a;

    /* renamed from: b */
    public final Object f5037b;

    /* renamed from: c */
    public final AbstractSet f5038c;

    /* renamed from: d */
    public final AbstractSet f5039d;

    public C1438e(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        AbstractC5444k.m9028h(abstractSet, "foreignKeys");
        this.f5036a = str;
        this.f5037b = map;
        this.f5038c = abstractSet;
        this.f5039d = abstractSet2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01e2, code lost:
    
        r9 = p442z0.AbstractC12295c.m19531h(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01e6, code lost:
    
        r3.close();
     */
    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1438e m3136a(C1985b c1985b, String str) {
        Map m2804c;
        Cursor m4148z = c1985b.m4148z("PRAGMA table_info(`" + str + "`)");
        try {
            if (m4148z.getColumnCount() <= 0) {
                m2804c = C1119A.f3913m;
                m4148z.close();
            } else {
                int columnIndex = m4148z.getColumnIndex("name");
                int columnIndex2 = m4148z.getColumnIndex("type");
                int columnIndex3 = m4148z.getColumnIndex("notnull");
                int columnIndex4 = m4148z.getColumnIndex("pk");
                int columnIndex5 = m4148z.getColumnIndex("dflt_value");
                C1329g c1329g = new C1329g();
                while (m4148z.moveToNext()) {
                    String string = m4148z.getString(columnIndex);
                    String string2 = m4148z.getString(columnIndex2);
                    boolean z8 = m4148z.getInt(columnIndex3) != 0;
                    int i8 = m4148z.getInt(columnIndex4);
                    String string3 = m4148z.getString(columnIndex5);
                    AbstractC5444k.m9027g(string, "name");
                    AbstractC5444k.m9027g(string2, "type");
                    c1329g.put(string, new C1434a(i8, 2, string, string2, string3, z8));
                }
                m2804c = c1329g.m2804c();
                m4148z.close();
            }
            m4148z = c1985b.m4148z("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = m4148z.getColumnIndex("id");
                int columnIndex7 = m4148z.getColumnIndex("seq");
                int columnIndex8 = m4148z.getColumnIndex("table");
                int columnIndex9 = m4148z.getColumnIndex("on_delete");
                int columnIndex10 = m4148z.getColumnIndex("on_update");
                List m8086T = AbstractC4881d.m8086T(m4148z);
                m4148z.moveToPosition(-1);
                C1332j c1332j = new C1332j();
                while (m4148z.moveToNext()) {
                    if (m4148z.getInt(columnIndex7) == 0) {
                        int i9 = m4148z.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i10 = columnIndex6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : m8086T) {
                            int i11 = columnIndex7;
                            List list = m8086T;
                            if (((C1436c) obj).f5028m == i9) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i11;
                            m8086T = list;
                        }
                        int i12 = columnIndex7;
                        List list2 = m8086T;
                        int size = arrayList3.size();
                        int i13 = 0;
                        while (i13 < size) {
                            Object obj2 = arrayList3.get(i13);
                            i13++;
                            C1436c c1436c = (C1436c) obj2;
                            arrayList.add(c1436c.f5030o);
                            arrayList2.add(c1436c.f5031p);
                            arrayList3 = arrayList3;
                        }
                        String string4 = m4148z.getString(columnIndex8);
                        AbstractC5444k.m9027g(string4, "cursor.getString(tableColumnIndex)");
                        String string5 = m4148z.getString(columnIndex9);
                        AbstractC5444k.m9027g(string5, "cursor.getString(onDeleteColumnIndex)");
                        String string6 = m4148z.getString(columnIndex10);
                        AbstractC5444k.m9027g(string6, "cursor.getString(onUpdateColumnIndex)");
                        c1332j.add(new C1435b(string4, string5, string6, arrayList, arrayList2));
                        columnIndex6 = i10;
                        columnIndex7 = i12;
                        m8086T = list2;
                    }
                }
                C1332j m19531h = AbstractC12295c.m19531h(c1332j);
                m4148z.close();
                m4148z = c1985b.m4148z("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = m4148z.getColumnIndex("name");
                    int columnIndex12 = m4148z.getColumnIndex("origin");
                    int columnIndex13 = m4148z.getColumnIndex("unique");
                    C1332j c1332j2 = null;
                    if (columnIndex11 != -1 && columnIndex12 != -1 && columnIndex13 != -1) {
                        C1332j c1332j3 = new C1332j();
                        while (true) {
                            if (!m4148z.moveToNext()) {
                                break;
                            }
                            if ("c".equals(m4148z.getString(columnIndex12))) {
                                String string7 = m4148z.getString(columnIndex11);
                                boolean z9 = m4148z.getInt(columnIndex13) == 1;
                                AbstractC5444k.m9027g(string7, "name");
                                C1437d m8087U = AbstractC4881d.m8087U(c1985b, string7, z9);
                                if (m8087U == null) {
                                    m4148z.close();
                                    break;
                                }
                                c1332j3.add(m8087U);
                            }
                        }
                        return new C1438e(str, m2804c, m19531h, c1332j2);
                    }
                    m4148z.close();
                    return new C1438e(str, m2804c, m19531h, c1332j2);
                } finally {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1438e)) {
            return false;
        }
        C1438e c1438e = (C1438e) obj;
        if (!this.f5036a.equals(c1438e.f5036a) || !this.f5037b.equals(c1438e.f5037b) || !AbstractC5444k.m9023c(this.f5038c, c1438e.f5038c)) {
            return false;
        }
        AbstractSet abstractSet2 = this.f5039d;
        if (abstractSet2 == null || (abstractSet = c1438e.f5039d) == null) {
            return true;
        }
        return abstractSet2.equals(abstractSet);
    }

    public final int hashCode() {
        return this.f5038c.hashCode() + ((this.f5037b.hashCode() + (this.f5036a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f5036a + "', columns=" + this.f5037b + ", foreignKeys=" + this.f5038c + ", indices=" + this.f5039d + '}';
    }
}
