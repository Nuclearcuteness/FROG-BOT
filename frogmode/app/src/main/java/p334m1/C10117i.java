package p334m1;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: m1.i */
/* loaded from: classes3.dex */
public final class C10117i extends C10116h {
    @Override // p334m1.C10116h
    /* renamed from: K0 */
    public final Typeface mo16187K0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f43308o, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f43314u.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // p334m1.C10116h
    /* renamed from: O0 */
    public final Method mo16190O0(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
