package p091K4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;
import p407v.C11353U;
import p407v.C11362b0;
import p407v.C11400u0;

/* renamed from: K4.Ab */
/* loaded from: classes.dex */
public final class C2005Ab extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f7242q;

    /* renamed from: r */
    public int f7243r;

    /* renamed from: s */
    public final /* synthetic */ Object f7244s;

    /* renamed from: t */
    public final /* synthetic */ Object f7245t;

    /* renamed from: u */
    public final /* synthetic */ Object f7246u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2005Ab(Object obj, Object obj2, Object obj3, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f7242q = i8;
        this.f7244s = obj;
        this.f7245t = obj2;
        this.f7246u = obj3;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f7242q) {
            case 0:
                return new C2005Ab((C2075Fb) this.f7244s, (Media) this.f7245t, (C2516lc) this.f7246u, (InterfaceC2717d) obj, 0).mo5p(C0900B.f3255a);
            default:
                InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
                return new C2005Ab((C11400u0) this.f7244s, (C11362b0) this.f7245t, this.f7246u, interfaceC2717d, 1).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f7242q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f7243r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                this.f7243r = 1;
                Object m4240b = C2075Fb.m4240b((C2075Fb) this.f7244s, (Media) this.f7245t, (C2516lc) this.f7246u, this);
                return m4240b == enumC2975a ? enumC2975a : m4240b;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f7243r;
                C11400u0 c11400u0 = (C11400u0) this.f7244s;
                if (i9 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C11353U c11353u = new C11353U((C11362b0) this.f7245t, this.f7246u, c11400u0, null);
                    this.f7243r = 1;
                    if (AbstractC7635F.m13230k(c11353u, this) == enumC2975a2) {
                        return enumC2975a2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c11400u0.m18633i();
                return C0900B.f3255a;
        }
    }
}
