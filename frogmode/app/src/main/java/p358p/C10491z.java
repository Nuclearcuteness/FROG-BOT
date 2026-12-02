package p358p;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import p029D2.C0585z;
import p248c5.AbstractC6537b;
import p335m2.C10127h;
import p417w1.InterfaceC11720k;

/* renamed from: p.z */
/* loaded from: classes3.dex */
public final class C10491z extends MultiAutoCompleteTextView implements InterfaceC11720k {

    /* renamed from: p */
    public static final int[] f44602p = {R.attr.popupBackground};

    /* renamed from: m */
    public final C0585z f44603m;

    /* renamed from: n */
    public final C10424X f44604n;

    /* renamed from: o */
    public final C10381B f44605o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10491z(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.frogmode.skeleton.R.attr.autoCompleteTextViewStyle);
        AbstractC10415S0.m16697a(context);
        AbstractC10413R0.m16692a(this, getContext());
        C10127h m16219C = C10127h.m16219C(getContext(), attributeSet, f44602p, com.frogmode.skeleton.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) m16219C.f43375o).hasValue(0)) {
            setDropDownBackgroundDrawable(m16219C.m16244w(0));
        }
        m16219C.m16223D();
        C0585z c0585z = new C0585z(this);
        this.f44603m = c0585z;
        c0585z.m1439f(attributeSet, com.frogmode.skeleton.R.attr.autoCompleteTextViewStyle);
        C10424X c10424x = new C10424X(this);
        this.f44604n = c10424x;
        c10424x.m16715f(attributeSet, com.frogmode.skeleton.R.attr.autoCompleteTextViewStyle);
        c10424x.m16712b();
        C10381B c10381b = new C10381B(this);
        this.f44605o = c10381b;
        c10381b.mo16643b(attributeSet, com.frogmode.skeleton.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener m16642a = c10381b.m16642a(keyListener);
        if (m16642a == keyListener) {
            return;
        }
        super.setKeyListener(m16642a);
        setRawInputType(inputType);
        setFocusable(isFocusable);
        setClickable(isClickable);
        setLongClickable(isLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0585z c0585z = this.f44603m;
        if (c0585z != null) {
            c0585z.m1435b();
        }
        C10424X c10424x = this.f44604n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44603m;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44603m;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f44604n.m16713d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f44604n.m16714e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC6537b.m11490I(onCreateInputConnection, editorInfo, this);
        return this.f44605o.m16644c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44603m;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44603m;
        if (c0585z != null) {
            c0585z.m1442i(i8);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44604n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44604n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i8) {
        setDropDownBackgroundDrawable(AbstractC6537b.m11485D(getContext(), i8));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        this.f44605o.m16645d(z8);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f44605o.m16642a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0585z c0585z = this.f44603m;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44603m;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10424X c10424x = this.f44604n;
        c10424x.m16720k(colorStateList);
        c10424x.m16712b();
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10424X c10424x = this.f44604n;
        c10424x.m16721l(mode);
        c10424x.m16712b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C10424X c10424x = this.f44604n;
        if (c10424x != null) {
            c10424x.m16716g(context, i8);
        }
    }
}
