package p045F1;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p028D1.AbstractC0536h;
import p028D1.C0539k;

/* renamed from: F1.c */
/* loaded from: classes3.dex */
public final class C1052c extends AbstractC0536h {

    /* renamed from: a */
    public final WeakReference f3724a;

    /* renamed from: b */
    public final WeakReference f3725b;

    public C1052c(TextView textView, C1053d c1053d) {
        this.f3724a = new WeakReference(textView);
        this.f3725b = new WeakReference(c1053d);
    }

    @Override // p028D1.AbstractC0536h
    /* renamed from: b */
    public final void mo1333b() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f3724a.get();
        InputFilter inputFilter = (InputFilter) this.f3725b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C0539k m1335a = C0539k.m1335a();
                    if (text == null) {
                        length = 0;
                    } else {
                        m1335a.getClass();
                        length = text.length();
                    }
                    CharSequence m1340f = m1335a.m1340f(0, length, 0, text);
                    if (text == m1340f) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(m1340f);
                    int selectionEnd = Selection.getSelectionEnd(m1340f);
                    textView.setText(m1340f);
                    if (m1340f instanceof Spannable) {
                        Spannable spannable = (Spannable) m1340f;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }
}
