package p320k5;

import com.anilili.data.model.StreamItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p068H7.C1497g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3369d0;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p273f5.C7267i0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p304j$.util.concurrent.ConcurrentHashMap;
import p313j7.C8947e;
import p313j7.C8953k;
import p313j7.C8954l;
import p313j7.InterfaceC8951i;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: k5.p7 */
/* loaded from: classes3.dex */
public final class C9382p7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ Set f39591A;

    /* renamed from: q */
    public InterfaceC8951i f39592q;

    /* renamed from: r */
    public List f39593r;

    /* renamed from: s */
    public List f39594s;

    /* renamed from: t */
    public int f39595t;

    /* renamed from: u */
    public int f39596u;

    /* renamed from: v */
    public /* synthetic */ Object f39597v;

    /* renamed from: w */
    public final /* synthetic */ C9263d5 f39598w;

    /* renamed from: x */
    public final /* synthetic */ C12470D f39599x;

    /* renamed from: y */
    public final /* synthetic */ C0911j f39600y;

    /* renamed from: z */
    public final /* synthetic */ String f39601z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9382p7(C9263d5 c9263d5, C12470D c12470d, C0911j c0911j, String str, Set set, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39598w = c9263d5;
        this.f39599x = c12470d;
        this.f39600y = c0911j;
        this.f39601z = str;
        this.f39591A = set;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9382p7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9382p7 c9382p7 = new C9382p7(this.f39598w, this.f39599x, this.f39600y, this.f39601z, this.f39591A, interfaceC2717d);
        c9382p7.f39597v = obj;
        return c9382p7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0075, code lost:
    
        if (r11 == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0190, code lost:
    
        if (r7.isEmpty() == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x017d, code lost:
    
        if (r4 == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x017f, code lost:
    
        return r0;
     */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0292: CHECK_CAST (r11 I:java.lang.Iterable) = (java.lang.Iterable) (r11 I:??[OBJECT, ARRAY]), block:B:126:0x0292 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x017d -> B:9:0x0180). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Iterable it;
        InterfaceC7631D interfaceC7631D;
        Object m15176g;
        Set set;
        List arrayList;
        List list;
        InterfaceC8951i interfaceC8951i;
        int i8;
        Collection collection;
        Collection collection2;
        Object mo14930d;
        Collection collection3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f39596u;
        C9263d5 c9263d5 = this.f39598w;
        C12470D c12470d = this.f39599x;
        try {
            if (i9 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC7631D = (InterfaceC7631D) this.f39597v;
                C12472F c12472f = new C12472F();
                c12472f.m19719i(c9263d5.f39044c);
                c12472f.m19715e("Accept", "application/json");
                C1497g m19712b = c12472f.m19712b();
                C7267i0 c7267i0 = new C7267i0(this.f39600y, this.f39601z, c9263d5, 17);
                this.f39597v = interfaceC7631D;
                this.f39596u = 1;
                m15176g = AbstractC9053G4.m15176g(c12470d, m19712b, c7267i0, this);
            } else if (i9 == 1) {
                interfaceC7631D = (InterfaceC7631D) this.f39597v;
                AbstractC4759u.m7881Y(obj);
                m15176g = obj;
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i8 = this.f39595t;
                arrayList = this.f39594s;
                Collection collection4 = (List) this.f39593r;
                interfaceC8951i = this.f39592q;
                list = (List) this.f39597v;
                AbstractC4759u.m7881Y(obj);
                mo14930d = obj;
                collection3 = collection4;
                C9230a2 c9230a2 = (C9230a2) mo14930d;
                if (c9230a2 != null) {
                    arrayList.add(c9230a2);
                }
                i8++;
                collection2 = collection3;
                collection = collection3;
            }
            List list2 = (List) m15176g;
            if (list2.isEmpty()) {
                throw new C9126O5(404);
            }
            List list3 = list2;
            int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list3, 10));
            if (m2224c0 < 16) {
                m2224c0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
            for (Object obj2 : list3) {
                linkedHashMap.put(((C9230a2) obj2).f38902a.getUrl(), obj2);
            }
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C9230a2) it2.next()).f38902a);
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i10 = 0;
            while (true) {
                set = this.f39591A;
                if (i10 >= size) {
                    break;
                }
                Object obj3 = arrayList2.get(i10);
                i10++;
                if (!set.contains(((StreamItem) obj3).getUrl())) {
                    arrayList3.add(obj3);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new IOException("All catalogue files have already failed");
            }
            List m6018a = AbstractC3369d0.m6018a(arrayList3);
            if (m6018a.isEmpty()) {
                throw new IOException("No verified English audio is available.");
            }
            C8947e m6384a = AbstractC3488b.m6384a(Integer.MAX_VALUE, 6, null);
            AtomicInteger atomicInteger = new AtomicInteger();
            ConcurrentHashMap.KeySetView newKeySet = ConcurrentHashMap.newKeySet();
            C12469C m19709a = c12470d.m19709a();
            m19709a.f52522h = false;
            C12470D c12470d2 = new C12470D(m19709a);
            int min = Math.min(3, m6018a.size());
            ArrayList arrayList4 = new ArrayList(min);
            int i11 = 0;
            while (i11 < min) {
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                Set set2 = set;
                arrayList4.add(AbstractC7635F.m13243x(interfaceC7631D, null, null, new C9373o7(m6018a, atomicInteger, m6384a, linkedHashMap2, c12470d2, newKeySet, set2, this.f39600y, null), 3));
                i11++;
                linkedHashMap = linkedHashMap2;
                set = set2;
            }
            arrayList = new ArrayList();
            list = m6018a;
            interfaceC8951i = m6384a;
            i8 = 0;
            collection2 = arrayList4;
            collection = collection2;
            if (i8 < list.size()) {
                this.f39597v = list;
                this.f39592q = interfaceC8951i;
                this.f39593r = (List) collection2;
                this.f39594s = arrayList;
                this.f39595t = i8;
                this.f39596u = 2;
                mo14930d = interfaceC8951i.mo14930d(this);
                collection3 = collection2;
            }
            while (true) {
                Object mo14940p = interfaceC8951i.mo14940p();
                if (mo14940p instanceof C8953k) {
                    break;
                }
                i8++;
                C9230a2 c9230a22 = (C9230a2) C8954l.m14951a(mo14940p);
                if (c9230a22 != null) {
                    arrayList.add(c9230a22);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IOException("No playable HTTPS media in catalogue");
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : arrayList) {
                if (hashSet.add(((C9230a2) obj4).f38902a.getUrl())) {
                    arrayList5.add(obj4);
                }
            }
            int m2224c02 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList5, 10));
            int i12 = 16;
            if (m2224c02 >= 16) {
                i12 = m2224c02;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(i12);
            int size2 = arrayList5.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj5 = arrayList5.get(i13);
                i13++;
                linkedHashMap3.put(((C9230a2) obj5).f38902a.getUrl(), obj5);
            }
            Collection values = linkedHashMap3.values();
            ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(values, 10));
            Iterator it3 = values.iterator();
            while (it3.hasNext()) {
                arrayList6.add(((C9230a2) it3.next()).f38902a);
            }
            List m6018a2 = AbstractC3369d0.m6018a(arrayList6);
            for (Object obj6 : m6018a2) {
                if (((StreamItem) obj6).isActive()) {
                    C9144Q5 c9144q5 = new C9144Q5(c9263d5, m6018a2, ((C9230a2) AbstractC1125G.m2222a0(((StreamItem) obj6).getUrl(), linkedHashMap3)).f38903b, i8 < list.size());
                    Iterator it4 = collection.iterator();
                    while (it4.hasNext()) {
                        ((InterfaceC7692l0) it4.next()).mo13203c(null);
                    }
                    return c9144q5;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        } catch (Throwable th) {
            Iterator it5 = it.iterator();
            while (it5.hasNext()) {
                ((InterfaceC7692l0) it5.next()).mo13203c(null);
            }
            throw th;
        }
    }
}
