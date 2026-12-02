package p125O4;

import com.anilili.playback.PlaybackService;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p109M4.C3057n0;
import p172U1.InterfaceC4684e0;
import p322k7.InterfaceC9519i;

/* renamed from: O4.j2 */
/* loaded from: classes3.dex */
public final class C3401j2 implements InterfaceC9519i {

    /* renamed from: m */
    public static final C3401j2 f12295m = new C3401j2();

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        InterfaceC4684e0 interfaceC4684e0 = PlaybackService.f26566W;
        C0900B c0900b = C0900B.f3255a;
        if (interfaceC4684e0 == null) {
            return c0900b;
        }
        C3057n0.f11008a.m5415e("PlaybackService sleep timer pause playing=" + interfaceC4684e0.mo5673N());
        interfaceC4684e0.mo5716j();
        return c0900b;
    }
}
