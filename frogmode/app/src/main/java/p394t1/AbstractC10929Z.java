package p394t1;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import p334m1.C10110b;

/* renamed from: t1.Z */
/* loaded from: classes3.dex */
public abstract class AbstractC10929Z {

    /* renamed from: a */
    public static final Field f46534a;

    /* renamed from: b */
    public static final Field f46535b;

    /* renamed from: c */
    public static final Field f46536c;

    /* renamed from: d */
    public static final boolean f46537d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f46534a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f46535b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f46536c = declaredField3;
            declaredField3.setAccessible(true);
            f46537d = true;
        } catch (ReflectiveOperationException e3) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e3.getMessage(), e3);
        }
    }

    /* renamed from: a */
    public static C10955m0 m17795a(View view) {
        if (!f46537d || !view.isAttachedToWindow()) {
            return null;
        }
        try {
            Object obj = f46534a.get(view.getRootView());
            if (obj == null) {
                return null;
            }
            Rect rect = (Rect) f46535b.get(obj);
            Rect rect2 = (Rect) f46536c.get(obj);
            if (rect == null || rect2 == null) {
                return null;
            }
            int i8 = Build.VERSION.SDK_INT;
            AbstractC10939e0 c10937d0 = i8 >= 30 ? new C10937d0() : i8 >= 29 ? new C10933b0() : new C10931a0();
            c10937d0.mo17798e(C10110b.m16171b(rect.left, rect.top, rect.right, rect.bottom));
            c10937d0.mo17799g(C10110b.m16171b(rect2.left, rect2.top, rect2.right, rect2.bottom));
            C10955m0 mo17797b = c10937d0.mo17797b();
            mo17797b.f46590a.mo17847r(mo17797b);
            mo17797b.f46590a.mo17839d(view.getRootView());
            return mo17797b;
        } catch (IllegalAccessException e3) {
            Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e3.getMessage(), e3);
            return null;
        }
    }
}
