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

/* renamed from: K4.h3 */
/* loaded from: classes3.dex */
public final class C2451h3 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f8880q;

    /* renamed from: r */
    public int f8881r;

    /* renamed from: s */
    public final /* synthetic */ C2382c4 f8882s;

    /* renamed from: t */
    public final /* synthetic */ Media f8883t;

    /* renamed from: u */
    public final /* synthetic */ C2003A9 f8884u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2451h3(C2382c4 c2382c4, Media media, C2003A9 c2003a9, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f8880q = i8;
        this.f8882s = c2382c4;
        this.f8883t = media;
        this.f8884u = c2003a9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f8880q) {
            case 0:
                return new C2451h3(this.f8882s, this.f8883t, this.f8884u, (InterfaceC2717d) obj, 0).mo5p(C0900B.f3255a);
            default:
                return new C2451h3(this.f8882s, this.f8883t, this.f8884u, (InterfaceC2717d) obj, 1).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f8880q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f8881r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C2478j2 c2478j2 = new C2478j2(this.f8882s, this.f8883t, this.f8884u, 15);
                this.f8881r = 1;
                Object m13210B = AbstractC7635F.m13210B(executorC10362d, c2478j2, this);
                return m13210B == enumC2975a ? enumC2975a : m13210B;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f8881r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                C2478j2 c2478j22 = new C2478j2(this.f8882s, this.f8883t, this.f8884u, 16);
                this.f8881r = 1;
                Object m13210B2 = AbstractC7635F.m13210B(executorC10362d2, c2478j22, this);
                return m13210B2 == enumC2975a2 ? enumC2975a2 : m13210B2;
        }
    }
}
