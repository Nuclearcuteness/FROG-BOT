package p189W0;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p050F6.AbstractC1147p;
import p137Q0.C3616L;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p247c4.C6491A;
import p300i5.AbstractC7972S3;

/* renamed from: W0.x */
/* loaded from: classes3.dex */
public final class InputConnectionC5210x implements InputConnection {

    /* renamed from: a */
    public final C5179E f20951a;

    /* renamed from: b */
    public final boolean f20952b;

    /* renamed from: c */
    public int f20953c;

    /* renamed from: d */
    public C5176B f20954d;

    /* renamed from: e */
    public int f20955e;

    /* renamed from: f */
    public boolean f20956f;

    /* renamed from: g */
    public final ArrayList f20957g = new ArrayList();

    /* renamed from: h */
    public boolean f20958h = true;

    public InputConnectionC5210x(C5176B c5176b, C5179E c5179e, boolean z8) {
        this.f20951a = c5179e;
        this.f20952b = z8;
        this.f20954d = c5176b;
    }

    /* renamed from: a */
    public final void m8690a(InterfaceC5196j interfaceC5196j) {
        this.f20953c++;
        try {
            this.f20957g.add(interfaceC5196j);
        } finally {
            m8691b();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [V6.c, W6.l] */
    /* renamed from: b */
    public final boolean m8691b() {
        int i8 = this.f20953c - 1;
        this.f20953c = i8;
        if (i8 == 0) {
            ArrayList arrayList = this.f20957g;
            if (!arrayList.isEmpty()) {
                ((C5180F) this.f20951a.f20878n).f20883e.mo350c(AbstractC1147p.m2334t1(arrayList));
                arrayList.clear();
            }
        }
        return this.f20953c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z8 = this.f20958h;
        if (!z8) {
            return z8;
        }
        this.f20953c++;
        return true;
    }

    /* renamed from: c */
    public final void m8692c(int i8) {
        sendKeyEvent(new KeyEvent(0, i8));
        sendKeyEvent(new KeyEvent(1, i8));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i8) {
        boolean z8 = this.f20958h;
        if (z8) {
            return false;
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f20957g.clear();
        this.f20953c = 0;
        this.f20958h = false;
        C5180F c5180f = (C5180F) this.f20951a.f20878n;
        int size = c5180f.f20887i.size();
        for (int i8 = 0; i8 < size; i8++) {
            ArrayList arrayList = c5180f.f20887i;
            if (AbstractC5444k.m9023c(((WeakReference) arrayList.get(i8)).get(), this)) {
                arrayList.remove(i8);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z8 = this.f20958h;
        if (z8) {
            return false;
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i8, Bundle bundle) {
        boolean z8 = this.f20958h;
        if (z8) {
            return false;
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z8 = this.f20958h;
        return z8 ? this.f20952b : z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i8) {
        boolean z8 = this.f20958h;
        if (z8) {
            m8690a(new C5187a(String.valueOf(charSequence), i8));
        }
        return z8;
    }

    /* renamed from: d */
    public final void m8693d(C5176B c5176b) {
        this.f20954d = c5176b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i8, int i9) {
        boolean z8 = this.f20958h;
        if (!z8) {
            return z8;
        }
        m8690a(new C5194h(i8, i9));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i8, int i9) {
        boolean z8 = this.f20958h;
        if (!z8) {
            return z8;
        }
        m8690a(new C5195i(i8, i9));
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [E6.g, java.lang.Object] */
    /* renamed from: e */
    public final void m8694e(C5176B c5176b, C6491A c6491a) {
        if (this.f20958h) {
            this.f20954d = c5176b;
            if (this.f20956f) {
                ((InputMethodManager) c6491a.f26215o.getValue()).updateExtractedText((View) c6491a.f26214n, this.f20955e, AbstractC5852a.m9660W(c5176b));
            }
            C3616L c3616l = c5176b.f20869c;
            int m6720e = c3616l != null ? C3616L.m6720e(c3616l.f13121a) : -1;
            C3616L c3616l2 = c5176b.f20869c;
            int m6719d = c3616l2 != null ? C3616L.m6719d(c3616l2.f13121a) : -1;
            long j8 = c5176b.f20868b;
            ((InputMethodManager) c6491a.f26215o.getValue()).updateSelection((View) c6491a.f26214n, C3616L.m6720e(j8), C3616L.m6719d(j8), m6720e, m6719d);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return m8691b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z8 = this.f20958h;
        if (!z8) {
            return z8;
        }
        m8690a(new C5198l());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i8) {
        C5176B c5176b = this.f20954d;
        return TextUtils.getCapsMode(c5176b.f20867a.f13147m, C3616L.m6720e(c5176b.f20868b), i8);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i8) {
        boolean z8 = (i8 & 1) != 0;
        this.f20956f = z8;
        if (z8) {
            this.f20955e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return AbstractC5852a.m9660W(this.f20954d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i8) {
        if (C3616L.m6717b(this.f20954d.f20868b)) {
            return null;
        }
        return AbstractC7972S3.m13608w(this.f20954d).f13147m;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i8, int i9) {
        return AbstractC7972S3.m13609x(this.f20954d, i8).f13147m;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i8, int i9) {
        return AbstractC7972S3.m13610y(this.f20954d, i8).f13147m;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i8) {
        boolean z8 = this.f20958h;
        if (z8) {
            z8 = false;
            switch (i8) {
                case R.id.selectAll:
                    m8690a(new C5175A(0, this.f20954d.f20867a.f13147m.length()));
                    break;
                case R.id.cut:
                    m8692c(277);
                    return false;
                case R.id.copy:
                    m8692c(278);
                    return false;
                case R.id.paste:
                    m8692c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z8;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [V6.c, W6.l] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i8) {
        int i9;
        boolean z8 = this.f20958h;
        if (z8) {
            z8 = true;
            if (i8 != 0) {
                switch (i8) {
                    case 2:
                        i9 = 2;
                        break;
                    case 3:
                        i9 = 3;
                        break;
                    case 4:
                        i9 = 4;
                        break;
                    case 5:
                        i9 = 6;
                        break;
                    case 6:
                        i9 = 7;
                        break;
                    case 7:
                        i9 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i8);
                        break;
                }
                ((C5180F) this.f20951a.f20878n).f20884f.mo350c(new C5199m(i9));
            }
            i9 = 1;
            ((C5180F) this.f20951a.f20878n).f20884f.mo350c(new C5199m(i9));
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z8 = this.f20958h;
        if (z8) {
            return true;
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z8) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean requestCursorUpdates(int i8) {
        boolean z8;
        boolean z9;
        boolean z10;
        C5192f c5192f;
        boolean z11 = this.f20958h;
        if (!z11) {
            return z11;
        }
        boolean z12 = false;
        boolean z13 = (i8 & 1) != 0;
        boolean z14 = (i8 & 2) != 0;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 33) {
            z10 = (i8 & 16) != 0;
            z9 = (i8 & 8) != 0;
            boolean z15 = (i8 & 4) != 0;
            if (i9 >= 34 && (i8 & 32) != 0) {
                z12 = true;
            }
            if (z10 || z9 || z15 || z12) {
                z8 = z12;
                z12 = z15;
                c5192f = ((C5180F) this.f20951a.f20878n).f20890l;
                synchronized (c5192f.f20913c) {
                    try {
                        c5192f.f20916f = z10;
                        c5192f.f20917g = z9;
                        c5192f.f20918h = z12;
                        c5192f.f20919i = z8;
                        if (z13) {
                            c5192f.f20915e = true;
                            if (c5192f.f20920j != null) {
                                c5192f.m8675a();
                            }
                        }
                        c5192f.f20914d = z14;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            }
            z8 = i9 >= 34 ? true : z12;
            z12 = true;
        } else {
            z8 = false;
        }
        z10 = true;
        z9 = true;
        c5192f = ((C5180F) this.f20951a.f20878n).f20890l;
        synchronized (c5192f.f20913c) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [E6.g, java.lang.Object] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z8 = this.f20958h;
        if (!z8) {
            return z8;
        }
        ((BaseInputConnection) ((C5180F) this.f20951a.f20878n).f20888j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i8, int i9) {
        boolean z8 = this.f20958h;
        if (z8) {
            m8690a(new C5211y(i8, i9));
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i8) {
        boolean z8 = this.f20958h;
        if (z8) {
            m8690a(new C5212z(String.valueOf(charSequence), i8));
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i8, int i9) {
        boolean z8 = this.f20958h;
        if (!z8) {
            return z8;
        }
        m8690a(new C5175A(i8, i9));
        return true;
    }
}
