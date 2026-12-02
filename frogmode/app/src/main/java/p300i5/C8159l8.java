package p300i5;

import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourcesResult;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: i5.l8 */
/* loaded from: classes3.dex */
public final class C8159l8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34775q;

    /* renamed from: r */
    public /* synthetic */ Object f34776r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f34777s;

    /* renamed from: t */
    public final /* synthetic */ C7870H5 f34778t;

    /* renamed from: u */
    public final /* synthetic */ C7851F6 f34779u;

    /* renamed from: v */
    public final /* synthetic */ int f34780v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8159l8(C7893J8 c7893j8, C7870H5 c7870h5, C7851F6 c7851f6, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34777s = c7893j8;
        this.f34778t = c7870h5;
        this.f34779u = c7851f6;
        this.f34780v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8159l8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8159l8 c8159l8 = new C8159l8(this.f34777s, this.f34778t, this.f34779u, this.f34780v, interfaceC2717d);
        c8159l8.f34776r = obj;
        return c8159l8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        C7851F6 c7851f6;
        char c6;
        Object m19421Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34775q;
        int i9 = this.f34780v;
        C7893J8 c7893j8 = this.f34777s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C7851F6 c7851f62 = this.f34779u;
                this.f34775q = 1;
                m19421Z = c7893j8.f32585b.m19421Z(c7893j8.f32595g, c7851f62.m13462g().getNumber(), i9, this);
                if (m19421Z == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m19421Z = obj;
            }
            m7903z = (SkipTimes) m19421Z;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C7870H5 c7870h5 = c7893j8.f32600i0;
        C7870H5 c7870h52 = this.f34778t;
        boolean m9023c = AbstractC5444k.m9023c(c7870h5, c7870h52);
        C0900B c0900b = C0900B.f3255a;
        if (m9023c) {
            C9528m0 c9528m0 = c7893j8.f32587c;
            Object value = c9528m0.getValue();
            C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
            if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null && c7851f6.m13462g().getNumber() == c7870h52.f32421a) {
                String str = c7851f6.f32265c;
                String str2 = c7870h52.f32422b;
                if (AbstractC5444k.m9023c(str, str2) && c7851f6.f32267e == c7870h52.f32423c) {
                    if (m7903z instanceof C0913l) {
                        c6 = 1;
                    } else {
                        SkipTimes skipTimes = (SkipTimes) m7903z;
                        if (skipTimes == null || !PipeModelsKt.hasUsableWindow(skipTimes)) {
                            c6 = 1;
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            StringBuilder m519t = AbstractC0203L.m519t("Watch skip lookup unavailable provider=", str2, " episode=", c7851f6.m13462g().getDisplayNumber(), " durationSec=");
                            m519t.append(i9);
                            c3057n0.m5415e(m519t.toString());
                            C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, EnumC7890J5.f32543r, null, 0L, null, 0, null, false, false, false, null, null, 268434943));
                            c9528m0.getClass();
                            c9528m0.m15773k(null, c3531v2);
                        } else {
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            String displayNumber = c7851f6.m13462g().getDisplayNumber();
                            String m13529a = AbstractC7913L8.m13529a(skipTimes);
                            c6 = 1;
                            StringBuilder m519t2 = AbstractC0203L.m519t("Watch skip lookup success provider=", str2, " episode=", displayNumber, " durationSec=");
                            m519t2.append(i9);
                            m519t2.append(" ");
                            m519t2.append(m13529a);
                            c3057n02.m5415e(m519t2.toString());
                            C3531v c3531v3 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, SourcesResult.copy$default(c7851f6.f32270h, null, null, skipTimes, null, 0L, 27, null), null, EnumC7890J5.f32542q, null, 0L, null, 0, null, false, false, false, null, null, 268434815));
                            c9528m0.getClass();
                            c9528m0.m15773k(null, c3531v3);
                        }
                    }
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        C0911j c0911j = new C0911j("provider", str2);
                        C0911j c0911j2 = new C0911j("episode", c7851f6.m13462g().getDisplayNumber());
                        C0911j c0911j3 = new C0911j("durationSec", new Integer(i9));
                        C0911j c0911j4 = new C0911j("stage", "lookup");
                        C0911j[] c0911jArr = new C0911j[4];
                        c0911jArr[0] = c0911j;
                        c0911jArr[c6] = c0911j2;
                        c0911jArr[2] = c0911j3;
                        c0911jArr[3] = c0911j4;
                        AbstractC3656a.m6791P(EnumC3170a.f11411d0, new Object[0], null, m1988a, AbstractC1125G.m2226e0(c0911jArr), 2);
                        C3531v c3531v4 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, EnumC7890J5.f32544s, null, 0L, null, 0, null, false, false, false, null, null, 268434943));
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c3531v4);
                    }
                }
            }
        }
        return c0900b;
    }
}
