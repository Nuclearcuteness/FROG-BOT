package p320k5;

import org.json.JSONObject;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.L */
/* loaded from: classes3.dex */
public final class C9093L extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38149q;

    /* renamed from: r */
    public final /* synthetic */ C9227a f38150r;

    /* renamed from: s */
    public final /* synthetic */ String f38151s;

    /* renamed from: t */
    public final /* synthetic */ int f38152t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9093L(int i8, InterfaceC2717d interfaceC2717d, String str, C9227a c9227a) {
        super(2, interfaceC2717d);
        this.f38150r = c9227a;
        this.f38151s = str;
        this.f38152t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9093L) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9093L(this.f38152t, interfaceC2717d, this.f38151s, this.f38150r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38149q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9278f0 c9278f0 = C9278f0.f39110a;
            C9227a c9227a = this.f38150r;
            int i9 = this.f38152t;
            if (i9 < 0) {
                i9 = 0;
            }
            String str = "https://cum.st/api/v1/" + c9227a.f38887a + "/user/" + this.f38151s + "/posts?o=" + i9 + "&n=50";
            this.f38149q = 1;
            obj = C9278f0.m15427o(c9278f0, str, this, 6);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return new JSONObject((String) obj);
    }
}
