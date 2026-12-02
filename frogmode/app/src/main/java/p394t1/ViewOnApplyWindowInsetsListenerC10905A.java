package p394t1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* renamed from: t1.A */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC10905A implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public C10955m0 f46493a = null;

    /* renamed from: b */
    public final /* synthetic */ View f46494b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC10956n f46495c;

    public ViewOnApplyWindowInsetsListenerC10905A(View view, InterfaceC10956n interfaceC10956n) {
        this.f46494b = view;
        this.f46495c = interfaceC10956n;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C10955m0 m17875c = C10955m0.m17875c(view, windowInsets);
        int i8 = Build.VERSION.SDK_INT;
        InterfaceC10956n interfaceC10956n = this.f46495c;
        if (i8 < 30) {
            AbstractC10906B.m17737a(windowInsets, this.f46494b);
            if (m17875c.equals(this.f46493a)) {
                return interfaceC10956n.mo553a(view, m17875c).m17876b();
            }
        }
        this.f46493a = m17875c;
        C10955m0 mo553a = interfaceC10956n.mo553a(view, m17875c);
        if (i8 >= 30) {
            return mo553a.m17876b();
        }
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        AbstractC10974z.m17896c(view);
        return mo553a.m17876b();
    }
}
