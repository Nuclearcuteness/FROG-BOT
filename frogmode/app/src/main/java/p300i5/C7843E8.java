package p300i5;

import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.ProviderData;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p322k7.InterfaceC9495S;

/* renamed from: i5.E8 */
/* loaded from: classes3.dex */
public final class C7843E8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C7636F0 f32205q;

    /* renamed from: r */
    public int f32206r;

    /* renamed from: s */
    public /* synthetic */ Object f32207s;

    /* renamed from: t */
    public final /* synthetic */ C7893J8 f32208t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC7641I f32209u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC9495S f32210v;

    /* renamed from: w */
    public final /* synthetic */ int f32211w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7843E8(C7893J8 c7893j8, InterfaceC7641I interfaceC7641I, InterfaceC9495S interfaceC9495S, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32208t = c7893j8;
        this.f32209u = interfaceC7641I;
        this.f32210v = interfaceC9495S;
        this.f32211w = i8;
    }

    /* renamed from: s */
    public static final void m13455s(Set set, C7893J8 c7893j8, int i8, EpisodesResult episodesResult, String str) {
        List<ProviderData> providers = episodesResult.getProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : providers) {
            if (!set.contains(((ProviderData) obj).getName())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Set set2 = set;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            arrayList2.add(((ProviderData) obj2).getName());
        }
        AbstractC1154w.m2361v0(set2, arrayList2);
        c7893j8.m13510J(i8, new EpisodesResult(arrayList, null, 2, null), str, false);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7843E8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7843E8 c7843e8 = new C7843E8(this.f32208t, this.f32209u, this.f32210v, this.f32211w, interfaceC2717d);
        c7843e8.f32207s = obj;
        return c7843e8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C7636F0 c7636f0;
        Set set;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32206r;
        C7893J8 c7893j8 = this.f32208t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f32207s;
            Set m2336v1 = AbstractC1147p.m2336v1(c7893j8.f32610n0.getProviderNames());
            C7636F0 m13243x = AbstractC7635F.m13243x(interfaceC7631D, null, null, new C7833D8(this.f32210v, m2336v1, this.f32208t, this.f32211w, null), 3);
            this.f32207s = m2336v1;
            this.f32205q = m13243x;
            this.f32206r = 1;
            Object mo13253A = this.f32209u.mo13253A(this);
            if (mo13253A == enumC2975a) {
                return enumC2975a;
            }
            c7636f0 = m13243x;
            obj = mo13253A;
            set = m2336v1;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7636f0 = this.f32205q;
            set = (Set) this.f32207s;
            AbstractC4759u.m7881Y(obj);
        }
        c7636f0.mo13203c(null);
        m13455s(set, c7893j8, this.f32211w, (EpisodesResult) obj, "fast-native");
        return C0900B.f3255a;
    }
}
