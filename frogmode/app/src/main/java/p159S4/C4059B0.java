package p159S4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import com.anilili.data.model.ProviderData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5439f;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p437y4.C12263z1;

/* renamed from: S4.B0 */
/* loaded from: classes3.dex */
public final class C4059B0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14856q;

    /* renamed from: r */
    public /* synthetic */ Object f14857r;

    /* renamed from: s */
    public final /* synthetic */ C4077H0 f14858s;

    /* renamed from: t */
    public final /* synthetic */ int f14859t;

    /* renamed from: u */
    public final /* synthetic */ Media f14860u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4059B0(int i8, InterfaceC2717d interfaceC2717d, C4077H0 c4077h0, Media media) {
        super(2, interfaceC2717d);
        this.f14858s = c4077h0;
        this.f14859t = i8;
        this.f14860u = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4059B0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4059B0 c4059b0 = new C4059B0(this.f14859t, interfaceC2717d, this.f14858s, this.f14860u);
        c4059b0.f14857r = obj;
        return c4059b0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5, types: [F6.z] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        ?? r8;
        C4148g c4148g;
        List<ProviderData> providers;
        Object m7249m;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14856q;
        C4077H0 c4077h0 = this.f14858s;
        int i9 = this.f14859t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                this.f14856q = 1;
                m7249m = c4077h0.m7249m(i9, this);
                if (m7249m == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m7249m = obj;
            }
            m7903z = (EpisodesResult) m7249m;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        Throwable m1988a2 = C0914m.m1988a(m7903z);
        if (m1988a2 != null) {
            AbstractC10303E.m16440D("Uncounted season catalogue failed id=", i9, C3057n0.f11008a, m1988a2);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        EpisodesResult episodesResult = (EpisodesResult) m7903z;
        int i10 = 0;
        if (episodesResult != null) {
            boolean isAdult = this.f14860u.isAdult();
            Set set = AbstractC4092M0.f15004a;
            List<ProviderData> providers2 = episodesResult.getProviders();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : providers2) {
                ProviderData providerData = (ProviderData) obj2;
                if (!providerData.getSub().isEmpty() || !providerData.getDub().isEmpty()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj3 = arrayList.get(i11);
                i11++;
                C12263z1 c12263z1 = C12263z1.f51811a;
                if (C12263z1.m19476d(((ProviderData) obj3).getName())) {
                    arrayList2.add(obj3);
                }
            }
            if (!isAdult || arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                arrayList = arrayList2;
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj4 = arrayList.get(i12);
                i12++;
                ProviderData providerData2 = (ProviderData) obj4;
                AbstractC1154w.m2361v0(arrayList3, AbstractC1147p.m2317c1(providerData2.getSub(), providerData2.getDub()));
            }
            ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
            int size3 = arrayList3.size();
            int i13 = 0;
            while (i13 < size3) {
                Object obj5 = arrayList3.get(i13);
                i13++;
                arrayList4.add(Double.valueOf(((EpisodeItem) obj5).getNumber()));
            }
            ArrayList arrayList5 = new ArrayList();
            int size4 = arrayList4.size();
            int i14 = 0;
            while (i14 < size4) {
                Object obj6 = arrayList4.get(i14);
                i14++;
                if (((Number) obj6).doubleValue() > 0.0d) {
                    arrayList5.add(obj6);
                }
            }
            List m2323i1 = AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(arrayList5));
            r8 = new ArrayList(AbstractC1149r.m2354q0(m2323i1, 10));
            Iterator it = m2323i1.iterator();
            while (it.hasNext()) {
                double doubleValue = ((Number) it.next()).doubleValue();
                r8.add(new EpisodeItem(AbstractC4092M0.m7264c(doubleValue, i9), doubleValue, (String) null, (String) null, false, (String) null, (String) null, (Integer) null, (Double) null, false, (Long) null, 2016, (AbstractC5439f) null));
            }
        } else {
            r8 = 0;
        }
        if (r8 == 0) {
            r8 = C1157z.f3959m;
        }
        Object value = c4077h0.f14939e.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        C0900B c0900b = C0900B.f3255a;
        if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null && c4148g.f15387h == i9) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            int size5 = r8.size();
            if (episodesResult != null && (providers = episodesResult.getProviders()) != null) {
                List<ProviderData> list = providers;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (ProviderData providerData3 : list) {
                        if (!providerData3.getSub().isEmpty() || !providerData3.getDub().isEmpty()) {
                            i10++;
                            if (i10 < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                        }
                    }
                }
            }
            AbstractC10303E.m16441E(AbstractC0203L.m517r(i9, size5, "Uncounted season listed from providers id=", " rows=", " providers="), i10, c3057n0);
            List list2 = c4148g.f15381b;
            List list3 = r8;
            if (!list2.isEmpty()) {
                list3 = list2;
            }
            C3531v c3531v2 = new C3531v(C4148g.m7332a(c4148g, null, list3, null, null, 0, false, null, null, 1789));
            C9528m0 c9528m0 = c4077h0.f14939e;
            c9528m0.getClass();
            c9528m0.m15773k(null, c3531v2);
        }
        return c0900b;
    }
}
