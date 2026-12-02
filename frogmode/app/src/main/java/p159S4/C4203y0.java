package p159S4;

import com.anilili.data.model.EpisodeMetadataKt;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: S4.y0 */
/* loaded from: classes3.dex */
public final class C4203y0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15760q;

    /* renamed from: r */
    public /* synthetic */ Object f15761r;

    /* renamed from: s */
    public final /* synthetic */ C4077H0 f15762s;

    /* renamed from: t */
    public final /* synthetic */ int f15763t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4203y0(C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15762s = c4077h0;
        this.f15763t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4203y0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4203y0 c4203y0 = new C4203y0(this.f15762s, this.f15763t, interfaceC2717d);
        c4203y0.f15761r = obj;
        return c4203y0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0095, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r10 + r14, r16) == r2) goto L37;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m19411L;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15760q;
        C0900B c0900b = C0900B.f3255a;
        C1119A c1119a = C1119A.f3913m;
        int i9 = this.f15763t;
        C4077H0 c4077h0 = this.f15762s;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12221l1 c12221l1 = c4077h0.f14936b;
            this.f15760q = 1;
            Set set = C12221l1.f51585q;
            m19411L = c12221l1.m19411L(i9, System.currentTimeMillis() / 1000, this);
            if (m19411L == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                C4077H0.m7241e(c4077h0, i9, c1119a);
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
            m19411L = obj;
        }
        m7903z = (Map) m19411L;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        if (m7903z instanceof C0913l) {
            m7903z = c1119a;
        }
        Map map = (Map) m7903z;
        if (map.isEmpty()) {
            return c0900b;
        }
        C4077H0.m7241e(c4077h0, i9, map);
        long j8 = 1000;
        long longValue = ((((Number) AbstractC1147p.m2311W0(map.values())).longValue() + EpisodeMetadataKt.EPISODE_WATCHABLE_AFTER_SEC) - (System.currentTimeMillis() / j8)) * j8;
        if (longValue < 0) {
            longValue = 0;
        }
        this.f15760q = 2;
    }
}
