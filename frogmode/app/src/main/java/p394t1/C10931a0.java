package p394t1;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import p334m1.C10110b;

/* renamed from: t1.a0 */
/* loaded from: classes3.dex */
public final class C10931a0 extends AbstractC10939e0 {

    /* renamed from: e */
    public static Field f46539e = null;

    /* renamed from: f */
    public static boolean f46540f = false;

    /* renamed from: g */
    public static Constructor f46541g = null;

    /* renamed from: h */
    public static boolean f46542h = false;

    /* renamed from: c */
    public WindowInsets f46543c;

    /* renamed from: d */
    public C10110b f46544d;

    public C10931a0() {
        this.f46543c = m17796i();
    }

    /* renamed from: i */
    private static WindowInsets m17796i() {
        if (!f46540f) {
            try {
                f46539e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e3);
            }
            f46540f = true;
        }
        Field field = f46539e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e8) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e8);
            }
        }
        if (!f46542h) {
            try {
                f46541g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e9) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e9);
            }
            f46542h = true;
        }
        Constructor constructor = f46541g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e10) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e10);
            }
        }
        return null;
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: b */
    public C10955m0 mo17797b() {
        m17834a();
        C10955m0 m17875c = C10955m0.m17875c(null, this.f46543c);
        C10110b[] c10110bArr = this.f46556b;
        C10951k0 c10951k0 = m17875c.f46590a;
        c10951k0.mo17846q(c10110bArr);
        c10951k0.mo17855s(this.f46544d);
        return m17875c;
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: e */
    public void mo17798e(C10110b c10110b) {
        this.f46544d = c10110b;
    }

    @Override // p394t1.AbstractC10939e0
    /* renamed from: g */
    public void mo17799g(C10110b c10110b) {
        WindowInsets windowInsets = this.f46543c;
        if (windowInsets != null) {
            this.f46543c = windowInsets.replaceSystemWindowInsets(c10110b.f43290a, c10110b.f43291b, c10110b.f43292c, c10110b.f43293d);
        }
    }

    public C10931a0(C10955m0 c10955m0) {
        super(c10955m0);
        this.f46543c = c10955m0.m17876b();
    }
}
