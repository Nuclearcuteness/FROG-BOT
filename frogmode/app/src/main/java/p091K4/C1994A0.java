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
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p423w7.C11837A;
import p423w7.C11869z;

/* renamed from: K4.A0 */
/* loaded from: classes3.dex */
public final class C1994A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2379c1 f7198q;

    /* renamed from: r */
    public Iterator f7199r;

    /* renamed from: s */
    public int f7200s;

    /* renamed from: t */
    public final /* synthetic */ ArrayList f7201t;

    /* renamed from: u */
    public final /* synthetic */ C2379c1 f7202u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1994A0(C2379c1 c2379c1, InterfaceC2717d interfaceC2717d, ArrayList arrayList) {
        super(2, interfaceC2717d);
        this.f7201t = arrayList;
        this.f7202u = c2379c1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1994A0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1994A0(this.f7202u, interfaceC2717d, this.f7201t);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C2379c1 c2379c1;
        Iterator it;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7200s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Iterator it2 = AbstractC1147p.m2293E0(AbstractC1147p.m2295G0(this.f7201t), 10).iterator();
            c2379c1 = this.f7202u;
            it = it2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f7199r;
            c2379c1 = this.f7198q;
            AbstractC4759u.m7881Y(obj);
        }
        while (it.hasNext()) {
            List list = (List) it.next();
            List list2 = list;
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1148q.m2343f0(list2), null, null, null, 0, null, new C2601s(7), 31);
            String m2306R02 = AbstractC1147p.m2306R0(AbstractC1148q.m2343f0(list2), "\n", null, null, 0, null, new C2601s(8), 30);
            C11837A c11837a = new C11837A();
            int i9 = 0;
            for (Object obj2 : list) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                AbstractC10108l.m16138q0(c11837a, AbstractC10303E.m16467u(i9, "id"), new Integer(((Number) obj2).intValue()));
                i9 = i10;
            }
            C11869z m19033a = c11837a.m19033a();
            String m8445p = AbstractC5147m.m8445p("mutation (", m2306R0, ") {\n", m2306R02, "\n}");
            this.f7198q = c2379c1;
            this.f7199r = it;
            this.f7200s = 1;
            Set set = C2379c1.f8572o;
            if (c2379c1.m4516k(m8445p, m19033a, true, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return C0900B.f3255a;
    }
}
