package p334m1;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p325l1.C9557e;
import p325l1.C9558f;
import p333m0.AbstractC10108l;
import p369q1.C10684i;

/* renamed from: m1.h */
/* loaded from: classes3.dex */
public class C10116h extends C10114f {

    /* renamed from: o */
    public final Class f43308o;

    /* renamed from: p */
    public final Constructor f43309p;

    /* renamed from: q */
    public final Method f43310q;

    /* renamed from: r */
    public final Method f43311r;

    /* renamed from: s */
    public final Method f43312s;

    /* renamed from: t */
    public final Method f43313t;

    /* renamed from: u */
    public final Method f43314u;

    public C10116h() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = m16184N0(cls2);
            Class<?> cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = mo16190O0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e3.getClass().getName()), e3);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f43308o = cls;
        this.f43309p = constructor;
        this.f43310q = method2;
        this.f43311r = method3;
        this.f43312s = method4;
        this.f43313t = method5;
        this.f43314u = method;
    }

    /* renamed from: N0 */
    public static Method m16184N0(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: I0 */
    public final void m16185I0(Object obj) {
        try {
            this.f43313t.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: J0 */
    public final boolean m16186J0(Context context, Object obj, String str, int i8, int i9, int i10, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f43310q.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: K0 */
    public Typeface mo16187K0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f43308o, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f43314u.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: L0 */
    public final boolean m16188L0(Object obj) {
        try {
            return ((Boolean) this.f43312s.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: M0 */
    public final Object m16189M0() {
        try {
            return this.f43309p.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: O0 */
    public Method mo16190O0(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p334m1.C10114f, p333m0.AbstractC10102f
    /* renamed from: Q */
    public final Typeface mo16080Q(Context context, C9557e c9557e, Resources resources, int i8) {
        Method method = this.f43310q;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.mo16080Q(context, c9557e, resources, i8);
        }
        Object m16189M0 = m16189M0();
        if (m16189M0 != null) {
            C9558f[] c9558fArr = c9557e.f40278a;
            int length = c9558fArr.length;
            int i9 = 0;
            while (i9 < length) {
                C9558f c9558f = c9558fArr[i9];
                String str = c9558f.f40279a;
                FontVariationAxis[] fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(c9558f.f40282d);
                Context context2 = context;
                if (!m16186J0(context2, m16189M0, str, c9558f.f40283e, c9558f.f40280b, c9558f.f40281c ? 1 : 0, fromFontVariationSettings)) {
                    m16185I0(m16189M0);
                    return null;
                }
                i9++;
                context = context2;
            }
            if (m16188L0(m16189M0)) {
                return mo16187K0(m16189M0);
            }
        }
        return null;
    }

    @Override // p334m1.C10114f, p333m0.AbstractC10102f
    /* renamed from: R */
    public final Typeface mo16081R(Context context, C10684i[] c10684iArr, int i8) {
        Typeface mo16187K0;
        boolean z8;
        if (c10684iArr.length >= 1) {
            Method method = this.f43310q;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            if (method != null) {
                HashMap hashMap = new HashMap();
                for (C10684i c10684i : c10684iArr) {
                    if (c10684i.f45515e == 0) {
                        Uri uri = c10684i.f45511a;
                        if (!hashMap.containsKey(uri)) {
                            hashMap.put(uri, AbstractC10108l.m16133l0(context, uri));
                        }
                    }
                }
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                Object m16189M0 = m16189M0();
                if (m16189M0 != null) {
                    boolean z9 = false;
                    for (C10684i c10684i2 : c10684iArr) {
                        ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(c10684i2.f45511a);
                        if (byteBuffer != null) {
                            try {
                                z8 = ((Boolean) this.f43311r.invoke(m16189M0, byteBuffer, Integer.valueOf(c10684i2.f45512b), null, Integer.valueOf(c10684i2.f45513c), Integer.valueOf(c10684i2.f45514d ? 1 : 0))).booleanValue();
                            } catch (IllegalAccessException | InvocationTargetException unused) {
                                z8 = false;
                            }
                            if (!z8) {
                                m16185I0(m16189M0);
                                return null;
                            }
                            z9 = true;
                        }
                    }
                    if (!z9) {
                        m16185I0(m16189M0);
                        return null;
                    }
                    if (m16188L0(m16189M0) && (mo16187K0 = mo16187K0(m16189M0)) != null) {
                        return Typeface.create(mo16187K0, i8);
                    }
                }
            } else {
                C10684i mo16086Y = mo16086Y(c10684iArr, i8);
                try {
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo16086Y.f45511a, "r", null);
                    if (openFileDescriptor != null) {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(mo16086Y.f45513c).setItalic(mo16086Y.f45514d).build();
                            openFileDescriptor.close();
                            return build;
                        } finally {
                        }
                    }
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                        return null;
                    }
                } catch (IOException unused2) {
                }
            }
        }
        return null;
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: U */
    public final Typeface mo16084U(Context context, Resources resources, int i8, String str, int i9) {
        Method method = this.f43310q;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.mo16084U(context, resources, i8, str, i9);
        }
        Object m16189M0 = m16189M0();
        if (m16189M0 != null) {
            if (!m16186J0(context, m16189M0, str, 0, -1, -1, null)) {
                m16185I0(m16189M0);
                return null;
            }
            if (m16188L0(m16189M0)) {
                return mo16187K0(m16189M0);
            }
        }
        return null;
    }
}
