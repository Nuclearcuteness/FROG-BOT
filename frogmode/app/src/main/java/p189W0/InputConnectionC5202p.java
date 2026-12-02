package p189W0;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import p008B.C0208P;
import p095L.InputConnectionC2745E;

/* renamed from: W0.p */
/* loaded from: classes3.dex */
public class InputConnectionC5202p implements InputConnection {

    /* renamed from: a */
    public final C0208P f20948a;

    /* renamed from: b */
    public InputConnectionC2745E f20949b;

    public InputConnectionC5202p(InputConnectionC2745E inputConnectionC2745E, C0208P c0208p) {
        this.f20948a = c0208p;
        this.f20949b = inputConnectionC2745E;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.beginBatchEdit();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.clearMetaKeyStates(i8);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            if (inputConnectionC2745E != null) {
                mo8689a(inputConnectionC2745E);
                this.f20949b = null;
            }
            this.f20948a.mo350c(this);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.commitCompletion(completionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i8, Bundle bundle) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.commitCorrection(correctionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.commitText(charSequence, i8);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i8, int i9) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.deleteSurroundingText(i8, i9);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i8, int i9) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.m4927b();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.finishComposingText();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.getCursorCapsMode(i8);
        }
        return 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.getExtractedText(extractedTextRequest, i8);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.getSelectedText(i8);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i8, int i9) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.getTextAfterCursor(i8, i9);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i8, int i9) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.getTextBeforeCursor(i8, i9);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.performContextMenuAction(i8);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.performEditorAction(i8);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.performPrivateCommand(str, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z8) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.requestCursorUpdates(i8);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.sendKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i8, int i9) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.setComposingRegion(i8, i9);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i8) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.setComposingText(charSequence, i8);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i8, int i9) {
        InputConnectionC2745E inputConnectionC2745E = this.f20949b;
        if (inputConnectionC2745E != null) {
            return inputConnectionC2745E.setSelection(i8, i9);
        }
        return false;
    }

    /* renamed from: a */
    public void mo8689a(InputConnectionC2745E inputConnectionC2745E) {
    }
}
