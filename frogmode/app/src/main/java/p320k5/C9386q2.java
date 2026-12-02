package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;

/* renamed from: k5.q2 */
/* loaded from: classes3.dex */
public final class C9386q2 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f39612q;

    /* renamed from: r */
    public int f39613r;

    /* renamed from: s */
    public final /* synthetic */ String f39614s;

    /* renamed from: t */
    public final /* synthetic */ String f39615t;

    /* renamed from: u */
    public final /* synthetic */ int f39616u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9386q2(String str, String str2, int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(1, interfaceC2717d);
        this.f39612q = i9;
        this.f39614s = str;
        this.f39615t = str2;
        this.f39616u = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f39612q) {
            case 0:
                return new C9386q2(this.f39614s, this.f39615t, this.f39616u, (InterfaceC2717d) obj, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C9386q2(this.f39614s, this.f39615t, this.f39616u, (InterfaceC2717d) obj, 1).mo5p(C0900B.f3255a);
            default:
                return new C9386q2(this.f39614s, this.f39615t, this.f39616u, (InterfaceC2717d) obj, 2).mo5p(C0900B.f3255a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(400, r8) == r5) goto L17;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str = this.f39614s;
        int i8 = this.f39616u;
        String str2 = this.f39615t;
        switch (this.f39612q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i9 = this.f39613r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9042F2 c9042f2 = C9042F2.f37831a;
                this.f39613r = 1;
                Object m15144a = C9042F2.m15144a(i8, this, str, str, str2);
                return m15144a == enumC2975a ? enumC2975a : m15144a;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i10 = this.f39613r;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9042F2 c9042f22 = C9042F2.f37831a;
                this.f39613r = 1;
                Object m15144a2 = C9042F2.m15144a(i8, this, str + " " + str2, str2, str);
                return m15144a2 == enumC2975a2 ? enumC2975a2 : m15144a2;
            default:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i11 = this.f39613r;
                if (i11 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    this.f39613r = 1;
                    break;
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C9409s7 c9409s7 = C9409s7.f39740a;
                this.f39613r = 2;
                Object m15653c = c9409s7.m15653c(i8, this, str, str2);
                if (m15653c != enumC2975a3) {
                    return m15653c;
                }
                return enumC2975a3;
        }
    }
}
