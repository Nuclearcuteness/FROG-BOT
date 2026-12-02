package p095L;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p008B.C0208P;
import p020C2.C0445e;
import p050F6.AbstractC1147p;
import p070I0.InterfaceC1614j1;
import p078J.C1860h0;
import p085J7.AbstractC1957d;
import p112N.C3117N;
import p137Q0.C3616L;
import p189W0.C5175A;
import p189W0.C5176B;
import p189W0.C5187a;
import p189W0.C5194h;
import p189W0.C5195i;
import p189W0.C5198l;
import p189W0.C5199m;
import p189W0.C5211y;
import p189W0.C5212z;
import p189W0.InterfaceC5196j;
import p195W6.AbstractC5444k;
import p300i5.AbstractC7972S3;

/* renamed from: L.E */
/* loaded from: classes3.dex */
public final class InputConnectionC2745E implements InputConnection {

    /* renamed from: a */
    public final C0445e f9743a;

    /* renamed from: b */
    public final boolean f9744b;

    /* renamed from: c */
    public final C1860h0 f9745c;

    /* renamed from: d */
    public final C3117N f9746d;

    /* renamed from: e */
    public final InterfaceC1614j1 f9747e;

    /* renamed from: f */
    public int f9748f;

    /* renamed from: g */
    public C5176B f9749g;

    /* renamed from: h */
    public int f9750h;

    /* renamed from: i */
    public boolean f9751i;

    /* renamed from: j */
    public final ArrayList f9752j = new ArrayList();

    /* renamed from: k */
    public boolean f9753k = true;

    public InputConnectionC2745E(C5176B c5176b, C0445e c0445e, boolean z8, C1860h0 c1860h0, C3117N c3117n, InterfaceC1614j1 interfaceC1614j1) {
        this.f9743a = c0445e;
        this.f9744b = z8;
        this.f9745c = c1860h0;
        this.f9746d = c3117n;
        this.f9747e = interfaceC1614j1;
        this.f9749g = c5176b;
    }

    /* renamed from: a */
    public final void m4926a(InterfaceC5196j interfaceC5196j) {
        this.f9748f++;
        try {
            this.f9752j.add(interfaceC5196j);
        } finally {
            m4927b();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [V6.c, W6.l] */
    /* renamed from: b */
    public final boolean m4927b() {
        int i8 = this.f9748f - 1;
        this.f9748f = i8;
        if (i8 == 0) {
            ArrayList arrayList = this.f9752j;
            if (!arrayList.isEmpty()) {
                ((C2743C) this.f9743a.f1553n).f9731c.mo350c(AbstractC1147p.m2334t1(arrayList));
                arrayList.clear();
            }
        }
        return this.f9748f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z8 = this.f9753k;
        if (!z8) {
            return z8;
        }
        this.f9748f++;
        return true;
    }

    /* renamed from: c */
    public final void m4928c(int i8) {
        sendKeyEvent(new KeyEvent(0, i8));
        sendKeyEvent(new KeyEvent(1, i8));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i8) {
        boolean z8 = this.f9753k;
        if (z8) {
            return false;
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f9752j.clear();
        this.f9748f = 0;
        this.f9753k = false;
        C2743C c2743c = (C2743C) this.f9743a.f1553n;
        int size = c2743c.f9738j.size();
        for (int i8 = 0; i8 < size; i8++) {
            ArrayList arrayList = c2743c.f9738j;
            if (AbstractC5444k.m9023c(((WeakReference) arrayList.get(i8)).get(), this)) {
                arrayList.remove(i8);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z8 = this.f9753k;
        if (z8) {
            return false;
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i8, Bundle bundle) {
        boolean z8 = this.f9753k;
        if (z8) {
            return false;
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z8 = this.f9753k;
        return z8 ? this.f9744b : z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i8) {
        boolean z8 = this.f9753k;
        if (z8) {
            m4926a(new C5187a(String.valueOf(charSequence), i8));
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i8, int i9) {
        boolean z8 = this.f9753k;
        if (!z8) {
            return z8;
        }
        m4926a(new C5194h(i8, i9));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i8, int i9) {
        boolean z8 = this.f9753k;
        if (!z8) {
            return z8;
        }
        m4926a(new C5195i(i8, i9));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return m4927b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z8 = this.f9753k;
        if (!z8) {
            return z8;
        }
        m4926a(new C5198l());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i8) {
        C5176B c5176b = this.f9749g;
        return TextUtils.getCapsMode(c5176b.f20867a.f13147m, C3616L.m6720e(c5176b.f20868b), i8);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i8) {
        boolean z8 = (i8 & 1) != 0;
        this.f9751i = z8;
        if (z8) {
            this.f9750h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return AbstractC1957d.m4071f(this.f9749g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i8) {
        if (C3616L.m6717b(this.f9749g.f20868b)) {
            return null;
        }
        return AbstractC7972S3.m13608w(this.f9749g).f13147m;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i8, int i9) {
        return AbstractC7972S3.m13609x(this.f9749g, i8).f13147m;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i8, int i9) {
        return AbstractC7972S3.m13610y(this.f9749g, i8).f13147m;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i8) {
        boolean z8 = this.f9753k;
        if (z8) {
            z8 = false;
            switch (i8) {
                case R.id.selectAll:
                    m4926a(new C5175A(0, this.f9749g.f20867a.f13147m.length()));
                    break;
                case R.id.cut:
                    m4928c(277);
                    return false;
                case R.id.copy:
                    m4928c(278);
                    return false;
                case R.id.paste:
                    m4928c(279);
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
        boolean z8 = this.f9753k;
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
                ((C2743C) this.f9743a.f1553n).f9732d.mo350c(new C5199m(i9));
            }
            i9 = 1;
            ((C2743C) this.f9743a.f1553n).f9732d.mo350c(new C5199m(i9));
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2756i c2756i = C2756i.f9783a;
            C0208P c0208p = new C0208P(14, this);
            c2756i.m4940a(this.f9745c, this.f9746d, handwritingGesture, this.f9747e, executor, intConsumer, c0208p);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z8 = this.f9753k;
        if (z8) {
            return true;
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return C2756i.f9783a.m4941b(this.f9745c, this.f9746d, previewableHandwritingGesture, cancellationSignal);
        }
        return false;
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
        C2773z c2773z;
        boolean z11 = this.f9753k;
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
                c2773z = ((C2743C) this.f9743a.f1553n).f9741m;
                synchronized (c2773z.f9809c) {
                    try {
                        c2773z.f9812f = z10;
                        c2773z.f9813g = z9;
                        c2773z.f9814h = z12;
                        c2773z.f9815i = z8;
                        if (z13) {
                            c2773z.f9811e = true;
                            if (c2773z.f9816j != null) {
                                c2773z.m5064a();
                            }
                        }
                        c2773z.f9810d = z14;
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
        c2773z = ((C2743C) this.f9743a.f1553n).f9741m;
        synchronized (c2773z.f9809c) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [E6.g, java.lang.Object] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z8 = this.f9753k;
        if (!z8) {
            return z8;
        }
        ((BaseInputConnection) ((C2743C) this.f9743a.f1553n).f9739k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i8, int i9) {
        boolean z8 = this.f9753k;
        if (z8) {
            m4926a(new C5211y(i8, i9));
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i8) {
        boolean z8 = this.f9753k;
        if (z8) {
            m4926a(new C5212z(String.valueOf(charSequence), i8));
        }
        return z8;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i8, int i9) {
        boolean z8 = this.f9753k;
        if (!z8) {
            return z8;
        }
        m4926a(new C5175A(i8, i9));
        return true;
    }
}
