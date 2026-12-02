package p045F1;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import p028D1.C0539k;

/* renamed from: F1.d */
/* loaded from: classes3.dex */
public final class C1053d implements InputFilter {

    /* renamed from: a */
    public final TextView f3726a;

    /* renamed from: b */
    public C1052c f3727b;

    public C1053d(TextView textView) {
        this.f3726a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i8, int i9, Spanned spanned, int i10, int i11) {
        TextView textView = this.f3726a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int m1337b = C0539k.m1335a().m1337b();
        if (m1337b != 0) {
            if (m1337b == 1) {
                if ((i11 == 0 && i10 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i8 != 0 || i9 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i8, i9);
                }
                return C0539k.m1335a().m1340f(0, charSequence.length(), 0, charSequence);
            }
            if (m1337b != 3) {
                return charSequence;
            }
        }
        C0539k m1335a = C0539k.m1335a();
        if (this.f3727b == null) {
            this.f3727b = new C1052c(textView, this);
        }
        m1335a.m1341g(this.f3727b);
        return charSequence;
    }
}
