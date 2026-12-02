package p300i5;

import com.anilili.data.model.EpisodesResult;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p437y4.C12221l1;

/* renamed from: i5.a8 */
/* loaded from: classes3.dex */
public final class C8049a8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f33882q;

    /* renamed from: r */
    public int f33883r;

    /* renamed from: s */
    public /* synthetic */ Object f33884s;

    /* renamed from: t */
    public final /* synthetic */ C7893J8 f33885t;

    /* renamed from: u */
    public final /* synthetic */ int f33886u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8049a8(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f33885t = c7893j8;
        this.f33886u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8049a8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8049a8 c8049a8 = new C8049a8(this.f33886u, interfaceC2717d, this.f33885t);
        c8049a8.f33884s = obj;
        return c8049a8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC7641I interfaceC7641I;
        C12221l1 c12221l1;
        EpisodesResult episodesResult;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33883r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f33884s;
            C7893J8 c7893j8 = this.f33885t;
            int i9 = this.f33886u;
            C7643J m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C8039Z7(i9, null, c7893j8), 3);
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C8030Y7(i9, null, c7893j8), 3);
            C12221l1 c12221l12 = c7893j8.f32585b;
            this.f33884s = m13224e2;
            this.f33882q = c12221l12;
            this.f33883r = 1;
            Object m13329C = m13224e.m13329C(this);
            if (m13329C != enumC2975a) {
                interfaceC7641I = m13224e2;
                obj = m13329C;
                c12221l1 = c12221l12;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            episodesResult = (EpisodesResult) this.f33882q;
            c12221l1 = (C12221l1) this.f33884s;
            AbstractC4759u.m7881Y(obj);
            c12221l1.getClass();
            return C12221l1.m19385E(episodesResult, (EpisodesResult) obj);
        }
        c12221l1 = (C12221l1) this.f33882q;
        interfaceC7641I = (InterfaceC7641I) this.f33884s;
        AbstractC4759u.m7881Y(obj);
        EpisodesResult episodesResult2 = (EpisodesResult) obj;
        this.f33884s = c12221l1;
        this.f33882q = episodesResult2;
        this.f33883r = 2;
        Object mo13253A = interfaceC7641I.mo13253A(this);
        if (mo13253A != enumC2975a) {
            episodesResult = episodesResult2;
            obj = mo13253A;
            c12221l1.getClass();
            return C12221l1.m19385E(episodesResult, (EpisodesResult) obj);
        }
        return enumC2975a;
    }
}
