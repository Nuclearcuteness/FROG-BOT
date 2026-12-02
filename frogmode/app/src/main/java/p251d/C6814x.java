package p251d;

import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: d.x */
/* loaded from: classes3.dex */
public final class C6814x extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public static final C6814x f27289n = new C6814x(0);

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        try {
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            declaredField3.setAccessible(true);
            return new C6816z(declaredField3, declaredField, declaredField2);
        } catch (NoSuchFieldException unused) {
            return C6815y.f27290a;
        }
    }
}
