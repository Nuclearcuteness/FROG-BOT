package p325l1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p064H2.C1426f;
import p334m1.AbstractC10113e;
import p384s.C10835o;

/* renamed from: l1.k */
/* loaded from: classes3.dex */
public abstract class AbstractC9563k {

    /* renamed from: a */
    public static final ThreadLocal f40295a = new ThreadLocal();

    /* renamed from: b */
    public static final WeakHashMap f40296b = new WeakHashMap(0);

    /* renamed from: c */
    public static final Object f40297c = new Object();

    /* renamed from: a */
    public static void m15860a(C9562j c9562j, int i8, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f40297c) {
            try {
                WeakHashMap weakHashMap = f40296b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(c9562j);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(c9562j, sparseArray);
                }
                sparseArray.append(i8, new C9561i(colorStateList, c9562j.f40293a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public static Typeface m15861b(Context context, int i8) {
        if (context.isRestricted()) {
            return null;
        }
        return m15862c(context, i8, new TypedValue(), 0, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ab A[ADDED_TO_REGION] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface m15862c(Context context, int i8, TypedValue typedValue, int i9, C1426f c1426f, boolean z8) {
        Resources resources = context.getResources();
        resources.getValue(i8, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i8) + "\" (" + Integer.toHexString(i8) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        Typeface typeface = null;
        if (charSequence2.startsWith("res/")) {
            int i10 = typedValue.assetCookie;
            C10835o c10835o = AbstractC10113e.f43298b;
            Typeface typeface2 = (Typeface) c10835o.m17402b(AbstractC10113e.m16178b(resources, i8, charSequence2, i10, i9));
            if (typeface2 != null) {
                if (c1426f != null) {
                    c1426f.m3112d(typeface2);
                }
                typeface = typeface2;
            } else {
                try {
                    if (charSequence2.toLowerCase().endsWith(".xml")) {
                        InterfaceC9556d m15842h = AbstractC9554b.m15842h(resources.getXml(i8), resources);
                        if (m15842h == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (c1426f != null) {
                                c1426f.m3111c(-3);
                            }
                        } else {
                            typeface = AbstractC10113e.m16177a(context, m15842h, resources, i8, charSequence2, typedValue.assetCookie, i9, c1426f, z8);
                        }
                    } else {
                        int i11 = typedValue.assetCookie;
                        Typeface mo16084U = AbstractC10113e.f43297a.mo16084U(context, resources, i8, charSequence2, i9);
                        if (mo16084U != null) {
                            c10835o.m17403c(AbstractC10113e.m16178b(resources, i8, charSequence2, i11, i9), mo16084U);
                        }
                        if (c1426f != null) {
                            if (mo16084U != null) {
                                c1426f.m3112d(mo16084U);
                            } else {
                                c1426f.m3111c(-3);
                            }
                        }
                        typeface = mo16084U;
                    }
                } catch (IOException e3) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), e3);
                    if (c1426f != null) {
                        c1426f.m3111c(-3);
                    }
                    if (typeface == null) {
                    }
                    return typeface;
                } catch (XmlPullParserException e8) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), e8);
                    if (c1426f != null) {
                    }
                    if (typeface == null) {
                    }
                    return typeface;
                }
            }
        } else if (c1426f != null) {
            c1426f.m3111c(-3);
        }
        if (typeface == null || c1426f != null) {
            return typeface;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i8) + " could not be retrieved.");
    }
}
