package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListCollection;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.MediaListGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p423w7.C11837A;
import p423w7.C11869z;

/* renamed from: K4.W0 */
/* loaded from: classes3.dex */
public final class C2298W0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f8321q;

    /* renamed from: r */
    public Object f8322r;

    /* renamed from: s */
    public C2379c1 f8323s;

    /* renamed from: t */
    public Iterator f8324t;

    /* renamed from: u */
    public int f8325u;

    /* renamed from: v */
    public final /* synthetic */ Collection f8326v;

    /* renamed from: w */
    public final /* synthetic */ C2379c1 f8327w;

    /* renamed from: x */
    public final /* synthetic */ int f8328x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2298W0(Collection collection, C2379c1 c2379c1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8326v = collection;
        this.f8327w = c2379c1;
        this.f8328x = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2298W0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2298W0(this.f8326v, this.f8327w, this.f8328x, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0097, code lost:
    
        if (r11 == r2) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x02f5, code lost:
    
        if (r5.m4516k(r4, r1, true, r28) == r2) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x02f7, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0206, code lost:
    
        if (r15.m4516k(r6, r1, true, r28) == r2) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0210  */
    /* JADX WARN: Type inference failed for: r6v19, types: [K4.c1, java.util.Iterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x02f5 -> B:7:0x02f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0206 -> B:26:0x020a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        List m2295G0;
        Object m4517l;
        Throwable th;
        List list;
        C2379c1 c2379c1;
        Map map;
        Iterator it;
        C0900B c0900b;
        Iterator it2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8325u;
        C0900B c0900b2 = C0900B.f3255a;
        C2379c1 c2379c12 = this.f8327w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Collection collection = this.f8326v;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collection) {
                if (((Number) obj2).intValue() > 0) {
                    arrayList.add(obj2);
                }
            }
            m2295G0 = AbstractC1147p.m2295G0(arrayList);
            if (m2295G0.isEmpty()) {
                return c0900b2;
            }
            this.f8321q = m2295G0;
            this.f8325u = 1;
            m4517l = c2379c12.m4517l(this.f8328x, this);
        } else if (i8 == 1) {
            m2295G0 = (List) this.f8321q;
            AbstractC4759u.m7881Y(obj);
            m4517l = obj;
        } else if (i8 == 2) {
            it = this.f8324t;
            c2379c1 = this.f8323s;
            map = (Map) this.f8322r;
            list = (List) this.f8321q;
            AbstractC4759u.m7881Y(obj);
            C0900B c0900b3 = c0900b2;
            th = null;
            c0900b2 = c0900b3;
            if (it.hasNext()) {
                c0900b = c0900b2;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    MediaListEntry mediaListEntry = (MediaListEntry) map.get(new Integer(((Number) obj3).intValue()));
                    if (mediaListEntry != null && mediaListEntry.getHiddenFromStatusLists() && AbstractC5444k.m9023c(mediaListEntry.getStatus(), "PLANNING")) {
                        arrayList2.add(obj3);
                    }
                }
                it2 = AbstractC1147p.m2293E0(arrayList2, 10).iterator();
                if (it2.hasNext()) {
                }
            } else {
                List list2 = (List) it.next();
                List list3 = list2;
                String m8445p = AbstractC5147m.m8445p("mutation (", AbstractC1147p.m2306R0(AbstractC1148q.m2343f0(list3), null, null, null, 0, null, new C2601s(11), 31), ") {\n", AbstractC1147p.m2306R0(AbstractC1148q.m2343f0(list3), "\n", null, null, 0, null, new C2601s(12), 30), "\n}");
                C11837A c11837a = new C11837A();
                Iterator it3 = list2.iterator();
                int i9 = 0;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        AbstractC1148q.m2353p0();
                        throw th;
                    }
                    Iterator it4 = it3;
                    AbstractC10108l.m16138q0(c11837a, AbstractC10303E.m16467u(i9, "id"), new Integer(((Number) next).intValue()));
                    it3 = it4;
                    c0900b2 = c0900b2;
                    i9 = i10;
                }
                c0900b3 = c0900b2;
                C11869z m19033a = c11837a.m19033a();
                this.f8321q = list;
                this.f8322r = map;
                this.f8323s = c2379c1;
                this.f8324t = it;
                this.f8325u = 2;
                Set set = C2379c1.f8572o;
            }
        } else {
            if (i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) this.f8322r;
            c2379c12 = (C2379c1) this.f8321q;
            AbstractC4759u.m7881Y(obj);
            c0900b = c0900b2;
            Throwable th2 = null;
            th = th2;
            if (it2.hasNext()) {
                return c0900b;
            }
            List list4 = (List) it2.next();
            List list5 = list4;
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1148q.m2343f0(list5), null, null, null, 0, null, new C2601s(13), 31);
            String m2306R02 = AbstractC1147p.m2306R0(AbstractC1148q.m2343f0(list5), "\n", null, null, 0, null, new C2601s(14), 30);
            C11837A c11837a2 = new C11837A();
            int i11 = 0;
            for (Object obj4 : list4) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC1148q.m2353p0();
                    throw th;
                }
                AbstractC10108l.m16138q0(c11837a2, AbstractC10303E.m16467u(i11, "id"), new Integer(((Number) obj4).intValue()));
                i11 = i12;
            }
            C11869z m19033a2 = c11837a2.m19033a();
            String m8445p2 = AbstractC5147m.m8445p("mutation (", m2306R0, ") {\n", m2306R02, "\n}");
            this.f8321q = c2379c12;
            this.f8322r = it2;
            ?? r62 = th;
            this.f8323s = r62;
            this.f8324t = r62;
            this.f8325u = 3;
            Set set2 = C2379c1.f8572o;
            th2 = r62;
        }
        MediaListCollection mediaListCollection = (MediaListCollection) m4517l;
        List<MediaListGroup> lists = mediaListCollection != null ? mediaListCollection.getLists() : null;
        if (lists == null) {
            lists = C1157z.f3959m;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it5 = lists.iterator();
        while (it5.hasNext()) {
            AbstractC1154w.m2361v0(arrayList3, ((MediaListGroup) it5.next()).getEntries());
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i13 = 0;
        th = null;
        while (i13 < size) {
            Object obj5 = arrayList3.get(i13);
            i13++;
            if (((MediaListEntry) obj5).getMedia() != null) {
                arrayList4.add(obj5);
            }
        }
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList4, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        int size2 = arrayList4.size();
        int i14 = 0;
        while (i14 < size2) {
            Object obj6 = arrayList4.get(i14);
            i14++;
            Media media = ((MediaListEntry) obj6).getMedia();
            AbstractC5444k.m9025e(media);
            linkedHashMap.put(new Integer(media.getId()), obj6);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj7 : m2295G0) {
            if (!linkedHashMap.containsKey(new Integer(((Number) obj7).intValue()))) {
                arrayList5.add(obj7);
            }
        }
        Iterator it6 = AbstractC1147p.m2293E0(arrayList5, 10).iterator();
        list = m2295G0;
        c2379c1 = c2379c12;
        map = linkedHashMap;
        it = it6;
        if (it.hasNext()) {
        }
    }
}
