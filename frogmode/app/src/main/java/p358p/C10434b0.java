package p358p;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.chromium.net.C10375b;
import p029D2.C0585z;
import p085J7.AbstractC1965l;
import p244c1.AbstractC6456k;
import p248c5.AbstractC6537b;
import p307j1.AbstractC8894f;
import p333m0.AbstractC10102f;
import p334m1.AbstractC10113e;
import p378r1.AbstractC10748b;
import p378r1.C10747a;
import p394t1.AbstractC10968t;
import p409v1.AbstractC11451d;
import p417w1.InterfaceC11720k;

/* renamed from: p.b0 */
/* loaded from: classes3.dex */
public class C10434b0 extends TextView implements InterfaceC11720k {

    /* renamed from: m */
    public final C0585z f44414m;

    /* renamed from: n */
    public final C10424X f44415n;

    /* renamed from: o */
    public final C10381B f44416o;

    /* renamed from: p */
    public C10485w f44417p;

    /* renamed from: q */
    public boolean f44418q;

    /* renamed from: r */
    public C10375b f44419r;

    /* renamed from: s */
    public Future f44420s;

    public C10434b0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C10485w getEmojiTextViewHelper() {
        if (this.f44417p == null) {
            this.f44417p = new C10485w(this);
        }
        return this.f44417p;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0585z c0585z = this.f44414m;
        if (c0585z != null) {
            c0585z.m1435b();
        }
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    /* renamed from: g */
    public final void m16726g() {
        Future future = this.f44420s;
        if (future == null) {
            return;
        }
        try {
            this.f44420s = null;
            if (future.get() != null) {
                throw new ClassCastException();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            AbstractC6456k.m11133p(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC10462k1.f44507c) {
            return super.getAutoSizeMaxTextSize();
        }
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            return Math.round(c10424x.f44397i.f44461e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC10462k1.f44507c) {
            return super.getAutoSizeMinTextSize();
        }
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            return Math.round(c10424x.f44397i.f44460d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC10462k1.f44507c) {
            return super.getAutoSizeStepGranularity();
        }
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            return Math.round(c10424x.f44397i.f44459c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC10462k1.f44507c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C10424X c10424x = this.f44415n;
        return c10424x != null ? c10424x.f44397i.f44462f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC10462k1.f44507c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            return c10424x.f44397i.f44457a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC6456k.m11116E(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC10426Y getSuperCaller() {
        if (this.f44419r == null) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 34) {
                this.f44419r = new C10431a0(this);
            } else if (i8 >= 28) {
                this.f44419r = new C10428Z(this);
            } else if (i8 >= 26) {
                this.f44419r = new C10375b(3, this);
            }
        }
        return this.f44419r;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44414m;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44414m;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f44415n.m16713d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f44415n.m16714e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m16726g();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C10381B c10381b;
        if (Build.VERSION.SDK_INT >= 28 || (c10381b = this.f44416o) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c10381b.f44283c;
        return textClassifier == null ? AbstractC10414S.m16696a((TextView) c10381b.f44282b) : textClassifier;
    }

    public C10747a getTextMetricsParamsCompat() {
        return AbstractC6456k.m11133p(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f44415n.getClass();
        if (Build.VERSION.SDK_INT < 30 && onCreateInputConnection != null) {
            AbstractC11451d.m18683a(editorInfo, getText());
        }
        AbstractC6537b.m11490I(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 || i8 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        C10424X c10424x = this.f44415n;
        if (c10424x == null || AbstractC10462k1.f44507c) {
            return;
        }
        c10424x.f44397i.m16740a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i8, int i9) {
        m16726g();
        super.onMeasure(i8, i9);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        super.onTextChanged(charSequence, i8, i9, i10);
        C10424X c10424x = this.f44415n;
        if (c10424x == null || AbstractC10462k1.f44507c) {
            return;
        }
        C10449g0 c10449g0 = c10424x.f44397i;
        if (c10449g0.m16742f()) {
            c10449g0.m16740a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().m16797b(z8);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i8, int i9, int i10, int i11) {
        if (AbstractC10462k1.f44507c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i8, i9, i10, i11);
            return;
        }
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16717h(i8, i9, i10, i11);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i8) {
        if (AbstractC10462k1.f44507c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i8);
            return;
        }
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16718i(iArr, i8);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i8) {
        if (AbstractC10462k1.f44507c) {
            super.setAutoSizeTextTypeWithDefaults(i8);
            return;
        }
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16719j(i8);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44414m;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44414m;
        if (c0585z != null) {
            c0585z.m1442i(i8);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC6456k.m11117F(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        getEmojiTextViewHelper().m16798c(z8);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((AbstractC1965l) getEmojiTextViewHelper().f44579b.f1553n).mo2139t(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i8) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo16638t(i8);
        } else {
            AbstractC6456k.m11138v(this, i8);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i8) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo16634l(i8);
        } else {
            AbstractC6456k.m11139w(this, i8);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i8) {
        AbstractC6456k.m11140x(this, i8);
    }

    public void setPrecomputedText(AbstractC10748b abstractC10748b) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        AbstractC6456k.m11133p(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0585z c0585z = this.f44414m;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44414m;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10424X c10424x = this.f44415n;
        c10424x.m16720k(colorStateList);
        c10424x.m16712b();
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10424X c10424x = this.f44415n;
        c10424x.m16721l(mode);
        c10424x.m16712b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16716g(context, i8);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C10381B c10381b;
        if (Build.VERSION.SDK_INT >= 28 || (c10381b = this.f44416o) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c10381b.f44283c = textClassifier;
        }
    }

    public void setTextFuture(Future<AbstractC10748b> future) {
        this.f44420s = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C10747a c10747a) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c10747a.f45711b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i8 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i8 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i8 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i8 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i8 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i8 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i8 = 7;
            }
        }
        setTextDirection(i8);
        int i9 = Build.VERSION.SDK_INT;
        TextPaint textPaint = c10747a.f45710a;
        if (i9 >= 23) {
            getPaint().set(textPaint);
            AbstractC8894f.m14775k(this, c10747a.f45712c);
            AbstractC8894f.m14778n(this, c10747a.f45713d);
        } else {
            float textScaleX = textPaint.getTextScaleX();
            getPaint().set(textPaint);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i8, float f8) {
        boolean z8 = AbstractC10462k1.f44507c;
        if (z8) {
            super.setTextSize(i8, f8);
            return;
        }
        C10424X c10424x = this.f44415n;
        if (c10424x == null || z8) {
            return;
        }
        C10449g0 c10449g0 = c10424x.f44397i;
        if (c10449g0.m16742f()) {
            return;
        }
        c10449g0.m16743g(i8, f8);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i8) {
        Typeface typeface2;
        if (this.f44418q) {
            return;
        }
        if (typeface == null || i8 <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            AbstractC10102f abstractC10102f = AbstractC10113e.f43297a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typeface2 = Typeface.create(typeface, i8);
        }
        this.f44418q = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i8);
        } finally {
            this.f44418q = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10434b0(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        AbstractC10415S0.m16697a(context);
        this.f44418q = false;
        this.f44419r = null;
        AbstractC10413R0.m16692a(this, getContext());
        C0585z c0585z = new C0585z(this);
        this.f44414m = c0585z;
        c0585z.m1439f(attributeSet, i8);
        C10424X c10424x = new C10424X(this);
        this.f44415n = c10424x;
        c10424x.m16715f(attributeSet, i8);
        c10424x.m16712b();
        C10381B c10381b = new C10381B();
        c10381b.f44282b = this;
        this.f44416o = c10381b;
        getEmojiTextViewHelper().m16796a(attributeSet, i8);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i8, float f8) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 34) {
            getSuperCaller().mo16610D(i8, f8);
        } else if (i9 >= 34) {
            AbstractC10968t.m17891d(this, i8, f8);
        } else {
            AbstractC6456k.m11140x(this, Math.round(TypedValue.applyDimension(i8, f8, getResources().getDisplayMetrics())));
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i8, int i9, int i10, int i11) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i8 != 0 ? AbstractC6537b.m11485D(context, i8) : null, i9 != 0 ? AbstractC6537b.m11485D(context, i9) : null, i10 != 0 ? AbstractC6537b.m11485D(context, i10) : null, i11 != 0 ? AbstractC6537b.m11485D(context, i11) : null);
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i8, int i9, int i10, int i11) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i8 != 0 ? AbstractC6537b.m11485D(context, i8) : null, i9 != 0 ? AbstractC6537b.m11485D(context, i9) : null, i10 != 0 ? AbstractC6537b.m11485D(context, i10) : null, i11 != 0 ? AbstractC6537b.m11485D(context, i11) : null);
        C10424X c10424x = this.f44415n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }
}
