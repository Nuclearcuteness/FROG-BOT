package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p266e7.AbstractC7049p;
import p349o.AbstractC10303E;

/* renamed from: k5.O */
/* loaded from: classes3.dex */
public final class C9120O extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f38310q = 0;

    /* renamed from: r */
    public C9278f0 f38311r;

    /* renamed from: s */
    public int f38312s;

    /* renamed from: t */
    public final /* synthetic */ String f38313t;

    /* renamed from: u */
    public final /* synthetic */ int f38314u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9120O(int i8, String str, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f38314u = i8;
        this.f38313t = str;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f38310q) {
            case 0:
                return new C9120O(this.f38314u, this.f38313t, interfaceC2717d).mo5p(C0900B.f3255a);
            default:
                return new C9120O(this.f38313t, this.f38314u, interfaceC2717d).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String concat;
        C9278f0 c9278f0;
        String str;
        C9278f0 c9278f02;
        String str2 = this.f38313t;
        int i8 = this.f38314u;
        switch (this.f38310q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i9 = this.f38312s;
                if (i9 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC7049p.m12354c1(str2)) {
                        concat = "";
                    } else {
                        C9278f0 c9278f03 = C9278f0.f39110a;
                        concat = "&q=".concat(C9278f0.m15425k(str2));
                    }
                    c9278f0 = C9278f0.f39110a;
                    String m8427F = AbstractC5147m.m8427F("https://cum.st/api/v1/posts", "?o=" + i8 + "&n=50" + concat);
                    this.f38311r = c9278f0;
                    this.f38312s = 1;
                    obj = C9278f0.m15427o(c9278f0, m8427F, this, 6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9278f0 = this.f38311r;
                    AbstractC4759u.m7881Y(obj);
                }
                C9278f0 c9278f04 = C9278f0.f39110a;
                c9278f0.getClass();
                return C9278f0.m15435x((String) obj, i8, "", "", "");
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i10 = this.f38312s;
                if (i10 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC7049p.m12354c1(str2)) {
                        str = AbstractC10303E.m16467u(i8, "posts/popular?period=recent&o=");
                    } else {
                        C9278f0 c9278f05 = C9278f0.f39110a;
                        str = "posts?q=" + C9278f0.m15425k(str2) + "&o=" + i8;
                    }
                    c9278f02 = C9278f0.f39110a;
                    String m8427F2 = AbstractC5147m.m8427F("https://coomer.st/api/v1/", str);
                    this.f38311r = c9278f02;
                    this.f38312s = 1;
                    obj = C9278f0.m15427o(c9278f02, m8427F2, this, 4);
                    if (obj == enumC2975a2) {
                        return enumC2975a2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9278f02 = this.f38311r;
                    AbstractC4759u.m7881Y(obj);
                }
                return C9278f0.m15420e(c9278f02, (String) obj, i8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9120O(String str, int i8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f38313t = str;
        this.f38314u = i8;
    }
}
