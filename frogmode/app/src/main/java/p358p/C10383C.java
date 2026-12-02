package p358p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.frogmode.skeleton.R;
import p029D2.C0585z;
import p085J7.AbstractC1965l;
import p248c5.AbstractC6537b;
import p417w1.InterfaceC11720k;

/* renamed from: p.C */
/* loaded from: classes3.dex */
public final class C10383C extends RadioButton implements InterfaceC11720k {

    /* renamed from: m */
    public final C10477s f44285m;

    /* renamed from: n */
    public final C0585z f44286n;

    /* renamed from: o */
    public final C10424X f44287o;

    /* renamed from: p */
    public C10485w f44288p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10383C(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        AbstractC10415S0.m16697a(context);
        AbstractC10413R0.m16692a(this, getContext());
        C10477s c10477s = new C10477s(this);
        this.f44285m = c10477s;
        c10477s.m16789c(attributeSet, R.attr.radioButtonStyle);
        C0585z c0585z = new C0585z(this);
        this.f44286n = c0585z;
        c0585z.m1439f(attributeSet, R.attr.radioButtonStyle);
        C10424X c10424x = new C10424X(this);
        this.f44287o = c10424x;
        c10424x.m16715f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().m16796a(attributeSet, R.attr.radioButtonStyle);
    }

    private C10485w getEmojiTextViewHelper() {
        if (this.f44288p == null) {
            this.f44288p = new C10485w(this);
        }
        return this.f44288p;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0585z c0585z = this.f44286n;
        if (c0585z != null) {
            c0585z.m1435b();
        }
        C10424X c10424x = this.f44287o;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44286n;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44286n;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C10477s c10477s = this.f44285m;
        if (c10477s != null) {
            return c10477s.f44551a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C10477s c10477s = this.f44285m;
        if (c10477s != null) {
            return c10477s.f44552b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f44287o.m16713d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f44287o.m16714e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().m16797b(z8);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44286n;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44286n;
        if (c0585z != null) {
            c0585z.m1442i(i8);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C10477s c10477s = this.f44285m;
        if (c10477s != null) {
            if (c10477s.f44555e) {
                c10477s.f44555e = false;
            } else {
                c10477s.f44555e = true;
                c10477s.m16787a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44287o;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44287o;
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
        C0585z c0585z = this.f44286n;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44286n;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C10477s c10477s = this.f44285m;
        if (c10477s != null) {
            c10477s.f44551a = colorStateList;
            c10477s.f44553c = true;
            c10477s.m16787a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C10477s c10477s = this.f44285m;
        if (c10477s != null) {
            c10477s.f44552b = mode;
            c10477s.f44554d = true;
            c10477s.m16787a();
        }
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10424X c10424x = this.f44287o;
        c10424x.m16720k(colorStateList);
        c10424x.m16712b();
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10424X c10424x = this.f44287o;
        c10424x.m16721l(mode);
        c10424x.m16712b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i8) {
        setButtonDrawable(AbstractC6537b.m11485D(getContext(), i8));
    }
}
