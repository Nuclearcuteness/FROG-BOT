package p300i5;

import com.anilili.data.model.StreamItem;
import com.anilili.playback.PlaybackService;
import java.util.List;
import p008B.AbstractC0203L;
import p019C1.C0431a;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.b5 */
/* loaded from: classes3.dex */
public final class C8056b5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f33909A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f33910B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f33911C;

    /* renamed from: q */
    public C11122w f33912q;

    /* renamed from: r */
    public int f33913r;

    /* renamed from: s */
    public final /* synthetic */ boolean f33914s;

    /* renamed from: t */
    public final /* synthetic */ boolean f33915t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f33916u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f33917v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f33918w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f33919x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f33920y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f33921z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8056b5(boolean z8, boolean z9, C5136g0 c5136g0, C5130d0 c5130d0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33914s = z8;
        this.f33915t = z9;
        this.f33916u = c5136g0;
        this.f33917v = c5130d0;
        this.f33918w = c5136g02;
        this.f33919x = c5136g03;
        this.f33920y = c5136g04;
        this.f33921z = c5136g05;
        this.f33909A = interfaceC5122Z;
        this.f33910B = interfaceC5122Z2;
        this.f33911C = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8056b5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f33910B;
        InterfaceC5122Z interfaceC5122Z2 = this.f33911C;
        return new C8056b5(this.f33914s, this.f33915t, this.f33916u, this.f33917v, this.f33918w, this.f33919x, this.f33920y, this.f33921z, this.f33909A, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11122w c11122w;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33913r;
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = this.f33914s;
        C5136g0 c5136g0 = this.f33919x;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC8276x5.f35673a;
            C11122w c11122w2 = (C11122w) this.f33916u.getValue();
            if (c11122w2 != null && this.f33917v.m8389f() == 2 && ((Boolean) this.f33918w.getValue()).booleanValue() && z8 && !((Boolean) c5136g0.getValue()).booleanValue()) {
                this.f33912q = c11122w2;
                this.f33913r = 1;
                if (AbstractC7635F.m13231l(20000L, this) == enumC2975a) {
                    return enumC2975a;
                }
                c11122w = c11122w2;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c11122w = this.f33912q;
        AbstractC4759u.m7881Y(obj);
        int mo5700b = c11122w.mo5700b();
        boolean mo5653D = c11122w.mo5653D();
        List list2 = AbstractC8276x5.f35673a;
        boolean booleanValue = ((Boolean) c5136g0.getValue()).booleanValue();
        if (z8 && mo5700b == 2 && mo5653D && !booleanValue) {
            C4662M mo5676O0 = c11122w.mo5676O0();
            String str = mo5676O0 != null ? mo5676O0.f18120a : null;
            C5136g0 c5136g02 = this.f33920y;
            if (AbstractC5444k.m9023c(str, ((StreamItem) c5136g02.getValue()).getUrl())) {
                long mo5670L0 = c11122w.mo5670L0();
                if (mo5670L0 < 0) {
                    mo5670L0 = 0;
                }
                C5136g0 c5136g03 = this.f33921z;
                boolean booleanValue2 = ((Boolean) c5136g03.getValue()).booleanValue();
                boolean z9 = this.f33915t;
                if (booleanValue2 || z9) {
                    c5136g0.setValue(Boolean.TRUE);
                    C0431a c0431a = PlaybackService.f26556M;
                    AbstractC4759u.m7865G();
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    StringBuilder m519t = AbstractC0203L.m519t("PlayerSurface stalled; requesting ", z9 ? "fresh live feed" : "source failover after retry", " afterMs=20000 host=", AbstractC8276x5.m13824c0((StreamItem) c5136g02.getValue()), " positionMs=");
                    m519t.append(mo5670L0);
                    c3057n0.m5415e(m519t.toString());
                    InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f33909A.getValue();
                    if (interfaceC5044e != null) {
                        interfaceC5044e.mo3i(((StreamItem) c5136g02.getValue()).getUrl(), new Long(mo5670L0));
                        return c0900b;
                    }
                    ((InterfaceC5045f) this.f33910B.getValue()).mo360e(AbstractC3656a.m6791P(EnumC3170a.f11380L, new Object[0], z9 ? "Live feed still buffering; refresh its signed media URL." : "Still buffering 20 seconds after the stream was re-prepared in place.", null, AbstractC1125G.m2226e0(new C0911j("provider", (String) this.f33911C.getValue()), new C0911j("streamHost", AbstractC8276x5.m13824c0((StreamItem) c5136g02.getValue())), new C0911j("positionMs", new Long(mo5670L0)), new C0911j("stalledMs", new Long(20000L))), 4), ((StreamItem) c5136g02.getValue()).getUrl(), new Long(mo5670L0));
                } else {
                    c5136g03.setValue(Boolean.TRUE);
                    C3057n0 c3057n02 = C3057n0.f11008a;
                    c3057n02.m5415e("PlayerSurface stalled; re-preparing the same stream afterMs=20000 host=" + AbstractC8276x5.m13824c0((StreamItem) c5136g02.getValue()) + " positionMs=" + mo5670L0);
                    C4662M mo5676O02 = c11122w.mo5676O0();
                    if (mo5676O02 != null) {
                        if (PlaybackService.f26556M.f1533a.compareAndSet(false, true)) {
                            c3057n02.m5415e("PlaybackService playback cache bypass enabled for stall recovery");
                        }
                        c11122w.stop();
                        c11122w.mo5675O(mo5676O02, mo5670L0);
                        c11122w.mo5702c();
                        c11122w.mo5728p(true);
                        return c0900b;
                    }
                }
            }
        }
        return c0900b;
    }
}
