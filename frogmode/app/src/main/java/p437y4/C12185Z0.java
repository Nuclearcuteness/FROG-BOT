package p437y4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p091K4.C2211P7;
import p091K4.C2252S7;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: y4.Z0 */
/* loaded from: classes3.dex */
public final class C12185Z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public boolean f51422q;

    /* renamed from: r */
    public int f51423r;

    /* renamed from: s */
    public /* synthetic */ Object f51424s;

    /* renamed from: t */
    public final /* synthetic */ Media f51425t;

    /* renamed from: u */
    public final /* synthetic */ C12221l1 f51426u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12185Z0(InterfaceC2717d interfaceC2717d, Media media, C12221l1 c12221l1) {
        super(2, interfaceC2717d);
        this.f51425t = media;
        this.f51426u = c12221l1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12185Z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12185Z0 c12185z0 = new C12185Z0(interfaceC2717d, this.f51425t, this.f51426u);
        c12185z0.f51424s = obj;
        return c12185z0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c2  */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [h7.D] */
    /* JADX WARN: Type inference failed for: r2v5, types: [h7.D, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [h7.D] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        ?? r22;
        List list;
        boolean z8;
        int size;
        int i8;
        int i9;
        int size2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f51423r;
        C12221l1 c12221l1 = this.f51426u;
        Media media = this.f51425t;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
            r22 = i10;
        }
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            ?? r23 = (InterfaceC7631D) this.f51424s;
            C2211P7 c2211p7 = c12221l1.f51594g;
            int id = media.getId();
            this.f51424s = r23;
            this.f51423r = 1;
            obj = c2211p7.m4373a(id, this);
            i10 = r23;
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z8 = this.f51422q;
                AbstractC4759u.m7881Y(obj);
                ArrayList m2297I0 = AbstractC1147p.m2297I0((Iterable) obj);
                ArrayList arrayList = new ArrayList();
                size = m2297I0.size();
                i8 = 0;
                i9 = 0;
                while (i9 < size) {
                    Object obj2 = m2297I0.get(i9);
                    i9++;
                    Media media2 = (Media) obj2;
                    if (!z8 || !media2.isAdult() || media2.getId() == media.getId()) {
                        arrayList.add(obj2);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                size2 = arrayList.size();
                while (i8 < size2) {
                    Object obj3 = arrayList.get(i8);
                    i8++;
                    if (AbstractC10303E.m16444H(((Media) obj3).getId(), hashSet)) {
                        arrayList2.add(obj3);
                    }
                }
                return AbstractC1147p.m2324j1(arrayList2, AbstractC12248u1.f51755d);
            }
            ?? r24 = (InterfaceC7631D) this.f51424s;
            AbstractC4759u.m7881Y(obj);
            i10 = r24;
        }
        m7903z = (C2252S7) obj;
        r22 = i10;
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        C2252S7 c2252s7 = (C2252S7) m7903z;
        if (c2252s7 == null || (list = c2252s7.f8176p) == null) {
            list = C1157z.f3959m;
        }
        if (!list.contains(new Integer(media.getId()))) {
            return null;
        }
        Set set = C12221l1.f51585q;
        c12221l1.getClass();
        boolean m19401s = C12221l1.m19401s();
        List list2 = list;
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(AbstractC7635F.m13224e(r22, null, null, new C12183Y0(((Number) it.next()).intValue(), null, media, c12221l1), 3));
        }
        this.f51424s = null;
        this.f51422q = m19401s;
        this.f51423r = 2;
        obj = AbstractC7635F.m13225f(arrayList3, this);
        if (obj != enumC2975a) {
            z8 = m19401s;
            ArrayList m2297I02 = AbstractC1147p.m2297I0((Iterable) obj);
            ArrayList arrayList4 = new ArrayList();
            size = m2297I02.size();
            i8 = 0;
            i9 = 0;
            while (i9 < size) {
            }
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList22 = new ArrayList();
            size2 = arrayList4.size();
            while (i8 < size2) {
            }
            return AbstractC1147p.m2324j1(arrayList22, AbstractC12248u1.f51755d);
        }
        return enumC2975a;
    }
}
