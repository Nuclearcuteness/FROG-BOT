package p045F1;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import p028D1.C0539k;
import p101L5.C2967i;

/* renamed from: F1.b */
/* loaded from: classes3.dex */
public final class C1051b extends InputConnectionWrapper {

    /* renamed from: a */
    public final EditText f3722a;

    /* renamed from: b */
    public final C2967i f3723b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1051b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        C2967i c2967i = new C2967i(10);
        this.f3722a = editText;
        this.f3723b = c2967i;
        if (C0539k.m1336c()) {
            C0539k.m1335a().m1342h(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i8, int i9) {
        Editable editableText = this.f3722a.getEditableText();
        this.f3723b.getClass();
        return C2967i.m5244E(this, editableText, i8, i9, false) || super.deleteSurroundingText(i8, i9);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i8, int i9) {
        Editable editableText = this.f3722a.getEditableText();
        this.f3723b.getClass();
        return C2967i.m5244E(this, editableText, i8, i9, true) || super.deleteSurroundingTextInCodePoints(i8, i9);
    }
}
