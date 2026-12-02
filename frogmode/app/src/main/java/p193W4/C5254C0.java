package p193W4;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p059G6.C1326d;
import p070I0.C1554K;
import p091K4.C2169M7;
import p091K4.C2491k1;
import p091K4.C2591r3;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p259d7.AbstractC6904o;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: W4.C0 */
/* loaded from: classes3.dex */
public final class C5254C0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public List f21166q;

    /* renamed from: r */
    public Object f21167r;

    /* renamed from: s */
    public Collection f21168s;

    /* renamed from: t */
    public ArrayList f21169t;

    /* renamed from: u */
    public int f21170u;

    /* renamed from: v */
    public /* synthetic */ Object f21171v;

    /* renamed from: w */
    public final /* synthetic */ C5379n2 f21172w;

    /* renamed from: x */
    public final /* synthetic */ AbstractC3103i f21173x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5254C0(C5379n2 c5379n2, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21172w = c5379n2;
        this.f21173x = (AbstractC3103i) interfaceC5044e;
    }

    /* renamed from: s */
    public static final C7643J m8746s(InterfaceC7631D interfaceC7631D, InterfaceC5044e interfaceC5044e, String str, InterfaceC5042c interfaceC5042c) {
        return AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5248A0(interfaceC5042c, str, interfaceC5044e, null), 3);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5254C0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5254C0 c5254c0 = new C5254C0(this.f21172w, this.f21173x, interfaceC2717d);
        c5254c0.f21171v = obj;
        return c5254c0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0221, code lost:
    
        if (r2 != r6) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Type inference failed for: r13v1, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        ArrayList arrayList;
        InterfaceC7641I m13224e;
        Object m13225f;
        InterfaceC7631D interfaceC7631D;
        List list;
        List list2;
        List list3;
        Iterator it;
        List list4;
        InterfaceC5044e interfaceC5044e;
        List list5;
        Object mo13253A;
        List list6;
        InterfaceC7631D interfaceC7631D2;
        List list7;
        Object m13225f2;
        int i8 = 5;
        int i9 = 2;
        int i10 = 4;
        int i11 = 0;
        int i12 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i13 = this.f21170u;
        InterfaceC2717d interfaceC2717d = null;
        C5379n2 c5379n2 = this.f21172w;
        if (i13 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D3 = (InterfaceC7631D) this.f21171v;
            C0911j c0911j = (C0911j) C5257D0.f21194o.get(new Integer(c5379n2.f21844a));
            ?? r13 = this.f21173x;
            if (c0911j != null) {
                if (SystemClock.elapsedRealtime() - ((Number) c0911j.f3268m).longValue() >= 90000) {
                    c0911j = null;
                }
                if (c0911j != null && (list3 = (List) c0911j.f3269n) != null) {
                    it = list3.iterator();
                    list4 = list3;
                    interfaceC5044e = r13;
                    while (it.hasNext()) {
                    }
                    return list4;
                }
            }
            arrayList = new ArrayList();
            m13224e = AbstractC7635F.m13224e(interfaceC7631D3, null, null, new C5421z0(c5379n2, r13, null), 3);
            C1326d m7859A = AbstractC4759u.m7859A();
            C5371l2 c5371l2 = C5371l2.f21793a;
            if (C5371l2.m8862b("tcb")) {
                m7859A.add(m8746s(interfaceC7631D3, r13, "tcb", new C5251B0(c5379n2, interfaceC2717d, i11)));
            }
            if (C5371l2.m8862b("weeb")) {
                m7859A.add(m8746s(interfaceC7631D3, r13, "weeb", new C2491k1(c5379n2, interfaceC2717d, i8)));
            }
            if (C5371l2.m8862b("park")) {
                m7859A.add(m8746s(interfaceC7631D3, r13, "park", new C5251B0(c5379n2, interfaceC2717d, i12)));
            }
            if (C5371l2.m8862b("read")) {
                m7859A.add(m8746s(interfaceC7631D3, r13, "read", new C5251B0(c5379n2, interfaceC2717d, i9)));
            }
            AbstractC5309V.f21480a.getClass();
            if (C5371l2.m8862b("king-of-shojo")) {
                m7859A.add(m8746s(interfaceC7631D3, r13, "king-of-shojo", new C2591r3(c5379n2, interfaceC2717d, i10)));
            }
            if (C5371l2.m8862b("qtoon")) {
                m7859A.add(m8746s(interfaceC7631D3, r13, "qtoon", new C2591r3(c5379n2, interfaceC2717d, i8)));
            }
            C1326d m7898t = AbstractC4759u.m7898t(m7859A);
            List list8 = C5371l2.f21796d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list8) {
                C5371l2 c5371l22 = C5371l2.f21793a;
                if (C5371l2.m8862b(((C5363j2) obj2).f21766a)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
            int i14 = 0;
            for (int size = arrayList2.size(); i14 < size; size = size) {
                Object obj3 = arrayList2.get(i14);
                i14++;
                C5363j2 c5363j2 = (C5363j2) obj3;
                arrayList3.add(m8746s(interfaceC7631D3, r13, c5363j2.f21766a, new C2169M7(c5363j2, c5379n2, interfaceC2717d, i12)));
            }
            this.f21171v = interfaceC7631D3;
            this.f21166q = arrayList;
            this.f21167r = m13224e;
            this.f21168s = arrayList3;
            this.f21169t = arrayList;
            this.f21170u = 2;
            m13225f = AbstractC7635F.m13225f(m7898t, this);
            if (m13225f != enumC2975a) {
                interfaceC7631D = interfaceC7631D3;
                list = arrayList;
                list2 = arrayList3;
                AbstractC1154w.m2361v0(arrayList, AbstractC1147p.m2297I0((Iterable) m13225f));
                list5 = list;
                this.f21171v = interfaceC7631D;
                this.f21166q = list;
                this.f21167r = list2;
                this.f21168s = list5;
                this.f21169t = null;
                this.f21170u = 3;
                mo13253A = m13224e.mo13253A(this);
                if (mo13253A != enumC2975a) {
                }
            }
            return enumC2975a;
        }
        if (i13 == 1) {
            it = (Iterator) this.f21167r;
            list4 = this.f21166q;
            interfaceC5044e = (InterfaceC5044e) this.f21171v;
            AbstractC4759u.m7881Y(obj);
            while (it.hasNext()) {
                C5359i2 c5359i2 = (C5359i2) it.next();
                this.f21171v = interfaceC5044e;
                this.f21166q = list4;
                this.f21167r = it;
                this.f21170u = 1;
                if (interfaceC5044e.mo3i(c5359i2, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return list4;
        }
        if (i13 == 2) {
            ArrayList arrayList4 = this.f21169t;
            list2 = (List) this.f21168s;
            m13224e = (InterfaceC7641I) this.f21167r;
            list = this.f21166q;
            interfaceC7631D = (InterfaceC7631D) this.f21171v;
            AbstractC4759u.m7881Y(obj);
            arrayList = arrayList4;
            m13225f = obj;
            AbstractC1154w.m2361v0(arrayList, AbstractC1147p.m2297I0((Iterable) m13225f));
            list5 = list;
            this.f21171v = interfaceC7631D;
            this.f21166q = list;
            this.f21167r = list2;
            this.f21168s = list5;
            this.f21169t = null;
            this.f21170u = 3;
            mo13253A = m13224e.mo13253A(this);
            if (mo13253A != enumC2975a) {
                list6 = list;
                interfaceC7631D2 = interfaceC7631D;
                AbstractC1154w.m2361v0(list5, (Iterable) mo13253A);
                list7 = list6;
                this.f21171v = interfaceC7631D2;
                this.f21166q = list6;
                this.f21167r = list7;
                this.f21168s = null;
                this.f21170u = 4;
                m13225f2 = AbstractC7635F.m13225f(list2, this);
            }
            return enumC2975a;
        }
        if (i13 == 3) {
            list5 = this.f21168s;
            list2 = (List) this.f21167r;
            List list9 = this.f21166q;
            interfaceC7631D2 = (InterfaceC7631D) this.f21171v;
            AbstractC4759u.m7881Y(obj);
            mo13253A = obj;
            list6 = list9;
            AbstractC1154w.m2361v0(list5, (Iterable) mo13253A);
            list7 = list6;
            this.f21171v = interfaceC7631D2;
            this.f21166q = list6;
            this.f21167r = list7;
            this.f21168s = null;
            this.f21170u = 4;
            m13225f2 = AbstractC7635F.m13225f(list2, this);
        } else {
            if (i13 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list7 = (Collection) this.f21167r;
            list6 = this.f21166q;
            AbstractC4759u.m7881Y(obj);
            m13225f2 = obj;
        }
        AbstractC1154w.m2361v0(list7, AbstractC1147p.m2297I0((Iterable) m13225f2));
        C5371l2 c5371l23 = C5371l2.f21793a;
        if (C5371l2.m8862b("web")) {
            for (C0911j c0911j2 : AbstractC6904o.m12198A0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(c5379n2.f21853j), new C5325a0(7)), new C5325a0(8)), 2)) {
                list6.add(new C5359i2((String) c0911j2.f3268m, (String) c0911j2.f3269n, "web"));
            }
        }
        C5371l2 c5371l24 = C5371l2.f21793a;
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list6) {
            C5359i2 c5359i22 = (C5359i2) obj4;
            if (hashSet.add(new C0911j(c5359i22.f21757c, c5359i22.f21756b))) {
                arrayList5.add(obj4);
            }
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(C5371l2.f21794b, C5371l2.f21796d);
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(m2317c1, 10));
        int size2 = m2317c1.size();
        int i15 = 0;
        int i16 = 0;
        while (i16 < size2) {
            Object obj5 = m2317c1.get(i16);
            i16++;
            int i17 = i15 + 1;
            if (i15 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            arrayList6.add(new C0911j(((C5363j2) obj5).f21766a, Integer.valueOf(i15)));
            i15 = i17;
        }
        List m2324j1 = AbstractC1147p.m2324j1(arrayList5, new C1554K(23, new C5367k2(0, AbstractC1125G.m2232k0(arrayList6))));
        if (!m2324j1.isEmpty()) {
            C5257D0.f21194o.put(new Integer(c5379n2.f21844a), new C0911j(new Long(SystemClock.elapsedRealtime()), m2324j1));
        }
        return m2324j1;
    }
}
