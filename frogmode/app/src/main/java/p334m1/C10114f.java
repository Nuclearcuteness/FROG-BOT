package p334m1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p325l1.C9557e;
import p325l1.C9558f;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p369q1.C10684i;

/* renamed from: m1.f */
/* loaded from: classes3.dex */
public class C10114f extends AbstractC10102f {

    /* renamed from: j */
    public static Class f43299j = null;

    /* renamed from: k */
    public static Constructor f43300k = null;

    /* renamed from: l */
    public static Method f43301l = null;

    /* renamed from: m */
    public static Method f43302m = null;

    /* renamed from: n */
    public static boolean f43303n = false;

    /* renamed from: G0 */
    public static boolean m16179G0(Object obj, String str, int i8, boolean z8) {
        m16180H0();
        try {
            try {
                return ((Boolean) f43301l.invoke(obj, str, Integer.valueOf(i8), Boolean.valueOf(z8))).booleanValue();
            } catch (InvocationTargetException e3) {
                e = e3;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e8) {
            e = e8;
        }
    }

    /* renamed from: H0 */
    public static void m16180H0() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f43303n) {
            return;
        }
        f43303n = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi21Impl", e3.getClass().getName(), e3);
            method = null;
            cls = null;
            method2 = null;
        }
        f43300k = constructor;
        f43299j = cls;
        f43301l = method2;
        f43302m = method;
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: Q */
    public Typeface mo16080Q(Context context, C9557e c9557e, Resources resources, int i8) {
        m16180H0();
        try {
            Object newInstance = f43300k.newInstance(null);
            for (C9558f c9558f : c9557e.f40278a) {
                File m16129h0 = AbstractC10108l.m16129h0(context);
                if (m16129h0 == null) {
                    return null;
                }
                try {
                    if (!AbstractC10108l.m16117T(m16129h0, resources, c9558f.f40284f)) {
                        return null;
                    }
                    if (!m16179G0(newInstance, m16129h0.getPath(), c9558f.f40280b, c9558f.f40281c)) {
                        return null;
                    }
                    m16129h0.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    m16129h0.delete();
                }
            }
            m16180H0();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) f43299j, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f43302m.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e3) {
                throw new RuntimeException(e3);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // p333m0.AbstractC10102f
    /* renamed from: R */
    public Typeface mo16081R(Context context, C10684i[] c10684iArr, int i8) {
        File file;
        String readlink;
        if (c10684iArr.length >= 1) {
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo16086Y(c10684iArr, i8).f45511a, "r", null);
                if (openFileDescriptor != null) {
                    try {
                        try {
                            readlink = Os.readlink("/proc/self/fd/" + openFileDescriptor.getFd());
                        } finally {
                        }
                    } catch (ErrnoException unused) {
                    }
                    try {
                        if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                            file = new File(readlink);
                            if (file != null && file.canRead()) {
                                Typeface createFromFile = Typeface.createFromFile(file);
                                openFileDescriptor.close();
                                return createFromFile;
                            }
                            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                            Typeface mo16083T = mo16083T(context, fileInputStream);
                            fileInputStream.close();
                            openFileDescriptor.close();
                            return mo16083T;
                        }
                        Typeface mo16083T2 = mo16083T(context, fileInputStream);
                        fileInputStream.close();
                        openFileDescriptor.close();
                        return mo16083T2;
                    } finally {
                    }
                    file = null;
                    if (file != null) {
                        Typeface createFromFile2 = Typeface.createFromFile(file);
                        openFileDescriptor.close();
                        return createFromFile2;
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(openFileDescriptor.getFileDescriptor());
                } else if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }
}
