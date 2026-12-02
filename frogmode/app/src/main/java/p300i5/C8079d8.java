package p300i5;

import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import java.util.List;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: i5.d8 */
/* loaded from: classes3.dex */
public final class C8079d8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34150q;

    /* renamed from: r */
    public final /* synthetic */ C7893J8 f34151r;

    /* renamed from: s */
    public final /* synthetic */ double f34152s;

    /* renamed from: t */
    public final /* synthetic */ String f34153t;

    /* renamed from: u */
    public final /* synthetic */ SourceVariant f34154u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8079d8(C7893J8 c7893j8, double d8, String str, SourceVariant sourceVariant, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34151r = c7893j8;
        this.f34152s = d8;
        this.f34153t = str;
        this.f34154u = sourceVariant;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8079d8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8079d8(this.f34151r, this.f34152s, this.f34153t, this.f34154u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m19436k;
        C7851F6 c7851f6;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34150q;
        double d8 = this.f34152s;
        C7893J8 c7893j8 = this.f34151r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f34150q = 1;
            m19436k = c7893j8.f32585b.m19436k(c7893j8.f32595g, (int) d8, this);
            if (m19436k == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m19436k = obj;
        }
        List list = (List) m19436k;
        boolean isEmpty = list.isEmpty();
        C0900B c0900b = C0900B.f3255a;
        if (!isEmpty) {
            Object value = c7893j8.f32587c.getValue();
            C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
            if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null && c7851f6.m13462g().getNumber() == d8) {
                String str = c7851f6.f32265c;
                String str2 = this.f34153t;
                if (AbstractC5444k.m9023c(str, str2)) {
                    if (c7851f6.f32267e == this.f34154u) {
                        SourcesResult sourcesResult = c7851f6.f32270h;
                        if (sourcesResult.getSubtitles().isEmpty()) {
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            String m13486N = C7893J8.m13486N(d8);
                            int size = list.size();
                            StringBuilder m519t = AbstractC0203L.m519t("Watch borrowed subtitles provider=", str2, " episode=", m13486N, " tracks=");
                            m519t.append(size);
                            c3057n0.m5415e(m519t.toString());
                            C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, SourcesResult.copy$default(sourcesResult, null, list, null, null, 0L, 29, null), null, null, null, 0L, null, 0, null, false, false, false, null, null, 268435327));
                            C9528m0 c9528m0 = c7893j8.f32587c;
                            c9528m0.getClass();
                            c9528m0.m15773k(null, c3531v2);
                        }
                    }
                }
            }
        }
        return c0900b;
    }
}
