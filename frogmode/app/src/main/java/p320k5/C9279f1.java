package p320k5;

import java.util.Collection;
import java.util.List;
import p041E6.C0900B;
import p050F6.C1157z;
import p091K4.C2591r3;
import p091K4.C2619t3;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.f1 */
/* loaded from: classes3.dex */
public final class C9279f1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39119q;

    /* renamed from: r */
    public final /* synthetic */ EnumC9062H4 f39120r;

    /* renamed from: s */
    public final /* synthetic */ String f39121s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9279f1(EnumC9062H4 enumC9062H4, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39120r = enumC9062H4;
        this.f39121s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9279f1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9279f1(this.f39120r, this.f39121s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        if (r8 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0032, code lost:
    
        if (r8 == r0) goto L24;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39119q;
        String str = this.f39121s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9466z1 c9466z1 = C9466z1.f39967a;
            C2619t3 c2619t3 = new C2619t3(this.f39120r, str, (InterfaceC2717d) null, 4);
            this.f39119q = 1;
            obj = C9466z1.m15704b(c2619t3, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return (List) obj;
            }
            AbstractC4759u.m7881Y(obj);
        }
        Collection collection = (Collection) obj;
        if (!collection.isEmpty()) {
            return collection;
        }
        if (str.hashCode() == 1003396719 && str.equals("AudioAZ")) {
            return C1157z.f3959m;
        }
        C9466z1 c9466z12 = C9466z1.f39967a;
        C2591r3 c2591r3 = new C2591r3(str, (InterfaceC2717d) null, 6);
        this.f39119q = 2;
        obj = C9466z1.m15704b(c2591r3, this);
    }
}
