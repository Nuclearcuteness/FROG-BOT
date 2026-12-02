package p091K4;

import java.util.Set;
import p005A4.C0163k;
import p041E6.C0900B;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p259d7.AbstractC6904o;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p311j5.AbstractC8939a;

/* renamed from: K4.Q2 */
/* loaded from: classes3.dex */
public final class C2220Q2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8072q;

    /* renamed from: r */
    public /* synthetic */ Object f8073r;

    /* renamed from: s */
    public final /* synthetic */ C2382c4 f8074s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2220Q2(C2382c4 c2382c4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8074s = c2382c4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2220Q2) mo4m((InterfaceC2717d) obj2, (String) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2220Q2 c2220q2 = new C2220Q2(this.f8074s, interfaceC2717d);
        c2220q2.f8073r = obj;
        return c2220q2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8072q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            String str = (String) this.f8073r;
            Set set = C2382c4.f8607J;
            C2382c4 c2382c4 = this.f8074s;
            c2382c4.getClass();
            String concat = "https://anizone.to/anime?search=".concat(C2382c4.m4525A(str));
            this.f8072q = 1;
            obj = c2382c4.m4553F(this, concat, C1119A.f3913m);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        String str2 = (String) obj;
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        return AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC8939a.m14909c("href=[\"'](?:https://anizone\\.to)?/anime/([a-z0-9-]+)(?:[/?#][^\"']*)?[\"']"), str2), new C0163k(5, AbstractC8939a.m14909c("getTitle\\(this\\.anmTitles,\\s*'((?:\\\\'|[^'])*)'\\)"), str2)), new C2394d2(8)));
    }
}
