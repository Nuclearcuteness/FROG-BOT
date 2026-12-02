package p248c5;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4161k0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p244c1.C6462q;
import p293h7.InterfaceC7631D;
import p350o0.C10333c;

/* renamed from: c5.v */
/* loaded from: classes3.dex */
public final class C6557v extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26500q;

    /* renamed from: r */
    public final /* synthetic */ C6535S f26501r;

    /* renamed from: s */
    public final /* synthetic */ long f26502s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f26503t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f26504u;

    /* renamed from: v */
    public final /* synthetic */ Media f26505v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6557v(C6535S c6535s, long j8, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, Media media, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26501r = c6535s;
        this.f26502s = j8;
        this.f26503t = interfaceC5040a;
        this.f26504u = interfaceC5042c;
        this.f26505v = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6557v) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6557v(this.f26501r, this.f26502s, this.f26503t, this.f26504u, this.f26505v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m11481e;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f26500q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C4161k0 c4161k0 = new C4161k0(this.f26504u, this.f26505v, 7);
        this.f26500q = 1;
        C6535S c6535s = this.f26501r;
        float m16533f = C10333c.m16533f(((C10333c) c6535s.f26396a.m18567d()).f44133a);
        long j8 = this.f26502s;
        boolean z8 = Math.abs(C6462q.m11160d(j8)) > 1000.0f && Math.signum(C6462q.m11160d(j8)) == Math.signum(m16533f) && Math.abs(m16533f) > c6535s.m11478b() * 0.08f;
        if (m16533f >= c6535s.m11478b() * 0.38f || (z8 && m16533f > 0.0f) ? (m11481e = c6535s.m11481e(1, j8, c4161k0, this)) != enumC2975a : m16533f <= (-c6535s.m11478b()) * 0.38f || (z8 && m16533f < 0.0f) ? (m11481e = c6535s.m11481e(-1, j8, this.f26503t, this)) != enumC2975a : (m11481e = c6535s.m11479c(this)) != enumC2975a) {
            m11481e = c0900b;
        }
        return m11481e == enumC2975a ? enumC2975a : c0900b;
    }
}
