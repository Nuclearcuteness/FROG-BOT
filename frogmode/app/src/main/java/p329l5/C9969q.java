package p329l5;

import com.anilili.playback.PlaybackService;
import p019C1.C0431a;
import p041E6.C0900B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6463r;
import p320k5.C9181U7;

/* renamed from: l5.q */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9969q implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42643m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42644n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f42645o;

    public /* synthetic */ C9969q(C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f42643m = i8;
        this.f42644n = c9181u7;
        this.f42645o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C9181U7 c9181u7 = this.f42644n;
        InterfaceC5122Z interfaceC5122Z = this.f42645o;
        switch (this.f42643m) {
            case 0:
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    c9181u7.m15305b();
                    break;
                } else {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
            case 1:
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C0431a c0431a = PlaybackService.f26556M;
                    AbstractC4759u.m7879W();
                    c9181u7.m15305b();
                    break;
                } else {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
            case 2:
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C0431a c0431a2 = PlaybackService.f26556M;
                    AbstractC4759u.m7879W();
                    c9181u7.m15305b();
                    break;
                } else {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
            case 3:
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C0431a c0431a3 = PlaybackService.f26556M;
                    AbstractC4759u.m7879W();
                    c9181u7.m15305b();
                    break;
                } else {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
            case 4:
                AbstractC6437i.m11038n(c9181u7, interfaceC5122Z);
                break;
            default:
                if (!AbstractC6463r.m11194n(interfaceC5122Z)) {
                    c9181u7.m15305b();
                    break;
                } else {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
        }
        return c0900b;
    }
}
