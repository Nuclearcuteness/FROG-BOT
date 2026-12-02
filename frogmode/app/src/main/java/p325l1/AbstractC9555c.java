package p325l1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.frogmode.skeleton.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;
import p296i1.AbstractC7744a;

/* renamed from: l1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC9555c {

    /* renamed from: a */
    public static final ThreadLocal f40277a = new ThreadLocal();

    /* renamed from: a */
    public static ColorStateList m15846a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m15847b(resources, xmlResourceParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013a  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList m15847b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        float f8;
        int attributeCount;
        int i8;
        boolean z8;
        int alpha;
        int i9;
        int[] iArr;
        int i10;
        int m15839e;
        int i11;
        float cbrt;
        int i12;
        TypedValue typedValue;
        ?? r02 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r42 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        int[][] iArr2 = new int[20][];
        int[] iArr3 = new int[20];
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == r42 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr4 = AbstractC7744a.f31647a;
                ?? obtainAttributes = theme2 == null ? r02.obtainAttributes(attributeSet2, iArr4) : theme2.obtainStyledAttributes(attributeSet2, iArr4, i13, i13);
                int resourceId = obtainAttributes.getResourceId(i13, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f40277a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    r02.getValue(resourceId, typedValue, r42);
                    int i15 = typedValue.type;
                    if (i15 < 28 || i15 > 31) {
                        try {
                            color = m15846a(r02, r02.getXml(resourceId), theme2).getDefaultColor();
                        } catch (Exception unused) {
                            color = obtainAttributes.getColor(i13, -65281);
                        }
                        f8 = !obtainAttributes.hasValue(r42) ? obtainAttributes.getFloat(r42, 1.0f) : obtainAttributes.hasValue(3) ? obtainAttributes.getFloat(3, 1.0f) : 1.0f;
                        float f9 = (Build.VERSION.SDK_INT >= 31 || !obtainAttributes.hasValue(2)) ? obtainAttributes.getFloat(4, -1.0f) : obtainAttributes.getFloat(2, -1.0f);
                        obtainAttributes.recycle();
                        attributeCount = attributeSet2.getAttributeCount();
                        int[] iArr5 = new int[attributeCount];
                        int i16 = 0;
                        for (i8 = 0; i8 < attributeCount; i8++) {
                            int attributeNameResource = attributeSet2.getAttributeNameResource(i8);
                            if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                int i17 = i16 + 1;
                                if (!attributeSet2.getAttributeBooleanValue(i8, false)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr5[i16] = attributeNameResource;
                                i16 = i17;
                            }
                        }
                        int[] trimStateSet = StateSet.trimStateSet(iArr5, i16);
                        z8 = f9 < 0.0f && f9 <= 100.0f;
                        if (f8 == 1.0f || z8) {
                            alpha = (int) ((Color.alpha(color) * f8) + 0.5f);
                            if (alpha >= 0) {
                                i9 = 0;
                            } else {
                                i9 = 255;
                                if (alpha <= 255) {
                                    i9 = alpha;
                                }
                            }
                            if (z8) {
                                iArr = trimStateSet;
                                i10 = depth2;
                            } else {
                                C9553a m15832a = C9553a.m15832a(color);
                                C9564l c9564l = C9564l.f40298k;
                                float f10 = m15832a.f40268b;
                                if (f10 < 1.0d || Math.round(f9) <= 0.0d || Math.round(f9) >= 100.0d) {
                                    iArr = trimStateSet;
                                    i10 = depth2;
                                    m15839e = AbstractC9554b.m15839e(f9);
                                } else {
                                    float f11 = m15832a.f40267a;
                                    float min = f11 < 0.0f ? 0.0f : Math.min(360.0f, f11);
                                    float f12 = f10;
                                    C9553a c9553a = null;
                                    boolean z9 = true;
                                    float f13 = 0.0f;
                                    while (true) {
                                        if (Math.abs(f13 - f10) >= 0.4f) {
                                            float f14 = 1000.0f;
                                            float f15 = 1000.0f;
                                            float f16 = 0.0f;
                                            float f17 = 100.0f;
                                            C9553a c9553a2 = null;
                                            while (true) {
                                                if (Math.abs(f16 - f17) <= 0.01f) {
                                                    iArr = trimStateSet;
                                                    i10 = depth2;
                                                    break;
                                                }
                                                float f18 = ((f17 - f16) / 2.0f) + f16;
                                                iArr = trimStateSet;
                                                int m15834c = C9553a.m15833b(f18, f12, min).m15834c(C9564l.f40298k);
                                                float m15840f = AbstractC9554b.m15840f(Color.red(m15834c));
                                                float m15840f2 = AbstractC9554b.m15840f(Color.green(m15834c));
                                                float m15840f3 = AbstractC9554b.m15840f(Color.blue(m15834c));
                                                float[] fArr = AbstractC9554b.f40276d[1];
                                                float f19 = ((m15840f3 * fArr[2]) + ((m15840f2 * fArr[1]) + (m15840f * fArr[0]))) / 100.0f;
                                                if (f19 <= 0.008856452f) {
                                                    cbrt = f19 * 903.2963f;
                                                    i11 = m15834c;
                                                } else {
                                                    i11 = m15834c;
                                                    cbrt = (((float) Math.cbrt(f19)) * 116.0f) - 16.0f;
                                                }
                                                float abs = Math.abs(f9 - cbrt);
                                                if (abs < 0.2f) {
                                                    C9553a m15832a2 = C9553a.m15832a(i11);
                                                    C9553a m15833b = C9553a.m15833b(m15832a2.f40269c, m15832a2.f40268b, min);
                                                    float f20 = m15832a2.f40270d - m15833b.f40270d;
                                                    float f21 = m15832a2.f40271e - m15833b.f40271e;
                                                    float f22 = m15832a2.f40272f - m15833b.f40272f;
                                                    i10 = depth2;
                                                    float pow = (float) (Math.pow(Math.sqrt((f22 * f22) + (f21 * f21) + (f20 * f20)), 0.63d) * 1.41d);
                                                    if (pow <= 1.0f) {
                                                        f15 = pow;
                                                        f14 = abs;
                                                        c9553a2 = m15832a2;
                                                    }
                                                } else {
                                                    i10 = depth2;
                                                }
                                                if (f14 == 0.0f && f15 == 0.0f) {
                                                    break;
                                                }
                                                if (cbrt < f9) {
                                                    f16 = f18;
                                                } else {
                                                    f17 = f18;
                                                }
                                                trimStateSet = iArr;
                                                depth2 = i10;
                                            }
                                            C9553a c9553a3 = c9553a2;
                                            if (!z9) {
                                                if (c9553a3 == null) {
                                                    f10 = f12;
                                                } else {
                                                    c9553a = c9553a3;
                                                    f13 = f12;
                                                }
                                                f12 = ((f10 - f13) / 2.0f) + f13;
                                                trimStateSet = iArr;
                                                depth2 = i10;
                                            } else {
                                                if (c9553a3 != null) {
                                                    m15839e = c9553a3.m15834c(c9564l);
                                                    break;
                                                }
                                                f12 = ((f10 - f13) / 2.0f) + f13;
                                                trimStateSet = iArr;
                                                depth2 = i10;
                                                z9 = false;
                                            }
                                        } else {
                                            iArr = trimStateSet;
                                            i10 = depth2;
                                            m15839e = c9553a == null ? AbstractC9554b.m15839e(f9) : c9553a.m15834c(c9564l);
                                        }
                                    }
                                }
                                color = m15839e;
                            }
                            color = (16777215 & color) | (i9 << 24);
                        } else {
                            iArr = trimStateSet;
                            i10 = depth2;
                        }
                        i12 = i14 + 1;
                        if (i12 > iArr3.length) {
                            int[] iArr6 = new int[i14 <= 4 ? 8 : i14 * 2];
                            System.arraycopy(iArr3, 0, iArr6, 0, i14);
                            iArr3 = iArr6;
                        }
                        iArr3[i14] = color;
                        if (i12 > iArr2.length) {
                            ?? r12 = (Object[]) Array.newInstance(iArr2.getClass().getComponentType(), i14 > 4 ? i14 * 2 : 8);
                            System.arraycopy(iArr2, 0, r12, 0, i14);
                            iArr2 = r12;
                        }
                        iArr2[i14] = iArr;
                        iArr2 = iArr2;
                        attributeSet2 = attributeSet;
                        theme2 = theme;
                        i14 = i12;
                        depth2 = i10;
                        r42 = 1;
                        i13 = 0;
                        r02 = resources;
                    }
                }
                color = obtainAttributes.getColor(i13, -65281);
                if (!obtainAttributes.hasValue(r42)) {
                }
                if (Build.VERSION.SDK_INT >= 31) {
                }
                obtainAttributes.recycle();
                attributeCount = attributeSet2.getAttributeCount();
                int[] iArr52 = new int[attributeCount];
                int i162 = 0;
                while (i8 < attributeCount) {
                }
                int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i162);
                if (f9 < 0.0f) {
                }
                if (f8 == 1.0f) {
                }
                alpha = (int) ((Color.alpha(color) * f8) + 0.5f);
                if (alpha >= 0) {
                }
                if (z8) {
                }
                color = (16777215 & color) | (i9 << 24);
                i12 = i14 + 1;
                if (i12 > iArr3.length) {
                }
                iArr3[i14] = color;
                if (i12 > iArr2.length) {
                }
                iArr2[i14] = iArr;
                iArr2 = iArr2;
                attributeSet2 = attributeSet;
                theme2 = theme;
                i14 = i12;
                depth2 = i10;
                r42 = 1;
                i13 = 0;
                r02 = resources;
            } else {
                r02 = resources;
                attributeSet2 = attributeSet;
                theme2 = theme;
                depth2 = depth2;
                r42 = 1;
                i13 = 0;
            }
        }
        int[] iArr7 = new int[i14];
        int[][] iArr8 = new int[i14][];
        System.arraycopy(iArr3, 0, iArr7, 0, i14);
        System.arraycopy(iArr2, 0, iArr8, 0, i14);
        return new ColorStateList(iArr8, iArr7);
    }
}
