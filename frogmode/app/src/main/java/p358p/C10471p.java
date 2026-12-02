package p358p;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.frogmode.skeleton.R;
import p029D2.C0585z;
import p085J7.AbstractC1965l;
import p244c1.AbstractC6456k;
import p417w1.InterfaceC11720k;

/* renamed from: p.p */
/* loaded from: classes3.dex */
public final class C10471p extends Button implements InterfaceC11720k {

    /* renamed from: m */
    public final C0585z f44525m;

    /* renamed from: n */
    public final C10424X f44526n;

    /* renamed from: o */
    public C10485w f44527o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10471p(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        AbstractC10415S0.m16697a(context);
        AbstractC10413R0.m16692a(this, getContext());
        C0585z c0585z = new C0585z(this);
        this.f44525m = c0585z;
        c0585z.m1439f(attributeSet, R.attr.buttonStyle);
        C10424X c10424x = new C10424X(this);
        this.f44526n = c10424x;
        c10424x.m16715f(attributeSet, R.attr.buttonStyle);
        c10424x.m16712b();
        getEmojiTextViewHelper().m16796a(attributeSet, R.attr.buttonStyle);
    }

    private C10485w getEmojiTextViewHelper() {
        if (this.f44527o == null) {
            this.f44527o = new C10485w(this);
        }
        return this.f44527o;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0585z c0585z = this.f44525m;
        if (c0585z != null) {
            c0585z.m1435b();
        }
        C10424X c10424x = this.f44526n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC10462k1.f44507c) {
            return super.getAutoSizeMaxTextSize();
        }
        C10424X c10424x = this.f44526n;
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
        C10424X c10424x = this.f44526n;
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
        C10424X c10424x = this.f44526n;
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
        C10424X c10424x = this.f44526n;
        return c10424x != null ? c10424x.f44397i.f44462f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC10462k1.f44507c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C10424X c10424x = this.f44526n;
        if (c10424x != null) {
            return c10424x.f44397i.f44457a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC6456k.m11116E(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44525m;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44525m;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f44526n.m16713d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f44526n.m16714e();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        C10424X c10424x = this.f44526n;
        if (c10424x == null || AbstractC10462k1.f44507c) {
            return;
        }
        c10424x.f44397i.m16740a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        super.onTextChanged(charSequence, i8, i9, i10);
        C10424X c10424x = this.f44526n;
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
        C10424X c10424x = this.f44526n;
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
        C10424X c10424x = this.f44526n;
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
        C10424X c10424x = this.f44526n;
        if (c10424x != null) {
            c10424x.m16719j(i8);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44525m;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44525m;
        if (c0585z != null) {
            c0585z.m1442i(i8);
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

    public void setSupportAllCaps(boolean z8) {
        C10424X c10424x = this.f44526n;
        if (c10424x != null) {
            c10424x.f44389a.setAllCaps(z8);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0585z c0585z = this.f44525m;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44525m;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10424X c10424x = this.f44526n;
        c10424x.m16720k(colorStateList);
        c10424x.m16712b();
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10424X c10424x = this.f44526n;
        c10424x.m16721l(mode);
        c10424x.m16712b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C10424X c10424x = this.f44526n;
        if (c10424x != null) {
            c10424x.m16716g(context, i8);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i8, float f8) {
        boolean z8 = AbstractC10462k1.f44507c;
        if (z8) {
            super.setTextSize(i8, f8);
            return;
        }
        C10424X c10424x = this.f44526n;
        if (c10424x == null || z8) {
            return;
        }
        C10449g0 c10449g0 = c10424x.f44397i;
        if (c10449g0.m16742f()) {
            return;
        }
        c10449g0.m16743g(i8, f8);
    }
}
