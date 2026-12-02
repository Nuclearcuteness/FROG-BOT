package p300i5;

import com.anilili.data.model.EpisodesResult;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5370l1;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;
import p442z0.AbstractC12295c;

/* renamed from: i5.F8 */
/* loaded from: classes3.dex */
public final class C7853F8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32292q;

    /* renamed from: r */
    public /* synthetic */ Object f32293r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f32294s;

    /* renamed from: t */
    public final /* synthetic */ int f32295t;

    /* renamed from: u */
    public final /* synthetic */ C9528m0 f32296u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7853F8(C7893J8 c7893j8, int i8, C9528m0 c9528m0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32294s = c7893j8;
        this.f32295t = i8;
        this.f32296u = c9528m0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7853F8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7853F8 c7853f8 = new C7853F8(this.f32294s, this.f32295t, this.f32296u, interfaceC2717d);
        c7853f8.f32293r = obj;
        return c7853f8;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7853F8 c7853f8;
        Throwable th;
        Object m7903z;
        Throwable m1988a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32292q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7893J8 c7893j8 = this.f32294s;
            int i9 = this.f32295t;
            C9528m0 c9528m0 = this.f32296u;
            try {
                C12221l1 c12221l1 = c7893j8.f32585b;
                Set m19518M = AbstractC12295c.m19518M(c7893j8.f32611o);
                C5370l1 c5370l1 = new C5370l1(17, c9528m0);
                this.f32292q = 1;
                c7853f8 = this;
                try {
                    obj = C12221l1.m19400q(c12221l1, i9, m19518M, c5370l1, c7853f8, 4);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    if (!(m7903z instanceof C0913l)) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                c7853f8 = this;
                th = th;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                if (!(m7903z instanceof C0913l)) {
                }
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                AbstractC4759u.m7881Y(obj);
                c7853f8 = this;
            } catch (Throwable th4) {
                th = th4;
                c7853f8 = this;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                if (!(m7903z instanceof C0913l)) {
                }
            }
        }
        m7903z = (EpisodesResult) obj;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            C3057n0.f11008a.m5419t("Watch fast anivexa episodes failed id=" + c7853f8.f32295t, m1988a);
        }
        return !(m7903z instanceof C0913l) ? new EpisodesResult(C1157z.f3959m, null, 2, null) : m7903z;
    }
}
