package p358p;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import p029D2.C0585z;
import p085J7.AbstractC1965l;
import p417w1.InterfaceC11720k;

/* renamed from: p.h0 */
/* loaded from: classes3.dex */
public final class C10452h0 extends ToggleButton implements InterfaceC11720k {

    /* renamed from: m */
    public final C0585z f44477m;

    /* renamed from: n */
    public final C10424X f44478n;

    /* renamed from: o */
    public C10485w f44479o;

    public C10452h0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        AbstractC10413R0.m16692a(this, getContext());
        C0585z c0585z = new C0585z(this);
        this.f44477m = c0585z;
        c0585z.m1439f(attributeSet, R.attr.buttonStyleToggle);
        C10424X c10424x = new C10424X(this);
        this.f44478n = c10424x;
        c10424x.m16715f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().m16796a(attributeSet, R.attr.buttonStyleToggle);
    }

    private C10485w getEmojiTextViewHelper() {
        if (this.f44479o == null) {
            this.f44479o = new C10485w(this);
        }
        return this.f44479o;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0585z c0585z = this.f44477m;
        if (c0585z != null) {
            c0585z.m1435b();
        }
        C10424X c10424x = this.f44478n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44477m;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44477m;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f44478n.m16713d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f44478n.m16714e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().m16797b(z8);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44477m;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44477m;
        if (c0585z != null) {
            c0585z.m1442i(i8);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44478n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44478n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    public void setEmojiCompatEnabled(boolean z8) {
        getEmojiTextViewHelper().m16798c(z8);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((AbstractC1965l) getEmojiTextViewHelper().f44579b.f1553n).mo2139t(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0585z c0585z = this.f44477m;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44477m;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10424X c10424x = this.f44478n;
        c10424x.m16720k(colorStateList);
        c10424x.m16712b();
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10424X c10424x = this.f44478n;
        c10424x.m16721l(mode);
        c10424x.m16712b();
    }
}
