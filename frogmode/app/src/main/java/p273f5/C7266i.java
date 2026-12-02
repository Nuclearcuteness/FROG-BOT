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
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: f5.i */
/* loaded from: classes3.dex */
public final class C7266i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29538q;

    /* renamed from: r */
    public final /* synthetic */ Context f29539r;

    /* renamed from: s */
    public final /* synthetic */ Uri f29540s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f29541t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f29542u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f29543v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7266i(Context context, Uri uri, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29539r = context;
        this.f29540s = uri;
        this.f29541t = interfaceC5040a;
        this.f29542u = interfaceC5122Z;
        this.f29543v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7266i) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7266i(this.f29539r, this.f29540s, this.f29541t, this.f29542u, this.f29543v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29538q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2889f c2889f = C2889f.f10383a;
            this.f29538q = 1;
            obj = c2889f.m5204b(this.f29539r, this.f29540s, this);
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
            this.f29541t.mo15a();
        } else {
            if (!(interfaceC1439A instanceof C1472y)) {
                throw new C0907f();
            }
            this.f29542u.setValue(((C1472y) interfaceC1439A).f5145a);
        }
        this.f29543v.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
