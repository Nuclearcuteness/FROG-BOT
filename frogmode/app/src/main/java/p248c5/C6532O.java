package p248c5;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6203a;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p039E4.AbstractC0855q;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0814Q;
import p039E4.C0827c;
import p039E4.C0853p;
import p039E4.C0854p0;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p074I4.AbstractC1787y;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p228a5.C5963W;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p322k7.InterfaceC9524k0;
import p333m0.AbstractC10102f;
import p423w7.C11862s;
import p437y4.C12221l1;

/* renamed from: c5.O */
/* loaded from: classes3.dex */
public final class C6532O extends AbstractC6203a {

    /* renamed from: c */
    public final C12221l1 f26379c;

    /* renamed from: d */
    public final SharedPreferences f26380d;

    /* renamed from: e */
    public String f26381e;

    /* renamed from: f */
    public C6536a f26382f;

    /* renamed from: g */
    public C6541f f26383g;

    /* renamed from: h */
    public final C9528m0 f26384h;

    /* renamed from: i */
    public final C9497U f26385i;

    /* renamed from: j */
    public C7636F0 f26386j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6532O(Application application) {
        super(application);
        AbstractC5444k.m9028h(application, "app");
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f26379c = c12221l1;
        SharedPreferences sharedPreferences = application.getSharedPreferences("random_pick", 0);
        this.f26380d = sharedPreferences;
        String string = sharedPreferences.getString("source", null);
        this.f26381e = string == null ? "any" : string;
        this.f26382f = C6536a.f26401d;
        this.f26383g = m11470e();
        C9528m0 m15748b = AbstractC9502Z.m15748b(new C6542g(null, null, 63));
        this.f26384h = m15748b;
        this.f26385i = new C9497U(m15748b);
    }

    /* renamed from: e */
    public final C6541f m11470e() {
        return new C6541f(new C6527J(this, null), 70, new C5963W(12), new C6528K(1, null, 0), 36);
    }

