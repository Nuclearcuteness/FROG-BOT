package p047F3;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.concurrent.Callable;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p322k7.InterfaceC9519i;

/* renamed from: F3.d */
/* loaded from: classes.dex */
public final class C1065d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3759q;

    /* renamed from: r */
    public /* synthetic */ Object f3760r;

    /* renamed from: s */
    public final /* synthetic */ boolean f3761s;

    /* renamed from: t */
    public final /* synthetic */ WorkDatabase_Impl f3762t;

    /* renamed from: u */
    public final /* synthetic */ String[] f3763u;

    /* renamed from: v */
    public final /* synthetic */ Callable f3764v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1065d(boolean z8, WorkDatabase_Impl workDatabase_Impl, String[] strArr, Callable callable, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3761s = z8;
        this.f3762t = workDatabase_Impl;
        this.f3763u = strArr;
        this.f3764v = callable;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1065d) mo4m((InterfaceC2717d) obj2, (InterfaceC9519i) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        String[] strArr = this.f3763u;
        Callable callable = this.f3764v;
        C1065d c1065d = new C1065d(this.f3761s, this.f3762t, strArr, callable, interfaceC2717d);
        c1065d.f3760r = obj;
        return c1065d;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3759q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC9519i interfaceC9519i = (InterfaceC9519i) this.f3760r;
            Callable callable = this.f3764v;
            C1064c c1064c = new C1064c(this.f3761s, this.f3762t, interfaceC9519i, this.f3763u, callable, null);
            this.f3759q = 1;
            if (AbstractC7635F.m13230k(c1064c, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
