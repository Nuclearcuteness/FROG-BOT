package p082J4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.AbstractC6453h;
import p281g4.C7484a;
import p281g4.C7494k;
import p293h7.InterfaceC7631D;
import p380r4.AbstractC10782i;
import p380r4.C10781h;

/* renamed from: J4.k */
/* loaded from: classes3.dex */
public final class C1917k extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6933q;

    /* renamed from: r */
    public final /* synthetic */ Context f6934r;

    /* renamed from: s */
    public final /* synthetic */ C10781h f6935s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1917k(Context context, C10781h c10781h, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6934r = context;
        this.f6935s = c10781h;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1917k) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1917k(this.f6934r, this.f6935s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6933q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7494k m13007a = C7484a.m13007a(this.f6934r);
            this.f6933q = 1;
            obj = m13007a.m13011c(this.f6935s, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        Drawable mo17335a = ((AbstractC10782i) obj).mo17335a();
        if (mo17335a != null) {
            return AbstractC6453h.m11079H(mo17335a);
        }
        return null;
    }
}
