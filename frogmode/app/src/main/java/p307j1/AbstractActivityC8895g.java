package p307j1;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC6190M;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.FragmentC6192O;
import androidx.lifecycle.InterfaceC6230w;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p394t1.InterfaceC10948j;

/* renamed from: j1.g */
/* loaded from: classes.dex */
public abstract class AbstractActivityC8895g extends Activity implements InterfaceC6230w, InterfaceC10948j {

    /* renamed from: m */
    public final C6232y f37197m = new C6232y(this);

    @Override // p394t1.InterfaceC10948j
    /* renamed from: c */
    public final boolean mo14740c(KeyEvent keyEvent) {
        AbstractC5444k.m9028h(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC5444k.m9028h(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        if (AbstractC8970b.m15028m(decorView, keyEvent)) {
            return true;
        }
        return AbstractC8970b.m15029n(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        AbstractC5444k.m9028h(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9027g(decorView, "window.decorView");
        if (AbstractC8970b.m15028m(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i8 = FragmentC6192O.f24821n;
        AbstractC6190M.m10567b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        AbstractC5444k.m9028h(bundle, "outState");
        this.f37197m.m10605m(EnumC6223p.f24878o);
        super.onSaveInstanceState(bundle);
    }
}
