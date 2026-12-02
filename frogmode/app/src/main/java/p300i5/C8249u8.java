package p300i5;

import com.anilili.data.model.EpisodesResult;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.u8 */
/* loaded from: classes3.dex */
public final class C8249u8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35460q;

    /* renamed from: r */
    public final /* synthetic */ int f35461r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f35462s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8249u8(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f35461r = i8;
        this.f35462s = c7893j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8249u8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8249u8(this.f35461r, interfaceC2717d, this.f35462s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35460q;
        C7893J8 c7893j8 = this.f35462s;
        int i9 = this.f35461r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C8239t8 c8239t8 = new C8239t8(i9, null, c7893j8);
                this.f35460q = 1;
                obj = AbstractC7635F.m13218J(8000L, c8239t8, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            EpisodesResult episodesResult = (EpisodesResult) obj;
            if (episodesResult == null) {
                C3057n0.f11008a.m5415e("Watch manual refresh timed out id=" + i9 + " afterMs=8000");
            } else if (episodesResult.isEmpty()) {
                C3057n0.f11008a.m5415e("Watch manual refresh returned no providers id=" + i9);
            } else {
                c7893j8.m13510J(i9, episodesResult, "manual-refresh", true);
            }
            return C0900B.f3255a;
        } finally {
            if (i9 == c7893j8.f32595g) {
                c7893j8.m13523Z(false);
            }
        }
    }
}
