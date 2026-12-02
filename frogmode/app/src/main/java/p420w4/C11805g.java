package p420w4;

import com.anilili.MainActivity;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;

/* renamed from: w4.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11805g implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f50035m;

    /* renamed from: n */
    public final /* synthetic */ MainActivity f50036n;

    public /* synthetic */ C11805g(MainActivity mainActivity, int i8) {
        this.f50035m = i8;
        this.f50036n = mainActivity;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        MainActivity mainActivity = this.f50036n;
        switch (this.f50035m) {
            case 0:
                int i8 = MainActivity.f26527Q;
                break;
            case 1:
                int i9 = MainActivity.f26527Q;
                mainActivity.f26534M.setValue(null);
                break;
            default:
                int i10 = MainActivity.f26527Q;
                mainActivity.f26535N.setValue(null);
                break;
        }
        return c0900b;
    }
}
