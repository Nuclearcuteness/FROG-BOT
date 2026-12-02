package p409v1;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;

/* renamed from: v1.d */
/* loaded from: classes3.dex */
public abstract class AbstractC11451d {

    /* renamed from: a */
    public static final String[] f48621a = new String[0];

    /* renamed from: a */
    public static void m18683a(EditorInfo editorInfo, CharSequence charSequence) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            AbstractC11449b.m18681a(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i8 >= 30) {
            AbstractC11449b.m18681a(editorInfo, charSequence);
            return;
        }
        int i9 = editorInfo.initialSelStart;
        int i10 = editorInfo.initialSelEnd;
        int i11 = i9 > i10 ? i10 : i9;
        if (i9 <= i10) {
            i9 = i10;
        }
        int length = charSequence.length();
        if (i11 < 0 || i9 > length) {
            m18684b(editorInfo, null, 0, 0);
            return;
        }
        int i12 = editorInfo.inputType & 4095;
        if (i12 == 129 || i12 == 225 || i12 == 18) {
            m18684b(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            m18684b(editorInfo, charSequence, i11, i9);
            return;
        }
        int i13 = i9 - i11;
        int i14 = i13 > 1024 ? 0 : i13;
        int i15 = 2048 - i14;
        int min = Math.min(charSequence.length() - i9, i15 - Math.min(i11, (int) (i15 * 0.8d)));
        int min2 = Math.min(i11, i15 - min);
        int i16 = i11 - min2;
        if (Character.isLowSurrogate(charSequence.charAt(i16))) {
            i16++;
            min2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i9 + min) - 1))) {
            min--;
        }
        int i17 = min2 + i14;
        m18684b(editorInfo, i14 != i13 ? TextUtils.concat(charSequence.subSequence(i16, i16 + min2), charSequence.subSequence(i9, min + i9)) : charSequence.subSequence(i16, i17 + min + i16), min2, i17);
    }

    /* renamed from: b */
    public static void m18684b(EditorInfo editorInfo, CharSequence charSequence, int i8, int i9) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i8);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i9);
    }
}
