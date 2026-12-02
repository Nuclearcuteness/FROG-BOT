package p322k7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;

/* renamed from: k7.A */
/* loaded from: classes.dex */
public final class C9478A extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public int f40003q;

    /* renamed from: r */
    public /* synthetic */ InterfaceC9519i f40004r;

    /* renamed from: s */
    public /* synthetic */ Object f40005s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC3103i f40006t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9478A(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f40006t = (AbstractC3103i) interfaceC5044e;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C9478A c9478a = new C9478A(this.f40006t, (InterfaceC2717d) obj3);
        c9478a.f40004r = (InterfaceC9519i) obj;
        c9478a.f40005s = obj2;
        return c9478a.mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (r1.mo2j(r5, r4) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r5 == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC9519i interfaceC9519i;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40003q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC9519i = this.f40004r;
            Object obj2 = this.f40005s;
            this.f40004r = interfaceC9519i;
            this.f40003q = 1;
            obj = this.f40006t.mo3i(obj2, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            interfaceC9519i = this.f40004r;
            AbstractC4759u.m7881Y(obj);
        }
        this.f40004r = null;
        this.f40003q = 2;
    }
}
