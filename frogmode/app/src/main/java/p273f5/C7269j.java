package p273f5;

import android.content.Context;
import android.net.Uri;
import p041E6.C0900B;
import p041E6.C0907f;
import p066H4.C1472y;
import p066H4.C1473z;
import p066H4.InterfaceC1439A;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p100L4.C2889f;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: f5.j */
/* loaded from: classes3.dex */
public final class C7269j extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29551q;

    /* renamed from: r */
    public final /* synthetic */ Context f29552r;

    /* renamed from: s */
    public final /* synthetic */ Uri f29553s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f29554t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7269j(InterfaceC2717d interfaceC2717d, InterfaceC5042c interfaceC5042c, Context context, Uri uri) {
        super(2, interfaceC2717d);
        this.f29552r = context;
        this.f29553s = uri;
        this.f29554t = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7269j) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7269j(interfaceC2717d, this.f29554t, this.f29552r, this.f29553s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29551q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2889f c2889f = C2889f.f10383a;
            this.f29551q = 1;
            obj = c2889f.m5204b(this.f29552r, this.f29553s, this);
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
            C2880c2 c2880c2 = C2880c2.f10210a;
            C2880c2.m5161e0(((C1473z) interfaceC1439A).f5147a);
        } else {
            if (!(interfaceC1439A instanceof C1472y)) {
                throw new C0907f();
            }
            this.f29554t.mo350c(((C1472y) interfaceC1439A).f5145a);
        }
        return C0900B.f3255a;
    }
}
