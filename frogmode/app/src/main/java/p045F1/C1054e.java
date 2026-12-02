package p045F1;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import p101L5.C2967i;
import p247c4.C6491A;

/* renamed from: F1.e */
/* loaded from: classes3.dex */
public final class C1054e implements KeyListener {

    /* renamed from: a */
    public final KeyListener f3728a;

    /* renamed from: b */
    public final C2967i f3729b;

    public C1054e(KeyListener keyListener) {
        C2967i c2967i = new C2967i(11);
        this.f3728a = keyListener;
        this.f3729b = c2967i;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i8) {
        this.f3728a.clearMetaKeyState(view, editable, i8);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f3728a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i8, KeyEvent keyEvent) {
        boolean z8;
        this.f3729b.getClass();
        if (i8 != 67 ? i8 != 112 ? false : C6491A.m11267o(editable, keyEvent, true) : C6491A.m11267o(editable, keyEvent, false)) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z8 = true;
        } else {
            z8 = false;
        }
        return z8 || this.f3728a.onKeyDown(view, editable, i8, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f3728a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i8, KeyEvent keyEvent) {
        return this.f3728a.onKeyUp(view, editable, i8, keyEvent);
    }
}
