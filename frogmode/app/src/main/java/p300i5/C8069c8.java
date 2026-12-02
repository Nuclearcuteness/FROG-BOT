package p300i5;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import java.util.Iterator;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p437y4.C12221l1;

/* renamed from: i5.c8 */
/* loaded from: classes3.dex */
public final class C8069c8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34012q;

    /* renamed from: r */
    public /* synthetic */ Object f34013r;

    /* renamed from: s */
    public final /* synthetic */ int f34014s;

    /* renamed from: t */
    public final /* synthetic */ C7893J8 f34015t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8069c8(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f34014s = i8;
        this.f34015t = c7893j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8069c8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8069c8 c8069c8 = new C8069c8(this.f34014s, interfaceC2717d, this.f34015t);
        c8069c8.f34013r = obj;
        return c8069c8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        C7851F6 c7851f6;
        Object m19434j;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34012q;
        C7893J8 c7893j8 = this.f34015t;
        int i9 = this.f34014s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                AbstractC10303E.m16439C("Watch supplemental catalog started id=", i9, C3057n0.f11008a);
                C12221l1 c12221l1 = c7893j8.f32585b;
                this.f34012q = 1;
                Set set = C12221l1.f51585q;
                m19434j = c12221l1.m19434j(i9, this);
                if (m19434j == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m19434j = obj;
            }
            m7903z = (EpisodesResult) m19434j;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC10303E.m16440D("Watch anivexa merge failed id=", i9, C3057n0.f11008a, m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        EpisodesResult episodesResult = (EpisodesResult) m7903z;
        if (episodesResult != null && !episodesResult.isEmpty()) {
            C12221l1 c12221l12 = c7893j8.f32585b;
            EpisodesResult episodesResult2 = c7893j8.f32610n0;
            c12221l12.getClass();
            EpisodesResult m19385E = C12221l1.m19385E(episodesResult2, episodesResult);
            c7893j8.f32610n0 = m19385E;
            c7893j8.f32613p = AbstractC7913L8.m13542n(c7893j8.f32613p, c7893j8.m13518T(m19385E, Double.valueOf(c7893j8.f32561D)));
            C3057n0.f11008a.m5415e("Watch anivexa merge applied id=" + i9 + " providers=" + AbstractC1147p.m2306R0(c7893j8.f32610n0.getProviderNames(), null, null, null, 0, null, null, 63));
        }
        c7893j8.f32606l0 = true;
        C9528m0 c9528m0 = c7893j8.f32587c;
        Object value = c9528m0.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        C0900B c0900b = C0900B.f3255a;
        if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null) {
            double number = c7851f6.m13462g().getNumber();
            Iterator it = c7893j8.f32613p.iterator();
            int i10 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i10 = -1;
                    break;
                }
                if (((EpisodeItem) it.next()).getNumber() == number) {
                    break;
                }
                i10++;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, c7893j8.f32613p, i10, c7893j8.m13524a0(number), null, null, null, null, 0L, null, 0, null, false, false, false, AbstractC1125G.m2233l0(c7893j8.f32578U), null, 226492380));
            c9528m0.getClass();
            c9528m0.m15773k(null, c3531v2);
            c7893j8.m13515Q(number, false);
        }
        return c0900b;
    }
}
