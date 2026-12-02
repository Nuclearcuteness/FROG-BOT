package p300i5;

import com.anilili.data.model.EpisodesResult;
import java.util.Set;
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
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;
import p442z0.AbstractC12295c;

/* renamed from: i5.Y7 */
/* loaded from: classes3.dex */
public final class C8030Y7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33755q;

    /* renamed from: r */
    public /* synthetic */ Object f33756r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f33757s;

    /* renamed from: t */
    public final /* synthetic */ int f33758t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8030Y7(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f33757s = c7893j8;
        this.f33758t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8030Y7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8030Y7 c8030y7 = new C8030Y7(this.f33758t, interfaceC2717d, this.f33757s);
        c8030y7.f33756r = obj;
        return c8030y7;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C8030Y7 c8030y7;
        C12221l1 c12221l1;
        Set m19518M;
        Throwable th;
        Object m7903z;
        Throwable m1988a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33755q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7893J8 c7893j8 = this.f33757s;
            int i9 = this.f33758t;
            try {
                c12221l1 = c7893j8.f32585b;
                m19518M = AbstractC12295c.m19518M(c7893j8.f32611o);
                this.f33755q = 1;
                c8030y7 = this;
            } catch (Throwable th2) {
                th = th2;
                c8030y7 = this;
                th = th;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                if (!(m7903z instanceof C0913l)) {
                }
            }
            try {
                obj = C12221l1.m19400q(c12221l1, i9, m19518M, null, c8030y7, 8);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } catch (Throwable th3) {
                th = th3;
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
                c8030y7 = this;
            } catch (Throwable th4) {
                th = th4;
                c8030y7 = this;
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
            C3057n0.f11008a.m5419t("Watch catalog refresh anivexa failed id=" + c8030y7.f33758t, m1988a);
        }
        return !(m7903z instanceof C0913l) ? new EpisodesResult(C1157z.f3959m, null, 2, null) : m7903z;
    }
}
