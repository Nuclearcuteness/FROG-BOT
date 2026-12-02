package p004A3;

import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.playback.PlaybackService;
import p000A.C0013n;
import p000A.C0014o;
import p000A.C0015p;
import p019C1.C0431a;
import p078J.C1832T0;
import p141Q4.AccessibilityManagerAccessibilityStateChangeListenerC3677a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5087H;
import p188W.InterfaceC5122Z;
import p195W6.C5453t;
import p300i5.C7845F0;
import p300i5.C7893J8;
import p300i5.C8110h;
import p320k5.C9311i3;
import p339m6.InterfaceFutureC10167G;
import p396t3.C11122w;
import p407v.C11394r0;
import p407v.C11400u0;
import p436y3.C12068C;
import p445z3.C12391m;

/* renamed from: A3.s */
/* loaded from: classes3.dex */
public final class C0145s implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ int f540a;

    /* renamed from: b */
    public final /* synthetic */ Object f541b;

    /* renamed from: c */
    public final /* synthetic */ Object f542c;

    public /* synthetic */ C0145s(Object obj, int i8, Object obj2) {
        this.f540a = i8;
        this.f541b = obj;
        this.f542c = obj2;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        Window window;
        Integer num;
        Object obj = this.f542c;
        Object obj2 = this.f541b;
        switch (this.f540a) {
            case 0:
                ((C12391m) obj2).f52296t.mo5286e((C0144r) obj);
                break;
            case 1:
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj2;
                C0015p c0015p = (C0015p) interfaceC5122Z.getValue();
                if (c0015p != null) {
                    C0014o c0014o = new C0014o(c0015p);
                    C0013n c0013n = (C0013n) obj;
                    if (c0013n != null) {
                        c0013n.m8c(c0014o);
                    }
                    interfaceC5122Z.setValue(null);
                    break;
                }
                break;
            case 2:
                ((C1832T0) obj2).f6561d.remove((InterfaceC5042c) obj);
                break;
            case 3:
                ((AccessibilityManager) obj2).removeAccessibilityStateChangeListener((AccessibilityManagerAccessibilityStateChangeListenerC3677a) obj);
                break;
            case 4:
                ((C12068C) obj2).m19253j((C8110h) obj);
                break;
            case 5:
                ((InterfaceC6230w) obj2).mo3697h().mo5286e((C7845F0) obj);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 28 && (window = (Window) obj2) != null && (num = (Integer) obj) != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.layoutInDisplayCutoutMode = num.intValue();
                    window.setAttributes(attributes);
                    break;
                }
                break;
            case 7:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) ((InterfaceC5122Z) obj).getValue();
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
                ((C7893J8) obj2).m13511K();
                C0431a c0431a = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                break;
            case 8:
                ((C5453t) obj2).f22109m = false;
                C11122w.m18385Y0((InterfaceFutureC10167G) obj);
                break;
            case 9:
                ((C11122w) obj2).mo5738u((C9311i3) obj);
                break;
            default:
                ((C11400u0) obj2).f48382i.remove((C11394r0) obj);
                break;
        }
    }
}
