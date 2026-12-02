package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p313j7.C8947e;
import p313j7.InterfaceC8951i;
import p375q7.AbstractC10731i;
import p375q7.C10730h;
import p449z7.C12470D;

/* renamed from: k5.I3 */
/* loaded from: classes3.dex */
public final class C9070I3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Collection f37983q;

    /* renamed from: r */
    public Object f37984r;

    /* renamed from: s */
    public ArrayList f37985s;

    /* renamed from: t */
    public int f37986t;

    /* renamed from: u */
    public int f37987u;

    /* renamed from: v */
    public int f37988v;

    /* renamed from: w */
    public /* synthetic */ Object f37989w;

    /* renamed from: x */
    public final /* synthetic */ ArrayList f37990x;

    /* renamed from: y */
    public final /* synthetic */ C9186V3 f37991y;

    /* renamed from: z */
    public final /* synthetic */ C12470D f37992z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9070I3(ArrayList arrayList, C9186V3 c9186v3, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37990x = arrayList;
        this.f37991y = c9186v3;
        this.f37992z = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9070I3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9070I3 c9070i3 = new C9070I3(this.f37990x, this.f37991y, this.f37992z, interfaceC2717d);
        c9070i3.f37989w = obj;
        return c9070i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0107, code lost:
    
        if (r4 == r2) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x016b A[LOOP:0: B:8:0x0165->B:10:0x016b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0189  */
    /* JADX WARN: Type inference failed for: r13v7, types: [j7.i] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v25, types: [j7.i] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0107 -> B:17:0x010a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C8947e m6384a;
        List arrayList;
        int size;
        Set set;
        ArrayList arrayList2;
        int i8;
        C5457x c5457x;
        List list;
        C8947e c8947e;
        Iterator it;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f37988v;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f37989w;
            ArrayList arrayList3 = this.f37990x;
            m6384a = AbstractC3488b.m6384a(arrayList3.size(), 6, null);
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList3.get(i10);
                i10++;
                if (AbstractC7049p.m12340O0((String) obj2, "/plus/", false)) {
                    arrayList4.add(obj2);
                }
            }
            Set m2336v1 = AbstractC1147p.m2336v1(arrayList4);
            boolean z8 = !m2336v1.isEmpty() && m2336v1.size() < arrayList3.size();
            int i11 = z8 ? 2 : 4;
            int i12 = AbstractC10731i.f45674a;
            C10730h c10730h = new C10730h(i11);
            C10730h c10730h2 = new C10730h(z8 ? 2 : 4);
            arrayList = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
            int i13 = 0;
            for (int size3 = arrayList3.size(); i13 < size3; size3 = size3) {
                Object obj3 = arrayList3.get(i13);
                i13++;
                ?? r17 = arrayList;
                r17.add(AbstractC7635F.m13243x(interfaceC7631D, null, null, new C9061H3((String) obj3, c10730h, c10730h2, m6384a, this.f37991y, this.f37992z, null), 3));
                arrayList = r17;
            }
            ArrayList arrayList5 = new ArrayList();
            size = arrayList3.size();
            set = m2336v1;
            arrayList2 = arrayList5;
            i8 = 0;
            if (i8 < size) {
            }
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5457x = (C5457x) this.f37984r;
                list = (List) this.f37983q;
                ?? r3 = (InterfaceC8951i) this.f37989w;
                AbstractC4759u.m7881Y(obj);
                c8947e = r3;
                arrayList = list;
                m6384a = c8947e;
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC7692l0) it.next()).mo13203c(null);
                }
                m6384a.mo14934j(null);
                return c5457x.f22113m;
            }
            i8 = this.f37987u;
            size = this.f37986t;
            arrayList2 = this.f37985s;
            arrayList = (List) this.f37984r;
            set = (Set) this.f37983q;
            ?? r13 = (InterfaceC8951i) this.f37989w;
            AbstractC4759u.m7881Y(obj);
            Object mo14930d = obj;
            m6384a = r13;
            C0911j c0911j = (C0911j) mo14930d;
            String str = (String) c0911j.f3268m;
            Object obj4 = ((C0914m) c0911j.f3269n).f3271m;
            set.remove(str);
            C9423u3 c9423u3 = (C9423u3) (obj4 instanceof C0913l ? null : obj4);
            if (c9423u3 != null) {
                c5457x = new C5457x();
                c5457x.f22113m = c9423u3;
                if (!c9423u3.f39790d && !AbstractC7049p.m12340O0(str, "/plus/", false) && !set.isEmpty()) {
                    C9043F3 c9043f3 = new C9043F3(set, m6384a, c5457x, null);
                    this.f37989w = m6384a;
                    this.f37983q = arrayList;
                    this.f37984r = c5457x;
                    this.f37985s = null;
                    this.f37988v = 2;
                    if (AbstractC7635F.m13218J(4000L, c9043f3, this) != enumC2975a) {
                        list = arrayList;
                        c8947e = m6384a;
                        arrayList = list;
                        m6384a = c8947e;
                    }
                    return enumC2975a;
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                }
                m6384a.mo14934j(null);
                return c5457x.f22113m;
            }
            Throwable m1988a = C0914m.m1988a(obj4);
            if (m1988a != null) {
                arrayList2.add(m1988a);
            }
            i8++;
            if (i8 < size) {
                m6384a.mo14934j(null);
                throw new IllegalStateException(AbstractC1147p.m2306R0(AbstractC1147p.m2327m1(6, arrayList2), "; ", "No working live feed: ", null, 0, null, new C9023D1(19), 28), (Throwable) AbstractC1147p.m2308T0(arrayList2));
            }
            this.f37989w = m6384a;
            this.f37983q = set;
            this.f37984r = arrayList;
            this.f37985s = arrayList2;
            this.f37986t = size;
            this.f37987u = i8;
            this.f37988v = 1;
            mo14930d = m6384a.mo14930d(this);
        }
    }
}
