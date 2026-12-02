package p443z1;

import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p172U1.C4723y;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p247c4.C6502k;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;
import p313j7.C8952j;
import p313j7.C8953k;

/* renamed from: z1.H */
/* loaded from: classes.dex */
public final class C12305H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f52000q;

    /* renamed from: r */
    public /* synthetic */ Object f52001r;

    /* renamed from: s */
    public final /* synthetic */ C12309L f52002s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC3103i f52003t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C12305H(C12309L c12309l, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52002s = c12309l;
        this.f52003t = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12305H) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12305H c12305h = new C12305H(this.f52002s, this.f52003t, interfaceC2717d);
        c12305h.f52001r = obj;
        return c12305h;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52000q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f52001r;
        C7703r m13220a = AbstractC7635F.m13220a();
        C12309L c12309l = this.f52002s;
        C12320X c12320x = new C12320X(this.f52003t, m13220a, c12309l.f52025t.m19565b(), interfaceC7631D.mo3532l());
        C6502k c6502k = c12309l.f52029x;
        Object mo14943s = ((C8947e) c6502k.f26239o).mo14943s(c12320x);
        if (mo14943s instanceof C8952j) {
            C8952j c8952j = AbstractC5147m.m8426E(mo14943s) ? (C8952j) mo14943s : null;
            Throwable th = c8952j != null ? c8952j.f37514a : null;
            if (th == null) {
                throw new C4723y("Channel was closed normally");
            }
            throw th;
        }
        if (mo14943s instanceof C8953k) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) ((C12325b) c6502k.f26240p).f52079a).getAndIncrement() == 0) {
            AbstractC7635F.m13243x((InterfaceC7631D) c6502k.f26237m, null, null, new C12324a0(c6502k, null), 3);
        }
        this.f52000q = 1;
        Object m13329C = m13220a.m13329C(this);
        return m13329C == enumC2975a ? enumC2975a : m13329C;
    }
}
