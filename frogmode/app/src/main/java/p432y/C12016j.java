package p432y;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p415w.EnumC11677k0;

/* renamed from: y.j */
/* loaded from: classes.dex */
public final class C12016j extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50725q;

    /* renamed from: r */
    public /* synthetic */ Object f50726r;

    /* renamed from: s */
    public final /* synthetic */ C12019k f50727s;

    /* renamed from: t */
    public final /* synthetic */ C12027m1 f50728t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC11998d f50729u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12016j(C12019k c12019k, C12027m1 c12027m1, InterfaceC11998d interfaceC11998d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50727s = c12019k;
        this.f50728t = c12027m1;
        this.f50729u = interfaceC11998d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12016j) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12016j c12016j = new C12016j(this.f50727s, this.f50728t, this.f50729u, interfaceC2717d);
        c12016j.f50726r = obj;
        return c12016j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50725q;
        C12019k c12019k = this.f50727s;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC7692l0 m13238s = AbstractC7635F.m13238s(((InterfaceC7631D) this.f50726r).mo3532l());
                    c12019k.f50742I = true;
                    C11959K0 c11959k0 = c12019k.f50734A;
                    EnumC11677k0 enumC11677k0 = EnumC11677k0.f49443m;
                    C12013i c12013i = new C12013i(this.f50728t, c12019k, this.f50729u, m13238s, null);
                    this.f50725q = 1;
                    if (c11959k0.m19194e(enumC11677k0, c12013i, this) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c12019k.f50737D.m687e();
                c12019k.f50742I = false;
                c12019k.f50737D.m685b(null);
                c12019k.f50740G = false;
                return C0900B.f3255a;
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            c12019k.f50742I = false;
            c12019k.f50737D.m685b(null);
            c12019k.f50740G = false;
            throw th;
        }
    }
}
