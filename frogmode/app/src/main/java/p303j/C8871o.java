package p303j;

import android.window.OnBackInvokedCallback;

/* renamed from: j.o */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8871o implements OnBackInvokedCallback {

    /* renamed from: a */
    public final /* synthetic */ int f37079a;

    /* renamed from: b */
    public final /* synthetic */ Object f37080b;

    public /* synthetic */ C8871o(int i8, Object obj) {
        this.f37079a = i8;
        this.f37080b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f37079a) {
            case 0:
                ((LayoutInflaterFactory2C8877u) this.f37080b).m14734s();
                break;
            default:
                ((Runnable) this.f37080b).run();
                break;
        }
    }
}
