package p045F1;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import p028D1.C0539k;

/* renamed from: F1.i */
/* loaded from: classes3.dex */
public final class C1058i implements TextWatcher {

    /* renamed from: m */
    public final EditText f3735m;

    /* renamed from: n */
    public C1057h f3736n;

    /* renamed from: o */
    public boolean f3737o = true;

    public C1058i(EditText editText) {
        this.f3735m = editText;
    }

    /* renamed from: a */
    public static void m2140a(EditText editText, int i8) {
        int length;
        if (i8 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0539k m1335a = C0539k.m1335a();
            if (editableText == null) {
                length = 0;
            } else {
                m1335a.getClass();
                length = editableText.length();
            }
            m1335a.m1340f(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        EditText editText = this.f3735m;
        if (!editText.isInEditMode() && this.f3737o && C0539k.m1336c() && i9 <= i10 && (charSequence instanceof Spannable)) {
            int m1337b = C0539k.m1335a().m1337b();
            if (m1337b != 0) {
                if (m1337b == 1) {
                    C0539k.m1335a().m1340f(i8, i10 + i8, 0, (Spannable) charSequence);
                    return;
                } else if (m1337b != 3) {
                    return;
                }
            }
            C0539k m1335a = C0539k.m1335a();
            if (this.f3736n == null) {
                this.f3736n = new C1057h(editText);
            }
            m1335a.m1341g(this.f3736n);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
    }
}
