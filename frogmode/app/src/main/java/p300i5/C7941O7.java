package p300i5;

import com.anilili.playback.PlaybackService;
import p019C1.C0431a;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.O7 */
/* loaded from: classes3.dex */
public final class C7941O7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f33151q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7941O7(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33151q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7941O7 c7941o7 = (C7941O7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7941o7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7941O7(this.f33151q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        InterfaceC5122Z interfaceC5122Z = this.f33151q;
        float f8 = AbstractC7985T7.f33415a;
        c3057n0.m5415e("WatchScreen webFallback=" + ((Boolean) interfaceC5122Z.getValue()).booleanValue());
        if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
            C0431a c0431a = PlaybackService.f26556M;
            AbstractC4759u.m7879W();
        }
        return C0900B.f3255a;
    }
}
