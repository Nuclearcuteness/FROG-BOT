package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: k5.v */
/* loaded from: classes3.dex */
public final class C9428v extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Iterator f39813q;

    /* renamed from: r */
    public Collection f39814r;

    /* renamed from: s */
    public int f39815s;

    /* renamed from: t */
    public /* synthetic */ Object f39816t;

    /* renamed from: u */
    public final /* synthetic */ ArrayList f39817u;

    /* renamed from: v */
    public final /* synthetic */ LinkedHashMap f39818v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9428v(ArrayList arrayList, LinkedHashMap linkedHashMap, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39817u = arrayList;
        this.f39818v = linkedHashMap;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9428v) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9428v c9428v = new C9428v(this.f39817u, this.f39818v, interfaceC2717d);
        c9428v.f39816t = obj;
        return c9428v;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0087 -> B:5:0x0088). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Iterator it;
        Collection collection;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39815s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39816t;
            List m2326l1 = AbstractC1147p.m2326l1(this.f39817u, 8);
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
            Iterator it2 = m2326l1.iterator();
            while (it2.hasNext()) {
                arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9419u((C9227a) it2.next(), null), 3));
            }
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
            it = arrayList.iterator();
            collection = arrayList2;
            if (it.hasNext()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = this.f39814r;
            it = this.f39813q;
            Collection collection2 = (Collection) this.f39816t;
            AbstractC4759u.m7881Y(obj);
            collection.add((C0911j) obj);
            collection = collection2;
            if (it.hasNext()) {
                InterfaceC7641I interfaceC7641I = (InterfaceC7641I) it.next();
                this.f39816t = collection;
                this.f39813q = it;
                this.f39814r = collection;
                this.f39815s = 1;
                obj = interfaceC7641I.mo13253A(this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                collection2 = collection;
                collection.add((C0911j) obj);
                collection = collection2;
                if (it.hasNext()) {
                    for (C0911j c0911j : (List) collection) {
                        this.f39818v.put((String) c0911j.f3268m, (String) c0911j.f3269n);
                    }
                    return C0900B.f3255a;
                }
            }
        }
    }
}