    /* renamed from: f */
    public final void m11471f() {
        Object obj;
        C9528m0 c9528m0;
        C6536a c6536a;
        int i8 = 0;
        List list = (List) ((C9528m0) C0812O.f2924l.f40064m).getValue();
        Map map = (Map) ((C9528m0) C0812O.f2926n.f40064m).getValue();
        List list2 = (List) ((C9528m0) C0812O.f2922j.f40064m).getValue();
        C0814Q c0814q = C0814Q.f2940a;
        LinkedHashSet m1870d = C0814Q.m1870d();
        List list3 = (List) ((C9528m0) C0853p.f3040g.f40064m).getValue();
        AbstractC5444k.m9028h(list, "saved");
        AbstractC5444k.m9028h(map, "statuses");
        AbstractC5444k.m9028h(list2, "history");
        AbstractC5444k.m9028h(list3, "customLists");
        LinkedHashSet m2242U = AbstractC1130L.m2242U(AbstractC1147p.m2337w1(AbstractC6537b.m11482A(map, "COMPLETED", "DROPPED")), m1870d);
        List list4 = list2;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C0799B) it.next()).f2861a));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            if (!m2242U.contains(Integer.valueOf(((Number) obj2).intValue()))) {
                arrayList2.add(obj2);
            }
        }
        List list5 = list;
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list5, 10));
        Iterator it2 = list5.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((C0854p0) it2.next()).f3045a));
        }
        List m2345h0 = AbstractC1148q.m2345h0(new C6536a("status:PLANNING", "Plan to watch", AbstractC1147p.m2317c1(arrayList3, AbstractC6537b.m11482A(map, "PLANNING"))), new C6536a("status:CURRENT", "Watching", AbstractC1147p.m2317c1(AbstractC6537b.m11482A(map, "CURRENT", "REPEATING"), arrayList2)), new C6536a("status:PAUSED", "Paused", AbstractC6537b.m11482A(map, "PAUSED")), new C6536a("status:DROPPED", "Dropped", AbstractC6537b.m11482A(map, "DROPPED")), new C6536a("status:COMPLETED", "Completed", AbstractC6537b.m11482A(map, "COMPLETED")));
        List<C0827c> list6 = list3;
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list6, 10));
        for (C0827c c0827c : list6) {
            String concat = "list:".concat(AbstractC0855q.m1921b(c0827c.f2971a));
            List list7 = c0827c.f2972b;
            ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(list7, 10));
            Iterator it3 = list7.iterator();
            while (it3.hasNext()) {
                arrayList5.add(Integer.valueOf(((C0854p0) it3.next()).f3045a));
            }
            arrayList4.add(new C6536a(concat, c0827c.f2971a, arrayList5));
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(m2345h0, arrayList4);
        List m7871M = AbstractC4759u.m7871M(C6536a.f26401d);
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(m2317c1, 10));
        int size2 = m2317c1.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = m2317c1.get(i10);
            i10++;
            C6536a c6536a2 = (C6536a) obj3;
            List list8 = c6536a2.f26404c;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : list8) {
                if (((Number) obj4).intValue() > 0) {
                    arrayList7.add(obj4);
                }
            }
            List m2295G0 = AbstractC1147p.m2295G0(arrayList7);
            String str = c6536a2.f26402a;
            AbstractC5444k.m9028h(str, "key");
            String str2 = c6536a2.f26403b;
            AbstractC5444k.m9028h(str2, "label");
            arrayList6.add(new C6536a(str, str2, m2295G0));
        }
        ArrayList arrayList8 = new ArrayList();
        int size3 = arrayList6.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj5 = arrayList6.get(i11);
            i11++;
            if (!((C6536a) obj5).f26404c.isEmpty()) {
                arrayList8.add(obj5);
            }
        }
        ArrayList m2317c12 = AbstractC1147p.m2317c1(m7871M, arrayList8);
        int size4 = m2317c12.size();
        while (true) {
            if (i8 >= size4) {
                obj = null;
                break;
            }
            obj = m2317c12.get(i8);
            i8++;
            if (AbstractC5444k.m9023c(((C6536a) obj).f26402a, this.f26381e)) {
                break;
            }
        }
        C6536a c6536a3 = (C6536a) obj;
        if (c6536a3 == null) {
            c6536a3 = C6536a.f26401d;
        }
        C6536a c6536a4 = c6536a3;
        while (true) {
            c9528m0 = this.f26384h;
            Object value = c9528m0.getValue();
            c6536a = c6536a4;
            if (c9528m0.m15771h(value, C6542g.m11525a((C6542g) value, null, null, false, null, m2317c12, c6536a4, 15))) {
                break;
            } else {
                c6536a4 = c6536a;
            }
        }
        if (!AbstractC5444k.m9023c(c6536a, this.f26382f)) {
            m11476k(c6536a);
            m11474i(true);
        } else if (((C6542g) c9528m0.getValue()).f26432a == null) {
            m11474i(true);
        }
    }

    /* renamed from: g */
    public final InterfaceC9524k0 m11472g() {
        return this.f26385i;
    }

    /* renamed from: h */
    public final void m11473h() {
        Media media = ((C6542g) this.f26384h.getValue()).f26432a;
        if (media != null) {
            if (!AbstractC5444k.m9023c(this.f26382f.f26402a, "any")) {
                media = null;
            }
            if (media != null) {
                C11862s c11862s = AbstractC1787y.f6359a;
                AbstractC1787y.m3864f(media.getId(), true);
            }
        }
        m11474i(false);
    }

    /* renamed from: i */
    public final void m11474i(boolean z8) {
        C9528m0 c9528m0;
        Object value;
        C7636F0 c7636f0 = this.f26386j;
        if (c7636f0 == null || !c7636f0.mo13202b()) {
            do {
                c9528m0 = this.f26384h;
                value = c9528m0.getValue();
            } while (!c9528m0.m15771h(value, C6542g.m11525a((C6542g) value, null, null, true, null, null, null, 51)));
            this.f26386j = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C6531N(this, z8, null), 3);
        }
    }

    /* renamed from: j */
    public final void m11475j() {
        Media media = ((C6542g) this.f26384h.getValue()).f26432a;
        if (media != null) {
            if (!AbstractC5444k.m9023c(this.f26382f.f26402a, "any")) {
                media = null;
            }
            if (media != null) {
                C11862s c11862s = AbstractC1787y.f6359a;
                AbstractC1787y.m3864f(media.getId(), false);
            }
        }
        m11474i(false);
    }

    /* renamed from: k */
    public final void m11476k(C6536a c6536a) {
        C6541f c6541f;
        C9528m0 c9528m0;
        Object value;
        C7636F0 c7636f0 = this.f26386j;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f26382f = c6536a;
        if (AbstractC5444k.m9023c(c6536a.f26402a, "any")) {
            c6541f = m11470e();
        } else {
            ArrayList m2293E0 = AbstractC1147p.m2293E0(AbstractC1147p.m2323i1(c6536a.f26404c), 50);
            c6541f = new C6541f(new C6529L(m2293E0, this, null), m2293E0.size(), null, null, 60);
        }
        this.f26383g = c6541f;
        do {
            c9528m0 = this.f26384h;
            value = c9528m0.getValue();
        } while (!c9528m0.m15771h(value, C6542g.m11525a((C6542g) value, null, null, false, null, null, null, 48)));
    }
}
