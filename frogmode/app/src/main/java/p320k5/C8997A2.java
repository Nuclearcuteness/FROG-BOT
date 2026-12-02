package p320k5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p059G6.C1325c;
import p059G6.C1326d;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: k5.A2 */
/* loaded from: classes3.dex */
public final class C8997A2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37670q;

    /* renamed from: r */
    public /* synthetic */ Object f37671r;

    /* renamed from: s */
    public final /* synthetic */ String f37672s;

    /* renamed from: t */
    public final /* synthetic */ String f37673t;

    /* renamed from: u */
    public final /* synthetic */ C9321j3 f37674u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8997A2(String str, String str2, C9321j3 c9321j3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37672s = str;
        this.f37673t = str2;
        this.f37674u = c9321j3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8997A2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8997A2 c8997a2 = new C8997A2(this.f37672s, this.f37673t, this.f37674u, interfaceC2717d);
        c8997a2.f37671r = obj;
        return c8997a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x007b  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I interfaceC7641I;
        List list;
        int max;
        int i8;
        ListIterator listIterator;
        C1325c c1325c;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f37670q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f37671r;
            C7643J m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9467z2(this.f37672s, null), 3);
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9458y2(this.f37673t, null), 3);
            this.f37671r = m13224e2;
            this.f37670q = 1;
            Object m13329C = m13224e.m13329C(this);
            if (m13329C != enumC2975a) {
                interfaceC7641I = m13224e2;
                obj = m13329C;
            }
            return enumC2975a;
        }
        if (i9 == 1) {
            interfaceC7641I = (InterfaceC7641I) this.f37671r;
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.f37671r;
            AbstractC4759u.m7881Y(obj);
            List list2 = (List) obj;
            C1326d m7859A = AbstractC4759u.m7859A();
            m7859A.add(this.f37674u);
            max = Math.max(list.size(), list2.size());
            for (i8 = 0; i8 < max; i8++) {
                C9321j3 c9321j3 = (C9321j3) AbstractC1147p.m2302N0(i8, list);
                if (c9321j3 != null) {
                    m7859A.add(c9321j3);
                }
                C9321j3 c9321j32 = (C9321j3) AbstractC1147p.m2302N0(i8, list2);
                if (c9321j32 != null) {
                    m7859A.add(c9321j32);
                }
            }
            C1326d m7898t = AbstractC4759u.m7898t(m7859A);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            listIterator = m7898t.listIterator(0);
            while (true) {
                c1325c = (C1325c) listIterator;
                if (c1325c.hasNext()) {
                    return arrayList;
                }
                Object next = c1325c.next();
                if (hashSet.add(((C9321j3) next).f39272c)) {
                    arrayList.add(next);
                }
            }
        }
        List list3 = (List) obj;
        this.f37671r = list3;
        this.f37670q = 2;
        Object mo13253A = interfaceC7641I.mo13253A(this);
        if (mo13253A != enumC2975a) {
            list = list3;
            obj = mo13253A;
            List list22 = (List) obj;
            C1326d m7859A2 = AbstractC4759u.m7859A();
            m7859A2.add(this.f37674u);
            max = Math.max(list.size(), list22.size());
            while (i8 < max) {
            }
            C1326d m7898t2 = AbstractC4759u.m7898t(m7859A2);
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            listIterator = m7898t2.listIterator(0);
            while (true) {
                c1325c = (C1325c) listIterator;
                if (c1325c.hasNext()) {
                }
            }
        }
        return enumC2975a;
    }
}
