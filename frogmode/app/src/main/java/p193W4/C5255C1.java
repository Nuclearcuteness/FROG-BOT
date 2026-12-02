package p193W4;

import androidx.work.WorkerParameters;
import com.frogmode.skeleton.OfflineMediaWorker;
import com.google.android.gms.internal.cast.AbstractC6773z;
import p041E6.C0900B;
import p041E6.C0911j;
import p047F3.ExecutorC1083v;
import p091K4.C2492k2;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3489c;
import p166T3.C4486B;
import p166T3.C4508i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.InterfaceC5122Z;
import p256d4.C6851r;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: W4.C1 */
/* loaded from: classes3.dex */
public final class C5255C1 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ int f21174q;

    /* renamed from: r */
    public int f21175r;

    /* renamed from: s */
    public /* synthetic */ int f21176s;

    /* renamed from: t */
    public /* synthetic */ int f21177t;

    /* renamed from: u */
    public final /* synthetic */ Object f21178u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5255C1(Object obj, InterfaceC2717d interfaceC2717d, int i8) {
        super(3, interfaceC2717d);
        this.f21174q = i8;
        this.f21178u = obj;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8 = this.f21174q;
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj3;
        switch (i8) {
            case 0:
                C5255C1 c5255c1 = new C5255C1((InterfaceC5122Z) this.f21178u, interfaceC2717d, 0);
                c5255c1.f21176s = intValue;
                c5255c1.f21177t = intValue2;
                return c5255c1.mo5p(C0900B.f3255a);
            default:
                C5255C1 c5255c12 = new C5255C1((OfflineMediaWorker) this.f21178u, interfaceC2717d, 1);
                c5255c12.f21176s = intValue;
                c5255c12.f21177t = intValue2;
                return c5255c12.mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2 = this.f21178u;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f21174q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f21175r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                int i9 = this.f21176s;
                int i10 = this.f21177t;
                C10363e c10363e = AbstractC7655P.f31475a;
                C8383e c8383e = AbstractC10217o.f43607a;
                C5252B1 c5252b1 = new C5252B1(i9, i10, (InterfaceC5122Z) obj2, null);
                this.f21175r = 1;
                return AbstractC7635F.m13216H(c8383e, c5252b1, this) == enumC2975a ? enumC2975a : c0900b;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i11 = this.f21175r;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                C0911j[] c0911jArr = {new C0911j("percent", new Integer((this.f21176s * 100) / this.f21177t))};
                C4486B c4486b = new C4486B();
                C0911j c0911j = c0911jArr[0];
                c4486b.m7543b(c0911j.f3269n, (String) c0911j.f3268m);
                C4508i m7542a = c4486b.m7542a();
                this.f21175r = 1;
                WorkerParameters workerParameters = ((OfflineMediaWorker) obj2).f17473b;
                C6851r c6851r = workerParameters.f25396h;
                Object m12088i = AbstractC6773z.m12088i(AbstractC3489c.m6436P((ExecutorC1083v) c6851r.f27404b.f26249a, "updateProgress", new C2492k2(c6851r, workerParameters.f25389a, m7542a, 17)), this);
                if (m12088i != enumC2975a2) {
                    m12088i = c0900b;
                }
                return m12088i == enumC2975a2 ? enumC2975a2 : c0900b;
        }
    }
}
