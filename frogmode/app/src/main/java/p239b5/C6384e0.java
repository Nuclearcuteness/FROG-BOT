package p239b5;

import android.content.Context;
import android.net.Uri;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0907f;
import p066H4.C1444F;
import p066H4.C1472y;
import p066H4.C1473z;
import p066H4.InterfaceC1439A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: b5.e0 */
/* loaded from: classes3.dex */
public final class C6384e0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f25797q;

    /* renamed from: r */
    public final /* synthetic */ Context f25798r;

    /* renamed from: s */
    public final /* synthetic */ Uri f25799s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f25800t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f25801u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f25802v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6384e0(Context context, Uri uri, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f25798r = context;
        this.f25799s = uri;
        this.f25800t = interfaceC5122Z;
        this.f25801u = interfaceC5122Z2;
        this.f25802v = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6384e0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6384e0(this.f25798r, this.f25799s, this.f25800t, this.f25801u, this.f25802v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f25797q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C1444F c1444f = C1444F.f5056a;
            this.f25797q = 1;
            obj = c1444f.m3138b(this.f25798r, this.f25799s, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        InterfaceC1439A interfaceC1439A = (InterfaceC1439A) obj;
        if (interfaceC1439A instanceof C1473z) {
            String str = ((C1473z) interfaceC1439A).f5147a;
            List list = AbstractC6426z0.f25929a;
            this.f25800t.setValue(str);
        } else {
            if (!(interfaceC1439A instanceof C1472y)) {
                throw new C0907f();
            }
            String str2 = ((C1472y) interfaceC1439A).f5145a;
            List list2 = AbstractC6426z0.f25929a;
            this.f25801u.setValue(str2);
        }
        this.f25802v.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
