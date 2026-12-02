package p303j;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;
import p384s.C10817H;

/* renamed from: j.y */
/* loaded from: classes3.dex */
public final class C8881y {

    /* renamed from: b */
    public static final Class[] f37165b = {Context.class, AttributeSet.class};

    /* renamed from: c */
    public static final int[] f37166c = {R.attr.onClick};

    /* renamed from: d */
    public static final int[] f37167d = {R.attr.accessibilityHeading};

    /* renamed from: e */
    public static final int[] f37168e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f */
    public static final int[] f37169f = {R.attr.screenReaderFocusable};

    /* renamed from: g */
    public static final String[] f37170g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h */
    public static final C10817H f37171h = new C10817H(0);

    /* renamed from: a */
    public final Object[] f37172a = new Object[2];

    /* renamed from: a */
    public final View m14744a(Context context, String str, String str2) {
        String concat;
        C10817H c10817h = f37171h;
        Constructor constructor = (Constructor) c10817h.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    concat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                concat = str;
            }
            constructor = Class.forName(concat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f37165b);
            c10817h.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f37172a);
    }
}
