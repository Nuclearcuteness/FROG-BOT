package p091K4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p357o7.ExecutorC10362d;

/* renamed from: K4.f3 */
/* loaded from: classes3.dex */
public final class C2423f3 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f8777q;

    /* renamed from: r */
    public final /* synthetic */ C2382c4 f8778r;

    /* renamed from: s */
    public final /* synthetic */ Media f8779s;

    /* renamed from: t */
    public final /* synthetic */ C2665w7 f8780t;

    /* renamed from: u */
    public final /* synthetic */ C2414e8 f8781u;

    /* renamed from: v */
    public final /* synthetic */ C2003A9 f8782v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2423f3(C2382c4 c2382c4, Media media, C2665w7 c2665w7, C2414e8 c2414e8, C2003A9 c2003a9, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f8778r = c2382c4;
        this.f8779s = media;
        this.f8780t = c2665w7;
        this.f8781u = c2414e8;
        this.f8782v = c2003a9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C2414e8 c2414e8 = this.f8781u;
        C2003A9 c2003a9 = this.f8782v;
        return new C2423f3(this.f8778r, this.f8779s, this.f8780t, c2414e8, c2003a9, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8777q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
        C2409e3 c2409e3 = new C2409e3(this.f8778r, this.f8779s, this.f8780t, this.f8781u, this.f8782v, 0);
        this.f8777q = 1;
        Object m13210B = AbstractC7635F.m13210B(executorC10362d, c2409e3, this);
        return m13210B == enumC2975a ? enumC2975a : m13210B;
    }
}
