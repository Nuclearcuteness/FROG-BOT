package p300i5;

import com.anilili.data.model.StreamItem;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;

/* renamed from: i5.P7 */
/* loaded from: classes3.dex */
public final class C7950P7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33205q;

    /* renamed from: r */
    public final /* synthetic */ int f33206r;

    /* renamed from: s */
    public final /* synthetic */ String f33207s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f33208t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f33209u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f33210v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7950P7(int i8, String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33206r = i8;
        this.f33207s = str;
        this.f33208t = interfaceC5122Z;
        this.f33209u = interfaceC5122Z2;
        this.f33210v = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7950P7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f33209u;
        InterfaceC5122Z interfaceC5122Z2 = this.f33210v;
        return new C7950P7(this.f33206r, this.f33207s, this.f33208t, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String url;
        String url2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33205q;
        InterfaceC5122Z interfaceC5122Z = this.f33208t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            float f8 = AbstractC7985T7.f33415a;
            InterfaceC3532w interfaceC3532w = (InterfaceC3532w) interfaceC5122Z.getValue();
            if (!(interfaceC3532w instanceof C3530u)) {
                if (interfaceC3532w instanceof C3529t) {
                    AbstractC10980c.m17938t("WatchScreen error visible code=", ((C3529t) interfaceC3532w).f12818a.m5552a(), C3057n0.f11008a);
                } else {
                    if (!(interfaceC3532w instanceof C3531v)) {
                        throw new C0907f();
                    }
                    C3531v c3531v = (C3531v) interfaceC3532w;
                    StreamItem streamItem = ((C7851F6) c3531v.f12820a).f32271i;
                    if (AbstractC7056w.m12384B0(streamItem != null ? streamItem.getQuality() : null, "Downloaded", true) || ((streamItem != null && (url2 = streamItem.getUrl()) != null && AbstractC7056w.m12391I0(url2, "file:", true)) || (streamItem != null && (url = streamItem.getUrl()) != null && AbstractC7056w.m12391I0(url, "content:", true)))) {
                        this.f33210v.setValue(Boolean.TRUE);
                    }
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    Object obj2 = c3531v.f12820a;
                    C7851F6 c7851f6 = (C7851F6) obj2;
                    String str = c7851f6.f32265c;
                    String displayNumber = c7851f6.m13462g().getDisplayNumber();
                    String str2 = streamItem != null ? streamItem.isEmbed() ? "embed" : streamItem.isHls() ? "hls" : "direct" : "none";
                    boolean z8 = ((C7851F6) obj2).f32285w;
                    StringBuilder m519t = AbstractC0203L.m519t("WatchScreen success visible provider=", str, " episode=", displayNumber, " stream=");
                    m519t.append(str2);
                    m519t.append(" resolving=");
                    m519t.append(z8);
                    c3057n0.m5415e(m519t.toString());
                }
                return C0900B.f3255a;
            }
            this.f33205q = 1;
            if (AbstractC7635F.m13231l(10000L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        float f9 = AbstractC7985T7.f33415a;
        if ((((InterfaceC3532w) interfaceC5122Z.getValue()) instanceof C3530u) && !((Boolean) this.f33209u.getValue()).booleanValue()) {
            C3057n0 c3057n02 = C3057n0.f11008a;
            StringBuilder sb = new StringBuilder("WatchScreen still loading after 10000ms id=");
            sb.append(this.f33206r);
            sb.append(" provider=");
            AbstractC10303E.m16442F(sb, this.f33207s, c3057n02);
        }
        return C0900B.f3255a;
    }
}
