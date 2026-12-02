package p358p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.frogmode.skeleton.R;
import p029D2.C0585z;
import p244c1.AbstractC6456k;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p335m2.C10127h;
import p394t1.AbstractC10914J;
import p417w1.InterfaceC11720k;

/* renamed from: p.r */
/* loaded from: classes3.dex */
public final class C10475r extends CheckedTextView implements InterfaceC11720k {

    /* renamed from: m */
    public final C10477s f44535m;

    /* renamed from: n */
    public final C0585z f44536n;

    /* renamed from: o */
    public final C10424X f44537o;

    /* renamed from: p */
    public C10485w f44538p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0085 A[Catch: all -> 0x0064, TryCatch #1 {all -> 0x0064, blocks: (B:3:0x004b, B:5:0x0052, B:8:0x0058, B:9:0x007e, B:11:0x0085, B:12:0x008c, B:14:0x0093, B:21:0x0067, B:23:0x006d, B:25:0x0073), top: B:2:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0093 A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #1 {all -> 0x0064, blocks: (B:3:0x004b, B:5:0x0052, B:8:0x0058, B:9:0x007e, B:11:0x0085, B:12:0x008c, B:14:0x0093, B:21:0x0067, B:23:0x006d, B:25:0x0073), top: B:2:0x004b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10475r(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        AbstractC10415S0.m16697a(context);
        AbstractC10413R0.m16692a(this, getContext());
        C10424X c10424x = new C10424X(this);
        this.f44537o = c10424x;
        c10424x.m16715f(attributeSet, R.attr.checkedTextViewStyle);
        c10424x.m16712b();
        C0585z c0585z = new C0585z(this);
        this.f44536n = c0585z;
        c0585z.m1439f(attributeSet, R.attr.checkedTextViewStyle);
        this.f44535m = new C10477s(this);
        Context context2 = getContext();
        int[] iArr = AbstractC7721a.f31578l;
        C10127h m16219C = C10127h.m16219C(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        AbstractC10914J.m17773g(this, getContext(), iArr, attributeSet, (TypedArray) m16219C.f43375o, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(AbstractC6537b.m11485D(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(m16219C.m16243v(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(AbstractC10464l0.m16777b(typedArray.getInt(3, -1), null));
                }
                m16219C.m16223D();
                getEmojiTextViewHelper().m16796a(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(AbstractC6537b.m11485D(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            m16219C.m16223D();
            getEmojiTextViewHelper().m16796a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            m16219C.m16223D();
            throw th;
        }
    }

    private C10485w getEmojiTextViewHelper() {
        if (this.f44538p == null) {
            this.f44538p = new C10485w(this);
        }
        return this.f44538p;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C10424X c10424x = this.f44537o;
        if (c10424x != null) {
            c10424x.m16712b();
        }
        C0585z c0585z = this.f44536n;
        if (c0585z != null) {
            c0585z.m1435b();
        }
        C10477s c10477s = this.f44535m;
        if (c10477s != null) {
            c10477s.m16788b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC6456k.m11116E(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44536n;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44536n;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C10477s c10477s = this.f44535m;
        if (c10477s != null) {
            return c10477s.f44551a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C10477s c10477s = this.f44535m;
        if (c10477s != null) {
            return c10477s.f44552b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f44537o.m16713d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f44537o.m16714e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC6537b.m11490I(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().m16797b(z8);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44536n;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44536n;
        if (c0585z != null) {
            c0585z.m1442i(i8);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C10477s c10477s = this.f44535m;
        if (c10477s != null) {
            if (c10477s.f44555e) {
                c10477s.f44555e = false;
            } else {
                c10477s.f44555e = true;
                c10477s.m16788b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44537o;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44537o;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0585z c0585z = this.f44536n;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44536n;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C10477s c10477s = this.f44535m;
        if (c10477s != null) {
            c10477s.f44551a = colorStateList;
            c10477s.f44553c = true;
            c10477s.m16788b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C10477s c10477s = this.f44535m;
        if (c10477s != null) {
            c10477s.f44552b = mode;
            c10477s.f44554d = true;
            c10477s.m16788b();
        }
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10424X c10424x = this.f44537o;
        c10424x.m16720k(colorStateList);
        c10424x.m16712b();
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10424X c10424x = this.f44537o;
        c10424x.m16721l(mode);
        c10424x.m16712b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C10424X c10424x = this.f44537o;
        if (c10424x != null) {
            c10424x.m16716g(context, i8);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i8) {
        setCheckMarkDrawable(AbstractC6537b.m11485D(getContext(), i8));
    }
}
