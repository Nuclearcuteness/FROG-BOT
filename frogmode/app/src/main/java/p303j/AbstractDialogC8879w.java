package p303j;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.AbstractC6195S;
import com.frogmode.skeleton.R;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p251d.DialogC6804n;
import p316k1.AbstractC8970b;
import p341n.C10238j;
import p358p.C10438c1;
import p358p.InterfaceC10458j0;
import p394t1.AbstractC10914J;
import p394t1.InterfaceC10948j;

/* renamed from: j.w */
/* loaded from: classes3.dex */
public abstract class AbstractDialogC8879w extends DialogC6804n {

    /* renamed from: p */
    public LayoutInflaterFactory2C8877u f37159p;

    /* renamed from: q */
    public final C8878v f37160q;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [j.v] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractDialogC8879w(ContextThemeWrapper contextThemeWrapper, int i8) {
        super(contextThemeWrapper, r2);
        int i9;
        if (i8 == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i9 = typedValue.resourceId;
        } else {
            i9 = i8;
        }
        this.f37160q = new InterfaceC10948j() { // from class: j.v
            @Override // p394t1.InterfaceC10948j
            /* renamed from: c */
            public final boolean mo14740c(KeyEvent keyEvent) {
                return AbstractDialogC8879w.this.m14743g(keyEvent);
            }
        };
        AbstractC8865i m14741e = m14741e();
        if (i8 == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i8 = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C8877u) m14741e).f37133Y = i8;
        m14741e.mo14702a();
    }

    @Override // p251d.DialogC6804n, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        layoutInflaterFactory2C8877u.m14727k();
        ((ViewGroup) layoutInflaterFactory2C8877u.f37114F.findViewById(android.R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C8877u.f37150s.m14715a(layoutInflaterFactory2C8877u.f37149r.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        Dialog dialog = layoutInflaterFactory2C8877u.f37147p;
        if (layoutInflaterFactory2C8877u.f37138d0) {
            layoutInflaterFactory2C8877u.f37149r.getDecorView().removeCallbacks(layoutInflaterFactory2C8877u.f37140f0);
        }
        layoutInflaterFactory2C8877u.f37130V = true;
        if (layoutInflaterFactory2C8877u.f37132X != -100) {
            Dialog dialog2 = layoutInflaterFactory2C8877u.f37147p;
        }
        LayoutInflaterFactory2C8877u.f37106m0.remove(layoutInflaterFactory2C8877u.f37147p.getClass().getName());
        C8874r c8874r = layoutInflaterFactory2C8877u.f37136b0;
        if (c8874r != null) {
            c8874r.m3512d();
        }
        C8874r c8874r2 = layoutInflaterFactory2C8877u.f37137c0;
        if (c8874r2 != null) {
            c8874r2.m3512d();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC8970b.m15029n(this.f37160q, getWindow().getDecorView(), this, keyEvent);
    }

    /* renamed from: e */
    public final AbstractC8865i m14741e() {
        if (this.f37159p == null) {
            int i8 = AbstractC8865i.f37070m;
            this.f37159p = new LayoutInflaterFactory2C8877u(this, this);
        }
        return this.f37159p;
    }

    /* renamed from: f */
    public final void m14742f() {
        AbstractC6195S.m10582k(getWindow().getDecorView(), this);
        AbstractC5779a.m9572O(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        AbstractC5444k.m9028h(decorView, "<this>");
        decorView.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i8) {
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        layoutInflaterFactory2C8877u.m14727k();
        return layoutInflaterFactory2C8877u.f37149r.findViewById(i8);
    }

    /* renamed from: g */
    public final boolean m14743g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        if (layoutInflaterFactory2C8877u.f37151t != null) {
            layoutInflaterFactory2C8877u.m14732p().getClass();
            layoutInflaterFactory2C8877u.m14733q(0);
        }
    }

    @Override // p251d.DialogC6804n, android.app.Dialog
    public void onCreate(Bundle bundle) {
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        LayoutInflater from = LayoutInflater.from(layoutInflaterFactory2C8877u.f37148q);
        if (from.getFactory() == null) {
            from.setFactory2(layoutInflaterFactory2C8877u);
        } else if (!(from.getFactory2() instanceof LayoutInflaterFactory2C8877u)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        m14741e().mo14702a();
    }

    @Override // p251d.DialogC6804n, android.app.Dialog
    public final void onStop() {
        C10238j c10238j;
        super.onStop();
        C8856D m14732p = ((LayoutInflaterFactory2C8877u) m14741e()).m14732p();
        if (m14732p == null || (c10238j = m14732p.f37023s) == null) {
            return;
        }
        c10238j.m16348a();
    }

    @Override // p251d.DialogC6804n, android.app.Dialog
    public final void setContentView(int i8) {
        m14742f();
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        layoutInflaterFactory2C8877u.m14727k();
        ViewGroup viewGroup = (ViewGroup) layoutInflaterFactory2C8877u.f37114F.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(layoutInflaterFactory2C8877u.f37148q).inflate(i8, viewGroup);
        layoutInflaterFactory2C8877u.f37150s.m14715a(layoutInflaterFactory2C8877u.f37149r.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        layoutInflaterFactory2C8877u.f37152u = charSequence;
        InterfaceC10458j0 interfaceC10458j0 = layoutInflaterFactory2C8877u.f37153v;
        if (interfaceC10458j0 != null) {
            interfaceC10458j0.setWindowTitle(charSequence);
            return;
        }
        C8856D c8856d = layoutInflaterFactory2C8877u.f37151t;
        if (c8856d == null) {
            TextView textView = layoutInflaterFactory2C8877u.f37115G;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        C10438c1 c10438c1 = (C10438c1) c8856d.f37009e;
        if (c10438c1.f44429g) {
            return;
        }
        c10438c1.f44430h = charSequence;
        if ((c10438c1.f44424b & 8) != 0) {
            Toolbar toolbar = c10438c1.f44423a;
            toolbar.setTitle(charSequence);
            if (c10438c1.f44429g) {
                AbstractC10914J.m17775i(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p251d.DialogC6804n, android.app.Dialog
    public final void setContentView(View view) {
        m14742f();
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        layoutInflaterFactory2C8877u.m14727k();
        ViewGroup viewGroup = (ViewGroup) layoutInflaterFactory2C8877u.f37114F.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        layoutInflaterFactory2C8877u.f37150s.m14715a(layoutInflaterFactory2C8877u.f37149r.getCallback());
    }

    @Override // p251d.DialogC6804n, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m14742f();
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e();
        layoutInflaterFactory2C8877u.m14727k();
        ViewGroup viewGroup = (ViewGroup) layoutInflaterFactory2C8877u.f37114F.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        layoutInflaterFactory2C8877u.f37150s.m14715a(layoutInflaterFactory2C8877u.f37149r.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i8) {
        super.setTitle(i8);
        AbstractC8865i m14741e = m14741e();
        String string = getContext().getString(i8);
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) m14741e;
        layoutInflaterFactory2C8877u.f37152u = string;
        InterfaceC10458j0 interfaceC10458j0 = layoutInflaterFactory2C8877u.f37153v;
        if (interfaceC10458j0 != null) {
            interfaceC10458j0.setWindowTitle(string);
            return;
        }
        C8856D c8856d = layoutInflaterFactory2C8877u.f37151t;
        if (c8856d != null) {
            C10438c1 c10438c1 = (C10438c1) c8856d.f37009e;
            if (c10438c1.f44429g) {
                return;
            }
            c10438c1.f44430h = string;
            if ((c10438c1.f44424b & 8) != 0) {
                Toolbar toolbar = c10438c1.f44423a;
                toolbar.setTitle(string);
                if (c10438c1.f44429g) {
                    AbstractC10914J.m17775i(toolbar.getRootView(), string);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = layoutInflaterFactory2C8877u.f37115G;
        if (textView != null) {
            textView.setText(string);
        }
    }
}
