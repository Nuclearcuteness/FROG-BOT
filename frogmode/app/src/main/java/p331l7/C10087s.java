package p331l7;

import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;
import p322k7.InterfaceC9517h;

/* renamed from: l7.s */
/* loaded from: classes.dex */
public final class C10087s extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43235q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC9517h[] f43236r;

    /* renamed from: s */
    public final /* synthetic */ int f43237s;

    /* renamed from: t */
    public final /* synthetic */ AtomicInteger f43238t;

    /* renamed from: u */
    public final /* synthetic */ C8947e f43239u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10087s(InterfaceC9517h[] interfaceC9517hArr, int i8, AtomicInteger atomicInteger, C8947e c8947e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43236r = interfaceC9517hArr;
        this.f43237s = i8;
        this.f43238t = atomicInteger;
        this.f43239u = c8947e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10087s) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10087s(this.f43236r, this.f43237s, this.f43238t, this.f43239u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43235q;
        AtomicInteger atomicInteger = this.f43238t;
        C8947e c8947e = this.f43239u;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC9517h[] interfaceC9517hArr = this.f43236r;
                int i9 = this.f43237s;
                InterfaceC9517h interfaceC9517h = interfaceC9517hArr[i9];
                C10086r c10086r = new C10086r(c8947e, i9);
                this.f43235q = 1;
                if (interfaceC9517h.mo5838b(c10086r, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                c8947e.mo14934j(null);
            }
            return C0900B.f3255a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                c8947e.mo14934j(null);
            }
        }
    }
}
