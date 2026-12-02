package p329l5;

import androidx.lifecycle.EnumC6223p;
import java.util.List;
import p041E6.C0900B;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3103i;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: l5.D7 */
/* loaded from: classes3.dex */
public final class C9623D7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40572q;

    /* renamed from: r */
    public final /* synthetic */ boolean f40573r;

    /* renamed from: s */
    public final /* synthetic */ boolean f40574s;

    /* renamed from: t */
    public final /* synthetic */ List f40575t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC2997b f40576u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40577v;

    /* renamed from: w */
    public final /* synthetic */ C0966e f40578w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f40579x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9623D7(boolean z8, boolean z9, List list, AbstractC2997b abstractC2997b, InterfaceC5122Z interfaceC5122Z, C0966e c0966e, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40573r = z8;
        this.f40574s = z9;
        this.f40575t = list;
        this.f40576u = abstractC2997b;
        this.f40577v = interfaceC5122Z;
        this.f40578w = c0966e;
        this.f40579x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9623D7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f40579x;
        return new C9623D7(this.f40573r, this.f40574s, this.f40575t, this.f40576u, this.f40577v, this.f40578w, interfaceC5122Z, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40572q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f40573r && !((Boolean) this.f40577v.getValue()).booleanValue() && this.f40574s && this.f40575t.size() > 1) {
                EnumC6223p enumC6223p = EnumC6223p.f24880q;
                C9614C7 c9614c7 = new C9614C7(this.f40578w, this.f40579x, null);
                this.f40572q = 1;
                if (AbstractC4002a.m7155F(this.f40576u, enumC6223p, c9614c7, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
