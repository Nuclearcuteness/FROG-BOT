package p415w;

import android.view.View;
import android.widget.Magnifier;
import p244c1.InterfaceC6447b;

/* renamed from: w.w0 */
/* loaded from: classes3.dex */
public final class C11701w0 implements InterfaceC11697u0 {

    /* renamed from: b */
    public static final C11701w0 f49530b = new C11701w0(0);

    /* renamed from: c */
    public static final C11701w0 f49531c = new C11701w0(1);

    /* renamed from: a */
    public final /* synthetic */ int f49532a;

    public /* synthetic */ C11701w0(int i8) {
        this.f49532a = i8;
    }

    @Override // p415w.InterfaceC11697u0
    /* renamed from: a */
    public final InterfaceC11695t0 mo18914a(View view, InterfaceC6447b interfaceC6447b) {
        switch (this.f49532a) {
            case 0:
                return new C11699v0(new Magnifier(view));
            default:
                return new C11703x0(new Magnifier(view));
        }
    }

    @Override // p415w.InterfaceC11697u0
    /* renamed from: b */
    public final boolean mo18915b() {
        switch (this.f49532a) {
            case 0:
                return false;
            default:
                return true;
        }
    }
}
