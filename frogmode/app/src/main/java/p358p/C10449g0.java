package p358p;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p304j$.util.concurrent.ConcurrentHashMap;
import p349o.AbstractC10303E;

/* renamed from: p.g0 */
/* loaded from: classes3.dex */
public final class C10449g0 {

    /* renamed from: l */
    public static final RectF f44455l = new RectF();

    /* renamed from: m */
    public static final ConcurrentHashMap f44456m = new ConcurrentHashMap();

    /* renamed from: a */
    public int f44457a = 0;

    /* renamed from: b */
    public boolean f44458b = false;

    /* renamed from: c */
    public float f44459c = -1.0f;

    /* renamed from: d */
    public float f44460d = -1.0f;

    /* renamed from: e */
    public float f44461e = -1.0f;

    /* renamed from: f */
    public int[] f44462f = new int[0];

    /* renamed from: g */
    public boolean f44463g = false;

    /* renamed from: h */
    public TextPaint f44464h;

    /* renamed from: i */
    public final TextView f44465i;

    /* renamed from: j */
    public final Context f44466j;

    /* renamed from: k */
    public final C10446f0 f44467k;

    public C10449g0(TextView textView) {
        this.f44465i = textView;
        this.f44466j = textView.getContext();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            this.f44467k = new C10443e0();
        } else if (i8 >= 23) {
            this.f44467k = new C10440d0();
        } else {
            this.f44467k = new C10446f0();
        }
    }

    /* renamed from: b */
    public static int[] m16737b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i8 : iArr) {
                if (i8 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i8)) < 0) {
                    arrayList.add(Integer.valueOf(i8));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i9 = 0; i9 < size; i9++) {
                    iArr2[i9] = ((Integer) arrayList.get(i9)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* renamed from: d */
    public static Method m16738d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f44456m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method != null || (method = TextView.class.getDeclaredMethod(str, null)) == null) {
                return method;
            }
            method.setAccessible(true);
            concurrentHashMap.put(str, method);
            return method;
        } catch (Exception e3) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e3);
            return null;
        }
    }

    /* renamed from: e */
    public static Object m16739e(Object obj, String str, Object obj2) {
        try {
            return m16738d(str).invoke(obj, null);
        } catch (Exception e3) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e3);
            return obj2;
        }
    }

    /* renamed from: a */
    public final void m16740a() {
        if (m16742f()) {
            if (this.f44458b) {
                if (this.f44465i.getMeasuredHeight() <= 0 || this.f44465i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f44467k.mo16733b(this.f44465i) ? 1048576 : (this.f44465i.getMeasuredWidth() - this.f44465i.getTotalPaddingLeft()) - this.f44465i.getTotalPaddingRight();
                int height = (this.f44465i.getHeight() - this.f44465i.getCompoundPaddingBottom()) - this.f44465i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f44455l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float m16741c = m16741c(rectF);
                        if (m16741c != this.f44465i.getTextSize()) {
                            m16743g(0, m16741c);
                        }
                    } finally {
                    }
                }
            }
            this.f44458b = true;
        }
    }

    /* renamed from: c */
    public final int m16741c(RectF rectF) {
        int i8;
        CharSequence charSequence;
        StaticLayout staticLayout;
        CharSequence transformation;
        int length = this.f44462f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i9 = length - 1;
        int i10 = 1;
        int i11 = 0;
        while (i10 <= i9) {
            int i12 = (i10 + i9) / 2;
            int i13 = this.f44462f[i12];
            TextView textView = this.f44465i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            CharSequence charSequence2 = (transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null) ? text : transformation;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f44464h;
            if (textPaint == null) {
                this.f44464h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f44464h.set(textView.getPaint());
            this.f44464h.setTextSize(i13);
            Layout.Alignment alignment = (Layout.Alignment) m16739e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            int round = Math.round(rectF.right);
            if (Build.VERSION.SDK_INT >= 23) {
                staticLayout = AbstractC10437c0.m16727a(charSequence2, alignment, round, maxLines, this.f44465i, this.f44464h, this.f44467k);
                i8 = maxLines;
                charSequence = charSequence2;
            } else {
                i8 = maxLines;
                charSequence = charSequence2;
                staticLayout = new StaticLayout(charSequence, this.f44464h, round, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
            }
            if ((i8 == -1 || (staticLayout.getLineCount() <= i8 && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == charSequence.length())) && staticLayout.getHeight() <= rectF.bottom) {
                int i14 = i12 + 1;
                i11 = i10;
                i10 = i14;
            } else {
                i11 = i12 - 1;
                i9 = i11;
            }
        }
        return this.f44462f[i11];
    }

    /* renamed from: f */
    public final boolean m16742f() {
        return m16746j() && this.f44457a != 0;
    }

    /* renamed from: g */
    public final void m16743g(int i8, float f8) {
        Context context = this.f44466j;
        float applyDimension = TypedValue.applyDimension(i8, f8, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f44465i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f44458b = false;
                try {
                    Method m16738d = m16738d("nullLayouts");
                    if (m16738d != null) {
                        m16738d.invoke(textView, null);
                    }
                } catch (Exception e3) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e3);
                }
                if (isInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    /* renamed from: h */
    public final boolean m16744h() {
        if (m16746j() && this.f44457a == 1) {
            if (!this.f44463g || this.f44462f.length == 0) {
                int floor = ((int) Math.floor((this.f44461e - this.f44460d) / this.f44459c)) + 1;
                int[] iArr = new int[floor];
                for (int i8 = 0; i8 < floor; i8++) {
                    iArr[i8] = Math.round((i8 * this.f44459c) + this.f44460d);
                }
                this.f44462f = m16737b(iArr);
            }
            this.f44458b = true;
        } else {
            this.f44458b = false;
        }
        return this.f44458b;
    }

    /* renamed from: i */
    public final boolean m16745i() {
        boolean z8 = this.f44462f.length > 0;
        this.f44463g = z8;
        if (z8) {
            this.f44457a = 1;
            this.f44460d = r0[0];
            this.f44461e = r0[r1 - 1];
            this.f44459c = -1.0f;
        }
        return z8;
    }

    /* renamed from: j */
    public final boolean m16746j() {
        return !(this.f44465i instanceof C10483v);
    }

    /* renamed from: k */
    public final void m16747k(float f8, float f9, float f10) {
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException(AbstractC10303E.m16469w("Minimum auto-size text size (", f8, "px) is less or equal to (0px)"));
        }
        if (f9 <= f8) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f9 + "px) is less or equal to minimum auto-size text size (" + f8 + "px)");
        }
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException(AbstractC10303E.m16469w("The auto-size step granularity (", f10, "px) is less or equal to (0px)"));
        }
        this.f44457a = 1;
        this.f44460d = f8;
        this.f44461e = f9;
        this.f44459c = f10;
        this.f44463g = false;
    }
}
