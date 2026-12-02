package p437y4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: y4.f1 */
/* loaded from: classes.dex */
public final class C12203f1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public LinkedHashMap f51513q;

    /* renamed from: r */
    public Set f51514r;

    /* renamed from: s */
    public int f51515s;

    /* renamed from: t */
    public int f51516t;

    /* renamed from: u */
    public /* synthetic */ Object f51517u;

    /* renamed from: v */
    public final /* synthetic */ Media f51518v;

    /* renamed from: w */
    public final /* synthetic */ C12221l1 f51519w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12203f1(InterfaceC2717d interfaceC2717d, Media media, C12221l1 c12221l1) {
        super(2, interfaceC2717d);
        this.f51518v = media;
        this.f51519w = c12221l1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12203f1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12203f1 c12203f1 = new C12203f1(interfaceC2717d, this.f51518v, this.f51519w);
        c12203f1.f51517u = obj;
        return c12203f1;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00fa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00e4 -> B:5:0x00e7). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        LinkedHashMap m2223b0;
        Set linkedHashSet;
        InterfaceC7631D interfaceC7631D;
        int i8;
        List list;
        int i9 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f51516t;
        C12221l1 c12221l1 = this.f51519w;
        Media media = this.f51518v;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f51517u;
            m2223b0 = AbstractC1125G.m2223b0(new C0911j(new Integer(media.getId()), media));
            linkedHashSet = new LinkedHashSet();
            interfaceC7631D = interfaceC7631D2;
            i8 = 0;
            list = AbstractC4759u.m7871M(media);
            if (!list.isEmpty()) {
            }
            Collection values = m2223b0.values();
            AbstractC5444k.m9027g(values, "<get-values>(...)");
            return AbstractC1147p.m2324j1(values, AbstractC12248u1.f51755d);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i8 = this.f51515s;
        linkedHashSet = this.f51514r;
        m2223b0 = this.f51513q;
        InterfaceC7631D interfaceC7631D3 = (InterfaceC7631D) this.f51517u;
        AbstractC4759u.m7881Y(obj);
        interfaceC7631D = interfaceC7631D3;
        Object m13225f = obj;
        ArrayList arrayList = new ArrayList();
        for (Media media2 : (List) m13225f) {
            m2223b0.put(new Integer(media2.getId()), media2);
            for (Media media3 : AbstractC12248u1.m19466f(media2)) {
                Set set = C12221l1.f51585q;
                c12221l1.getClass();
                if (!C12221l1.m19401s() || !media3.isAdult()) {
                    if (!m2223b0.containsKey(new Integer(media3.getId())) && m2223b0.size() < 16) {
                        m2223b0.put(new Integer(media3.getId()), media3);
                    }
                    if (!linkedHashSet.contains(new Integer(media3.getId()))) {
                        arrayList.add(media3);
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11 += i9;
            if (AbstractC10303E.m16444H(((Media) obj2).getId(), hashSet)) {
                arrayList2.add(obj2);
            }
            i9 = 1;
        }
        i8++;
        i9 = 1;
        list = arrayList2;
        if (!list.isEmpty() && m2223b0.size() < 16 && i8 < 8) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (linkedHashSet.add(new Integer(((Media) obj3).getId()))) {
                    arrayList3.add(obj3);
                }
            }
            List m2326l1 = AbstractC1147p.m2326l1(arrayList3, 17 - m2223b0.size());
            if (!m2326l1.isEmpty()) {
                List list2 = m2326l1;
                ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList4.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C12200e1((Media) it.next(), media, c12221l1, null), 3));
                }
                this.f51517u = interfaceC7631D;
                this.f51513q = m2223b0;
                this.f51514r = linkedHashSet;
                this.f51515s = i8;
                this.f51516t = i9;
                m13225f = AbstractC7635F.m13225f(arrayList4, this);
                if (m13225f == enumC2975a) {
                    return enumC2975a;
                }
                ArrayList arrayList5 = new ArrayList();
                while (r10.hasNext()) {
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList22 = new ArrayList();
                int size2 = arrayList5.size();
                int i112 = 0;
                while (i112 < size2) {
                }
                i8++;
                i9 = 1;
                list = arrayList22;
                if (!list.isEmpty()) {
                    ArrayList arrayList32 = new ArrayList();
                    while (r10.hasNext()) {
                    }
                    List m2326l12 = AbstractC1147p.m2326l1(arrayList32, 17 - m2223b0.size());
                    if (!m2326l12.isEmpty()) {
                    }
                }
            }
        }
        Collection values2 = m2223b0.values();
        AbstractC5444k.m9027g(values2, "<get-values>(...)");
        return AbstractC1147p.m2324j1(values2, AbstractC12248u1.f51755d);
    }
}
