package p125O4;

import com.anilili.playback.PlaybackService;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p095L.C2749b;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: O4.i2 */
/* loaded from: classes3.dex */
public final class C3396i2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12277q;

    /* renamed from: r */
    public final /* synthetic */ PlaybackService f12278r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3396i2(PlaybackService playbackService, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12278r = playbackService;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C3396i2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3396i2(this.f12278r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12277q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            throw new C0907f();
        }
        AbstractC4759u.m7881Y(obj);
        C9497U c9497u = AbstractC3305N2.f11888g;
        C2749b c2749b = new C2749b(2, this.f12278r);
        this.f12277q = 1;
        ((C9528m0) c9497u.f40064m).mo5838b(c2749b, this);
        return enumC2975a;
    }
}
