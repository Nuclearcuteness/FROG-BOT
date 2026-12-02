package p091K4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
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
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.P0 */
/* loaded from: classes3.dex */
public final class C2204P0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2379c1 f8011q;

    /* renamed from: r */
    public Iterator f8012r;

    /* renamed from: s */
    public int f8013s;

    /* renamed from: t */
    public final /* synthetic */ ArrayList f8014t;

    /* renamed from: u */
    public final /* synthetic */ C2379c1 f8015u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2204P0(C2379c1 c2379c1, InterfaceC2717d interfaceC2717d, ArrayList arrayList) {
        super(2, interfaceC2717d);
        this.f8014t = arrayList;
        this.f8015u = c2379c1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2204P0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2204P0(this.f8015u, interfaceC2717d, this.f8014t);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00f2 -> B:5:0x00f5). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Iterator it;
        C2379c1 c2379c1;
        int i8 = 10;
        int i9 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f8013s;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            it = AbstractC1147p.m2293E0(this.f8014t, 10).iterator();
            c2379c1 = this.f8015u;
            if (it.hasNext()) {
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f8012r;
            c2379c1 = this.f8011q;
            AbstractC4759u.m7881Y(obj);
            i8 = 10;
            i9 = 1;
            if (it.hasNext()) {
                List list = (List) it.next();
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1148q.m2343f0(list), null, null, null, 0, null, new C2601s(9), 31);
                List list2 = list;
                String m2306R02 = AbstractC1147p.m2306R0(AbstractC1147p.m2338x1(list2), "\n", null, null, 0, null, new C2601s(i8), 30);
                C11837A c11837a = new C11837A();
                int i11 = 0;
                for (Object obj2 : list2) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C2289V4 c2289v4 = (C2289V4) obj2;
                    AbstractC10108l.m16138q0(c11837a, AbstractC10303E.m16467u(i11, "id"), new Integer(c2289v4.f8284a));
                    String str = "lists" + i11;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = c2289v4.f8285b;
                    int size = arrayList2.size();
                    int i13 = 0;
                    while (i13 < size) {
                        Object obj3 = arrayList2.get(i13);
                        i13 += i9;
                        AbstractC11841E m19045b = AbstractC11858o.m19045b((String) obj3);
                        AbstractC5444k.m9028h(m19045b, "element");
                        arrayList.add(m19045b);
                        i9 = 1;
                    }
                    c11837a.m19034b(str, new C11849f(arrayList));
                    i11 = i12;
                    i9 = 1;
                }
                C11869z m19033a = c11837a.m19033a();
                String m8445p = AbstractC5147m.m8445p("mutation (", m2306R0, ") {\n", m2306R02, "\n}");
                this.f8011q = c2379c1;
                this.f8012r = it;
                this.f8013s = 1;
                Set set = C2379c1.f8572o;
                if (c2379c1.m4516k(m8445p, m19033a, true, this) == enumC2975a) {
                    return enumC2975a;
                }
                i8 = 10;
                i9 = 1;
                if (it.hasNext()) {
                    return C0900B.f3255a;
                }
            }
        }
    }
}
