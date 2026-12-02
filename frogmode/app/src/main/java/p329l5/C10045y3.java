package p329l5;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.ProviderData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4077H0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: l5.y3 */
/* loaded from: classes3.dex */
public final class C10045y3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f43106q;

    /* renamed from: r */
    public InterfaceC5122Z f43107r;

    /* renamed from: s */
    public int f43108s;

    /* renamed from: t */
    public final /* synthetic */ boolean f43109t;

    /* renamed from: u */
    public final /* synthetic */ boolean f43110u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f43111v;

    /* renamed from: w */
    public final /* synthetic */ C4077H0 f43112w;

    /* renamed from: x */
    public final /* synthetic */ int f43113x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10045y3(boolean z8, boolean z9, InterfaceC5122Z interfaceC5122Z, C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43109t = z8;
        this.f43110u = z9;
        this.f43111v = interfaceC5122Z;
        this.f43112w = c4077h0;
        this.f43113x = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10045y3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10045y3(this.f43109t, this.f43110u, this.f43111v, this.f43112w, this.f43113x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C9703M6 c9703m6;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43108s;
        C0900B c0900b = C0900B.f3255a;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                if (!this.f43109t && !this.f43110u) {
                    InterfaceC5122Z interfaceC5122Z3 = this.f43111v;
                    interfaceC5122Z3.setValue(null);
                    try {
                        C10036x3 c10036x3 = new C10036x3(this.f43112w, this.f43113x, null);
                        this.f43106q = interfaceC5122Z3;
                        this.f43107r = interfaceC5122Z3;
                        this.f43108s = 1;
                        Object m13218J = AbstractC7635F.m13218J(20000L, c10036x3, this);
                        if (m13218J == enumC2975a) {
                            return enumC2975a;
                        }
                        interfaceC5122Z2 = interfaceC5122Z3;
                        obj = m13218J;
                    } catch (Exception unused) {
                        interfaceC5122Z = interfaceC5122Z3;
                        c9703m6 = new C9703M6(null, null, false, 7);
                        interfaceC5122Z2 = interfaceC5122Z;
                        interfaceC5122Z2.setValue(c9703m6);
                        return c0900b;
                    }
                }
                return c0900b;
            }
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5122Z2 = this.f43107r;
            interfaceC5122Z = this.f43106q;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Exception unused2) {
                c9703m6 = new C9703M6(null, null, false, 7);
                interfaceC5122Z2 = interfaceC5122Z;
                interfaceC5122Z2.setValue(c9703m6);
                return c0900b;
            }
            EpisodesResult episodesResult = (EpisodesResult) obj;
            if (episodesResult == null) {
                c9703m6 = new C9703M6(null, null, false, 7);
            } else {
                List<ProviderData> providers = episodesResult.getProviders();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = providers.iterator();
                while (it.hasNext()) {
                    AbstractC1154w.m2361v0(arrayList, ((ProviderData) it.next()).getSub());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    linkedHashSet.add(new Double(((EpisodeItem) obj2).getNumber()));
                }
                List<ProviderData> providers2 = episodesResult.getProviders();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it2 = providers2.iterator();
                while (it2.hasNext()) {
                    AbstractC1154w.m2361v0(arrayList2, ((ProviderData) it2.next()).getDub());
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList2.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj3 = arrayList2.get(i10);
                    i10++;
                    linkedHashSet2.add(new Double(((EpisodeItem) obj3).getNumber()));
                }
                c9703m6 = new C9703M6(linkedHashSet, linkedHashSet2, episodesResult.getCutOff().isEmpty(), 8);
            }
            interfaceC5122Z2.setValue(c9703m6);
            return c0900b;
        } catch (CancellationException e3) {
            throw e3;
        }
    }
}
