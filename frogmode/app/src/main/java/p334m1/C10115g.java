package p334m1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import p325l1.C9557e;
import p325l1.C9558f;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p369q1.C10684i;
import p384s.C10817H;

/* renamed from: m1.g */
/* loaded from: classes3.dex */
public final class C10115g extends AbstractC10102f {

    /* renamed from: j */
    public static final Class f43304j;

    /* renamed from: k */
    public static final Constructor f43305k;

    /* renamed from: l */
    public static final Method f43306l;

    /* renamed from: m */
    public static final Method f43307m;

    static {
        Method method;
        Class<?> cls;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi24Impl", e3.getClass().getName(), e3);
            method = null;
            cls = null;
            method2 = null;
        }
        f43305k = constructor;
        f43304j = cls;
        f43306l = method2;
        f43307m = method;
    }

    /* renamed from: G0 */
    public static boolean m16181G0(Object obj, ByteBuffer byteBuffer, int i8, int i9, boolean z8) {
        try {
            return ((Boolean) f43306l.invoke(obj, byteBuffer, Integer.valueOf(i8), null, Integer.valueOf(i9), Boolean.valueOf(z8))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: H0 */
    public static Typeface m16182H0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) f43304j, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f43307m.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: I0 */
    public static boolean m16183I0() {
        Method method = f43306l;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068 A[SYNTHETIC] */
    @Override // p333m0.AbstractC10102f
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface mo16080Q(Context context, C9557e c9557e, Resources resources, int i8) {
        Object obj;
        MappedByteBuffer mappedByteBuffer;
        FileInputStream fileInputStream;
        try {
            obj = f43305k.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            for (C9558f c9558f : c9557e.f40278a) {
                int i9 = c9558f.f40284f;
                File m16129h0 = AbstractC10108l.m16129h0(context);
                if (m16129h0 != null) {
                    try {
                        if (AbstractC10108l.m16117T(m16129h0, resources, i9)) {
                            try {
                                fileInputStream = new FileInputStream(m16129h0);
                            } catch (IOException unused2) {
                                mappedByteBuffer = null;
                            }
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                if (mappedByteBuffer == null) {
                                    if (m16181G0(obj, mappedByteBuffer, c9558f.f40283e, c9558f.f40280b, c9558f.f40281c)) {
                                    }
                                }
                            } finally {
                            }
                        }
                    } finally {
                        m16129h0.delete();
                    }
                }
                mappedByteBuffer = null;
                if (mappedByteBuffer == null) {
                }
            }
            return m16182H0(obj);
        }
        return null;
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: R */
    public final Typeface mo16081R(Context context, C10684i[] c10684iArr, int i8) {
        Object obj;
        try {
            obj = f43305k.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            int i9 = 0;
            C10817H c10817h = new C10817H(0);
            int length = c10684iArr.length;
            while (true) {
                if (i9 >= length) {
                    Typeface m16182H0 = m16182H0(obj);
                    if (m16182H0 != null) {
                        return Typeface.create(m16182H0, i8);
                    }
                } else {
                    C10684i c10684i = c10684iArr[i9];
                    Uri uri = c10684i.f45511a;
                    ByteBuffer byteBuffer = (ByteBuffer) c10817h.get(uri);
                    if (byteBuffer == null) {
                        byteBuffer = AbstractC10108l.m16133l0(context, uri);
                        c10817h.put(uri, byteBuffer);
                    }
                    if (byteBuffer == null) {
                        break;
                    }
                    if (!m16181G0(obj, byteBuffer, c10684i.f45512b, c10684i.f45513c, c10684i.f45514d)) {
                        break;
                    }
                    i9++;
                }
            }
        }
        return null;
    }
}
