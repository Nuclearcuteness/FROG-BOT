package p141Q4;

import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import p003A2.RunnableC0045N;
import p195W6.AbstractC5444k;
import p358p.C10483v;

/* renamed from: Q4.v */
/* loaded from: classes3.dex */
public final class C3698v extends C10483v {

    /* renamed from: s */
    public boolean f13419s;

    /* renamed from: t */
    public RunnableC0045N f13420t;

    /* renamed from: u */
    public boolean f13421u;

    @Override // android.view.View
    public final View focusSearch(int i8) {
        if (this.f13419s) {
            return null;
        }
        try {
            return super.focusSearch(i8);
        } catch (IllegalStateException | Exception unused) {
            return this;
        }
    }

    @Override // p358p.C10483v, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        AbstractC5444k.m9028h(editorInfo, "outAttrs");
        this.f13419s = true;
        try {
            return super.onCreateInputConnection(editorInfo);
        } finally {
            this.f13419s = false;
        }
    }

    @Override // p358p.C10483v, android.view.View
    public final void onDetachedFromWindow() {
        if (this.f13421u) {
            Object systemService = getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            IBinder windowToken = getWindowToken();
            if (windowToken != null && inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
        }
        this.f13421u = false;
        setShowSoftInputOnFocus(false);
        RunnableC0045N runnableC0045N = this.f13420t;
        if (runnableC0045N != null) {
            removeCallbacks(runnableC0045N);
        }
        this.f13420t = null;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i8, KeyEvent keyEvent) {
        AbstractC5444k.m9028h(keyEvent, "event");
        if (i8 == 4) {
            this.f13421u = false;
            setShowSoftInputOnFocus(false);
            RunnableC0045N runnableC0045N = this.f13420t;
            if (runnableC0045N != null) {
                removeCallbacks(runnableC0045N);
            }
            this.f13420t = null;
        }
        return super.onKeyPreIme(i8, keyEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z8) {
        RunnableC0045N runnableC0045N = this.f13420t;
        if (runnableC0045N != null) {
            removeCallbacks(runnableC0045N);
        }
        this.f13420t = null;
        if (z8) {
            this.f13421u = false;
            setShowSoftInputOnFocus(false);
            RunnableC0045N runnableC0045N2 = this.f13420t;
            if (runnableC0045N2 != null) {
                removeCallbacks(runnableC0045N2);
            }
            this.f13420t = null;
        }
        super.onWindowFocusChanged(z8);
    }
}
