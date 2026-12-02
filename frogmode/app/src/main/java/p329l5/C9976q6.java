package p329l5;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9426u6;
import p357o7.ExecutorC10362d;

/* renamed from: l5.q6 */
/* loaded from: classes3.dex */
public final class C9976q6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42672q;

    /* renamed from: r */
    public final /* synthetic */ Context f42673r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f42674s;

    /* renamed from: t */
    public final /* synthetic */ C9426u6 f42675t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42676u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9976q6(Context context, C9132P2 c9132p2, C9426u6 c9426u6, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42673r = context;
        this.f42674s = c9132p2;
        this.f42675t = c9426u6;
        this.f42676u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9976q6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9426u6 c9426u6 = this.f42675t;
        InterfaceC5122Z interfaceC5122Z = this.f42676u;
        return new C9976q6(this.f42673r, this.f42674s, c9426u6, interfaceC5122Z, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42672q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C9426u6 c9426u6 = this.f42675t;
            C9967p6 c9967p6 = new C9967p6(this.f42673r, this.f42674s, c9426u6, null);
            this.f42672q = 1;
            obj = AbstractC7635F.m13216H(executorC10362d, c9967p6, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        List list = (List) obj;
        if (!list.isEmpty()) {
            ((InterfaceC5042c) this.f42676u.getValue()).mo350c(list);
        }
        return C0900B.f3255a;
    }
}
