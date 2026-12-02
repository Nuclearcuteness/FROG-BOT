package p443z1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p210Y3.C5755l;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;
import p322k7.C9531o;
import p322k7.C9532o0;
import p322k7.C9534q;
import p322k7.C9536s;
import p322k7.InterfaceC9519i;

/* renamed from: z1.t */
/* loaded from: classes.dex */
public final class C12352t extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C12331e f52152q;

    /* renamed from: r */
    public int f52153r;

    /* renamed from: s */
    public /* synthetic */ Object f52154s;

    /* renamed from: t */
    public final /* synthetic */ C12309L f52155t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12352t(C12309L c12309l, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52155t = c12309l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12352t) mo4m((InterfaceC2717d) obj2, (InterfaceC9519i) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12352t c12352t = new C12352t(this.f52155t, interfaceC2717d);
        c12352t.f52154s = obj;
        return c12352t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r4.mo2j(r12, r11) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        if ((r1 instanceof p443z1.C12319W) != false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC9519i interfaceC9519i;
        AbstractC12334f0 abstractC12334f0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52153r;
        C0900B c0900b = C0900B.f3255a;
        C12309L c12309l = this.f52155t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC9519i interfaceC9519i2 = (InterfaceC9519i) this.f52154s;
            this.f52154s = interfaceC9519i2;
            this.f52153r = 1;
            Object m13216H = AbstractC7635F.m13216H(c12309l.f52020o.mo3532l(), new C12302E(c12309l, null), this);
            if (m13216H != enumC2975a) {
                interfaceC9519i = interfaceC9519i2;
                obj = m13216H;
            }
        }
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
            abstractC12334f0 = this.f52152q;
            interfaceC9519i = (InterfaceC9519i) this.f52154s;
            AbstractC4759u.m7881Y(obj);
            C9531o c9531o = new C9531o(new C5755l(3, new C9536s(new C9534q(new C9534q(new C12347o(c12309l, null), 0, (C9528m0) c12309l.f52025t.f52079a), 2, new C12348p(2, null)), new C12349q(abstractC12334f0, null), 1)), new C12350r(c12309l, (InterfaceC2717d) null));
            this.f52154s = null;
            this.f52152q = null;
            this.f52153r = 3;
            if (!(interfaceC9519i instanceof C9532o0)) {
                throw ((C9532o0) interfaceC9519i).f40153m;
            }
            Object mo5838b = c9531o.mo5838b(interfaceC9519i, this);
            if (mo5838b != enumC2975a) {
                mo5838b = c0900b;
            }
            return mo5838b == enumC2975a ? enumC2975a : c0900b;
        }
        InterfaceC9519i interfaceC9519i3 = (InterfaceC9519i) this.f52154s;
        AbstractC4759u.m7881Y(obj);
        interfaceC9519i = interfaceC9519i3;
        abstractC12334f0 = (AbstractC12334f0) obj;
        if (abstractC12334f0 instanceof C12331e) {
            Object obj2 = ((C12331e) abstractC12334f0).f52090b;
            this.f52154s = interfaceC9519i;
            this.f52152q = (C12331e) abstractC12334f0;
            this.f52153r = 2;
        } else {
            if (abstractC12334f0 instanceof C12336g0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            if (abstractC12334f0 instanceof C12321Y) {
                throw ((C12321Y) abstractC12334f0).f52070b;
            }
        }
        C9531o c9531o2 = new C9531o(new C5755l(3, new C9536s(new C9534q(new C9534q(new C12347o(c12309l, null), 0, (C9528m0) c12309l.f52025t.f52079a), 2, new C12348p(2, null)), new C12349q(abstractC12334f0, null), 1)), new C12350r(c12309l, (InterfaceC2717d) null));
        this.f52154s = null;
        this.f52152q = null;
        this.f52153r = 3;
        if (!(interfaceC9519i instanceof C9532o0)) {
        }
    }
}
