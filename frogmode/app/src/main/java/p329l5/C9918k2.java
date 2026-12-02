package p329l5;

import com.anilili.playback.PlaybackService;
import p019C1.C0431a;
import p041E6.C0900B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p241b7.AbstractC6437i;
import p320k5.C9181U7;

/* renamed from: l5.k2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9918k2 extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ int f42342u;

    /* renamed from: v */
    public final /* synthetic */ C9181U7 f42343v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f42344w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9918k2(C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, int i8) {
        super(0, AbstractC5443j.class, "leave", "DirectMediaScreen$leave(Lcom/frogmode/skeleton/Session;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f42342u = i8;
        switch (i8) {
            case 1:
                this.f42343v = c9181u7;
                this.f42344w = interfaceC5122Z;
                super(0, AbstractC5443j.class, "leaveViewer", "NativeLiveTvViewer$leaveViewer(Lcom/frogmode/skeleton/Session;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            case 2:
                this.f42343v = c9181u7;
                this.f42344w = interfaceC5122Z;
                super(0, AbstractC5443j.class, "leaveViewer", "NativeMovieTvViewer$leaveViewer(Lcom/frogmode/skeleton/Session;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            case 3:
                this.f42343v = c9181u7;
                this.f42344w = interfaceC5122Z;
                super(0, AbstractC5443j.class, "leaveViewer", "NativeMovieTvViewer$leaveViewer(Lcom/frogmode/skeleton/Session;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            default:
                this.f42343v = c9181u7;
                this.f42344w = interfaceC5122Z;
                break;
        }
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f42344w;
        C9181U7 c9181u7 = this.f42343v;
        switch (this.f42342u) {
            case 0:
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C0431a c0431a = PlaybackService.f26556M;
                    AbstractC4759u.m7879W();
                    c9181u7.m15305b();
                    break;
                } else {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
            case 1:
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C0431a c0431a2 = PlaybackService.f26556M;
                    AbstractC4759u.m7879W();
                    c9181u7.m15305b();
                    break;
                } else {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
            case 2:
                AbstractC6437i.m11038n(c9181u7, interfaceC5122Z);
                break;
            default:
                AbstractC6437i.m11038n(c9181u7, interfaceC5122Z);
                break;
        }
        return c0900b;
    }
}
