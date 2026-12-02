package p358p;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* renamed from: p.n0 */
/* loaded from: classes3.dex */
public abstract class AbstractC10468n0 {

    /* renamed from: a */
    public static final Method f44517a;

    /* renamed from: b */
    public static final Method f44518b;

    /* renamed from: c */
    public static final Method f44519c;

    /* renamed from: d */
    public static final boolean f44520d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
            f44517a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f44518b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f44519c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f44520d = true;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        }
    }
}
