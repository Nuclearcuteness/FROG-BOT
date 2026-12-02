package p417w1;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import p394t1.C10940f;
import p394t1.InterfaceC10938e;

/* renamed from: w1.j */
/* loaded from: classes3.dex */
public final class C11719j {
    /* renamed from: a */
    public static C10940f m18933a(View view, C10940f c10940f) {
        CharSequence coerceToStyledText;
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c10940f);
        }
        if (c10940f.f46557a.mo16640x() == 2) {
            return c10940f;
        }
        InterfaceC10938e interfaceC10938e = c10940f.f46557a;
        ClipData mo16633i = interfaceC10938e.mo16633i();
        int mo16636p = interfaceC10938e.mo16636p();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z8 = false;
        for (int i8 = 0; i8 < mo16633i.getItemCount(); i8++) {
            ClipData.Item itemAt = mo16633i.getItemAt(i8);
            if ((mo16636p & 1) != 0) {
                coerceToStyledText = itemAt.coerceToText(context);
                if (coerceToStyledText instanceof Spanned) {
                    coerceToStyledText = coerceToStyledText.toString();
                }
            } else {
                coerceToStyledText = itemAt.coerceToStyledText(context);
            }
            if (coerceToStyledText != null) {
                if (z8) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), coerceToStyledText);
                } else {
                    int selectionStart = Selection.getSelectionStart(editable);
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    int max = Math.max(0, Math.min(selectionStart, selectionEnd));
                    int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                    Selection.setSelection(editable, max2);
                    editable.replace(max, max2, coerceToStyledText);
                    z8 = true;
                }
            }
        }
        return null;
    }
}
