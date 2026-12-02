package p358p;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import org.chromium.net.C10375b;
import p029D2.C0585z;
import p244c1.AbstractC6456k;
import p248c5.AbstractC6537b;
import p394t1.AbstractC10914J;
import p394t1.C10936d;
import p394t1.C10940f;
import p394t1.InterfaceC10934c;
import p394t1.InterfaceC10958o;
import p396t3.C11053Y0;
import p409v1.AbstractC11451d;
import p409v1.C11452e;
import p409v1.C11453f;
import p417w1.C11719j;
import p417w1.InterfaceC11720k;

/* renamed from: p.v */
/* loaded from: classes3.dex */
public class C10483v extends EditText implements InterfaceC10958o, InterfaceC11720k {

    /* renamed from: m */
    public final C0585z f44572m;

    /* renamed from: n */
    public final C10424X f44573n;

    /* renamed from: o */
    public final C10381B f44574o;

    /* renamed from: p */
    public final C11719j f44575p;

    /* renamed from: q */
    public final C10381B f44576q;

    /* renamed from: r */
    public C10481u f44577r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10483v(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        AbstractC10415S0.m16697a(context);
        AbstractC10413R0.m16692a(this, getContext());
        C0585z c0585z = new C0585z(this);
        this.f44572m = c0585z;
        c0585z.m1439f(attributeSet, R.attr.editTextStyle);
        C10424X c10424x = new C10424X(this);
        this.f44573n = c10424x;
        c10424x.m16715f(attributeSet, R.attr.editTextStyle);
        c10424x.m16712b();
        C10381B c10381b = new C10381B();
        c10381b.f44282b = this;
        this.f44574o = c10381b;
        this.f44575p = new C11719j();
        C10381B c10381b2 = new C10381B(this);
        this.f44576q = c10381b2;
        c10381b2.mo16643b(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener m16642a = c10381b2.m16642a(keyListener);
        if (m16642a == keyListener) {
            return;
        }
        super.setKeyListener(m16642a);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
        super.setClickable(isClickable);
        super.setLongClickable(isLongClickable);
    }

    private C10481u getSuperCaller() {
        if (this.f44577r == null) {
            this.f44577r = new C10481u(this);
        }
        return this.f44577r;
    }

    @Override // p394t1.InterfaceC10958o
    /* renamed from: a */
    public final C10940f mo16795a(C10940f c10940f) {
        this.f44575p.getClass();
        return C11719j.m18933a(this, c10940f);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0585z c0585z = this.f44572m;
        if (c0585z != null) {
            c0585z.m1435b();
        }
        C10424X c10424x = this.f44573n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC6456k.m11116E(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44572m;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44572m;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f44573n.m16713d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f44573n.m16714e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C10381B c10381b;
        if (Build.VERSION.SDK_INT >= 28 || (c10381b = this.f44574o) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c10381b.f44283c;
        return textClassifier == null ? AbstractC10414S.m16696a((TextView) c10381b.f44282b) : textClassifier;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r1 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        r6 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        if (r1 != null) goto L26;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] m17769c;
        String[] stringArray;
        InputConnection c11453f;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f44573n.getClass();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 && onCreateInputConnection != null) {
            AbstractC11451d.m18683a(editorInfo, getText());
        }
        AbstractC6537b.m11490I(onCreateInputConnection, editorInfo, this);
        if (onCreateInputConnection != null && i8 <= 30 && (m17769c = AbstractC10914J.m17769c(this)) != null) {
            if (i8 >= 25) {
                editorInfo.contentMimeTypes = m17769c;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", m17769c);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", m17769c);
            }
            C11053Y0 c11053y0 = new C11053Y0(4, this);
            if (i8 >= 25) {
                c11453f = new C11452e(onCreateInputConnection, c11053y0);
            } else {
                String[] strArr = AbstractC11451d.f48621a;
                if (i8 >= 25) {
                    stringArray = editorInfo.contentMimeTypes;
                } else {
                    Bundle bundle = editorInfo.extras;
                    if (bundle != null) {
                        stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        if (stringArray == null) {
                            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        }
                    }
                    if (strArr.length != 0) {
                        c11453f = new C11453f(onCreateInputConnection, c11053y0);
                    }
                }
            }
            onCreateInputConnection = c11453f;
        }
        return this.f44576q.m16644c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 || i8 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i8 = Build.VERSION.SDK_INT;
        boolean z8 = false;
        if (i8 < 31 && i8 >= 24 && dragEvent.getLocalState() == null && AbstractC10914J.m17769c(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z8 = AbstractC10387E.m16647a(dragEvent, this, activity);
            }
        }
        if (z8) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i8) {
        InterfaceC10934c interfaceC10934c;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 31 || AbstractC10914J.m17769c(this) == null || !(i8 == 16908322 || i8 == 16908337)) {
            return super.onTextContextMenuItem(i8);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i9 >= 31) {
                interfaceC10934c = new C10375b(primaryClip, 1);
            } else {
                C10936d c10936d = new C10936d();
                c10936d.f46550n = primaryClip;
                c10936d.f46551o = 1;
                interfaceC10934c = c10936d;
            }
            interfaceC10934c.mo16611F(i8 == 16908322 ? 0 : 1);
            AbstractC10914J.m17772f(this, interfaceC10934c.mo16630b());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44572m;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44572m;
        if (c0585z != null) {
            c0585z.m1442i(i8);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44573n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10424X c10424x = this.f44573n;
        if (c10424x != null) {
            c10424x.m16712b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC6456k.m11117F(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        this.f44576q.m16645d(z8);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f44576q.m16642a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0585z c0585z = this.f44572m;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44572m;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10424X c10424x = this.f44573n;
        c10424x.m16720k(colorStateList);
        c10424x.m16712b();
    }

    @Override // p417w1.InterfaceC11720k
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10424X c10424x = this.f44573n;
        c10424x.m16721l(mode);
        c10424x.m16712b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C10424X c10424x = this.f44573n;
        if (c10424x != null) {
            c10424x.m16716g(context, i8);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C10381B c10381b;
        if (Build.VERSION.SDK_INT >= 28 || (c10381b = this.f44574o) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c10381b.f44283c = textClassifier;
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
