package p167T4;

import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;

/* renamed from: T4.m */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4569m implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f17723m;

    /* renamed from: n */
    public final /* synthetic */ Window f17724n;

    public /* synthetic */ C4569m(Window window, int i8) {
        this.f17723m = i8;
        this.f17724n = window;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        if (r2 != 3) goto L19;
     */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        int fitInsetsTypes;
        int i8;
        switch (this.f17723m) {
            case 0:
                Window window = this.f17724n;
                if (window != null && Build.VERSION.SDK_INT >= 30) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    fitInsetsTypes = attributes.getFitInsetsTypes();
                    if (fitInsetsTypes == 0) {
                        i8 = attributes.layoutInDisplayCutoutMode;
                        break;
                    }
                    attributes.setFitInsetsTypes(0);
                    attributes.layoutInDisplayCutoutMode = 3;
                    window.setAttributes(attributes);
                }
                break;
            default:
                Window window2 = this.f17724n;
                if (window2 != null) {
                    window2.setSoftInputMode(32);
                }
                if (window2 != null) {
                    window2.setDimAmount(1.0f);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
